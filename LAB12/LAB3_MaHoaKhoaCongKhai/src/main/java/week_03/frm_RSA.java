package week_03;

import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;

public class frm_RSA extends javax.swing.JFrame {

    /** Đối tượng RSA giữ cặp khóa trong suốt thời gian form mở. */
    private final RSACipher rsa = new RSACipher();

    private JComboBox<String> cbo_bits;
    private JButton btn_generate;
    private JLabel lbl_keyinfo;
    private JTextArea txt_plaintext;
    private JTextArea txt_ciphertext;
    private JButton btn_encrypt;
    private JButton btn_decrypt;
    private JLabel lbl_status;

    public frm_RSA() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("RSA Cipher");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        // Title
        JLabel lblTitle = new JLabel("MẬT MÃ RSA (OAEP - SHA-256)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(lblTitle);
        mainPanel.add(Box.createVerticalStrut(15));

        // Key size panel
        JPanel keyPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        keyPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel lblKeySize = new JLabel("Key size:");
        lblKeySize.setPreferredSize(new Dimension(80, 25));
        cbo_bits = new JComboBox<>(new String[] {"2048", "3072"});
        btn_generate = new JButton("Generate Keys");
        lbl_keyinfo = new JLabel("Chưa có khóa.");

        btn_generate.addActionListener(this::btn_generateActionPerformed);

        keyPanel.add(lblKeySize);
        keyPanel.add(cbo_bits);
        keyPanel.add(btn_generate);
        keyPanel.add(lbl_keyinfo);
        mainPanel.add(keyPanel);
        mainPanel.add(Box.createVerticalStrut(10));

        // Plaintext
        JLabel lblPlain = new JLabel("Plaintext:");
        lblPlain.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(lblPlain);
        mainPanel.add(Box.createVerticalStrut(5));

        txt_plaintext = new JTextArea(3, 50);
        txt_plaintext.setLineWrap(true);
        txt_plaintext.setWrapStyleWord(true);
        txt_plaintext.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JScrollPane scrollPlain = new JScrollPane(txt_plaintext);
        scrollPlain.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(scrollPlain);
        mainPanel.add(Box.createVerticalStrut(10));

        // Ciphertext
        JLabel lblCipher = new JLabel("Ciphertext:");
        lblCipher.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(lblCipher);
        mainPanel.add(Box.createVerticalStrut(5));

        txt_ciphertext = new JTextArea(4, 50);
        txt_ciphertext.setLineWrap(true);
        txt_ciphertext.setWrapStyleWord(true);
        txt_ciphertext.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JScrollPane scrollCipher = new JScrollPane(txt_ciphertext);
        scrollCipher.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(scrollCipher);
        mainPanel.add(Box.createVerticalStrut(15));

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn_encrypt = new JButton("Encrypt");
        btn_decrypt = new JButton("Decrypt");
        btn_encrypt.setPreferredSize(new Dimension(110, 30));
        btn_decrypt.setPreferredSize(new Dimension(110, 30));

        btn_encrypt.addActionListener(this::btn_encryptActionPerformed);
        btn_decrypt.addActionListener(this::btn_decryptActionPerformed);

        buttonPanel.add(btn_encrypt);
        buttonPanel.add(btn_decrypt);
        mainPanel.add(buttonPanel);
        mainPanel.add(Box.createVerticalStrut(15));

        // Status
        lbl_status = new JLabel("Bấm Generate Keys để tạo cặp khóa.");
        lbl_status.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lbl_status.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(lbl_status);

        setContentPane(mainPanel);
        pack();
        setSize(680, 420);
    }

    private void btn_generateActionPerformed(ActionEvent evt) {
        int bits = Integer.parseInt((String) cbo_bits.getSelectedItem());
        try {
            long start = System.currentTimeMillis();
            rsa.generateKeys(bits);
            long ms = System.currentTimeMillis() - start;
            lbl_keyinfo.setText("RSA-" + bits + ": tạo khóa " + ms + " ms, tối đa " + rsa.maxPlaintextBytes() + " byte");
            lbl_status.setText("Đã tạo cặp khóa. Khóa công khai dùng để mã hóa, khóa riêng để giải mã.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không tạo được khóa: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_encryptActionPerformed(ActionEvent evt) {
        String plaintext = txt_plaintext.getText();
        if (plaintext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Plaintext trước khi mã hóa.");
            return;
        }
        try {
            String ciphertext = rsa.encrypt(plaintext);
            txt_ciphertext.setText(ciphertext);
            txt_ciphertext.setCaretPosition(0);
            lbl_status.setText("Đã mã hóa RSA (" + ciphertext.length() + " ký tự Base64). "
                    + HistoryDao.tryInsert("RSA", "ENCRYPT", plaintext.length(), true));
        } catch (Exception ex) {
            HistoryDao.tryInsert("RSA", "ENCRYPT", plaintext.length(), false);
            JOptionPane.showMessageDialog(this, "Mã hóa thất bại: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_decryptActionPerformed(ActionEvent evt) {
        String ciphertext = txt_ciphertext.getText();
        if (ciphertext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext trước khi giải mã.");
            return;
        }
        try {
            String plaintext = rsa.decrypt(ciphertext);
            txt_plaintext.setText(plaintext);
            txt_plaintext.setCaretPosition(0);
            lbl_status.setText("Đã giải mã RSA. " + HistoryDao.tryInsert("RSA", "DECRYPT", ciphertext.length(), true));
        } catch (Exception ex) {
            HistoryDao.tryInsert("RSA", "DECRYPT", ciphertext.length(), false);
            lbl_status.setText("Giải mã RSA THẤT BẠI (sai khóa hoặc bản mã bị sửa).");
            JOptionPane.showMessageDialog(this, "Giải mã thất bại: sai khóa riêng hoặc bản mã bị sửa.\n" + ex,
                    "Giải mã thất bại", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_RSA().setVisible(true));
    }
}
