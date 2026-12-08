package week_05;

import java.awt.*;
import javax.swing.*;

public class frm_BCrypt extends javax.swing.JFrame {

    private JTextField txt_user;
    private JPasswordField txt_password;
    private JButton btn_hash;
    private JButton btn_verify;
    private JTextArea txt_hash;
    private JButton btn_register;
    private JButton btn_login;
    private JLabel lbl_result;
    private JLabel lbl_status;

    public frm_BCrypt() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("BCrypt Password");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(10, 12));
        main.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JLabel lblTitle = new JLabel("BĂM MẬT KHẨU BẰNG BCRYPT");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        main.add(lblTitle, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 5, 6, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Row 0: Username
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel lblUser = new JLabel("Username:");
        lblUser.setPreferredSize(new Dimension(100, 22));
        grid.add(lblUser, gbc);

        gbc.gridx = 1;
        txt_user = new JTextField("sinhvien01");
        txt_user.setPreferredSize(new Dimension(250, 28));
        grid.add(txt_user, gbc);

        // Row 1: Password
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel lblPass = new JLabel("Password:");
        lblPass.setPreferredSize(new Dimension(100, 22));
        grid.add(lblPass, gbc);

        gbc.gridx = 1;
        JPanel passPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        txt_password = new JPasswordField();
        txt_password.setPreferredSize(new Dimension(250, 28));
        passPanel.add(txt_password);
        passPanel.add(Box.createHorizontalStrut(10));
        passPanel.add(new JLabel("(ít nhất 8 ký tự)"));
        grid.add(passPanel, gbc);

        // Row 2: Hash / Verify
        gbc.gridx = 1;
        gbc.gridy = 2;
        JPanel btn1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_hash = new JButton("Hash Password");
        btn_hash.setPreferredSize(new Dimension(140, 30));
        btn_verify = new JButton("Verify Password");
        btn_verify.setPreferredSize(new Dimension(150, 30));
        btn1.add(btn_hash);
        btn1.add(btn_verify);
        grid.add(btn1, gbc);

        // Row 3: BCrypt hash
        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel lblHash = new JLabel("BCrypt hash:");
        lblHash.setPreferredSize(new Dimension(100, 22));
        grid.add(lblHash, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        txt_hash = new JTextArea(2, 45);
        txt_hash.setLineWrap(true);
        txt_hash.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane sp = new JScrollPane(txt_hash);
        sp.setPreferredSize(new Dimension(520, 46));
        grid.add(sp, gbc);

        // Row 4: Register / Login SQL
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.fill = GridBagConstraints.NONE;
        JPanel btn2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_register = new JButton("Register SQL");
        btn_register.setPreferredSize(new Dimension(140, 30));
        btn_login = new JButton("Login SQL");
        btn_login.setPreferredSize(new Dimension(150, 30));
        btn2.add(btn_register);
        btn2.add(btn_login);
        grid.add(btn2, gbc);

        // Row 5: Kết quả
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.weightx = 0;
        JLabel lblRes = new JLabel("Kết quả:");
        lblRes.setPreferredSize(new Dimension(100, 22));
        grid.add(lblRes, gbc);

        gbc.gridx = 1;
        lbl_result = new JLabel("");
        lbl_result.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lbl_result.setPreferredSize(new Dimension(380, 38));
        grid.add(lbl_result, gbc);

        main.add(grid, BorderLayout.CENTER);

        lbl_status = new JLabel("Nhập mật khẩu rồi bấm Hash Password.");
        lbl_status.setPreferredSize(new Dimension(520, 36));
        main.add(lbl_status, BorderLayout.SOUTH);

        btn_hash.addActionListener(this::btn_hashActionPerformed);
        btn_verify.addActionListener(this::btn_verifyActionPerformed);
        btn_register.addActionListener(this::btn_registerActionPerformed);
        btn_login.addActionListener(this::btn_loginActionPerformed);

        setContentPane(main);
        pack();
    }

    private void btn_hashActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            long start = System.currentTimeMillis();
            String hash = BCryptUtil.hash(password);
            txt_hash.setText(hash);
            lbl_result.setText("");
            lbl_status.setText("Băm mất " + (System.currentTimeMillis() - start) + " ms. Bấm lại: chuỗi khác (salt mới).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Mật khẩu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = BCryptUtil.verify(password, txt_hash.getText().trim());
            lbl_result.setText(ok ? "ĐÚNG mật khẩu" : "SAI mật khẩu");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_registerActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            UserDao.register(txt_user.getText(), password);
            lbl_result.setText("");
            lbl_status.setText("Đăng ký thành công (SQL Server chỉ lưu chuỗi BCrypt).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(),
                    "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_loginActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = UserDao.login(txt_user.getText(), password);
            lbl_result.setText(ok ? "ĐĂNG NHẬP THÀNH CÔNG" : "SAI USERNAME/MẬT KHẨU");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(),
                    "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_BCrypt().setVisible(true));
    }
}
