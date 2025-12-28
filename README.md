# Mixue POS Application (Java)

Aplikasi **Point of Sales (POS)** desktop sederhana untuk Mixue, dibuat menggunakan **Java Swing** dan **MySQL**.  
Project ini dibuat untuk memenuhi tugas mata kuliah **Pemrograman Berorientasi Objek (PBO)**.

## 📌 Deskripsi
Aplikasi ini digunakan untuk membantu proses operasional Mixue seperti:
- Pengelolaan menu
- Pengelolaan member
- Pengelolaan karyawan
- Transaksi penjualan
- Laporan transaksi

Aplikasi memiliki **role-based access** (Manager & Cashier).

---

## ✨ Fitur Utama
- Login (Manager / Cashier)
- CRUD Menu (Ice Cream & Drink)
- CRUD Member + sistem poin
- CRUD Employee (khusus Manager)
- Transaksi penjualan (keranjang, checkout, kembalian)
- Update stok otomatis
- Laporan transaksi & detail pembelian

---

## 🧑‍💼 Role & Hak Akses
| Role | Hak Akses |
|-----|----------|
| Manager | Menu, Member, Employee, Laporan |
| Cashier | Transaksi, Member |

---

## 🛠️ Teknologi
- Java (Swing GUI)
- MySQL
- JDBC
- NetBeans IDE

---

## 🚀 Cara Menjalankan Aplikasi

### 1️⃣ Import Database
Buat database MySQL, contoh:
-- 1. Buat Database
CREATE DATABASE IF NOT EXISTS db_mixue;
USE db_mixue;

-- 2. Tabel Employees (Karyawan)
-- Berdasarkan class: entity.Employee
CREATE TABLE employees (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL, -- Di code Java masih plain text
    full_name VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL -- Manager, Cashier, dll
);

-- 3. Tabel Customers (Member)
-- Berdasarkan class: entity.Customer
CREATE TABLE customers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    points INT DEFAULT 0
);

-- 4. Tabel Menu (Produk)
-- Berdasarkan class: entity.Menu
CREATE TABLE menu (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL, -- Ice Cream, Drink
    price DOUBLE NOT NULL,
    stock INT DEFAULT 0
);

-- SET FOREIGN_KEY_CHECKS = 1;

-- 5. Tabel Transactions (Header Transaksi)
CREATE TABLE transactions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    transaction_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    total_amount DOUBLE NOT NULL,
    payment_method VARCHAR(20) DEFAULT 'Cash',
    employee_id INT NOT NULL,
    customer_id INT NULL, 
    CONSTRAINT fk_trans_employee FOREIGN KEY (employee_id) REFERENCES employees(id) ON DELETE CASCADE,
    CONSTRAINT fk_trans_customer FOREIGN KEY (customer_id) REFERENCES customers(id) ON DELETE SET NULL
);

-- 6. Tabel Transaction Details (Detail Barang per Transaksi)
CREATE TABLE transaction_details (
    id INT AUTO_INCREMENT PRIMARY KEY,
    transaction_id INT NOT NULL,
    menu_id INT NOT NULL,
    qty INT NOT NULL,
    subtotal DOUBLE NOT null); 
    
    
ALTER TABLE transaction_details
ADD CONSTRAINT fk_detail_trans 
FOREIGN KEY (transaction_id) REFERENCES transactions(id) 
ON DELETE CASCADE;

ALTER TABLE transaction_details
ADD CONSTRAINT fk_detail_menu 
FOREIGN KEY (menu_id) REFERENCES menu(id) 
ON DELETE CASCADE;


-- ==========================================
-- DUMMY DATA (DATA AWAL UNTUK TESTING)
-- ==========================================

-- 1. Akun Login (Sesuai kode LoginFrame: admin/admin123)
INSERT INTO employees (username, password, full_name, role) VALUES 
('admin', 'admin123', 'Super Manager', 'Manager'),
('kasir1', 'kasir123', 'Budi Kasir', 'Cashier');

-- 2. Data Menu Awal
INSERT INTO menu (name, category, price, stock) VALUES 
('Mixue Ice Cream', 'Ice Cream', 8000, 100),
('Boba Sundae', 'Ice Cream', 16000, 50),
('Peach Earl Grey Tea', 'Drink', 12000, 50),
('Fresh Squeezed Lemonade', 'Drink', 10000, 200);

-- 3. Data Member Awal
INSERT INTO customers (name, phone, points) VALUES 
('Jokowi', '08123456789', 10),
('Prabowo', '08987654321', 50);
