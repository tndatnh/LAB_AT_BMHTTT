LAB 5 - HÀM BĂM, CHỨNG CHỈ SỐ VÀ BCRYPT

Thông tin sinh viên
Họ và tên: Nguyễn Hoàng Tiến Đạt
MSSV: 1150080011
Lớp: 11_ĐH_CNPM1
Video: https://www.youtube.com/@tienatnguyenhoang7765

Môi trường
- Windows 10/11 64-bit, Apache NetBeans, Java Maven (release 17 / JDK 23), thư viện mssql-jdbc 12.8.1.jre11, BouncyCastle 1.78.1 (bcprov-jdk18on, bcpkix-jdk18on), jBCrypt 0.4.
- Microsoft SQL Server 2022 + SSMS: Database LAB5_HamBam, bảng dbo.HashHistory, dbo.PasswordUsers, dbo.CertificateHistory, tài khoản lab5_user (port 14333).

Nội dung thực hành
- Bài 5.1 (MD5Util, frm_MD5): Cài đặt hàm băm MD5 (128 bit, 32 ký tự HEX) từ chuỗi UTF-8, kiểm tra hiệu ứng tuyết lở và chuỗi rỗng.
- Bài 5.2 (SHAUtil, frm_SHA): Cài đặt họ hàm băm SHA-1 (40 HEX), SHA-256 (64 HEX), SHA-512 (128 HEX) bằng lớp HashUtil dùng chung.
- Bài 5.3 (FileHashUtil, frm_FileHash): Băm tệp SHA-256 theo khối 8 KB, lưu tệp .sha256 và kiểm tra tính toàn vẹn tệp (MATCH / MISMATCH).
- Bài 5.4 (SSLUtil, frm_SSL): Tạo chứng chỉ X.509 tự ký bằng BouncyCastle (RSA 2048 bit, SHA256withRSA, hạn 365 ngày), hiển thị thông tin, xuất định dạng PEM và lưu tệp.
- Bài 5.5 (BCryptUtil, UserDao, frm_BCrypt): Băm mật khẩu bằng BCrypt (cost 12, salt ngẫu nhiên 128 bit), xác minh mật khẩu, đăng ký và đăng nhập lưu chuỗi băm 60 ký tự vào dbo.PasswordUsers.
- SQL Server (frm_Menu, frm_KetNoiSQL, frm_LichSu): Kết nối JDBC vào SQL Server, ghi lịch sử băm/tạo chứng chỉ vào database và đối chiếu 3 bảng qua 03_KIEM_TRA.sql trên SSMS.

Kiểm tra kết quả
- Project Maven LAB5_HamBam biên dịch thành công, các form chạy ổn định.
- MD5("abc") ra đúng 900150983cd24fb0d6963f7d28e17f72; chuỗi rỗng ra d41d8cd98f00b204e9800998ecf8427e.
- SHA-1, SHA-256, SHA-512 của "abc" khớp giá trị chuẩn (40 / 64 / 128 ký tự HEX).
- File Hash cho kết quả MATCH với hopdong.txt nguyên vẹn và MISMATCH khi sửa 10.000.000 thành 90.000.000.
- Chứng chỉ X.509 sinh hợp lệ với chữ ký SHA256withRSA, khóa RSA 2048 bit, định dạng PEM và vân tay SHA-256 (64 ký tự HEX).
- BCrypt băm "MatKhau@123" hai lần cho 2 chuỗi $2a$12$... khác salt (60 ký tự), xác minh đúng với "MatKhau@123" và sai với "MatKhau@124".
- SQL Server lưu và truy xuất đúng dữ liệu trên 3 bảng dbo.HashHistory, dbo.PasswordUsers và dbo.CertificateHistory.

Cấu trúc bài nộp
LAB_AT_BMHTTT/
└── LAB5/
    ├── README.md
    ├── 11_DH_CNPM1-Lab5_1150080011-NguyenHoangTienDat.docx
    ├── LAB5_HamBam/
    ├── 03_SQL_SERVER/
    └── ANH/
