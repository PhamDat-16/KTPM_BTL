# 📚 Tiệm Sách Mùa Thu - BookStore E-Commerce (Spring Boot MVC)

## Giới thiệu

- **Tên hệ thống:** Tiệm Sách Mùa Thu (Digital Bookstore App).
- **Mô tả ngắn gọn:** Một ứng dụng web thương mại điện tử chuyên nghiệp cấp độ doanh nghiệp, cung cấp nền tảng bán sách trực tuyến với giao diện UI/UX hiện đại, ấm cúng và mang tính nghệ thuật. Hệ thống được xây dựng hoàn toàn dựa trên kiến trúc MVC với Java Spring Boot, Hibernate, và Thymeleaf.
- **Mục tiêu dự án:** Cung cấp trải nghiệm mua sắm mượt mà cho khách hàng thông qua các tính năng lọc sách đa chiều, giỏ hàng session tối ưu, và giao diện hiển thị sách dưới dạng thẻ (card) với hiệu ứng 3D/Photorealistic sống động. Đồng thời, cung cấp hệ thống quản trị nội dung (CRUD) cho quản trị viên.

## Chức năng chính

### 🛒 Dành cho Khách hàng (User)

- **Trang chủ & Giao diện:** Giao diện thẻ (Product Grid) hiện đại với hình ảnh bìa sách chất lượng cao, các nhãn (badge) "Best Seller", "Sách Mới" và thông số lượt mua (VD: 1.5k sold).
- **Tìm kiếm & Phân loại:** Hỗ trợ thanh tìm kiếm linh hoạt (theo tên sách, tác giả không phân biệt hoa/thường) kết hợp lọc theo khoảng giá và danh mục thể loại.
- **Phân trang (Pagination):** Xử lý phân trang trực tiếp ở tầng Database (JPA Pageable) giúp tải trang nhanh chóng dù dữ liệu lớn.
- **Giỏ hàng (Cart - Session Based):** Thêm, sửa số lượng, xóa sách khỏi giỏ hàng. Dữ liệu được lưu trữ trực tiếp trên Session giúp tăng tốc độ phản hồi và mang lại trải nghiệm UX trơn tru mà không làm rác Database.
- **Đặt hàng & Thanh toán (Checkout):** Khách hàng có thể nhập thông tin giao hàng và xác nhận thanh toán liền mạch.

### 🛡️ Dành cho Quản trị viên (Admin)

- **Xác thực & Phân quyền (Security):** Đăng nhập an toàn với Spring Security và mật khẩu được mã hóa.
- **Quản lý Sách (CRUD):** Thêm mới, xem chi tiết, cập nhật thông tin và xóa sách. Hỗ trợ logic upload và quản lý ảnh bìa sách.

---

## Kiến trúc hệ thống

Dự án được thiết kế theo mô hình **MVC (Model-View-Controller)** đa tầng (Multi-tier Architecture) nhằm tách biệt logic kinh doanh, giao diện và tương tác cơ sở dữ liệu.

- **Controller Layer:** Tiếp nhận HTTP Request từ trình duyệt, điều hướng luồng xử lý và trả về View (Thymeleaf templates) hoặc Redirect.
- **Service Layer:** Chứa toàn bộ Business Logic (tính toán tổng tiền, xử lý logic thêm/bớt giỏ hàng, nghiệp vụ đặt hàng). Đây là tầng giao tiếp giữa Controller và Repository.
- **Repository Layer:** Kế thừa `JpaRepository`, chịu trách nhiệm tương tác trực tiếp với MySQL (CRUD, Custom Queries).
- **Entity Layer / DTO:** Đại diện cho các bảng trong CSDL (Entity) và các đối tượng truyền tải dữ liệu tạm thời như Giỏ hàng (DTO).

```mermaid
graph TD
    Client[Trình duyệt Web / Client] -->|HTTP Request| Controller[Controller Layer]
    Controller -->|DTO / Models| View[View Layer - Thymeleaf/Bootstrap]
    Controller <-->|Gọi logic| Service[Service Layer]
    Service <-->|Giao tiếp dữ liệu| Repository[Repository Layer - Spring Data JPA]
    Repository <-->|ORM Hibernate| Database[(MySQL Database)]
```

---

## Công nghệ sử dụng

