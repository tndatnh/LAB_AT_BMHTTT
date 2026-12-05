package week_04;

import java.awt.*;
import java.net.Socket;
import javax.swing.*;

public class frm_socket_Client extends javax.swing.JFrame {

    private SocketProtocol.Channel channel; // null = chưa kết nối

    private JTextField txt_host;
    private JTextField txt_port;
    private JButton btn_connect;
    private JButton btn_disconnect;
    private JTextArea txt_message;
    private JButton btn_send;
    private JTextArea txt_log;
    private JLabel lbl_status;

    public frm_socket_Client() {
        initComponents();
        setLocationRelativeTo(null);
        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);
    }

    private void initComponents() {
        setTitle("Socket Client - DH + AES-GCM");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(10, 12));
        main.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JPanel top = new JPanel(new GridLayout(2, 1, 5, 10));
        JLabel lblTitle = new JLabel("TCP SOCKET CLIENT (DIFFIE-HELLMAN + AES-GCM)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        top.add(lblTitle);

        JPanel conn = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        conn.add(new JLabel("Server IP:"));
        txt_host = new JTextField("127.0.0.1");
        txt_host.setPreferredSize(new Dimension(150, 28));
        conn.add(txt_host);
        conn.add(new JLabel("Port:"));
        txt_port = new JTextField("12345");
        txt_port.setPreferredSize(new Dimension(80, 28));
        conn.add(txt_port);
        btn_connect = new JButton("Connect");
        btn_connect.setPreferredSize(new Dimension(110, 30));
        btn_disconnect = new JButton("Disconnect");
        btn_disconnect.setPreferredSize(new Dimension(120, 30));
        conn.add(btn_connect);
        conn.add(btn_disconnect);
        top.add(conn);
        main.add(top, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JLabel lblMsg = new JLabel("Thông điệp:");
        lblMsg.setAlignmentX(Component.LEFT_ALIGNMENT);
        center.add(lblMsg);
        center.add(Box.createVerticalStrut(4));

        txt_message = new JTextArea(3, 50);
        txt_message.setLineWrap(true);
        JScrollPane spMsg = new JScrollPane(txt_message);
        spMsg.setPreferredSize(new Dimension(640, 70));
        spMsg.setAlignmentX(Component.LEFT_ALIGNMENT);
        center.add(spMsg);
        center.add(Box.createVerticalStrut(8));

        btn_send = new JButton("Send to Server");
        btn_send.setPreferredSize(new Dimension(160, 30));
        btn_send.setAlignmentX(Component.LEFT_ALIGNMENT);
        center.add(btn_send);
        center.add(Box.createVerticalStrut(10));

        JLabel lblLog = new JLabel("Nhật ký phía Client:");
        lblLog.setAlignmentX(Component.LEFT_ALIGNMENT);
        center.add(lblLog);
        center.add(Box.createVerticalStrut(4));

        txt_log = new JTextArea(3, 50);
        txt_log.setLineWrap(true);
        txt_log.setEditable(false);
        JScrollPane spLog = new JScrollPane(txt_log);
        spLog.setPreferredSize(new Dimension(640, 130));
        spLog.setAlignmentX(Component.LEFT_ALIGNMENT);
        center.add(spLog);

        main.add(center, BorderLayout.CENTER);

        lbl_status = new JLabel("Chưa kết nối.");
        lbl_status.setPreferredSize(new Dimension(640, 24));
        main.add(lbl_status, BorderLayout.SOUTH);

        btn_connect.addActionListener(this::btn_connectActionPerformed);
        btn_send.addActionListener(this::btn_sendActionPerformed);
        btn_disconnect.addActionListener(this::btn_disconnectActionPerformed);

        setContentPane(main);
        pack();
    }

    private void btn_connectActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String host = txt_host.getText().trim();
            int port = Integer.parseInt(txt_port.getText().trim());
            Socket socket = new Socket(host, port);
            channel = SocketProtocol.client(socket); // bắt tay Diffie-Hellman
            txt_log.append("Đã kết nối " + host + ":" + port + " | vân tay khóa AES = " + channel.keyFingerprint() + "\n");
            btn_connect.setEnabled(false);
            btn_send.setEnabled(true);
            btn_disconnect.setEnabled(true);
            lbl_status.setText("Đã kết nối. " + HistoryDao.tryInsert("Client", "CONNECT " + host + ":" + port, "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Client", "CONNECT", "FAIL");
            JOptionPane.showMessageDialog(this, "Không kết nối được (Server đã Start chưa?): " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_sendActionPerformed(java.awt.event.ActionEvent evt) {
        String message = txt_message.getText();
        if (message.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập thông điệp.");
            return;
        }
        try {
            String ciphertext = channel.send(message);
            txt_log.append("Đã gửi ciphertext: " + ciphertext + "\n");
            lbl_status.setText("Đã gửi " + message.length() + " ký tự. "
                    + HistoryDao.tryInsert("Client", "SEND", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Client", "SEND", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_disconnectActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            channel.close();
        } catch (Exception ex) {
            // bỏ qua lỗi khi đóng
        }
        channel = null;
        txt_log.append("Đã ngắt kết nối.\n");
        btn_connect.setEnabled(true);
        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);
        lbl_status.setText("Đã ngắt kết nối. " + HistoryDao.tryInsert("Client", "DISCONNECT", "SUCCESS"));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_socket_Client().setVisible(true));
    }
}
