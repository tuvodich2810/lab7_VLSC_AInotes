# Lab 07 – Room Database & Coroutines

- **Sinh viên:** Đặng Quang Tuấn – MSSV: 2500113447
- **Lớp:** CNTT – VLSC
- **Môn:** Phát triển Ứng dụng Di động Tích hợp AI

## Chức năng
- Thêm / Xóa / Sửa Note (`Insert`, `Update`, `Delete` bất đồng bộ qua Coroutines `Dispatchers.IO`).
- Hiển thị danh sách realtime qua `RecyclerView` (`ListAdapter` + `DiffUtil`) + `StateFlow`.
- Lưu trữ bền vững với Room Database (`vlsc_ai_notes_db`), sắp xếp mới nhất lên đầu (`ORDER BY timestamp DESC`).
- Hỗ trợ hoàn tác (`Hoàn tác`) khi xóa ghi chú qua `Snackbar`.

## Công nghệ
Kotlin (AGP 9.4.1 built-in Kotlin), Room `2.8.5`, KSP `2.3.14`, MVVM (`AndroidViewModel` + `Repository`), Coroutines `Flow`/`StateFlow`, ViewBinding, Material Components 3.

## Minh chứng chạy thực tế (Emulator Pixel 7)
| Thêm & Hiển thị danh sách | Cập nhật ghi chú | Xóa & Hoàn tác |
| :---: | :---: | :---: |
| ![Notes List](screenshots/lab7_notes_list.png) | ![Update Note](screenshots/lab7_updated.png) | ![Delete Note](screenshots/lab7_deleted.png) |

## Hướng dẫn chạy
1. Clone repo: `git clone https://github.com/tuvodich2810/lab7_VLSC_AInotes.git`
2. Mở thư mục `VLSC_AINotes_Lab07` bằng Android Studio → Sync Gradle → Run app.
