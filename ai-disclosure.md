# AI Disclosure – Lab 7 (CameraX)

## Công cụ AI đã dùng
- Antigravity (Gemini)

## Phạm vi sử dụng
| STT | Nội dung | Prompt tóm tắt | Mức độ AI hỗ trợ |
|-----|----------|----------------|------------------|
| 1 | Cấu hình Gradle trên AGP 9.4.1 với CameraX `1.4.1` | "Cấu hình CameraX 1.4.1 và ViewBinding tương thích AGP 9.4.1" | Hỗ trợ kiểm tra phiên bản |
| 2 | Xử lý xoay `Bitmap` từ `ImageProxy` và đóng buffer | "Chuyển ImageProxy sang Bitmap đúng hướng xoay với inSampleSize = 2" | Tham khảo logic – sinh viên hiểu và tích hợp |
| 3 | Bổ sung màn hình hướng dẫn mở Settings khi từ chối quyền Camera | "Hiển thị thông báo và nút mở cài đặt quyền khi user từ chối Camera" | Gợi ý UX bổ sung |

## Phần sinh viên tự viết và kiểm chứng
- Khai báo `CAMERA` permission và `hardware.camera.any` trong `AndroidManifest.xml`.
- Thiết kế layout `activity_main.xml` (`ConstraintLayout`) và toàn bộ chuỗi trong `strings.xml`.
- Viết và kiểm thử trực tiếp `MainActivity.kt` (xin quyền runtime, `startCamera()`, `switchCamera()`, `capturePhoto()` chụp liên tiếp 6 lần không nghẽn buffer) trên Pixel 7 Emulator.

## Cam kết & Quyền riêng tư
- Tôi cam kết đã hiểu và giải thích được toàn bộ mã nguồn trong bài nộp.
- Ảnh chụp từ Camera trong bài Lab chỉ giữ tạm trong bộ nhớ RAM để hiển thị lên `ImageView`, **không tự động lưu xuống bộ nhớ hay gửi ra bên ngoài**.
