package week_03;

import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;

public class frm_KetNoiSQL extends javax.swing.JFrame {

    private JTextField txt_server;
    private JTextField txt_port;
    private JTextField txt_database;
    private JTextField txt_user;
    private JPasswordField txt_password;
    private JButton btn_test;
    private JButton btn_history;
    private JLabel lbl_status;

    public frm_KetNoiSQL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Kết nối Microsoft SQL Server");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        // Title
        JLabel lblTitle = new JLabel("KẾT NỐI MICROSOFT SQL SERVER");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(lblTitle);
        mainPanel.add(Box.createVerticalStrut(20));

        // Form fields in GridBagLayout
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Server
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.25;
        formPanel.add(new JLabel("Server:"), gbc);
        txt_server = new JTextField("127.0.0.1", 20);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.75;
        formPanel.add(txt_server, gbc);

        // Port
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.25;
        formPanel.add(new JLabel("Port:"), gbc);
        txt_port = new JTextField("14333", 20);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 0.75;
        formPanel.add(txt_port, gbc);

        // Database
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.25;
        formPanel.add(new JLabel("Database:"), gbc);
        txt_database = new JTextField("LAB3_MaHoaKhoaCongKhai", 20);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 0.75;
        formPanel.add(txt_database, gbc);

        // User
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.25;
        formPanel.add(new JLabel("User:"), gbc);
        txt_user = new JTextField("lab3_user", 20);
        gbc.gridx = 1; gbc.gridy = 3; gbc.weightx = 0.75;
        formPanel.add(txt_user, gbc);

        // Password
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0.25;
        formPanel.add(new JLabel("Password:"), gbc);
        txt_password = new JPasswordField("", 20);
        gbc.gridx = 1; gbc.gridy = 4; gbc.weightx = 0.75;
        formPanel.add(txt_password, gbc);

        mainPanel.add(formPanel);
        mainPanel.add(Box.createVerticalStrut(15));

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        btnPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn_test = new JButton("Test Connection");
        btn_history = new JButton("Xem lịch sử");
        btn_test.setPreferredSize(new Dimension(150, 32));
        btn_history.setPreferredSize(new Dimension(130, 32));

        btn_test.addActionListener(this::btn_testActionPerformed);
        btn_history.addActionListener(this::btn_historyActionPerformed);

        btnPanel.add(btn_test);
        btnPanel.add(btn_history);
        mainPanel.add(btnPanel);
        mainPanel.add(Box.createVerticalStrut(15));

        // Status
        lbl_status = new JLabel("Chưa kết nối.");
        lbl_status.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lbl_status.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(lbl_status);

        setContentPane(mainPanel);
        pack();
        setSize(520, 420);
    }

    private void btn_testActionPerformed(ActionEvent evt) {
        try {
            int port = Integer.parseInt(txt_port.getText().trim());
            DbConfig.set(txt_server.getText().trim(), port, txt_database.getText().trim(),
                    txt_user.getText().trim(), txt_password.getPassword());
            lbl_status.setText("<html>" + DbConfig.test() + "</html>");
        } catch (Exception ex) {
            DbConfig.clear();
            lbl_status.setText("<html>Kết nối thất bại: " + ex.getMessage() + "</html>");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Không kết nối được SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_historyActionPerformed(ActionEvent evt) {
        new frm_LichSu().setVisible(true);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_KetNoiSQL().setVisible(true));
    }
}
