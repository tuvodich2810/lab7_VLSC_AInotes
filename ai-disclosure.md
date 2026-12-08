# AI Disclosure – Lab 6

## Công cụ AI đã dùng
- Antigravity (Gemini)

## Phạm vi sử dụng
| STT | Nội dung | Prompt tóm tắt | Mức độ AI hỗ trợ |
|-----|----------|----------------|------------------|
| 1 | Ánh xạ JSON FakeStoreAPI (`@SerializedName`, `Rating`) | "Tạo Data Class Product map JSON từ FakeStoreAPI" | Gợi ý – sinh viên kiểm tra và bổ sung |
| 2 | Cấu hình `RetrofitClient` với `HttpLoggingInterceptor` | "Cấu hình Retrofit 2.11 Singleton với OkHttp Logging" | Tham khảo và chỉnh sửa timeout |
| 3 | Bố cục `DetailActivity` cho bài tập mở rộng `@Path("id")` | "Thiết kế DetailActivity gọi GET products/{id}" | Hỗ trợ layout và ViewModel |

## Phần sinh viên tự viết
- Khai báo quyền `INTERNET`, cấu hình `libs.versions.toml` và `build.gradle.kts` (`viewBinding = true`).
- Toàn bộ `ApiService`, `ProductRepository`, `ProductViewModel`, `ProductAdapter`, `MainActivity`.
- Chạy kiểm thử trên Emulator (trạng thái tải, hiển thị danh sách, lỗi mất mạng, chi tiết sản phẩm) và xem log `OkHttp` trên Logcat.

## Cam kết
Tôi cam kết đã hiểu và giải thích được toàn bộ code trong bài nộp.
