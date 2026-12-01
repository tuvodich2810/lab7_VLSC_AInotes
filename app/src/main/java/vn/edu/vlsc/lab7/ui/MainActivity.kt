package vn.edu.vlsc.lab7.ui

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch
import vn.edu.vlsc.lab7.R
import vn.edu.vlsc.lab7.data.local.NoteEntity
import vn.edu.vlsc.lab7.databinding.ActivityMainBinding
import vn.edu.vlsc.lab7.viewmodel.NoteViewModel

/**
 * Main screen allowing users to create, view, update, and delete notes persisted via Room.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: NoteViewModel by viewModels()
    private lateinit var noteAdapter: NoteAdapter
    private var editingNote: NoteEntity? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        applyWindowInsets()
        setupRecyclerView()
        setupInputActions()
        observeNotes()
    }

    private fun applyWindowInsets() {
        val basePadding = resources.displayMetrics.density.let { (16 * it).toInt() }
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(
                basePadding + systemBars.left,
                basePadding + systemBars.top,
                basePadding + systemBars.right,
                basePadding + systemBars.bottom
            )
            insets
        }
    }

    private fun setupRecyclerView() {
        noteAdapter = NoteAdapter(
            onEditClick = { note -> startEditing(note) },
            onDeleteClick = { note -> handleDelete(note) }
        )
        binding.recyclerNotes.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = noteAdapter
        }
    }

    private fun setupInputActions() {
        binding.btnSave.setOnClickListener {
            saveOrUpdateNote()
        }
        binding.btnCancelEdit.setOnClickListener {
            clearEditMode()
        }
    }

    private fun saveOrUpdateNote() {
        val title = binding.edtTitle.text?.toString().orEmpty()
        val content = binding.edtContent.text?.toString().orEmpty()

        binding.tilTitle.error = if (title.isBlank()) getString(R.string.hint_title) else null
        binding.tilContent.error = if (content.isBlank()) getString(R.string.hint_content) else null

        if (title.isBlank() || content.isBlank()) {
            Snackbar.make(binding.root, R.string.error_empty_fields, Snackbar.LENGTH_SHORT).show()
            return
        }

        val currentEditing = editingNote
        if (currentEditing == null) {
            viewModel.addNote(title, content)
            Snackbar.make(binding.root, "Đã lưu ghi chú mới", Snackbar.LENGTH_SHORT).show()
        } else {
            viewModel.updateNote(currentEditing, title, content)
            Snackbar.make(binding.root, "Đã cập nhật ghi chú", Snackbar.LENGTH_SHORT).show()
        }
        clearEditMode()
    }

    private fun startEditing(note: NoteEntity) {
        editingNote = note
        binding.edtTitle.setText(note.title)
        binding.edtContent.setText(note.content)
        binding.tilTitle.error = null
        binding.tilContent.error = null
        binding.btnSave.setText(R.string.btn_update)
        binding.btnCancelEdit.isVisible = true
        binding.edtTitle.requestFocus()
    }

    private fun clearEditMode() {
        editingNote = null
        binding.edtTitle.text?.clear()
        binding.edtContent.text?.clear()
        binding.tilTitle.error = null
        binding.tilContent.error = null
        binding.btnSave.setText(R.string.btn_save)
        binding.btnCancelEdit.isVisible = false
    }

    private fun handleDelete(note: NoteEntity) {
        if (editingNote?.id == note.id) {
            clearEditMode()
        }
        viewModel.deleteNote(note)
        Snackbar.make(binding.root, "Đã xóa \"${note.title}\"", Snackbar.LENGTH_LONG)
            .setAction("Hoàn tác") {
                viewModel.restoreNote(note)
            }
            .show()
    }

    private fun observeNotes() {
        // Lắng nghe dữ liệu realtime từ Room DB qua StateFlow
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.notesFlow.collect { notes ->
                    noteAdapter.submitList(notes)
                    binding.tvStatus.text = getString(R.string.status_count, notes.size)
                    binding.tvEmpty.isVisible = notes.isEmpty()
                }
            }
        }
    }
}
