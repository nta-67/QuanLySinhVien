-- Thêm bảng tài khoản đăng nhập vào CSDL đang có. Không đụng tới các bảng khác, chạy lại nhiều lần được.
USE QuanLySinhVien;
GO
IF OBJECT_ID('dbo.TAIKHOAN') IS NULL
CREATE TABLE TAIKHOAN (
    TenDangNhap VARCHAR(50)   NOT NULL,
    MatKhau     VARBINARY(32) NOT NULL, -- mật khẩu đã băm SHA-256
    CONSTRAINT PK_TAIKHOAN PRIMARY KEY (TenDangNhap)
);
GO
-- Tài khoản mẫu: tên đăng nhập admin, mật khẩu admin@123
IF NOT EXISTS (SELECT 1 FROM TAIKHOAN WHERE TenDangNhap = 'admin')
INSERT INTO TAIKHOAN VALUES ('admin', HASHBYTES('SHA2_256', N'admin@123'));
GO

-- Đổi mật khẩu (sửa chữ trong nháy rồi bỏ dấu -- ở đầu dòng để chạy):
-- UPDATE TAIKHOAN SET MatKhau = HASHBYTES('SHA2_256', N'mat-khau-moi') WHERE TenDangNhap = 'admin';
