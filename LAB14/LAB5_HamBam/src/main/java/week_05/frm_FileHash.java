package week_05;

import java.awt.*;
import java.nio.file.Path;
import javax.swing.*;

public class frm_FileHash extends javax.swing.JFrame {

    private JTextField txt_path;
    private JButton btn_choose;
    private JButton btn_hash;
    private JButton btn_save;
    private JButton btn_verify;
    private JTextField txt_hash;
    private JLabel lbl_result;
    private JLabel lbl_status;

    public frm_FileHash() {
        initComponents();
        setLocationRelativeTo(null);
    }

    /** Tệp đang chọn; báo lỗi nếu ô đường dẫn trống. */
    private Path selectedFile() {
        if (txt_path.getText().isBlank()) {
            throw new IllegalStateException("Hãy bấm Choose File để chọn tệp.");
        }
        return Path.of(txt_path.getText().trim());
    }

    private void initComponents() {
        setTitle("File Hash - SHA-256");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(10, 12));
        main.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JLabel lblTitle = new JLabel("KIỂM TRA TÍNH TOÀN VẸN TỆP (SHA-256)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        main.add(lblTitle, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 5, 6, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Row 0: Tệp + Choose File
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel lblPath = new JLabel("Tệp:");
        lblPath.setPreferredSize(new Dimension(100, 22));
        grid.add(lblPath, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JPanel pathPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        txt_path = new JTextField();
        txt_path.setPreferredSize(new Dimension(400, 28));
        btn_choose = new JButton("Choose File");
        btn_choose.setPreferredSize(new Dimension(110, 30));
        pathPanel.add(txt_path);
        pathPanel.add(btn_choose);
        grid.add(pathPanel, gbc);

        // Row 1: Buttons
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btn_hash = new JButton("File Hash");
        btn_hash.setPreferredSize(new Dimension(110, 30));
        btn_save = new JButton("Save Hash");
        btn_save.setPreferredSize(new Dimension(110, 30));
        btn_verify = new JButton("Verify Hash");
        btn_verify.setPreferredSize(new Dimension(120, 30));
        btnPanel.add(btn_hash);
        btnPanel.add(btn_save);
        btnPanel.add(btn_verify);
        grid.add(btnPanel, gbc);

        // Row 2: SHA-256
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        JLabel lblHash = new JLabel("SHA-256:");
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

        // Row 3: Kết quả
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        JLabel lblResLabel = new JLabel("Kết quả:");
        lblResLabel.setPreferredSize(new Dimension(100, 22));
        grid.add(lblResLabel, gbc);

        gbc.gridx = 1;
        lbl_result = new JLabel("");
        lbl_result.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lbl_result.setPreferredSize(new Dimension(300, 41));
        grid.add(lbl_result, gbc);

        main.add(grid, BorderLayout.CENTER);

        lbl_status = new JLabel("Bấm Choose File để chọn tệp.");
        lbl_status.setPreferredSize(new Dimension(520, 36));
        main.add(lbl_status, BorderLayout.SOUTH);

        btn_choose.addActionListener(this::btn_chooseActionPerformed);
        btn_hash.addActionListener(this::btn_hashActionPerformed);
        btn_save.addActionListener(this::btn_saveActionPerformed);
        btn_verify.addActionListener(this::btn_verifyActionPerformed);

        setContentPane(main);
        pack();
    }

    private void btn_chooseActionPerformed(java.awt.event.ActionEvent evt) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            txt_path.setText(chooser.getSelectedFile().getAbsolutePath());
            txt_hash.setText("");
            lbl_result.setText("");
        }
    }

    private void btn_hashActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Path file = selectedFile();
            String hash = FileHashUtil.sha256(file);
            txt_hash.setText(hash);
            lbl_status.setText("<html>Đã băm tệp " + file.getFileName() + ". "
                    + HistoryDao.tryInsertDigest("SHA-256", "FILE", file.getFileName().toString(), hash) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Path side = FileHashUtil.saveHash(selectedFile());
            lbl_status.setText("<html>Đã lưu " + side + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            boolean ok = FileHashUtil.verify(selectedFile());
            lbl_result.setText(ok ? "MATCH" : "MISMATCH");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
            lbl_status.setText(ok ? "Tệp KHÔNG bị thay đổi so với lúc Save Hash." : "Tệp ĐÃ BỊ THAY ĐỔI so với lúc Save Hash!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_FileHash().setVisible(true));
    }
}
