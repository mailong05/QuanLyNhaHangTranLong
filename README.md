# Restaurant Table Booking & Management System (Desktop)

[![Java](https://img.shields.io/badge/Java-17%20LTS-ED8B00?style=flat&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Maven](https://img.shields.io/badge/Maven-3.x-C71A36?style=flat&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![SQL Server](https://img.shields.io/badge/SQL%20Server-JDBC%2012.2-CC2927?style=flat&logo=microsoftsqlserver&logoColor=white)](https://www.microsoft.com/sql-server)
[![FlatLaf](https://img.shields.io/badge/UI-Swing%20%2B%20FlatLaf%203.0-007ACC?style=flat)](https://www.formdev.com/flatlaf/)
[![PDFBox](https://img.shields.io/badge/PDF-Apache%20PDFBox%203.0-D22128?style=flat)](https://pdfbox.apache.org/)

> 🇻🇳 [Đọc phiên bản Tiếng Việt (README.vi.md)](./README.vi.md)

A Java Desktop application built with **Java 17 (Swing + FlatLaf)** and **Microsoft SQL Server** for end-to-end restaurant operations: walk-in and advance table reservations, table switching/merging, visual menu ordering, shift cash reconciliation, dynamic billing with VAT/promotions, Vietnamese PDF invoice & report export, and revenue analytics.

---

## Key Features

| Module | Description |
| :--- | :--- |
| **Auth & RBAC** | Login, password recovery, role-based access control (`MANAGER` / `STAFF`), and active session tracking. |
| **Shift Management** | Mandatory shift open with opening cash balance, shift close revenue reconciliation, and exit guard for unclosed shifts. |
| **Table Booking** | Walk-in and advance reservations, table switching, table merging, deposit handling, and automatic table status sync. |
| **Ordering & Billing** | Visual menu ordering (30+ items with thumbnails), draft invoice sessions, VAT & auto-expiring promotions, multi-payment (`Cash`, `Transfer`, `Card`), and **Vietnamese PDF invoice export**. |
| **CRM & Loyalty** | Customer profiles with automatic loyalty points and membership tiers (`Bronze`, `Silver`, `Gold`, `VIP`). |
| **Master Data CRUD** | Full management for Tables, Areas, Menu Items, Staff, Accounts, Promotions, and Taxes. |
| **Analytics & Reports** | Revenue statistics by time range, top-selling dishes, customer insights, and PDF report export. |

---

## Architecture & Project Structure

The codebase follows a **3-Tier Layered Architecture** (`GUI → Service → DAO`) with dedicated `Entity`, `Session`, and `Util` packages (~107 Java classes, 26,000+ LOC):

```text
QuanLyNhaHangTranLong/
├── database/
│   ├── QLNH_KHOITAO.sql              # Relational schema (13 tables + CHECK & FK constraints)
│   ├── DATA.sql                      # Seed data (areas, tables, 30 dishes, staff, accounts)
│   └── classDiagram.txt              # Domain class diagram specification
├── fonts/                            # Unicode Arial TTF fonts for Vietnamese PDF rendering
├── hoadon/                           # Output directory for exported PDF invoices
├── src/main/
│   ├── java/com/restaurant/quanlydatbannhahang/
│   │   ├── main/                     # Application entry point (QuanLyDatBanNhaHang)
│   │   ├── connectDB/                # JDBC connection manager (properties / env configurable)
│   │   ├── entity/                   # 26 domain entities & strongly-typed status enums
│   │   ├── dao/                      # 18 DAO classes using parameterized PreparedStatements
│   │   ├── service/                  # 18 business logic & validation services
│   │   ├── session/                  # Runtime state (SessionManager, ReservationSession, HoaDonDraftSession)
│   │   ├── gui/                      # 31 Swing JFrames, JPanels, Dialogs & UI helpers
│   │   └── util/                     # ID generators, currency formatter, image & ComboBox utilities
│   └── resources/images/             # UI icons, logos, and dish thumbnails
├── db.properties.example             # Sample database configuration template
└── pom.xml                           # Maven build configuration (Java 17)
```

### Technical Highlights
- **SQL Injection Prevention:** 100% parameterized `PreparedStatement` across all 18 DAO classes.
- **Externalized Configuration:** Reads DB credentials from `db.properties` or environment variables (`DB_URL`, `DB_USERNAME`, `DB_PASSWORD`) instead of hardcoding secrets.
- **Relational Data Integrity:** 13 normalized SQL Server tables with `CHECK` constraints, `ON DELETE NO ACTION` protection on financial records, and computed columns (`thanhTien`).
- **Modern Swing UI:** Styled with **FlatLaf 3.0**, custom rounded panels, image-rendered `JTable` cells, and **LGoodDatePicker** for reservation scheduling.
- **Unicode PDF Export:** Built with **Apache PDFBox 3.0** embedding TrueType Unicode fonts (`fonts/arial*.ttf`) for crisp Vietnamese invoices and reports.

---

## Getting Started

### Prerequisites
- **JDK 17+**
- **Apache Maven 3.8+**
- **Microsoft SQL Server 2019 / 2022** & SSMS

### 1. Clone the Repository
```bash
git clone https://github.com/mailong05/QuanLyNhaHangTranLong.git
cd QuanLyNhaHangTranLong
```

### 2. Initialize the Database
Open **SQL Server Management Studio (SSMS)** and execute the scripts in order:
1. [`database/QLNH_KHOITAO.sql`](database/QLNH_KHOITAO.sql) — creates the `QuanLyDatBan` database and all 13 tables.
2. [`database/DATA.sql`](database/DATA.sql) — inserts sample master data and demo accounts.

### 3. Configure Database Connection
Copy `db.properties.example` to `db.properties` in the project root and update your credentials:
```properties
db.url=jdbc:sqlserver://localhost:1433;databaseName=QuanLyDatBan;encrypt=true;trustServerCertificate=true
db.username=sa
db.password=your_password_here
```
*(Alternatively, set environment variables `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`.)*

### 4. Build & Run
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.restaurant.quanlydatbannhahang.main.QuanLyDatBanNhaHang"
```
*(Or open the Maven project in **IntelliJ IDEA** / **NetBeans** and run `QuanLyDatBanNhaHang.java`.)*

---

## Demo Accounts

After running `database/DATA.sql`, you can sign in with:

| Role | Username | Password |
| :--- | :--- | :--- |
| **Manager** | `xuanhung` | `342334` |
| **Manager** | `dodung` | `123456` |
| **Staff (Cashier)** | `thungan_lan` | `888888` |
| **Staff (Waiter)** | `dinhphuc` | `123456` |

---

## Author

- **Mai Van Long** — Project Lead & Java Developer  
  [GitHub](https://github.com/mailong05) · [LinkedIn](https://www.linkedin.com/in/mailong05/)