| Công nghệ                       | Mục đích                                                                                             |
| ------------------------------- | ---------------------------------------------------------------------------------------------------- |
| **Java 17+**                    | Ngôn ngữ lập trình cốt lõi của toàn bộ dự án.                                                        |
| **Spring Boot 3**               | Framework chính (Web, Data JPA, Security) giúp thiết lập và chạy ứng dụng nhanh chóng.               |
| **Spring Security**             | Quản lý xác thực (Authentication), phân quyền (Authorization) và bảo vệ các endpoint.                |
| **Spring Data JPA / Hibernate** | Tương tác với CSDL MySQL thông qua cơ chế ORM (Object-Relational Mapping), tự động tạo bảng.         |
| **Thymeleaf**                   | Template Engine để render dữ liệu động từ phía Server xuống giao diện HTML.                          |
| **MySQL**                       | Hệ quản trị cơ sở dữ liệu quan hệ lưu trữ thông tin sách, đơn hàng, người dùng.                      |
| **Bootstrap 5 & CSS3**          | Thiết kế giao diện Responsive, cung cấp hệ thống lưới (Grid) và các Component (Navbar, Card, Modal). |
| **Lombok**                      | Giảm thiểu Boilerplate code (tự động sinh Getter, Setter, Constructor, Builder).                     |

---

## Cấu trúc thư mục

```text
src/main/java/com/bookstore
├── BookstoreApplication.java      # Class khởi động ứng dụng
├── config/
│   └── SecurityConfig.java        # Cấu hình Spring Security, phân quyền, mã hóa mật khẩu
├── controller/
│   ├── admin/                     # Chứa các Controller cho quyền Admin (CRUD sách)
│   └── web/                       # Chứa Controller cho User (HomeController, CartController, CheckoutController)
├── dto/
│   └── CartItem.java              # Object lưu trữ thông tin giỏ hàng trên Session
├── entity/
│   ├── Book.java                  # Thực thể Sách (chứa thông tin, ảnh, giá, số lượt mua)
│   ├── Category.java              # Thực thể Danh mục sách
│   ├── Order.java                 # Thực thể Đơn hàng (lưu thông tin người nhận, trạng thái)
│   ├── OrderDetail.java           # Thực thể Chi tiết đơn hàng
│   ├── Role.java                  # Thực thể Quyền hạn
│   └── User.java                  # Thực thể Người dùng
├── repository/                    # Các Interface JpaRepository
├── service/                       # Chứa Interface định nghĩa Business Logic
│   └── impl/                      # Chứa Class thực thi chi tiết
└── utils/
    └── DataInitializer.java       # Component tự động chèn dữ liệu mẫu vào DB

src/main/resources
├── application.properties         # Cấu hình chuỗi kết nối MySQL, Hibernate DDL, Server Port
├── static/                        # Chứa file tĩnh: CSS tùy chỉnh, Images, JavaScript
└── templates/
    ├── fragments/                 # Các thành phần dùng chung: layout.html, navbar, footer
    ├── web/                       # View cho người dùng: index.html, cart.html, checkout.html
    └── admin/                     # View cho quản trị viên (book-list, book-form)
```

---

## Thiết kế cơ sở dữ liệu (ERD)

Dựa trên các Entity được định nghĩa, hệ thống sử dụng các bảng và quan hệ chuẩn hóa:

- **categories:** `id` (PK), `name`, `description`.
- **books:** `id` (PK), `title`, `author`, `description`, `price`, `stock_quantity`, `sales_count`, `image`, `created_at`, `category_id` (FK - ManyToOne).
- **users:** `id` (PK), `username`, `password`, `email`, `full_name`, `address`, `phone`.
- **roles:** `id` (PK), `name`.
- **user_roles:** Bảng trung gian ManyToMany giữa `users` và `roles`.
- **orders:** `id` (PK), `order_date`, `total_amount`, `status`, `customer_name`, `customer_email`, `customer_phone`, `shipping_address`, `user_id` (FK).
- **order_details:** `id` (PK), `quantity`, `price`, `order_id` (FK), `book_id` (FK).

```mermaid
erDiagram
    CATEGORIES ||--o{ BOOKS : contains
    BOOKS ||--o{ ORDER_DETAILS : included_in
    ORDERS ||--o{ ORDER_DETAILS : has
    USERS ||--o{ ORDERS : places
    USERS }|--|{ ROLES : assigned_to

    CATEGORIES {
        Long id PK
        String name
    }
    BOOKS {
        Long id PK
        String title
        String author
        Double price
        Integer stockQuantity
        Long category_id FK
    }
    ORDERS {
        Long id PK
        DateTime orderDate
        Double totalAmount
        String customerName
        String status
        Long user_id FK
    }
    ORDER_DETAILS {
        Long id PK
        Integer quantity
        Double price
        Long order_id FK
        Long book_id FK
    }
    USERS {
        Long id PK
        String username
        String password
        String email
    }
```

