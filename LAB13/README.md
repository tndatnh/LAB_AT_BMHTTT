LAB 4 - TRAO ĐỔI KHÓA DIFFIE–HELLMAN VÀ TCP SOCKET (LAB 13)

Thông tin sinh viên
Họ và tên: Nguyễn Hoàng Tiến Đạt
MSSV: 1150080011
Lớp: 11_ĐH_CNPM1
Video: https://www.youtube.com/@tienatnguyenhoang7765

Môi trường
- Windows 10/11 64-bit, Apache NetBeans, Java Maven (release 17 / JDK 23), thư viện mssql-jdbc 12.8.1.jre11.
- Microsoft SQL Server 2022 + SSMS: Database `LAB4_DHSocket`, bảng `dbo.EventHistory`, tài khoản `lab4_user` (port 14333).

Nội dung thực hành
- Bài 4.1 (frm_Alice, frm_Bob): Sinh cặp khóa Diffie–Hellman 2048-bit cùng tham số `(p, g)`, trao đổi khóa công khai qua `data_lab4` (`A.pub`, `B.pub`), tính bí mật chung, đối chiếu vân tay SHA-256 và xuất khóa DES 8 byte (`A.txt`, `B.txt`).
- Bài 4.1 (frm_DESCS): Nạp khóa DES của Alice/Bob để mã hóa/giải mã DES-CBC, lưu/mở tệp bản mã `.txt` và kiểm tra báo lỗi khi giải mã sai khóa.
- Bài 4.2 CLI (socket_Server, socket_Client): Giao thức TCP Socket (`SocketProtocol`) bắt tay Diffie–Hellman trên cổng 12345, dẫn xuất khóa AES 16 byte và mã hóa thông điệp bằng AES-GCM.
- Bài 4.2 Swing (frm_socket_Server, frm_socket_Client): Chạy server ở luồng nền (`ServerWorker`), kết nối từ client, gửi/nhận thông điệp tiếng Việt UTF-8 qua AES-GCM, ngắt kết nối và kết nối lại tạo khóa phiên mới.
- SQL Server (frm_Menu, frm_KetNoiSQL, frm_LichSu): Kết nối JDBC vào SQL Server, ghi lịch sử thao tác (`GENERATE_KEY`, `MAKE_SECRET`, `ENCRYPT`, `DECRYPT`, `START`, `CONNECT`, `SEND`, `RECEIVE`) vào `dbo.EventHistory` (không lưu bản rõ hay khóa bí mật) và đối chiếu trên SSMS.

Kiểm tra kết quả
- Project Maven `LAB4_DHSocket` biên dịch thành công, các form và chế độ CLI chạy ổn định.
- Alice và Bob tạo khóa chung có vân tay SHA-256 (16 ký tự HEX) và khóa DES (HEX) trùng khớp; `frm_DESCS` mã hóa bằng khóa Alice và giải mã đúng bằng khóa Bob.
- TCP Socket CLI và Swing bắt tay DH thành công, trùng vân tay khóa AES, hiển thị đúng `Ciphertext` và `Plaintext` giải mã ở Server; mỗi lần kết nối lại sinh khóa phiên mới.
- SQL Server ghi nhận đầy đủ lịch sử thao tác vào `dbo.EventHistory`, hiển thị đúng trên `frm_LichSu` và SSMS.

Cấu trúc bài nộp
LAB_AT_BMHTTT/
└── LAB4/
    ├── README.md
    ├── 11_DH_CNPM1-Lab4_1150080011-NguyenHoangTienDat.docx
    ├── LAB4_DHSocket/
    ├── 03_SQL_SERVER/
   
