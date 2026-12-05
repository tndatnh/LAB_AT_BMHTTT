package week_04;

import java.awt.*;
import javax.swing.*;

public class frm_Menu extends javax.swing.JFrame {

    private JButton btn_alice;
    private JButton btn_bob;
    private JButton btn_descs;
    private JButton btn_server;
    private JButton btn_client;
    private JButton btn_sql;
    private JButton btn_history;

    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("LAB 4 - Diffie-Hellman và Socket");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(15, 16));
        main.setBorder(BorderFactory.createEmptyBorder(20, 25, 22, 25));

        JPanel header = new JPanel(new GridLayout(2, 1, 5, 8));
        JLabel lblTitle = new JLabel("LAB 4 - DIFFIE-HELLMAN VÀ TCP SOCKET");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        JLabel lblSub = new JLabel("Chọn form cần mở (có thể mở nhiều form cùng lúc):");
        header.add(lblTitle);
        header.add(lblSub);
        main.add(header, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(3, 3, 15, 12));
        btn_alice = new JButton("4.1 Alice");
        btn_bob = new JButton("4.1 Bob");
        btn_descs = new JButton("4.1 DESCS");
        btn_server = new JButton("4.2 Socket Server");
        btn_client = new JButton("4.2 Socket Client");
        btn_sql = new JButton("Kết nối SQL Server");
        btn_history = new JButton("Xem lịch sử");

        JButton[] btns = {btn_alice, btn_bob, btn_descs, btn_server, btn_client, btn_sql, btn_history};
        for (JButton b : btns) {
            b.setPreferredSize(new Dimension(200, 30));
            grid.add(b);
        }
        grid.add(new JLabel());
        grid.add(new JLabel());

        main.add(grid, BorderLayout.CENTER);

        btn_alice.addActionListener(this::btn_aliceActionPerformed);
        btn_bob.addActionListener(this::btn_bobActionPerformed);
        btn_descs.addActionListener(this::btn_descsActionPerformed);
        btn_server.addActionListener(this::btn_serverActionPerformed);
        btn_client.addActionListener(this::btn_clientActionPerformed);
        btn_sql.addActionListener(this::btn_sqlActionPerformed);
        btn_history.addActionListener(this::btn_historyActionPerformed);

        setContentPane(main);
        pack();
        setResizable(false);
    }

    private void btn_aliceActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_Alice().setVisible(true);
    }

    private void btn_bobActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_Bob().setVisible(true);
    }

    private void btn_descsActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_DESCS().setVisible(true);
    }

    private void btn_serverActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_socket_Server().setVisible(true);
    }

    private void btn_clientActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_socket_Client().setVisible(true);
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