---

## Luồng hoạt động hệ thống (System Workflow)

Quy trình mua hàng (Checkout Process) được xử lý thông qua Session trước khi lưu xuống Database để tối ưu hiệu năng.

```mermaid
sequenceDiagram
    participant User
    participant Controller
    participant SessionCart
    participant OrderService
    participant MySQL

    User->>Controller: Click "Thêm vào giỏ hàng"
    Controller->>SessionCart: Lưu BookDTO vào Session (Không đụng DB)
    User->>Controller: Truy cập trang Thanh toán (Checkout)
    Controller->>User: Hiển thị form điền thông tin
    User->>Controller: Submit Form Thanh toán
    Controller->>OrderService: Gọi hàm placeOrder()
    OrderService->>SessionCart: Lấy danh sách sản phẩm
    OrderService->>MySQL: Insert dữ liệu vào bảng ORDERS & ORDER_DETAILS
    OrderService->>SessionCart: Clear Giỏ hàng
    Controller->>User: Trả về trang "Đặt hàng thành công"
```

---

## Giao diện hệ thống

Các giao diện được thiết kế sắc nét bằng Bootstrap 5, bổ sung các Font chữ nghệ thuật (Playfair Display, Nunito) và Micro-interactions (hiệu ứng nổi thẻ, bounce button).

- **Home (`index.html`):** Hero section với thanh tìm kiếm nổi bật, danh sách sách dạng lưới (Grid), phân trang.
- **Cart (`cart.html`):** Hiển thị các sản phẩm đã thêm, tổng tiền, chức năng tăng/giảm số lượng.
- **Checkout (`checkout.html`):** Biểu mẫu thông tin vận chuyển và tóm tắt đơn hàng.
- **Order Success (`order-success.html`):** Trang thông báo mã đơn hàng sau khi mua thành công.
- **Book Detail (`book-detail.html`):** Cung cấp thông tin chi tiết về sách, mô tả, số lượng tồn kho.

---

## Hướng dẫn cài đặt

### Yêu cầu môi trường

- **Java:** 17 hoặc cao hơn.
- **Maven:** 3.6+
- **MySQL:** 8.x.

### Các bước cài đặt

**1. Khởi tạo Database**
Mở MySQL Workbench hoặc Terminal và chạy lệnh:

```sql
CREATE DATABASE bookstore_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

**2. Cấu hình kết nối**
Sửa thông tin kết nối trong file `src/main/resources/application.properties` cho đúng với cấu hình MySQL của bạn:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bookstore_db?useSSL=false
spring.datasource.username=root
spring.datasource.password=mat_khau_cua_ban
# Lần đầu chạy, set ddl-auto=create để tạo bảng và nạp dữ liệu mẫu
spring.jpa.hibernate.ddl-auto=create
```

**3. Chạy Project**
Chạy class `BookstoreApplication.java` từ IDE (IntelliJ/Eclipse), hoặc dùng lệnh Maven:

```bash
mvn spring-boot:run
```

**4. Khôi phục cấu hình**
Sau khi chạy thành công lần đầu và thấy dữ liệu mẫu (24 cuốn sách), hãy mở lại file `application.properties` và đổi về chế độ `update` để không bị mất dữ liệu ở các lần chạy sau:

```properties
spring.jpa.hibernate.ddl-auto=update
```

### 🔑 Dữ liệu mẫu & Tài khoản

- Hệ thống sẽ tự động chèn **4 danh mục** và **24 đầu sách** đi kèm ảnh bìa Photorealistic nếu phát hiện database trống.
- **Tài khoản Admin mặc định**:
  - Username: `admin`
  - Password: `123456`

---

## Hướng phát triển tương lai

- [ ] Tích hợp cổng thanh toán trực tuyến (VNPay, Momo, Stripe).
- [ ] Hoàn thiện giao diện Dashboard thống kê doanh thu cho Quản trị viên.
- [ ] Thêm tính năng Đánh giá & Bình luận (Review) cho sách.
- [ ] Thêm chức năng gửi Email xác nhận đơn hàng tự động.

---

**Giấy phép (License):** MIT License.
