package week_04;

import java.awt.*;
import java.security.KeyPair;
import java.security.PublicKey;
import javax.swing.*;

public class frm_Alice extends javax.swing.JFrame {

    private KeyPair myKeys; // cặp khóa DH của Alice (khóa riêng chỉ nằm trong bộ nhớ)
    private PublicKey peerKey; // khóa công khai của Bob
    private byte[] secret; // bí mật chung

    private JButton btn_generate;
    private JTextArea txt_mykey;
    private JButton btn_display;
    private JTextArea txt_peerkey;
    private JButton btn_secret;
    private JTextArea txt_secret;
    private JTextField txt_fingerprint;
    private JButton btn_encryptkey;
    private JTextField txt_deskey;
    private JLabel lbl_status;

    public frm_Alice() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Alice - Diffie-Hellman");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(10, 12));
        main.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JLabel lblTitle = new JLabel("ALICE - TRAO ĐỔI KHÓA DIFFIE-HELLMAN");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        main.add(lblTitle, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        btn_generate = new JButton("Alice's Key Generate");
        btn_generate.setPreferredSize(new Dimension(200, 30));
        txt_mykey = createReadOnlyArea();

        btn_display = new JButton("Bob's Key Display");
        btn_display.setPreferredSize(new Dimension(200, 30));
        txt_peerkey = createReadOnlyArea();

        btn_secret = new JButton("Make Secret Key");
        btn_secret.setPreferredSize(new Dimension(200, 30));
        txt_secret = createReadOnlyArea();

        txt_fingerprint = new JTextField();
        txt_fingerprint.setEditable(false);
        txt_fingerprint.setPreferredSize(new Dimension(200, 28));

        btn_encryptkey = new JButton("Encrypt Secret Key");
        btn_encryptkey.setPreferredSize(new Dimension(200, 30));

        txt_deskey = new JTextField();
        txt_deskey.setEditable(false);
        txt_deskey.setPreferredSize(new Dimension(200, 28));

        // Row 0: btn_generate + note
        addActionRow(grid, gbc, 0, btn_generate, "→ lưu data_lab4\\A.pub");
        // Row 1: Alice public key
        addAreaRow(grid, gbc, 1, "Alice public key:", txt_mykey);
        // Row 2: btn_display + note
        addActionRow(grid, gbc, 2, btn_display, "← đọc data_lab4\\B.pub");
        // Row 3: Bob public key
        addAreaRow(grid, gbc, 3, "Bob public key:", txt_peerkey);
        // Row 4: btn_secret
        addActionRow(grid, gbc, 4, btn_secret, "");
        // Row 5: Shared secret
        addAreaRow(grid, gbc, 5, "Shared secret:", txt_secret);
        // Row 6: Fingerprint
        addFieldRow(grid, gbc, 6, "Vân tay SHA-256:", txt_fingerprint, "(so sánh với form bên kia: phải giống nhau)");
        // Row 7: btn_encryptkey + note
        addActionRow(grid, gbc, 7, btn_encryptkey, "→ tạo khóa DES, lưu data_lab4\\A.txt");
        // Row 8: DES key
        addFieldRow(grid, gbc, 8, "Khóa DES (HEX):", txt_deskey, "");

        main.add(grid, BorderLayout.CENTER);

        lbl_status = new JLabel("Sẵn sàng.");
        lbl_status.setPreferredSize(new Dimension(600, 36));
        main.add(lbl_status, BorderLayout.SOUTH);

        btn_generate.addActionListener(this::btn_generateActionPerformed);
        btn_display.addActionListener(this::btn_displayActionPerformed);
        btn_secret.addActionListener(this::btn_secretActionPerformed);
        btn_encryptkey.addActionListener(this::btn_encryptkeyActionPerformed);

        setContentPane(main);
        pack();
    }

    private JTextArea createReadOnlyArea() {
        JTextArea area = new JTextArea(2, 50);
        area.setLineWrap(true);
        area.setEditable(false);
        return area;
    }

