// ---------- UpdateBatch.java ----------

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class UpdateBatch extends JFrame {
    private JLabel lbTitle, lblBatchNo, lblBatchCount;
    private JTextField txtBatchNo, txtBatchCount;
    private JCheckBox chkEnrollmentOpen, chkEnrollmentClose;
    private JButton btnSearch, btnBack, btnUpdate, btnClear;

    private StudentColection studentColection;
    private BatchCollection batchCollection;

    public UpdateBatch(StudentColection studentColectionLocal, BatchCollection batchCollectionLocal) {
        this.studentColection = studentColectionLocal;
        this.batchCollection = batchCollectionLocal;

        setTitle("Update Batch Form");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        ImageIcon backgroundIcon = new ImageIcon("D:/All curseworks/swing aplication/bg1_(3).jpg");
        Image backgroundImage = backgroundIcon.getImage();

        JPanel backgroundPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setLayout(new BorderLayout());
        setContentPane(backgroundPanel);

        lbTitle = new JLabel("Update Batch");
        lbTitle.setFont(new Font("Arial", Font.BOLD, 35));
        lbTitle.setHorizontalAlignment(JLabel.CENTER);
        lbTitle.setForeground(Color.YELLOW);
        backgroundPanel.add(lbTitle, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 50, 50));

        btnSearch = new JButton("Search");
        btnSearch.setFont(new Font("Arial", Font.BOLD, 25));
        btnSearch.addActionListener(e -> {
            int batch = Integer.parseInt(txtBatchNo.getText());
            if (batchCollection.indexOf(batch) != -1) {
                Batch b1 = batchCollection.searchBatch(batch);
                txtBatchCount.setText(String.valueOf(b1.getCount()));
                chkEnrollmentOpen.setSelected(b1.isEnrollmentOpen());
                chkEnrollmentClose.setSelected(!b1.isEnrollmentOpen());
                btnUpdate.setEnabled(true);
                btnSearch.setEnabled(false);
            } else {
                JOptionPane.showMessageDialog(null, "Batch number not found!");
                txtBatchNo.setText("");
                txtBatchCount.setEditable(false);
            }
            txtBatchCount.setEditable(true);
        });
        buttonPanel.add(btnSearch);

        btnUpdate = new JButton("Update");
        btnUpdate.setFont(new Font("Arial", Font.BOLD, 25));
        btnUpdate.addActionListener(e -> {
            txtBatchNo.setEditable(false);
            int batchNo = Integer.parseInt(txtBatchNo.getText());
            int batchCount = Integer.parseInt(txtBatchCount.getText());
            boolean status = chkEnrollmentOpen.isSelected();

            Batch b1 = new Batch(batchNo, batchCount, status);
            if (batchCollection.updateBatch(b1)) {
                JOptionPane.showMessageDialog(null, "Batch Successfully Updated!");
                btnUpdate.setEnabled(false);
                btnSearch.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(null, "Attempt Failed!");
            }

            txtBatchNo.setEditable(true);
            txtBatchCount.setEditable(false);
            txtBatchNo.setText("");
            txtBatchCount.setText("");
        });
        buttonPanel.add(btnUpdate);

        btnClear = new JButton("Clear");
        btnClear.setFont(new Font("Arial", Font.BOLD, 25));
        btnClear.addActionListener(e -> clearTextField());
        buttonPanel.add(btnClear);

        btnBack = new JButton("Back");
        btnBack.setFont(new Font("Arial", Font.BOLD, 25));
        btnBack.addActionListener(e -> {
            new BatchManagement(studentColection, batchCollection).setVisible(true);
            dispose();
        });
        buttonPanel.add(btnBack);
        backgroundPanel.add(buttonPanel, BorderLayout.SOUTH);

        JPanel centerPanel = new JPanel(new GridLayout(1, 2));
        centerPanel.setOpaque(false);

        JPanel labelPanel = new JPanel(new GridLayout(3, 1, 10, 15));
        labelPanel.setOpaque(false);
        labelPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 20));

        lblBatchNo = new JLabel("Enter Batch No and Search");
        lblBatchNo.setFont(new Font("Arial", Font.BOLD, 18));
        lblBatchNo.setForeground(Color.WHITE);
        labelPanel.add(lblBatchNo);

        lblBatchCount = new JLabel("Batch Count");
        lblBatchCount.setFont(new Font("Arial", Font.BOLD, 18));
        lblBatchCount.setForeground(Color.WHITE);
        labelPanel.add(lblBatchCount);

        JPanel checkboxPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        checkboxPanel.setOpaque(false);
        chkEnrollmentOpen = new JCheckBox("Enrollment Open");
        chkEnrollmentClose = new JCheckBox("Enrollment Close");
        checkboxPanel.add(chkEnrollmentOpen);
        checkboxPanel.add(chkEnrollmentClose);
        labelPanel.add(checkboxPanel);

        JPanel textPanel = new JPanel(new GridLayout(3, 1, 30, 25));
        textPanel.setOpaque(false);
        textPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        txtBatchNo = new JTextField(10);
        txtBatchNo.setFont(new Font("Arial", Font.PLAIN, 18));
        txtBatchNo.setBorder(BorderFactory.createLineBorder(Color.BLUE, 3));
        textPanel.add(txtBatchNo);

        txtBatchCount = new JTextField(10);
        txtBatchCount.setFont(new Font("Arial", Font.PLAIN, 18));
        txtBatchCount.setBorder(BorderFactory.createLineBorder(Color.BLUE, 3));
        textPanel.add(txtBatchCount);

        centerPanel.add(labelPanel);
        centerPanel.add(textPanel);
        backgroundPanel.add(centerPanel, BorderLayout.CENTER);

        chkEnrollmentOpen.addActionListener(e -> {
            if (chkEnrollmentOpen.isSelected()) chkEnrollmentClose.setSelected(false);
        });

        chkEnrollmentClose.addActionListener(e -> {
            if (chkEnrollmentClose.isSelected()) chkEnrollmentOpen.setSelected(false);
        });
    }

    private void clearTextField() {
        txtBatchNo.setText("");
        txtBatchCount.setText("");
        chkEnrollmentOpen.setSelected(false);
        chkEnrollmentClose.setSelected(false);
    }
}
