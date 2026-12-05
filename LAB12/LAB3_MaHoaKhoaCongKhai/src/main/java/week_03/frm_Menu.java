package week_03;

import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;

public class frm_Menu extends javax.swing.JFrame {

    private JButton btn_rsa;
    private JButton btn_ecc;
    private JButton btn_rsaaes;
    private JButton btn_signature;
    private JButton btn_sql;
    private JButton btn_history;

    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("LAB 3 - Mã hóa khóa công khai");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        mainPanel.setLayout(new BorderLayout(15, 20));

        // Header
        JPanel headerPanel = new JPanel(new GridLayout(2, 1, 5, 8));
        JLabel lblTitle = new JLabel("LAB 3 - MÃ HÓA KHÓA CÔNG KHAI", JLabel.LEFT);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));

        JLabel lblSub = new JLabel("Chọn một bài để mở form tương ứng (bài 3.1 chạy RSADemo.java bằng Run File):", JLabel.LEFT);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        headerPanel.add(lblTitle);
        headerPanel.add(lblSub);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Buttons in 2 rows x 3 columns
        JPanel gridPanel = new JPanel(new GridLayout(2, 3, 15, 15));

        btn_rsa = new JButton("3.2 RSA (Swing)");
        btn_ecc = new JButton("3.3 ECC");
        btn_rsaaes = new JButton("3.4 RSA + AES");
        btn_signature = new JButton("3.5 Chữ ký ECDSA");
        btn_sql = new JButton("Kết nối SQL Server");
        btn_history = new JButton("Xem lịch sử");

        Font btnFont = new Font("Segoe UI", Font.PLAIN, 13);
        JButton[] buttons = {btn_rsa, btn_ecc, btn_rsaaes, btn_signature, btn_sql, btn_history};
        for (JButton b : buttons) {
            b.setFont(btnFont);
            b.setPreferredSize(new Dimension(190, 36));
        }

        btn_rsa.addActionListener(this::btn_rsaActionPerformed);
        btn_ecc.addActionListener(this::btn_eccActionPerformed);
        btn_rsaaes.addActionListener(this::btn_rsaaesActionPerformed);
        btn_signature.addActionListener(this::btn_signatureActionPerformed);
        btn_sql.addActionListener(this::btn_sqlActionPerformed);
        btn_history.addActionListener(this::btn_historyActionPerformed);

        gridPanel.add(btn_rsa);
        gridPanel.add(btn_ecc);
        gridPanel.add(btn_rsaaes);
        gridPanel.add(btn_signature);
        gridPanel.add(btn_sql);
        gridPanel.add(btn_history);

        mainPanel.add(gridPanel, BorderLayout.CENTER);

        setContentPane(mainPanel);
        pack();
        setSize(680, 260);
    }

    private void btn_rsaActionPerformed(ActionEvent evt) {
        new frm_RSA().setVisible(true);
    }

    private void btn_eccActionPerformed(ActionEvent evt) {
        new frm_ECC().setVisible(true);
    }

    private void btn_rsaaesActionPerformed(ActionEvent evt) {
        new frm_RSA_AES().setVisible(true);
    }

    private void btn_signatureActionPerformed(ActionEvent evt) {
        new frm_ECC_Signature().setVisible(true);
    }

    private void btn_sqlActionPerformed(ActionEvent evt) {
        new frm_KetNoiSQL().setVisible(true);
    }

    private void btn_historyActionPerformed(ActionEvent evt) {
        new frm_LichSu().setVisible(true);
    }

    public static void main(String[] args) {
        // Set Look and Feel to System / Windows
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        java.awt.EventQueue.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}
