import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

class AddStu extends JFrame {
    private JLabel lblTitle;
    private JButton btnAdd, btnCancel, btnClear;
    private JLabel lblId, lblBatchNo, lblName, lblNic, lblLetureMode;
    private JTextField txtId, txtBatchNo, txtName, txtNic, txtLecturerMode;

    private StudentColection studentColection;
    private BatchCollection batchCollection;

    AddStu(StudentColection studentColectionLocal, BatchCollection batchCollectionLocal) {
        this.studentColection = studentColectionLocal;
        this.batchCollection = batchCollectionLocal;

        setTitle("Add Student Form");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Background image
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

        // Title
        lblTitle = new JLabel("Add Student Form");
        lblTitle.setFont(new Font("", Font.BOLD, 35));
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        lblTitle.setForeground(Color.YELLOW);
        backgroundPanel.add(lblTitle, BorderLayout.NORTH);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 50, 50));

        btnAdd = new JButton("Add Student");
        btnAdd.setFont(new Font("", Font.BOLD, 25));
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                String batchStr = txtBatchNo.getText().trim();
                String nic = txtNic.getText().trim();
                String name = txtName.getText().trim();
                String lecturerMode = txtLecturerMode.getText().trim();

                if (batchStr.isEmpty() || nic.isEmpty() || name.isEmpty() || lecturerMode.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill all fields!");
                    return;
                }

                if (!batchStr.matches("\\d+")) {
                    JOptionPane.showMessageDialog(null, "Batch No must be a number.");
                    txtBatchNo.setText("");
                    return;
                }

                int batchNo = Integer.parseInt(batchStr);

                if (batchCollection.indexOf(batchNo) == -1 || !batchCollection.searchBatch(batchNo).getStatus()) {
                    JOptionPane.showMessageDialog(null, "Invalid or inactive Batch No.");
                    txtBatchNo.setText("");
                    return;
                }

                if (studentColection.indexOfNic(nic) != -1) {
                    JOptionPane.showMessageDialog(null, "This NIC is already used.");
                    txtNic.setText("");
                    return;
                }

                String id = generateId(lecturerMode, batchNo);
                Student student = new Student(id, nic, name, batchNo);
                studentColection.addStudent(student);
                txtId.setText(id);

                JOptionPane.showMessageDialog(null, name + " Successfully Added!");
            }
        });
        buttonPanel.add(btnAdd);

        btnCancel = new JButton("Back");
        btnCancel.setFont(new Font("", Font.BOLD, 25));
        btnCancel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                new StudentManagement(studentColection, batchCollection).setVisible(true);
                dispose();
            }
        });
        buttonPanel.add(btnCancel);

        btnClear = new JButton("Clear");
        btnClear.setFont(new Font("", Font.BOLD, 25));
        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                clearTextField();
            }
        });
        buttonPanel.add(btnClear);

        backgroundPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Center Panel
        JPanel centerPanel = new JPanel(new GridLayout(1, 2));
        centerPanel.setOpaque(false);

        JPanel labelPanel = new JPanel(new GridLayout(5, 1, 10, 15));
        labelPanel.setOpaque(false);
        labelPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 20));

        lblId = new JLabel("Student ID");
        lblId.setFont(new Font("", Font.BOLD, 18));
        lblId.setForeground(Color.WHITE);
        labelPanel.add(lblId);

        lblBatchNo = new JLabel("Batch No");
        lblBatchNo.setFont(new Font("", Font.BOLD, 18));
        lblBatchNo.setForeground(Color.WHITE);
        labelPanel.add(lblBatchNo);

        lblNic = new JLabel("NIC No");
        lblNic.setFont(new Font("", Font.BOLD, 18));
        lblNic.setForeground(Color.WHITE);
        labelPanel.add(lblNic);

        lblName = new JLabel("Student Name");
        lblName.setFont(new Font("", Font.BOLD, 18));
        lblName.setForeground(Color.WHITE);
        labelPanel.add(lblName);

        lblLetureMode = new JLabel("Lecture Mode");
        lblLetureMode.setFont(new Font("", Font.BOLD, 18));
        lblLetureMode.setForeground(Color.WHITE);
        labelPanel.add(lblLetureMode);

        JPanel textPanel = new JPanel(new GridLayout(5, 1, 10, 25));
        textPanel.setOpaque(false);
        textPanel.setBorder(BorderFactory.createEmptyBorder(50, 20, 50, 50));

        txtId = new JTextField(10);
        txtId.setFont(new Font("", Font.PLAIN, 18));
        txtId.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
        txtId.setEditable(false);
        textPanel.add(txtId);

        txtBatchNo = new JTextField(10);
        txtBatchNo.setFont(new Font("", Font.PLAIN, 18));
        txtBatchNo.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
        textPanel.add(txtBatchNo);

        txtNic = new JTextField(12);
        txtNic.setFont(new Font("", Font.PLAIN, 18));
        txtNic.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
        textPanel.add(txtNic);

        txtName = new JTextField(10);
        txtName.setFont(new Font("", Font.PLAIN, 18));
        txtName.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
        textPanel.add(txtName);

        txtLecturerMode = new JTextField(10);
        txtLecturerMode.setFont(new Font("", Font.PLAIN, 18));
        txtLecturerMode.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
        textPanel.add(txtLecturerMode);

        centerPanel.add(labelPanel);
        centerPanel.add(textPanel);
        backgroundPanel.add(centerPanel, BorderLayout.CENTER);
    }

    private String generateId(String mode, int batchNo) {
        Student[] studentArray = studentColection.toStudentArray();
        int lastIdNum = (studentArray.length == 0) ? 0 : Integer.parseInt(studentArray[studentArray.length - 1].getId().substring(7));
        String prefix = mode.equalsIgnoreCase("online") ? "OR24" : "PR24";
        return String.format("%s%d%03d", prefix, batchNo, lastIdNum + 1);
    }

    private void clearTextField() {
        txtBatchNo.setText("");
        txtNic.setText("");
        txtName.setText("");
        txtLecturerMode.setText("");
        txtId.setText("");
    }
}
