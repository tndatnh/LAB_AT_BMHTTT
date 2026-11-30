LAB 1 - MÃ HÓA ĐỐI XỨNG CỔ ĐIỂN

Thông tin sinh viên
Họ và tên: Nguyễn Hoàng Tiến Đạt
MSSV: 1150080011
Lớp: 11_ĐH_CNPM1

Môi trường
Thành phần	Thông tin
OS	Windows 11 64-bit
IDE	NetBeans (Maven Project)
Java	JDK 17+
Database	Microsoft SQL Server 2022 Developer Edition
Instance	MSSQLSERVER (default), port 1434
DB Name	LAB1_MaHoaCoDien
DB User	lab1_user

Nội dung thực hành
Cài đặt Maven project LAB1_TuLam với cấu trúc src/main/java/week_01/.
Cài đặt thuật toán Caesar Cipher – mã hóa/giải mã theo dịch chuyển ký tự, form frm_Caesar.
Cài đặt thuật toán Vigenère Cipher – mã hóa đa ký tự dùng khóa chuỗi, form frm_Vigenere.
Cài đặt thuật toán Rail Fence Cipher – mã hóa theo hàng rào zigzag, form frm_RailFence.
Cài đặt thuật toán Playfair Cipher – mã hóa theo cặp ký tự trên ma trận 5×5, form frm_Playfair.
Cài đặt thuật toán Transposition Cipher – hoán vị cột theo khóa số, form frm_Transposition.
Cài đặt thuật toán Autokey Cipher – mã hóa tự động mở rộng khóa, form frm_Autokey.
Tạo form Tổng hợp (frm_TongHop) cho phép chọn thuật toán và thực hiện mã hóa/giải mã tập trung.
Kết nối Microsoft SQL Server qua JDBC (frm_KetNoiSQL), lưu lịch sử mã hóa vào bảng dbo.history.
Xem lịch sử mã hóa từ database qua form frm_LichSu.
Demo tấn công phân tích (tần suất ký tự, brute-force) qua form frm_TanCong và class AttackDemos.

Kiểm tra kết quả
 Caesar Cipher: mã hóa và giải mã đúng với mọi độ dịch chuyển.
 Vigenère Cipher: mã hóa/giải mã đúng với khóa chuỗi bất kỳ.
 Rail Fence Cipher: mã hóa/giải mã đúng với số hàng tùy chọn.
 Playfair Cipher: xây dựng ma trận 5×5 và mã hóa/giải mã cặp ký tự đúng.
 Transposition Cipher: hoán vị cột theo khóa và khôi phục bản rõ đúng.
 Autokey Cipher: tự động mở rộng khóa và mã hóa/giải mã đúng.
 Form Tổng hợp: chọn được 6 thuật toán, chạy đúng kết quả.
 Kết nối SQL Server thành công: 127.0.0.1:1434, database LAB1_MaHoaCoDien.
 Lưu lịch sử mã hóa vào bảng dbo.history thành công.
 Xem lịch sử từ form frm_LichSu hiển thị đúng dữ liệu từ DB.
 8/8 test case tự động PASS qua CipherTest.java.

Cấu trúc bài nộp: LAB1_Maven 
-11CNPM1_Lab10_1150080011_NguyenHoangTienDat.docx
-LAB1.zip
-README.md
