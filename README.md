# Lab 7 – Quản lý Camera thời gian thực với CameraX (Buổi 09)

- **Sinh viên:** Đặng Quang Tuấn – MSSV: 2500113447
- **Lớp:** CNTT – VLSC
- **Môn:** Phát triển Ứng dụng Di động (Mobile App) Tích hợp AI

## Mô tả ứng dụng
Ứng dụng Android (`vn.edu.vlsc.lab7`) thực hành **Jetpack CameraX** gồm:
- Xin quyền Camera an toàn lúc chạy (**Runtime Permission** với `ActivityResultContracts.RequestPermission()`), xử lý đầy đủ khi người dùng từ chối quyền mà không crash app.
- Hiển thị ống kính thời gian thực qua `PreviewView` gắn với vòng đời Activity (`ProcessCameraProvider.bindToLifecycle`).
- Chụp ảnh tĩnh bằng `ImageCapture.takePicture()`, giải mã JPEG sang `Bitmap` giảm mẫu (`inSampleSize = 2`), tự động xoay đúng chiều dọc theo `rotationDegrees` và luôn gọi `image.close()` trong khối `finally`.
- Chuyển đổi linh hoạt giữa Camera sau và Camera trước (`DEFAULT_BACK_CAMERA` / `DEFAULT_FRONT_CAMERA`).
- Toàn bộ văn bản giao diện tách chuẩn vào `res/values/strings.xml`, kết nối UI bằng **ViewBinding** và `ConstraintLayout`.

## Ảnh chụp minh chứng chạy thực tế (Emulator Pixel 7)

| Preview CameraX thời gian thực | Chụp ảnh & hiển thị Thumbnail | Đổi sang Camera trước & Toast | Thông báo khi từ chối quyền |
| :---: | :---: | :---: | :---: |
| ![Preview](screenshots/lab7_camera_preview.png) | ![Captured](screenshots/lab7_captured_photo.png) | ![Front Camera](screenshots/lab7_front_camera.png) | ![Permission Denied](screenshots/lab7_permission_denied.png) |

## Cách chạy
1. Clone nhánh Lab 7 (CameraX): `git clone -b feature/lab07-camerax https://github.com/tuvodich2810/lab7_VLSC_AInotes.git`
2. Mở thư mục `Lab7` bằng Android Studio → Sync Gradle.
3. Nếu chạy trên máy ảo (AVD), đảm bảo đã bật camera (*VirtualScene* / *Emulated*) trong Device Manager.
4. Nhấn **Run** để cài đặt và trải nghiệm trên thiết bị hoặc Emulator.
