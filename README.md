# Lab 6 – RESTful API & Retrofit (Buổi 08)

- **Sinh viên:** Đặng Quang Tuấn – MSSV: 2500113447
- **Lớp:** CNTT – VLSC
- **Môn:** Phát triển Ứng dụng Di động Tích hợp AI

## Chức năng
- Kết nối API công khai FakeStoreAPI (`https://fakestoreapi.com/products`) qua **Retrofit 2.11.0** và **Gson Converter**.
- Theo dõi gói tin HTTP Request/Response trên Logcat bằng **OkHttp Logging Interceptor** (`Level.BODY`).
- Tải và hiển thị ảnh sản phẩm bất đồng bộ bằng **Coil 2.7.0**.
- Quản lý luồng dữ liệu theo kiến trúc **Clean MVVM + Coroutines** (`ApiService` → `ProductRepository` trên `Dispatchers.IO` → `ProductViewModel` cập nhật `LiveData` → `MainActivity` quan sát).
- Xử lý đầy đủ UI State: hiển thị `ProgressBar` khi đang tải, hiển thị thông báo lỗi mạng + nút **Thử lại** khi mất kết nối.
- **Bài tập mở rộng:** Bấm vào sản phẩm mở `DetailActivity`, truyền `product.id` và gọi `@GET("products/{id}")` (dùng `@Path("id")`) để hiển thị chi tiết danh mục, mô tả (`description`) và đánh giá (`rating`).

## Công nghệ
Kotlin, Retrofit `2.11.0`, Gson, OkHttp Logging `4.12.0`, Kotlin Coroutines `1.9.0`, Coil `2.7.0`, MVVM (`ViewModel` + `LiveData`), `RecyclerView` (`ListAdapter` + `DiffUtil`), ViewBinding.

## Minh chứng chạy thực tế (Emulator Pixel 7)
| Danh sách sản phẩm (`GET /products`) | Chi tiết sản phẩm (`GET /products/{id}`) | Xử lý lỗi mất mạng & Thử lại |
| :---: | :---: | :---: |
| ![Product List](screenshots/lab6_product_list.png) | ![Product Detail](screenshots/lab6_product_detail.png) | ![Network Error](screenshots/lab6_network_error.png) |

## Hướng dẫn chạy
1. Clone nhánh Lab 6: `git clone -b feature/lab06-retrofit-api https://github.com/tuvodich2810/lab7_VLSC_AInotes.git`
2. Mở thư mục `Lab6_Retrofit_API_2500113447` bằng Android Studio → Sync Gradle → Run app.
3. Mở tab **Logcat** lọc từ khóa `OkHttp` để quan sát HTTP Request/Response thực tế.
