LAB 6 - AN TOÀN MẠNG VÀ GIÁM SÁT HỆ THỐNG

Thông tin sinh viên
Họ và tên: Nguyễn Hoàng Tiến Đạt
MSSV: 1150080011
Lớp: 11_ĐH_CNPM1
Video: https://www.youtube.com/@tienatnguyenhoang7765

Môi trường
Windows 11 64-bit, Visual Studio Code, Python 3.12.7 (.venv), Npcap (Loopback Pseudo-Interface 1).
Thư viện: scapy 2.8.0, requests 2.34.2, psutil 7.2.2, python-telegram-bot 22.8, tkinter.

Nội dung thực hành
Chuẩn bị môi trường (hello.py, python_co_ban.py, kiem_tra_moi_truong.py): Cài đặt môi trường ảo .venv, kiểm tra 4 thư viện, Npcap và card loopback.
Bài 01 (webserver_b1.py, webserver.py, webserver-html.py, index.html, admin.html): Xây dựng Web Server qua 3 bậc bằng http.server, thực hành sửa lỗi thụt lề IndentationError, phân nhánh đường dẫn /, /admin (HTTP 200), /missing (HTTP 404) và phục vụ trang HTML.
Bài 02 (netscanner/network_scanner.py): Xác định gateway trên mạng riêng Wi-Fi, gửi yêu cầu ARP bằng Scapy và đối chiếu địa chỉ MAC.
Bài 03 (netcapture/network_capture.py): Bắt gói tin TCP trên card loopback cổng 8080, quan sát cổng nguồn/đích và quá trình bắt tay 3 bước qua các cờ S, SA, A, PA, FA.
Bài 04 (portscanner/port_scanner.py): Kiểm tra trạng thái 3 cổng 80, 443, 8080 trên 127.0.0.1 trước và sau khi dừng Web Server (OPEN, CLOSED (refused), UNKNOWN).
Bài 05 (icmp/icmp_listen.py, icmp/icmp_change.py): Bắt cặp gói ICMP Echo Request/Reply trên loopback lưu thành icmp_original.pcap; thay đổi payload trên bản sao thành LAB6_MODIFIED, tính lại độ dài và checksum IP/ICMP, lưu icmp_modified.pcap và không phát lên mạng.
Bài 06 (monitor_b1.py, monitor.py, monitor-bot-offline.py, get_chat_id.py, send_test.py, monitor-bot.py): Thu thập CPU, RAM, ổ đĩa, bộ đếm mạng và 5 tiến trình ghi 3 mẫu vào system_monitor.log; tạo bản tin ngoại tuyến và gửi 3 mẫu CPU/RAM qua Telegram Bot.
Bài tập mở rộng (mo_rong/port_gui.py, monitor/monitor-bot-disk.py): Xây dựng giao diện Tkinter kiểm tra cổng và bản sao giám sát bổ sung thông số ổ đĩa.

Kiểm tra kết quả
kiem_tra_moi_truong.py báo [OK] đầy đủ 4 thư viện, Npcap và Loopback Pseudo-Interface 1.
Bài 01 xử lý thành công lỗi IndentationError, trả đúng HTTP 200/404 và cập nhật trực tiếp tiêu đề h1 trên index.html.
Bài 02 gửi ARP trên Wi-Fi 2 (IP 192.168.1.10) nhận phản hồi từ gateway 192.168.1.1 với MAC 7c:7b:68:b2:db:f0.
Bài 03 bắt đủ chuỗi cờ bắt tay TCP S, SA, A, PA, FA giữa 127.0.0.1:36639 và 127.0.0.1:8080.
Bài 04 ghi nhận cổng 8080 chuyển từ OPEN (khi server chạy) sang CLOSED (refused) (khi dừng server); cổng 80 và 443 báo CLOSED (refused).
Bài 05 bắt 3 cặp Echo Request/Reply (Type 8/0, ID=1, Seq=3..5); bản sao sau sửa có payload LAB6_MODIFIED (13 byte), len=41, IP chksum=0xda23, ICMP chksum=0xe466.
Bài 06 ghi đủ 3 mẫu vào system_monitor.log; bản ngoại tuyến in đủ 3 dòng Local; bản Telegram gửi và nhận thành công tin thử cùng 3 mẫu CPU/RAM trên BotLab6.
Giao diện Tkinter (port_gui.py) hiển thị đúng trạng thái 3 cổng 80, 443, 8080.

Cấu trúc bài nộp
LAB_AT_BMHTTT/
└── LAB15/
    ├── README.md
    ├── 11CNPM1_Lab15_1150080011_NguyenHoangTienDat.docx
    └── Lab06_1150080011.zip
