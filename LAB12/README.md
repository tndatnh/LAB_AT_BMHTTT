LAB 3 - MÃ HÓA KHÓA CÔNG KHAI (RSA, ECC, RSA+AES, ECDSA, SQL SERVER)

Thông tin sinh viên
Họ và tên: Nguyễn Hoàng Tiến Đạt
MSSV: 1150080011
Lớp: 11_ĐH_CNPM1
Video: https://www.youtube.com/@tienatnguyenhoang7765

Môi trường
- Windows 10/11 64-bit, Apache NetBeans, Java Maven (release 17 / JDK 23), thư viện mssql-jdbc 12.8.1.jre11.
- Microsoft SQL Server 2022 + SSMS: Database `LAB3_MaHoaKhoaCongKhai`, bảng `dbo.History`, tài khoản `lab3_user`.

Nội dung thực hành
- Bài 3.1 (RSADemo): Tạo khóa RSA 2048/3072 bit, mã hóa/giải mã "HELLO RSA" bằng OAEP-SHA256, đo thời gian tạo khóa, độ dài bản mã và giới hạn đầu vào (190 / 318 byte).
- Bài 3.2 (frm_RSA): Tạo giao diện Swing mã hóa/giải mã RSA-OAEP, kiểm tra 2 lần mã hóa cùng bản rõ ra 2 bản mã khác nhau.
- Bài 3.3 (frm_ECC): Tạo cặp khóa secp256r1, mã hóa ECIES (ECDH + HKDF-SHA256 + AES-256-GCM), Save/Load Keys và kiểm tra giải mã với khóa sai.
- Bài 3.4 (frm_RSA_AES): Hệ mã lai AES-256-GCM mã hóa văn bản dài >1000 ký tự, RSA-OAEP bọc khóa AES; kiểm tra phát hiện sửa bản mã.
- Bài 3.5 (frm_ECC_Signature): Ký và xác minh chữ ký số ECDSA (SHA256withECDSA) với "THONG DIEP A", thử sửa thành "THONG DIEP B" hoặc đổi khóa để kiểm tra VALID/INVALID.
- SQL Server (frm_Menu, frm_KetNoiSQL, frm_LichSu): Kết nối JDBC vào SQL Server, ghi lịch sử Encrypt/Decrypt/Sign/Verify vào `dbo.History` và đối chiếu thống kê trên SSMS.

Kiểm tra kết quả
- Project Maven `LAB3_MaHoaKhoaCongKhai` biên dịch thành công (`BUILD SUCCESS`), các form chạy ổn định.
- RSA 2048/3072 giải mã đúng "HELLO RSA" (bản mã Base64 344 / 512 ký tự); vượt 190 byte (2048 bit) báo lỗi giới hạn.
- ECC giải mã đúng "HELLO ECC"; lưu/nạp khóa hoạt động tốt; dùng khóa riêng khác báo lỗi `AEADBadTagException: Tag mismatch`.
- Hệ mã lai RSA+AES giải mã đúng văn bản >1000 ký tự; sửa 1 ký tự bản mã khiến giải mã thất bại.
- ECDSA xác minh "THONG DIEP A" ra `VALID`, sửa thành "THONG DIEP B" hoặc đổi khóa ra `INVALID`.
- SQL Server ghi nhận đầy đủ lịch sử thành công/thất bại vào `dbo.History`, hiển thị đúng trên `frm_LichSu` và SSMS.

Cấu trúc bài nộp
LAB_AT_BMHTTT/
└── LAB3/
    ├── README.md
    ├── 11_DH_CNPM1-Lab3_1150080011-NguyenHoangTienDat.docx
    ├── LAB3_MaHoaKhoaCongKhai/
    ├── 03_SQL_SERVER/
   
