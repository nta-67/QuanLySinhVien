# Phần mềm quản lý sinh viên (Java Swing + SQL Server)

Đồ án Java: quản lý lớp, sinh viên, môn học và điểm. Giao diện Swing, kết nối SQL Server bằng JDBC.

## Chức năng
- Form đăng nhập hiện ra đầu tiên; tài khoản lưu ở bảng TAIKHOAN (tài khoản mẫu ghi trong `database/ThemBangTaiKhoan.sql`).
- Các form được thiết kế bằng tab Design của NetBeans (mỗi form là một cặp `.java` + `.form`).
- Trang chính mở 4 form: Quản lý lớp, sinh viên, môn học và điểm.
- Mỗi form có: thêm, sửa, xóa, tìm kiếm, làm mới; kiểm tra dữ liệu nhập và báo lỗi bằng tiếng Việt.
- Điểm tổng kết tự tính trong CSDL (30% điểm quá trình + 70% điểm thi).

## Công nghệ
- Java 17, Maven, thư viện `mssql-jdbc`
- SQL Server + SQL Server Management Studio (SSMS)
- Mở bằng Apache NetBeans (File > Open Project)

## Cách chạy
1. Mở SSMS, chạy file `database/QuanLySinhVien.sql` để tạo CSDL và dữ liệu mẫu.
2. Mở file `src/main/java/quanly/KetNoiCSDL.java`, sửa `USER` và `PASS` cho đúng với SQL Server của bạn.
3. Mở project trong NetBeans (File > Open Project, chọn thư mục này). NetBeans tự tải thư viện JDBC.
4. Chuột phải project > Run (hoặc chạy file `QuanLy.java`).

## Cấu trúc thư mục
```
database/QuanLySinhVien.sql      script tạo CSDL + dữ liệu mẫu
database/ThemBangTaiKhoan.sql     chỉ thêm bảng tài khoản vào CSDL đang có
src/main/java/quanly/             toàn bộ code, mỗi form là một cặp .java + .form
    QuanLy.java                   điểm khởi chạy
    KetNoiCSDL.java               kết nối CSDL và các hàm dùng chung
    DangNhap, Trang               đăng nhập, trang chính
    QuanLyLop, QuanLySinhVien, QuanLyMonHoc, QuanLyKetQua (điểm)
```
