package week_05;

import java.awt.*;
import javax.swing.*;

public class frm_SHA extends javax.swing.JFrame {

    private JTextArea txt_plaintext;
    private JButton btn_sha;
    private JTextArea txt_sha1;
    private JTextArea txt_sha256;
    private JTextArea txt_sha512;
    private JLabel lbl_status;

    public frm_SHA() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("SHA Hash");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(10, 12));
        main.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JLabel lblTitle = new JLabel("HỌ HÀM BĂM SHA (SHA-1, SHA-256, SHA-512)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        main.add(lblTitle, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 5, 6, 5);
        gbc.anchor = GridBagConstraints.NORTHWEST;

        txt_plaintext = new JTextArea(2, 45);
        txt_plaintext.setLineWrap(true);
        addAreaRow(grid, gbc, 0, "Plaintext:", txt_plaintext, 60);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        btn_sha = new JButton("SHA Hash");
        btn_sha.setPreferredSize(new Dimension(130, 30));
        grid.add(btn_sha, gbc);

        txt_sha1 = createReadOnlyArea(1);
        addAreaRow(grid, gbc, 2, "SHA-1:", txt_sha1, 40);

        txt_sha256 = createReadOnlyArea(1);
        addAreaRow(grid, gbc, 3, "SHA-256:", txt_sha256, 40);

        txt_sha512 = createReadOnlyArea(2);
        addAreaRow(grid, gbc, 4, "SHA-512:", txt_sha512, 60);

        main.add(grid, BorderLayout.CENTER);

        lbl_status = new JLabel("Nhập văn bản rồi bấm SHA Hash.");
        lbl_status.setPreferredSize(new Dimension(520, 36));
        main.add(lbl_status, BorderLayout.SOUTH);

        btn_sha.addActionListener(this::btn_shaActionPerformed);

        setContentPane(main);
        pack();
    }

    private JTextArea createReadOnlyArea(int rows) {
        JTextArea area = new JTextArea(rows, 45);
        area.setLineWrap(true);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        return area;
    }

    private void addAreaRow(JPanel panel, GridBagConstraints gbc, int row, String label, JTextArea area, int height) {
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
        sp.setPreferredSize(new Dimension(520, height));
        panel.add(sp, gbc);
    }

    private void btn_shaActionPerformed(java.awt.event.ActionEvent evt) {
        String text = txt_plaintext.getText();
        try {
            txt_sha1.setText(SHAUtil.sha1(text));
            txt_sha256.setText(SHAUtil.sha256(text));
            txt_sha512.setText(SHAUtil.sha512(text));
            HistoryDao.tryInsertDigest("SHA-1", "TEXT", null, txt_sha1.getText());
            HistoryDao.tryInsertDigest("SHA-512", "TEXT", null, txt_sha512.getText());
            lbl_status.setText("<html>Độ dài: 40 / 64 / 128 ký tự HEX. "
                    + HistoryDao.tryInsertDigest("SHA-256", "TEXT", null, txt_sha256.getText()) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_SHA().setVisible(true));
    }
}
