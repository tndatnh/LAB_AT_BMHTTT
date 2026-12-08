package week_05;

import java.awt.*;
import javax.swing.*;

public class frm_MD5 extends javax.swing.JFrame {

    private JTextArea txt_plaintext;
    private JButton btn_md5;
    private JTextField txt_hash;
    private JLabel lbl_status;

    public frm_MD5() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("MD5 Hash");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(10, 12));
        main.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JLabel lblTitle = new JLabel("HÀM BĂM MD5");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        main.add(lblTitle, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 5, 6, 5);
        gbc.anchor = GridBagConstraints.NORTHWEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel lblPlain = new JLabel("Plaintext:");
        lblPlain.setPreferredSize(new Dimension(100, 22));
        grid.add(lblPlain, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        txt_plaintext = new JTextArea(3, 45);
        txt_plaintext.setLineWrap(true);
        JScrollPane sp = new JScrollPane(txt_plaintext);
        sp.setPreferredSize(new Dimension(520, 70));
        grid.add(sp, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        btn_md5 = new JButton("MD5 Hash");
        btn_md5.setPreferredSize(new Dimension(130, 30));
        btnPanel.add(btn_md5);
        btnPanel.add(Box.createHorizontalStrut(12));
        btnPanel.add(new JLabel("(kết quả: 128 bit = 32 ký tự HEX)"));
        grid.add(btnPanel, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        JLabel lblHash = new JLabel("MD5:");
        lblHash.setPreferredSize(new Dimension(100, 22));
        grid.add(lblHash, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txt_hash = new JTextField();
        txt_hash.setEditable(false);
        txt_hash.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txt_hash.setPreferredSize(new Dimension(520, 28));
        grid.add(txt_hash, gbc);

        main.add(grid, BorderLayout.CENTER);

        lbl_status = new JLabel("Nhập văn bản rồi bấm MD5 Hash.");
        lbl_status.setPreferredSize(new Dimension(520, 36));
        main.add(lbl_status, BorderLayout.SOUTH);

        btn_md5.addActionListener(this::btn_md5ActionPerformed);

        setContentPane(main);
        pack();
    }

    private void btn_md5ActionPerformed(java.awt.event.ActionEvent evt) {
        String text = txt_plaintext.getText();
        try {
            String hash = MD5Util.md5(text);
            txt_hash.setText(hash);
            lbl_status.setText("<html>Độ dài " + hash.length() + " ký tự HEX. "
                    + HistoryDao.tryInsertDigest("MD5", "TEXT", null, hash) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_MD5().setVisible(true));
    }
}
