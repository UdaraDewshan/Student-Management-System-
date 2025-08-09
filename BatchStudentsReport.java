import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

class BatchStudentsReport extends JFrame {
    private JLabel lblTitle;
    private JComboBox<Integer> cmbBatch;
    private JTable tblStudentDetails;
    private DefaultTableModel dtm;
    private JButton btnExit;

    private StudentColection studentColection;
    private BatchCollection batchCollection;

    BatchStudentsReport(StudentColection studentColectionLocal,BatchCollection batchCollectionLocal) {
        this.studentColection = studentColectionLocal;
		this.batchCollection = batchCollectionLocal;


        setTitle("Batch-wise Student Report");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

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

        lblTitle = new JLabel("Batch-wise Student Report", JLabel.CENTER);
        lblTitle.setFont(new Font("", Font.BOLD, 30));
        lblTitle.setForeground(Color.YELLOW);
        backgroundPanel.add(lblTitle, BorderLayout.NORTH);

        //dropdown
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setOpaque(false);
        topPanel.add(new JLabel("Select Batch:"));
        topPanel.setForeground(Color.YELLOW);
        cmbBatch = new JComboBox<>();
        loadBatchNumbers();
        topPanel.add(cmbBatch);
        backgroundPanel.add(topPanel, BorderLayout.WEST);


        String[] columns = {"Id", "Name", "Nic", "PRF", "DBMS", "GPA"};
        dtm = new DefaultTableModel(columns, 0);
        tblStudentDetails = new JTable(dtm);
        JScrollPane scrollPane = new JScrollPane(tblStudentDetails);
        backgroundPanel.add(scrollPane, BorderLayout.CENTER);


        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnExit = new JButton("Back");
        btnExit.setFont(new Font("", Font.BOLD, 18));
        btnExit.addActionListener(e -> dispose());
        bottomPanel.add(btnExit);
        bottomPanel.setOpaque(false);
        backgroundPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        cmbBatch.addActionListener(e -> reload());

        reload();
    }

    private void loadBatchNumbers() {
        cmbBatch.removeAllItems();
        for (Batch b : batchCollection.toBatchArray()) {
            cmbBatch.addItem(b.getBatchNo());
        }
    }

    private void reload() {
        dtm.setRowCount(0);
        Integer selectedBatch = (Integer) cmbBatch.getSelectedItem();
        if (selectedBatch == null) return;

        Student[] students = studentColection.toStudentArray();
        for (Student s : students) {
            String sid = s.getId();
            if (sid.length() >= 5) {
                String batchStr = sid.substring(4, 7);
                try {
                    int batchNum = Integer.parseInt(batchStr);
                    if (batchNum == selectedBatch) {
                        Object[] row = {s.getId(), s.getName(), s.getNic(), s.getPrfMarks(), s.getDbmsMarks(), s.getGpa()};
                        dtm.addRow(row);
                    }
                } catch (NumberFormatException ex) {
                }
            }
        }
    }
}
