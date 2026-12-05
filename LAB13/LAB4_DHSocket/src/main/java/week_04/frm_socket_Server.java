package week_04;

import java.awt.*;
import javax.swing.*;

public class frm_socket_Server extends javax.swing.JFrame {

    private ServerWorker worker; // server chạy ở luồng nền

    private JTextField txt_port;
    private JButton btn_start;
    private JButton btn_stop;
    private JTextArea txt_log;
    private JLabel lbl_status;

    public frm_socket_Server() {
        initComponents();
        setLocationRelativeTo(null);
        btn_stop.setEnabled(false);
    }

    /** Thêm một dòng vào ô nhật ký (an toàn khi gọi từ luồng nền). */
    private void log(String line) {
        SwingUtilities.invokeLater(() -> txt_log.append(line + "\n"));
    }

    private void initComponents() {
        setTitle("Socket Server - DH + AES-GCM");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(10, 12));
        main.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JPanel top = new JPanel(new GridLayout(2, 1, 5, 10));
        JLabel lblTitle = new JLabel("TCP SOCKET SERVER (DIFFIE-HELLMAN + AES-GCM)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        top.add(lblTitle);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        JLabel lblPort = new JLabel("Port:");
        lblPort.setPreferredSize(new Dimension(45, 22));
        txt_port = new JTextField("12345");
        txt_port.setPreferredSize(new Dimension(100, 28));
        btn_start = new JButton("Start");
        btn_start.setPreferredSize(new Dimension(100, 30));
        btn_stop = new JButton("Stop");
        btn_stop.setPreferredSize(new Dimension(100, 30));
        controls.add(lblPort);
        controls.add(txt_port);
        controls.add(btn_start);
        controls.add(btn_stop);
        top.add(controls);
        main.add(top, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(5, 6));
        center.add(new JLabel("Nhật ký: bản mã nhận được và bản rõ sau khi giải mã"), BorderLayout.NORTH);
        txt_log = new JTextArea(3, 50);
        txt_log.setLineWrap(true);
        txt_log.setEditable(false);
        JScrollPane sp = new JScrollPane(txt_log);
        sp.setPreferredSize(new Dimension(640, 260));
        center.add(sp, BorderLayout.CENTER);
        main.add(center, BorderLayout.CENTER);

        lbl_status = new JLabel("Server chưa chạy.");
        lbl_status.setPreferredSize(new Dimension(640, 24));
        main.add(lbl_status, BorderLayout.SOUTH);

        btn_start.addActionListener(this::btn_startActionPerformed);
        btn_stop.addActionListener(this::btn_stopActionPerformed);

        setContentPane(main);
        pack();
    }

    private void btn_startActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int port = Integer.parseInt(txt_port.getText().trim());
            worker = new ServerWorker(port, this::log);
            worker.start();
            btn_start.setEnabled(false);
            btn_stop.setEnabled(true);
            lbl_status.setText("Đang chạy ở cổng " + port + ". " + HistoryDao.tryInsert("Server", "START " + port, "SUCCESS"));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không mở được cổng: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_stopActionPerformed(java.awt.event.ActionEvent evt) {
        if (worker != null) {
            worker.stop();
        }
        btn_start.setEnabled(true);
        btn_stop.setEnabled(false);
        lbl_status.setText("Đã dừng server. " + HistoryDao.tryInsert("Server", "STOP", "SUCCESS"));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_socket_Server().setVisible(true));
    }
}
