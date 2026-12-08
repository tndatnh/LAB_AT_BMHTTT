package week_05;

import java.awt.*;
import java.security.cert.X509Certificate;
import javax.swing.*;

public class frm_SSL extends javax.swing.JFrame {

    private X509Certificate certificate; // chứng chỉ vừa tạo

    private JTextField txt_cn;
    private JTextField txt_o;
    private JTextField txt_ou;
    private JTextField txt_l;
    private JTextField txt_st;
    private JTextField txt_c;
    private JButton btn_generate;
    private JButton btn_save;
    private JTextArea txt_info;
    private JTextArea txt_certificate;
    private JLabel lbl_status;

    public frm_SSL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("X.509 Certificate");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(10, 12));
        main.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JLabel lblTitle = new JLabel("CHỨNG CHỈ X.509 TỰ KÝ (RSA 2048 + SHA256withRSA)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        main.add(lblTitle, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.NORTHWEST;

        txt_cn = new JTextField("lab5.local");
        txt_cn.setPreferredSize(new Dimension(200, 28));
        txt_o = new JTextField("Truong Dai hoc");
        txt_o.setPreferredSize(new Dimension(230, 28));
        txt_ou = new JTextField("Khoa CNTT");
        txt_ou.setPreferredSize(new Dimension(200, 28));
        txt_l = new JTextField("Ho Chi Minh");
        txt_l.setPreferredSize(new Dimension(230, 28));
        txt_st = new JTextField("Ho Chi Minh");
        txt_st.setPreferredSize(new Dimension(200, 28));
        txt_c = new JTextField("VN");
        txt_c.setPreferredSize(new Dimension(60, 28));

        addPairRow(grid, gbc, 0, "CN (tên miền):", txt_cn, "O (tổ chức):", txt_o);
        addPairRow(grid, gbc, 1, "OU (đơn vị):", txt_ou, "L (thành phố):", txt_l);
        addPairRow(grid, gbc, 2, "ST (tỉnh):", txt_st, "C (quốc gia):", txt_c);

        // Row 3: Buttons
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.NONE;
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_generate = new JButton("Generate Certificate");
        btn_generate.setPreferredSize(new Dimension(180, 30));
        btn_save = new JButton("Save Certificate");
        btn_save.setPreferredSize(new Dimension(160, 30));
        btnPanel.add(btn_generate);
        btnPanel.add(btn_save);
        grid.add(btnPanel, gbc);

        // Row 4: Thông tin
        txt_info = new JTextArea(6, 50);
        txt_info.setLineWrap(true);
        txt_info.setEditable(false);
        txt_info.setFont(new Font("Monospaced", Font.PLAIN, 12));
        addFullAreaRow(grid, gbc, 4, "Thông tin:", txt_info, 110);

        // Row 5: PEM
        txt_certificate = new JTextArea(8, 50);
        txt_certificate.setLineWrap(false);
        txt_certificate.setEditable(false);
        txt_certificate.setFont(new Font("Monospaced", Font.PLAIN, 12));
        addFullAreaRow(grid, gbc, 5, "PEM:", txt_certificate, 150);

        main.add(grid, BorderLayout.CENTER);

        lbl_status = new JLabel("Nhập thông tin rồi bấm Generate Certificate.");
        lbl_status.setPreferredSize(new Dimension(540, 36));
        main.add(lbl_status, BorderLayout.SOUTH);

        btn_generate.addActionListener(this::btn_generateActionPerformed);
        btn_save.addActionListener(this::btn_saveActionPerformed);

        setContentPane(main);
        pack();
    }

    private void addPairRow(JPanel panel, GridBagConstraints gbc, int row,
            String l1, JTextField f1, String l2, JTextField f2) {
        gbc.gridwidth = 1;
        gbc.gridy = row;
        gbc.fill = GridBagConstraints.NONE;

        gbc.gridx = 0;
        gbc.weightx = 0;
        JLabel lbl1 = new JLabel(l1);
        lbl1.setPreferredSize(new Dimension(100, 22));
        panel.add(lbl1, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.5;
        panel.add(f1, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0;
        JLabel lbl2 = new JLabel(l2);
        lbl2.setPreferredSize(new Dimension(90, 22));
        panel.add(lbl2, gbc);

        gbc.gridx = 3;
        gbc.weightx = 0.5;
        panel.add(f2, gbc);
    }

    private void addFullAreaRow(JPanel panel, GridBagConstraints gbc, int row,
            String label, JTextArea area, int height) {
        gbc.gridy = row;
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        JLabel lbl = new JLabel(label);
        lbl.setPreferredSize(new Dimension(100, 22));
        panel.add(lbl, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        JScrollPane sp = new JScrollPane(area);
        sp.setPreferredSize(new Dimension(540, height));
        panel.add(sp, gbc);
    }

    private void btn_generateActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            certificate = SSLUtil.generate(txt_cn.getText(), txt_o.getText(), txt_ou.getText(),
                    txt_l.getText(), txt_st.getText(), txt_c.getText());
            txt_info.setText(SSLUtil.describe(certificate));
            txt_info.setCaretPosition(0);
            txt_certificate.setText(SSLUtil.toPem(certificate));
            txt_certificate.setCaretPosition(0);
            lbl_status.setText("<html>Đã tạo chứng chỉ. " + HistoryDao.tryInsertCertificate(certificate) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không tạo được chứng chỉ: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        if (certificate == null) {
            JOptionPane.showMessageDialog(this, "Hãy Generate Certificate trước.");
            return;
        }
        String path = FileTextIO.saveString(this, txt_certificate.getText(), "lab5_certificate.pem.txt");
        if (path != null) {
            lbl_status.setText("<html>Đã lưu chứng chỉ PEM: " + path + "</html>");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_SSL().setVisible(true));
    }
}
