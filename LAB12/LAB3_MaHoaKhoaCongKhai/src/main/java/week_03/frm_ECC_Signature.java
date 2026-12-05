package week_03;

import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;

public class frm_ECC_Signature extends javax.swing.JFrame {

    private final ECCSignature ecdsa = new ECCSignature();

    private JTextArea txt_public;
    private JTextArea txt_private;
    private JButton btn_generate;
    private JButton btn_savekeys;
    private JButton btn_loadkeys;
    private JTextArea txt_message;
    private JTextArea txt_signature;
    private JButton btn_sign;
    private JButton btn_verify;
    private JLabel lbl_result;
    private JLabel lbl_status;

    public frm_ECC_Signature() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("ECDSA Signature");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        // Title
        JLabel lblTitle = new JLabel("CHỮ KÝ SỐ ECDSA (SHA256withECDSA)");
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

        // Message
        JLabel lblMsg = new JLabel("Message:");
        lblMsg.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(lblMsg);
        mainPanel.add(Box.createVerticalStrut(4));

        txt_message = new JTextArea(2, 50);
        txt_message.setLineWrap(true);
        txt_message.setWrapStyleWord(true);
        txt_message.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JScrollPane scrollMsg = new JScrollPane(txt_message);
        scrollMsg.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(scrollMsg);
        mainPanel.add(Box.createVerticalStrut(8));

        // Signature
        JLabel lblSig = new JLabel("Signature:");
        lblSig.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(lblSig);
        mainPanel.add(Box.createVerticalStrut(4));

        txt_signature = new JTextArea(2, 50);
        txt_signature.setLineWrap(true);
        txt_signature.setWrapStyleWord(true);
        txt_signature.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        JScrollPane scrollSig = new JScrollPane(txt_signature);
        scrollSig.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(scrollSig);
        mainPanel.add(Box.createVerticalStrut(12));

        // Sign / Verify / Result Buttons
        JPanel actionRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        actionRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn_sign = new JButton("Sign");
        btn_verify = new JButton("Verify");
        btn_sign.setPreferredSize(new Dimension(110, 30));
        btn_verify.setPreferredSize(new Dimension(110, 30));

        lbl_result = new JLabel("");
        lbl_result.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lbl_result.setPreferredSize(new Dimension(150, 30));

        btn_sign.addActionListener(this::btn_signActionPerformed);
        btn_verify.addActionListener(this::btn_verifyActionPerformed);

        actionRow.add(btn_sign);
        actionRow.add(btn_verify);
        actionRow.add(lbl_result);
        mainPanel.add(actionRow);
        mainPanel.add(Box.createVerticalStrut(12));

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
        txt_public.setText(ecdsa.getPublicKeyBase64());
        txt_private.setText(ecdsa.getPrivateKeyBase64());
        txt_public.setCaretPosition(0);
        txt_private.setCaretPosition(0);
    }

    private void btn_generateActionPerformed(ActionEvent evt) {
        try {
            ecdsa.generateKeys();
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
        String path = FileTextIO.saveString(this, content, "ecdsa_keys.txt");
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
            ecdsa.loadKeys(keys[0], keys[1]);
            txt_public.setText(keys[0]);
            txt_private.setText(keys[1]);
            lbl_status.setText("Đã nạp khóa từ tệp.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Tệp khóa không hợp lệ: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_signActionPerformed(ActionEvent evt) {
        String message = txt_message.getText();
        try {
            txt_signature.setText(ecdsa.sign(message));
            lbl_result.setText("");
            lbl_status.setText("Đã ký bằng KHÓA RIÊNG. " + HistoryDao.tryInsert("ECDSA", "SIGN", message.length(), true));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ký thất bại: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed(ActionEvent evt) {
        String message = txt_message.getText();
        try {
            boolean ok = ecdsa.verify(message, txt_signature.getText());
            lbl_result.setText(ok ? "VALID" : "INVALID");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
            lbl_status.setText("Đã xác minh bằng KHÓA CÔNG KHAI. " + HistoryDao.tryInsert("ECDSA", "VERIFY", message.length(), ok));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Xác minh thất bại: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_ECC_Signature().setVisible(true));
    }
}
