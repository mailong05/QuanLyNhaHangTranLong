# Restaurant Table Booking & Management System (Nhà Hàng Trần Long)

[![Java](https://img.shields.io/badge/Java-17%20LTS-ED8B00?style=flat&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Maven](https://img.shields.io/badge/Maven-3.x-C71A36?style=flat&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![SQL Server](https://img.shields.io/badge/SQL%20Server-JDBC%2012.2-CC2927?style=flat&logo=microsoftsqlserver&logoColor=white)](https://www.microsoft.com/sql-server)
[![FlatLaf](https://img.shields.io/badge/UI-Swing%20%2B%20FlatLaf%203.0-007ACC?style=flat)](https://www.formdev.com/flatlaf/)
[![PDFBox](https://img.shields.io/badge/PDF-Apache%20PDFBox%203.0-D22128?style=flat)](https://pdfbox.apache.org/)

> **EN:** A full-featured Java Desktop application built with **Java 17 (Swing + FlatLaf)** and **Microsoft SQL Server** for managing restaurant operations end-to-end: smart table reservation, table switching/merging, food ordering, shift management, billing with promotions/taxes, PDF invoice & report export, and revenue analytics.
>
> **VI:** Ứng dụng Java Desktop quản lý vận hành nhà hàng toàn diện, xây dựng bằng **Java 17 (Swing + FlatLaf)** và **SQL Server**, bao gồm đặt bàn thông minh (đặt trước, đổi bàn, gộp bàn), gọi món, quản lý ca làm việc, lập hóa đơn áp dụng thuế/khuyến mãi, xuất hóa đơn & báo cáo PDF, và thống kê doanh thu.

---

## Key Features / Tính năng nổi bật

| Module | English Description | Mô tả tiếng Việt |
| :--- | :--- | :--- |
| **Auth & RBAC** | Login, password recovery, role-based menu access (`MANAGER` vs `STAFF`), session tracking. | Đăng nhập, quên/đặt lại mật khẩu, phân quyền giao diện theo vai trò (`Quản lý` / `Nhân viên`). |
| **Shift Management** | Mandatory shift open (`Vào ca`) with opening cash balance, shift close (`Kết ca`) reconciliation, and exit guard. | Quản lý vào ca (nhập tiền đầu ca), kết ca đối soát doanh thu và cảnh báo khi đóng ứng dụng chưa kết ca. |
| **Smart Table Booking** | Walk-in & advance reservations, table switching, table merging, deposit handling, auto table status sync. | Đặt bàn trực tiếp & đặt trước, đổi bàn, gộp nhiều bàn, quản lý tiền cọc và đồng bộ trạng thái bàn tự động. |
| **Ordering & Billing** | Visual menu ordering (30+ items with images), draft invoice session, VAT/service tax & auto-expiring promotions, multi-payment (`Cash`, `Transfer`, `Card`), **PDF invoice export**. | Gọi món trực quan có hình ảnh, lưu phiên hóa đơn nháp, áp dụng thuế VAT & khuyến mãi (tự động hết hạn), thanh toán đa phương thức và **xuất hóa đơn PDF** tiếng Việt. |
| **CRM & Loyalty** | Customer profiles with loyalty points and membership tiers (`Bronze`, `Silver`, `Gold`, `VIP`). | Quản lý khách hàng, tích điểm tự động và phân hạng thành viên (`Đồng`, `Bạc`, `Vàng`, `VIP`). |
| **Master Data CRUD** | Full management for Tables, Areas, Menu Items, Staff, Accounts, Promotions, and Taxes. | Quản lý danh mục đầy đủ: Bàn ăn, Khu vực, Món ăn, Nhân viên, Tài khoản, Khuyến mãi và Thuế. |
| **Analytics & Reports** | Revenue statistics by time range, Top-selling dishes with thumbnails, customer insights, and PDF export. | Thống kê doanh thu theo mốc thời gian, Top món ăn bán chạy, thống kê khách hàng và xuất báo cáo PDF. |

---

## Architecture & Project Structure / Kiến trúc hệ thống

The project follows a clean **3-Tier Layered Architecture** (`GUI → Service → DAO`) with dedicated `Entity`, `Session`, and `Util` packages (~107 Java classes, 26,000+ LOC):

```text
QuanLyNhaHangTranLong/
├── database/
│   ├── QLNH_KHOITAO.sql              # Database schema (13 relational tables + constraints)
│   ├── DATA.sql                      # Seed data (areas, tables, 30 dishes, staff, accounts)
│   └── classDiagram.txt              # Domain class diagram specification
├── fonts/                            # Unicode Arial TTF fonts for Vietnamese PDF rendering
├── hoadon/                           # Output directory for exported PDF invoices
├── src/main/
│   ├── java/com/restaurant/quanlydatbannhahang/
│   │   ├── main/                     # Application entry point (QuanLyDatBanNhaHang)
│   │   ├── connectDB/                # JDBC connection manager (env/properties configurable)
│   │   ├── entity/                   # 26 Domain entities & strongly-typed status enums
│   │   ├── dao/                      # 18 DAO classes using parameterized PreparedStatements
│   │   ├── service/                  # 18 Business logic & validation services
│   │   ├── session/                  # Runtime state (SessionManager, ReservationSession, HoaDonDraftSession)
│   │   ├── gui/                      # 31 Swing JFrames, JPanels, Dialogs & UI helpers
│   │   └── util/                     # ID generators, currency formatter, image & ComboBox utilities
│   └── resources/images/             # UI icons, logos, and dish thumbnails
├── db.properties.example             # Sample database configuration template
└── pom.xml                           # Maven build configuration (Java 17)
```

### Technical Highlights / Điểm nhấn kỹ thuật
- **SQL Injection Prevention**: 100% parameterized `PreparedStatement` across all 18 DAO classes.
- **Externalized DB Configuration**: Reads credentials from `db.properties` or environment variables (`DB_URL`, `DB_USERNAME`, `DB_PASSWORD`) instead of hardcoding secrets.
- **Domain Integrity**: Relational SQL Server schema with 13 tables, `CHECK` constraints, foreign key protections (`ON DELETE NO ACTION` on financial records), and computed columns (`thanhTien`).
- **Modern Swing UX**: Styled with **FlatLaf 3.0**, custom rounded panels, image-rendered `JTable` cells, and **LGoodDatePicker** for reservation scheduling.
- **Vietnamese PDF Export**: Built with **Apache PDFBox 3.0** embedding TrueType Unicode fonts (`fonts/arial*.ttf`).

---

## Getting Started / Hướng dẫn cài đặt & chạy dự án

### Prerequisites / Yêu cầu môi trường
- **JDK 17** or higher
- **Apache Maven 3.8+**
- **Microsoft SQL Server** (2019 / 2022) & SSMS

### 1. Clone the repository
```bash
git clone https://github.com/mailong05/QuanLyNhaHangTranLong.git
cd QuanLyNhaHangTranLong
```

### 2. Initialize the Database / Khởi tạo cơ sở dữ liệu
Open **SQL Server Management Studio (SSMS)** and execute the scripts in order:
1. Run [`database/QLNH_KHOITAO.sql`](database/QLNH_KHOITAO.sql) to create the `QuanLyDatBan` database and all 13 tables.
2. Run [`database/DATA.sql`](database/DATA.sql) to insert sample data.

### 3. Configure Database Connection / Cấu hình kết nối DB
Copy `db.properties.example` to `db.properties` in the project root and update your SQL Server credentials:
```properties
db.url=jdbc:sqlserver://localhost:1433;databaseName=QuanLyDatBan;encrypt=true;trustServerCertificate=true
db.username=sa
db.password=your_password_here
```
*(Alternatively, set environment variables `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`.)*

### 4. Build & Run / Biên dịch và chạy ứng dụng
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.restaurant.quanlydatbannhahang.main.QuanLyDatBanNhaHang"
```
*(Or open the Maven project directly in **Apache NetBeans** / **IntelliJ IDEA** and run `QuanLyDatBanNhaHang.java`.)*

---

## Demo Accounts / Tài khoản dùng thử

After running `database/DATA.sql`, you can log in with the following sample accounts:

| Role / Vai trò | Username | Password |
| :--- | :--- | :--- |
| **Manager** (Quản lý) | `xuanhung` | `342334` |
| **Manager** (Quản lý) | `dodung` | `123456` |
| **Staff** (Thu ngân) | `thungan_lan` | `888888` |
| **Staff** (Phục vụ) | `dinhphuc` | `123456` |

---

## Author / Tác giả

- **Van Long** — Project Lead & Core Developer ([GitHub: @mailong05](https://github.com/mailong05))
