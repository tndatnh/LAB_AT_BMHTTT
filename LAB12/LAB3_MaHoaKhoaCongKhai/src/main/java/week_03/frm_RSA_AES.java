package week_03;

import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;

public class frm_RSA_AES extends javax.swing.JFrame {

    private final RSA_AES_Cipher hybrid = new RSA_AES_Cipher();

    private JTextArea txt_public;
    private JTextArea txt_private;
    private JButton btn_generate;
    private JButton btn_savekeys;
    private JButton btn_loadkeys;
    private JTextArea txt_plaintext;
    private JTextArea txt_ciphertext;
    private JButton btn_encrypt;
    private JButton btn_decrypt;
    private JButton btn_tamper;
    private JLabel lbl_status;

    public frm_RSA_AES() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("RSA + AES Cipher");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        // Title
        JLabel lblTitle = new JLabel("HỆ MÃ LAI RSA + AES-GCM (VĂN BẢN DÀI)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(lblTitle);
        mainPanel.add(Box.createVerticalStrut(12));

        // Public key
        JLabel lblPub = new JLabel("Public key:");
        lblPub.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(lblPub);
        mainPanel.add(Box.createVerticalStrut(4));

        txt_public = new JTextArea(2, 50);
        txt_public.setLineWrap(true);
        txt_public.setWrapStyleWord(true);
        txt_public.setEditable(false);
        txt_public.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        JScrollPane scrollPub = new JScrollPane(txt_public);
        scrollPub.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(scrollPub);
        mainPanel.add(Box.createVerticalStrut(8));

        // Private key
        JLabel lblPri = new JLabel("Private key:");
        lblPri.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(lblPri);
        mainPanel.add(Box.createVerticalStrut(4));

        txt_private = new JTextArea(2, 50);
        txt_private.setLineWrap(true);
        txt_private.setWrapStyleWord(true);
        txt_private.setEditable(false);
        txt_private.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        JScrollPane scrollPri = new JScrollPane(txt_private);
        scrollPri.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(scrollPri);
        mainPanel.add(Box.createVerticalStrut(10));

        // Buttons for keys
        JPanel keyBtnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        keyBtnRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn_generate = new JButton("Generate Keys");
        btn_savekeys = new JButton("Save Keys");
        btn_loadkeys = new JButton("Load Keys");

        btn_generate.addActionListener(this::btn_generateActionPerformed);
        btn_savekeys.addActionListener(this::btn_savekeysActionPerformed);
        btn_loadkeys.addActionListener(this::btn_loadkeysActionPerformed);

        keyBtnRow.add(btn_generate);
        keyBtnRow.add(btn_savekeys);
        keyBtnRow.add(btn_loadkeys);
        mainPanel.add(keyBtnRow);
        mainPanel.add(Box.createVerticalStrut(10));

        // Plaintext
        JLabel lblPlain = new JLabel("Plaintext:");
        lblPlain.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(lblPlain);
        mainPanel.add(Box.createVerticalStrut(4));

        txt_plaintext = new JTextArea(3, 50);
        txt_plaintext.setLineWrap(true);
        txt_plaintext.setWrapStyleWord(true);
        txt_plaintext.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JScrollPane scrollPlain = new JScrollPane(txt_plaintext);
        scrollPlain.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(scrollPlain);
        mainPanel.add(Box.createVerticalStrut(8));

        // Ciphertext
        JLabel lblCipher = new JLabel("Ciphertext:");
        lblCipher.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(lblCipher);
        mainPanel.add(Box.createVerticalStrut(4));

        txt_ciphertext = new JTextArea(3, 50);
        txt_ciphertext.setLineWrap(true);
        txt_ciphertext.setWrapStyleWord(true);
        txt_ciphertext.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        JScrollPane scrollCipher = new JScrollPane(txt_ciphertext);
        scrollCipher.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(scrollCipher);
        mainPanel.add(Box.createVerticalStrut(12));

        // Crypto Buttons
        JPanel cryptoBtnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        cryptoBtnRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn_encrypt = new JButton("Encrypt");
        btn_decrypt = new JButton("Decrypt");
        btn_tamper = new JButton("Sửa 1 ký tự bản mã");
        btn_encrypt.setPreferredSize(new Dimension(110, 30));
        btn_decrypt.setPreferredSize(new Dimension(110, 30));
        btn_tamper.setPreferredSize(new Dimension(180, 30));

        btn_encrypt.addActionListener(this::btn_encryptActionPerformed);
        btn_decrypt.addActionListener(this::btn_decryptActionPerformed);
        btn_tamper.addActionListener(this::btn_tamperActionPerformed);

        cryptoBtnRow.add(btn_encrypt);
        cryptoBtnRow.add(btn_decrypt);
        cryptoBtnRow.add(btn_tamper);
        mainPanel.add(cryptoBtnRow);
        mainPanel.add(Box.createVerticalStrut(10));

        // Status
        lbl_status = new JLabel("Bấm Generate Keys hoặc Load Keys.");
        lbl_status.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lbl_status.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(lbl_status);

        setContentPane(mainPanel);
        pack();
        setSize(700, 560);
    }

