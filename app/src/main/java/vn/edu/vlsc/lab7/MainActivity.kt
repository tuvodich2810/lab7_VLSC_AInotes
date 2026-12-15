package vn.edu.vlsc.lab7

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import vn.edu.vlsc.lab7.databinding.ActivityMainBinding

/**
 * Main screen managing CAMERA runtime permission, CameraX Preview, front/back switch,
 * and ImageCapture conversion to a properly oriented Bitmap thumbnail.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private var imageCapture: ImageCapture? = null
    private var cameraSelector: CameraSelector = CameraSelector.DEFAULT_BACK_CAMERA

    // Launcher PHAI khai bao o muc thuoc tinh cua Activity (truoc khi Activity STARTED)
    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            if (isGranted) {
                binding.layoutPermissionDenied.visibility = View.GONE
                startCamera()
            } else {
                showPermissionDeniedState()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        applyWindowInsets()

        binding.btnCapture.setOnClickListener { capturePhoto() }
        binding.btnSwitchCamera.setOnClickListener { switchCamera() }
        binding.btnOpenSettings.setOnClickListener { openAppSettings() }

        if (hasCameraPermission()) {
            binding.layoutPermissionDenied.visibility = View.GONE
            startCamera()
        } else {
            requestPermissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    override fun onResume() {
        super.onResume()
        // If the user returns from App Settings after granting Camera permission, start preview cleanly
        if (hasCameraPermission() && binding.layoutPermissionDenied.visibility == View.VISIBLE) {
            binding.layoutPermissionDenied.visibility = View.GONE
            startCamera()
        }
    }

    private fun applyWindowInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun hasCameraPermission(): Boolean =
        ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) ==
            PackageManager.PERMISSION_GRANTED

    private fun showPermissionDeniedState() {
        binding.layoutPermissionDenied.visibility = View.VISIBLE
        Toast.makeText(this, R.string.msg_permission_denied, Toast.LENGTH_LONG).show()
    }

    private fun openAppSettings() {
        val intent = Intent(
            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
            Uri.fromParts("package", packageName, null)
        )
        startActivity(intent)
    }

    private fun startCamera() {
        val providerFuture = ProcessCameraProvider.getInstance(this)
        providerFuture.addListener({
            val cameraProvider = providerFuture.get()

            val preview = Preview.Builder().build().also {
                it.surfaceProvider = binding.previewView.surfaceProvider
            }

            imageCapture = ImageCapture.Builder()
                .setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
                .build()

            try {
                cameraProvider.unbindAll()
                cameraProvider.bindToLifecycle(this, cameraSelector, preview, imageCapture)
            } catch (e: Exception) {
                Log.e(TAG, "bindToLifecycle that bai", e)
                Toast.makeText(
                    this,
                    getString(R.string.msg_camera_start_failed, e.message ?: ""),
                    Toast.LENGTH_LONG
                ).show()
            }
        }, ContextCompat.getMainExecutor(this))
    }

    private fun switchCamera() {
        val previousSelector = cameraSelector
        cameraSelector =
            if (cameraSelector == CameraSelector.DEFAULT_BACK_CAMERA) {
                CameraSelector.DEFAULT_FRONT_CAMERA
            } else {
                CameraSelector.DEFAULT_BACK_CAMERA
            }

        if (!hasCameraPermission()) {
            requestPermissionLauncher.launch(Manifest.permission.CAMERA)
            return
        }

        val providerFuture = ProcessCameraProvider.getInstance(this)
        providerFuture.addListener({
            val cameraProvider = providerFuture.get()
            if (!cameraProvider.hasCamera(cameraSelector)) {
                cameraSelector = previousSelector
                Toast.makeText(this, R.string.msg_switch_failed, Toast.LENGTH_SHORT).show()
            } else {
                startCamera()
            }
        }, ContextCompat.getMainExecutor(this))
    }

    private fun capturePhoto() {
        val capture = imageCapture
        if (capture == null) {
            Toast.makeText(this, R.string.msg_camera_not_ready, Toast.LENGTH_SHORT).show()
            return
        }

        capture.takePicture(
            ContextCompat.getMainExecutor(this),
            object : ImageCapture.OnImageCapturedCallback() {
                override fun onCaptureSuccess(image: ImageProxy) {
                    try {
                        val bitmap = imageProxyToBitmap(image)
                        if (bitmap != null) {
                            binding.imgThumbnail.setImageBitmap(bitmap)
                            Toast.makeText(
                                this@MainActivity,
                                getString(
                                    R.string.msg_capture_success,
                                    bitmap.width,
                                    bitmap.height
                                ),
                                Toast.LENGTH_SHORT
                            ).show()
                        } else {
                            Toast.makeText(
                                this@MainActivity,
                                R.string.msg_decode_failed,
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    } finally {
                        image.close() // BAT BUOC: tra bo dem khung hinh cho CameraX
                    }
                }

                override fun onError(exception: ImageCaptureException) {
                    Log.e(TAG, "takePicture that bai", exception)
                    Toast.makeText(
                        this@MainActivity,
                        getString(R.string.msg_capture_failed, exception.message ?: ""),
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        )
    }

    /**
     * Anh ImageCapture mac dinh o dinh dang JPEG -> doc byte tu planes[0],
     * giam mau (inSampleSize = 2) de tranh OutOfMemory, roi xoay theo rotationDegrees.
     */
    private fun imageProxyToBitmap(image: ImageProxy): Bitmap? {
        val buffer = image.planes[0].buffer
        val bytes = ByteArray(buffer.remaining())
        buffer.get(bytes)

        val options = BitmapFactory.Options().apply { inSampleSize = 2 }
        val original =
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size, options) ?: return null

        val rotation = image.imageInfo.rotationDegrees
        if (rotation == 0) return original

        val matrix = Matrix().apply { postRotate(rotation.toFloat()) }
        return Bitmap.createBitmap(
            original, 0, 0, original.width, original.height, matrix, true
        )
    }

    companion object {
        private const val TAG = "Lab7CameraX"
    }
}
