# Hệ Thống Đặt Bàn & Quản Lý Nhà Hàng (Desktop)

[![Java](https://img.shields.io/badge/Java-17%20LTS-ED8B00?style=flat&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Maven](https://img.shields.io/badge/Maven-3.x-C71A36?style=flat&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![SQL Server](https://img.shields.io/badge/SQL%20Server-JDBC%2012.2-CC2927?style=flat&logo=microsoftsqlserver&logoColor=white)](https://www.microsoft.com/sql-server)
[![FlatLaf](https://img.shields.io/badge/UI-Swing%20%2B%20FlatLaf%203.0-007ACC?style=flat)](https://www.formdev.com/flatlaf/)
[![PDFBox](https://img.shields.io/badge/PDF-Apache%20PDFBox%203.0-D22128?style=flat)](https://pdfbox.apache.org/)

> 🇬🇧 [Read English version (README.md)](./README.md)

Ứng dụng Java Desktop quản lý vận hành nhà hàng toàn diện, xây dựng bằng **Java 17 (Swing + FlatLaf)** và **Microsoft SQL Server**, bao gồm đặt bàn trực tiếp & đặt trước, đổi bàn/gộp bàn, gọi món trực quan, quản lý ca làm việc, lập hóa đơn áp dụng thuế VAT/khuyến mãi, xuất hóa đơn & báo cáo PDF tiếng Việt và thống kê doanh thu.

---

## Tính năng nổi bật

| Phân hệ | Mô tả |
| :--- | :--- |
| **Đăng nhập & Phân quyền** | Đăng nhập, khôi phục mật khẩu, phân quyền theo vai trò (`Quản lý` / `Nhân viên`) và quản lý phiên làm việc. |
| **Quản lý ca làm việc** | Bắt buộc vào ca (nhập tiền đầu ca), kết ca đối soát doanh thu và cảnh báo khi thoát ứng dụng chưa kết ca. |
| **Đặt bàn thông minh** | Đặt bàn trực tiếp & đặt trước, đổi bàn, gộp nhiều bàn, quản lý tiền cọc và đồng bộ trạng thái bàn tự động. |
| **Gọi món & Thanh toán** | Thực đơn trực quan (30+ món có hình ảnh), lưu hóa đơn nháp, áp dụng VAT & khuyến mãi tự động hết hạn, thanh toán đa phương thức (`Tiền mặt`, `Chuyển khoản`, `Thẻ`) và **xuất hóa đơn PDF** tiếng Việt. |
| **Khách hàng & Tích điểm** | Quản lý hồ sơ khách hàng, tích điểm tự động và phân hạng thành viên (`Đồng`, `Bạc`, `Vàng`, `VIP`). |
| **Quản lý danh mục** | Quản lý đầy đủ: Bàn ăn, Khu vực, Món ăn, Nhân viên, Tài khoản, Khuyến mãi và Thuế. |
| **Thống kê & Báo cáo** | Thống kê doanh thu theo mốc thời gian, Top món bán chạy, thống kê khách hàng và xuất báo cáo PDF. |

---

## Kiến trúc & Điểm nhấn kỹ thuật

Dự án áp dụng kiến trúc **3 tầng (3-Tier Layered Architecture)**: `GUI → Service → DAO` với ~107 lớp Java, 26.000+ dòng code:

- **Chống SQL Injection:** 100% truy vấn sử dụng `PreparedStatement` có tham số hóa trên toàn bộ 18 lớp DAO.
- **Tách biệt cấu hình kết nối DB:** Đọc thông tin kết nối từ `db.properties` hoặc biến môi trường (`DB_URL`, `DB_USERNAME`, `DB_PASSWORD`), không hardcode mật khẩu trong mã nguồn.
- **Toàn vẹn dữ liệu:** 13 bảng SQL Server chuẩn hóa với ràng buộc `CHECK`, khóa ngoại `ON DELETE NO ACTION` cho dữ liệu tài chính và cột tính toán tự động (`thanhTien`).
- **Giao diện hiện đại & Xuất PDF tiếng Việt:** Thiết kế với **FlatLaf 3.0**, **LGoodDatePicker** và **Apache PDFBox 3.0** nhúng font Unicode (`fonts/arial*.ttf`).

---

## Hướng dẫn cài đặt & chạy dự án

### Yêu cầu môi trường
- **JDK 17+**
- **Apache Maven 3.8+**
- **Microsoft SQL Server 2019 / 2022** & SSMS

### 1. Clone dự án
```bash
git clone https://github.com/mailong05/QuanLyNhaHangTranLong.git
cd QuanLyNhaHangTranLong
```

### 2. Khởi tạo cơ sở dữ liệu
Mở **SQL Server Management Studio (SSMS)** và chạy lần lượt 2 file:
1. [`database/QLNH_KHOITAO.sql`](database/QLNH_KHOITAO.sql) — tạo database `QuanLyDatBan` và 13 bảng dữ liệu.
2. [`database/DATA.sql`](database/DATA.sql) — thêm dữ liệu mẫu và tài khoản dùng thử.

### 3. Cấu hình kết nối DB
Sao chép `db.properties.example` thành `db.properties` ở thư mục gốc và cập nhật thông tin SQL Server:
```properties
db.url=jdbc:sqlserver://localhost:1433;databaseName=QuanLyDatBan;encrypt=true;trustServerCertificate=true
db.username=sa
db.password=your_password_here
```

### 4. Biên dịch & chạy ứng dụng
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.restaurant.quanlydatbannhahang.main.QuanLyDatBanNhaHang"
```

---

## Tài khoản dùng thử

| Vai trò | Tên đăng nhập | Mật khẩu |
| :--- | :--- | :--- |
| **Quản lý** | `xuanhung` | `342334` |
| **Quản lý** | `dodung` | `123456` |
| **Thu ngân** | `thungan_lan` | `888888` |
| **Phục vụ** | `dinhphuc` | `123456` |

---

## Tác giả

- **Mai Vân Long** — Project Lead & Java Developer  
  [GitHub](https://github.com/mailong05) · [LinkedIn](https://www.linkedin.com/in/mailong05/)