    /** Hiện khóa công khai / khóa riêng (Base64) lên form. */
    private void showKeys() {
        txt_public.setText(hybrid.getPublicKeyBase64());
        txt_private.setText(hybrid.getPrivateKeyBase64());
        txt_public.setCaretPosition(0);
        txt_private.setCaretPosition(0);
    }

    private void btn_generateActionPerformed(ActionEvent evt) {
        try {
            hybrid.generateKeys();
            showKeys();
            lbl_status.setText("Đã tạo cặp khóa mới. Bản mã/chữ ký cũ sẽ không dùng được với khóa mới.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không tạo được khóa: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_savekeysActionPerformed(ActionEvent evt) {
        if (txt_public.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chưa có khóa để lưu.");
            return;
        }
        String content = CryptoSupport.toKeyFile(txt_public.getText(), txt_private.getText());
        String path = FileTextIO.saveString(this, content, "rsa_aes_keys.txt");
        if (path != null) {
            lbl_status.setText("Đã lưu khóa vào: " + path + " (giữ bí mật dòng PRIVATE).");
        }
    }

    private void btn_loadkeysActionPerformed(ActionEvent evt) {
        String content = FileTextIO.openString(this);
        if (content == null) {
            return;
        }
        try {
            String[] keys = CryptoSupport.fromKeyFile(content);
            hybrid.loadKeys(keys[0], keys[1]);
            txt_public.setText(keys[0]);
            txt_private.setText(keys[1]);
            lbl_status.setText("Đã nạp khóa từ tệp.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Tệp khóa không hợp lệ: " + ex.getMessage(),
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
            String ciphertext = hybrid.encrypt(plaintext);
            txt_ciphertext.setText(ciphertext);
            txt_ciphertext.setCaretPosition(0);
            lbl_status.setText("Đã mã hóa RSA-AES (" + ciphertext.length() + " ký tự Base64). "
                    + HistoryDao.tryInsert("RSA-AES", "ENCRYPT", plaintext.length(), true));
        } catch (Exception ex) {
            HistoryDao.tryInsert("RSA-AES", "ENCRYPT", plaintext.length(), false);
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
            String plaintext = hybrid.decrypt(ciphertext);
            txt_plaintext.setText(plaintext);
            txt_plaintext.setCaretPosition(0);
            lbl_status.setText("Đã giải mã RSA-AES. " + HistoryDao.tryInsert("RSA-AES", "DECRYPT", ciphertext.length(), true));
        } catch (Exception ex) {
            HistoryDao.tryInsert("RSA-AES", "DECRYPT", ciphertext.length(), false);
            lbl_status.setText("Giải mã RSA-AES THẤT BẠI (sai khóa hoặc bản mã bị sửa).");
            JOptionPane.showMessageDialog(this, "Giải mã thất bại: sai khóa riêng hoặc bản mã bị sửa.\n" + ex,
                    "Giải mã thất bại", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_tamperActionPerformed(ActionEvent evt) {
        String c = txt_ciphertext.getText();
        if (c.length() < 400) {
            JOptionPane.showMessageDialog(this, "Hãy Encrypt trước.");
            return;
        }
        int i = c.length() / 2; // một ký tự ở giữa phần dữ liệu AES
        char replaced = c.charAt(i) == 'A' ? 'B' : 'A';
        txt_ciphertext.setText(c.substring(0, i) + replaced + c.substring(i + 1));
        lbl_status.setText("Đã sửa ký tự thứ " + i + " của bản mã. Bấm Decrypt để xem AES-GCM phát hiện.");
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_RSA_AES().setVisible(true));
    }
}
