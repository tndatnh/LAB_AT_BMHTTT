package week_04;

import java.awt.*;
import javax.swing.*;

public class frm_DESCS extends javax.swing.JFrame {

    private JTextField txt_key;
    private JButton btn_alicekey;
    private JButton btn_bobkey;
    private JTextArea txt_plaintext;
    private JTextArea txt_ciphertext;
    private JButton btn_encrypt;
    private JButton btn_decrypt;
    private JButton btn_save;
    private JButton btn_open;
    private JLabel lbl_status;

    public frm_DESCS() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("DESCS - DES với khóa Diffie-Hellman");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(10, 12));
        main.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JLabel lblTitle = new JLabel("MÃ HÓA DES BẰNG KHÓA CHUNG DIFFIE-HELLMAN");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        main.add(lblTitle, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 5, 6, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Row 0: Key (HEX) + Alice/Bob buttons
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel lblKey = new JLabel("Key (HEX):");
        lblKey.setPreferredSize(new Dimension(100, 22));
        grid.add(lblKey, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JPanel keyPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        txt_key = new JTextField();
        txt_key.setPreferredSize(new Dimension(200, 28));
        btn_alicekey = new JButton("Open Alice's Key");
        btn_alicekey.setPreferredSize(new Dimension(160, 30));
        btn_bobkey = new JButton("Open Bob's Key");
        btn_bobkey.setPreferredSize(new Dimension(160, 30));
        keyPanel.add(txt_key);
        keyPanel.add(btn_alicekey);
        keyPanel.add(btn_bobkey);
        grid.add(keyPanel, gbc);

        // Row 1: Plaintext
        txt_plaintext = new JTextArea(3, 50);
        txt_plaintext.setLineWrap(true);
        addAreaRow(grid, gbc, 1, "Plaintext:", txt_plaintext);

        // Row 2: Ciphertext
        txt_ciphertext = new JTextArea(3, 50);
        txt_ciphertext.setLineWrap(true);
        addAreaRow(grid, gbc, 2, "Ciphertext:", txt_ciphertext);

        // Row 3: Action buttons
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE;
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_encrypt = new JButton("Encrypt");
        btn_encrypt.setPreferredSize(new Dimension(100, 30));
        btn_decrypt = new JButton("Decrypt");
        btn_decrypt.setPreferredSize(new Dimension(100, 30));
        btn_save = new JButton("Save to File");
        btn_save.setPreferredSize(new Dimension(130, 30));
        btn_open = new JButton("Open File");
        btn_open.setPreferredSize(new Dimension(120, 30));
        btnPanel.add(btn_encrypt);
        btnPanel.add(btn_decrypt);
        btnPanel.add(btn_save);
        btnPanel.add(btn_open);
        grid.add(btnPanel, gbc);

        main.add(grid, BorderLayout.CENTER);

        lbl_status = new JLabel("Bấm Open Alice's Key hoặc Open Bob's Key.");
        lbl_status.setPreferredSize(new Dimension(600, 36));
        main.add(lbl_status, BorderLayout.SOUTH);

        btn_alicekey.addActionListener(this::btn_alicekeyActionPerformed);
        btn_bobkey.addActionListener(this::btn_bobkeyActionPerformed);
        btn_encrypt.addActionListener(this::btn_encryptActionPerformed);
        btn_decrypt.addActionListener(this::btn_decryptActionPerformed);
        btn_save.addActionListener(this::btn_saveActionPerformed);
        btn_open.addActionListener(this::btn_openActionPerformed);

        setContentPane(main);
        pack();
    }

    private void addAreaRow(JPanel panel, GridBagConstraints gbc, int row, String label, JTextArea area) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        JLabel lbl = new JLabel(label);
        lbl.setPreferredSize(new Dimension(100, 22));
        panel.add(lbl, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        JScrollPane sp = new JScrollPane(area);
        sp.setPreferredSize(new Dimension(600, 70));
        panel.add(sp, gbc);
    }

    private void btn_alicekeyActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            txt_key.setText(LocalExchange.loadText("A.txt"));
            lbl_status.setText("Đã nạp khóa DES của Alice từ A.txt.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_bobkeyActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            txt_key.setText(LocalExchange.loadText("B.txt"));
            lbl_status.setText("Đã nạp khóa DES của Bob từ B.txt.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_encryptActionPerformed(java.awt.event.ActionEvent evt) {
        String plaintext = txt_plaintext.getText();
        try {
            txt_ciphertext.setText(CryptoUtil.encryptDes(plaintext, txt_key.getText()));
            lbl_status.setText("Đã mã hóa DES. " + HistoryDao.tryInsert("DESCS", "ENCRYPT", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("DESCS", "ENCRYPT", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_decryptActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            txt_plaintext.setText(CryptoUtil.decryptDes(txt_ciphertext.getText(), txt_key.getText()));
            lbl_status.setText("Đã giải mã DES. " + HistoryDao.tryInsert("DESCS", "DECRYPT", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("DESCS", "DECRYPT", "FAIL");
            JOptionPane.showMessageDialog(this, "Giải mã thất bại (sai khóa hoặc bản mã hỏng): " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        String path = FileTextIO.saveText(this, txt_ciphertext, "descs_ciphertext.txt");
        if (path != null) {
            lbl_status.setText("Đã lưu: " + path);
        }
    }

    private void btn_openActionPerformed(java.awt.event.ActionEvent evt) {
        String path = FileTextIO.openText(this, txt_ciphertext);
        if (path != null) {
            lbl_status.setText("Đã mở: " + path);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_DESCS().setVisible(true));
    }
}
