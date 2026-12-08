package week_05;

import java.awt.*;
import javax.swing.*;

public class frm_Menu extends javax.swing.JFrame {

    private JButton btn_md5;
    private JButton btn_sha;
    private JButton btn_file;
    private JButton btn_ssl;
    private JButton btn_bcrypt;
    private JButton btn_sql;
    private JButton btn_history;

    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("LAB 5 - Hàm băm");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(15, 16));
        main.setBorder(BorderFactory.createEmptyBorder(20, 25, 22, 25));

        JPanel header = new JPanel(new GridLayout(2, 1, 5, 8));
        JLabel lblTitle = new JLabel("LAB 5 - HÀM BĂM, CHỨNG CHỈ SỐ, BCRYPT");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        JLabel lblSub = new JLabel("Chọn bài để mở form tương ứng:");
        header.add(lblTitle);
        header.add(lblSub);
        main.add(header, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(3, 3, 15, 12));
        btn_md5 = new JButton("5.1 MD5");
        btn_sha = new JButton("5.2 SHA");
        btn_file = new JButton("5.3 File Hash");
        btn_ssl = new JButton("5.4 Chứng chỉ X.509");
        btn_bcrypt = new JButton("5.5 BCrypt");
        btn_sql = new JButton("Kết nối SQL Server");
        btn_history = new JButton("Xem lịch sử băm");

        JButton[] btns = {btn_md5, btn_sha, btn_file, btn_ssl, btn_bcrypt, btn_sql, btn_history};
        for (JButton b : btns) {
            b.setPreferredSize(new Dimension(200, 30));
            grid.add(b);
        }
        grid.add(new JLabel());
        grid.add(new JLabel());

        main.add(grid, BorderLayout.CENTER);

        btn_md5.addActionListener(this::btn_md5ActionPerformed);
        btn_sha.addActionListener(this::btn_shaActionPerformed);
        btn_file.addActionListener(this::btn_fileActionPerformed);
        btn_ssl.addActionListener(this::btn_sslActionPerformed);
        btn_bcrypt.addActionListener(this::btn_bcryptActionPerformed);
        btn_sql.addActionListener(this::btn_sqlActionPerformed);
        btn_history.addActionListener(this::btn_historyActionPerformed);

        setContentPane(main);
        pack();
        setResizable(false);
    }

    private void btn_md5ActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_MD5().setVisible(true);
    }

    private void btn_shaActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_SHA().setVisible(true);
    }

    private void btn_fileActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_FileHash().setVisible(true);
    }

    private void btn_sslActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_SSL().setVisible(true);
    }

    private void btn_bcryptActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_BCrypt().setVisible(true);
    }

    private void btn_sqlActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_KetNoiSQL().setVisible(true);
    }

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_LichSu().setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}
