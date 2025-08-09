import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

class AllStudentReport extends JFrame {
    private JLabel lblTitle;
    private JButton btnExit;

    private JTable tblStudentDetails;
    private DefaultTableModel dtm;

    private StudentColection studentColection;

    AllStudentReport(StudentColection studentColectionLocal) {
        this.studentColection = studentColectionLocal;

        setSize(800, 600);
        setTitle("All Student Report");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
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
		
        lblTitle = new JLabel("All Student Report");
        lblTitle.setFont(new Font("", Font.BOLD, 35));
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        lblTitle.setForeground(Color.YELLOW);
        add("North", lblTitle);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnExit = new JButton("Back");
        btnExit.setFont(new Font("", Font.BOLD, 20));
        buttonPanel.add(btnExit);
        add("South", buttonPanel);

        btnExit.addActionListener(e -> dispose());

        String[] columnsName = {"Id", "Name", "Nic", "PRF", "DBMS", "GPA"};
        dtm = new DefaultTableModel(columnsName, 0);
        tblStudentDetails = new JTable(dtm);
        JScrollPane tablePane = new JScrollPane(tblStudentDetails);
        add("Center", tablePane);

        reload();
        buttonPanel.setOpaque(false);
    }

    private void reload() {
        Student[] studentArray = studentColection.toStudentArray();
        dtm.setRowCount(0);
        for (Student s1 : studentArray) {
            Object[] rowData = {s1.getId(), s1.getName(), s1.getNic(), s1.getPrfMarks(), s1.getDbmsMarks(), s1.getGpa()};
            dtm.addRow(rowData);
        }
    }
}