    private void addActionRow(JPanel panel, GridBagConstraints gbc, int row, JButton btn, String note) {
        gbc.gridx = 1;
        gbc.gridy = row;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        p.add(btn);
        if (!note.isEmpty()) {
            p.add(Box.createHorizontalStrut(12));
            p.add(new JLabel(note));
        }
        panel.add(p, gbc);
    }

    private void addAreaRow(JPanel panel, GridBagConstraints gbc, int row, String label, JTextArea area) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        JLabel lbl = new JLabel(label);
        lbl.setPreferredSize(new Dimension(120, 22));
        panel.add(lbl, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        JScrollPane sp = new JScrollPane(area);
        sp.setPreferredSize(new Dimension(600, 50));
        panel.add(sp, gbc);
    }

    private void addFieldRow(JPanel panel, GridBagConstraints gbc, int row, String label, JTextField field, String note) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        JLabel lbl = new JLabel(label);
        lbl.setPreferredSize(new Dimension(120, 22));
        panel.add(lbl, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        p.add(field);
        if (!note.isEmpty()) {
            p.add(Box.createHorizontalStrut(12));
            p.add(new JLabel(note));
        }
        panel.add(p, gbc);
    }

    private void btn_generateActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            myKeys = CryptoUtil.generateDhKeyPair(); // Alice chọn tham số p, g
            LocalExchange.savePublicKey("A.pub", myKeys.getPublic());
            txt_mykey.setText(CryptoUtil.toBase64(myKeys.getPublic().getEncoded()));
            txt_mykey.setCaretPosition(0);
            secret = null;
            txt_secret.setText("");
            txt_fingerprint.setText("");
            txt_deskey.setText("");
            lbl_status.setText("<html>Đã tạo khóa Alice, lưu " + LocalExchange.path("A.pub") + " "
                    + HistoryDao.tryInsert("Alice", "GENERATE_KEY", "SUCCESS") + "</html>");
        } catch (Exception ex) {
            HistoryDao.tryInsert("Alice", "GENERATE_KEY", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_displayActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            peerKey = LocalExchange.loadPublicKey("B.pub");
            txt_peerkey.setText(CryptoUtil.toBase64(peerKey.getEncoded()));
            txt_peerkey.setCaretPosition(0);
            lbl_status.setText("Đã đọc khóa công khai của Bob. " + HistoryDao.tryInsert("Alice", "READ_B.PUB", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Alice", "READ_B.PUB", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_secretActionPerformed(java.awt.event.ActionEvent evt) {
        if (myKeys == null || peerKey == null) {
            JOptionPane.showMessageDialog(this, "Cần bấm Alice's Key Generate và Bob's Key Display trước.");
            return;
        }
        try {
            secret = CryptoUtil.sharedSecret(myKeys.getPrivate(), peerKey);
            txt_secret.setText(CryptoUtil.toHex(secret));
            txt_secret.setCaretPosition(0);
            txt_fingerprint.setText(CryptoUtil.fingerprint(secret));
            lbl_status.setText("Bí mật chung " + secret.length + " byte. "
                    + HistoryDao.tryInsert("Alice", "MAKE_SECRET", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Alice", "MAKE_SECRET", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_encryptkeyActionPerformed(java.awt.event.ActionEvent evt) {
        if (secret == null) {
            JOptionPane.showMessageDialog(this, "Hãy bấm Make Secret Key trước.");
            return;
        }
        try {
            String desKey = CryptoUtil.toHex(CryptoUtil.deriveDesKey(secret));
            LocalExchange.saveText("A.txt", desKey);
            txt_deskey.setText(desKey);
            lbl_status.setText("<html>Đã lưu khóa DES vào " + LocalExchange.path("A.txt") + " "
                    + HistoryDao.tryInsert("Alice", "SAVE_A.TXT", "SUCCESS") + "</html>");
        } catch (Exception ex) {
            HistoryDao.tryInsert("Alice", "SAVE_A.TXT", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_Alice().setVisible(true));
    }
}
