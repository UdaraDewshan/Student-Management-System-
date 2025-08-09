import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class ReportManagementHome extends JFrame {
    private JLabel lblTitle;
    private JButton btnStuRegReport;
    private JButton btnBatchReport;
    private JButton btnIndustryTraningEliReport;
    private JButton btnBack;

	private StudentColection studentColection;
	private BatchCollection batchCollection;
		

    ReportManagementHome(StudentColection studentColectionLocal,BatchCollection batchCollectionLocal) {
        this.studentColection = studentColectionLocal;
		this.batchCollection = batchCollectionLocal;

        setSize(800, 600);
        setTitle("Report Management Main Page");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Background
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

        lblTitle = new JLabel("Report Management");
        lblTitle.setFont(new Font("", Font.BOLD, 35));
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        lblTitle.setForeground(Color.YELLOW);
        backgroundPanel.add(lblTitle, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 20, 20));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        buttonPanel.setOpaque(false);

        btnStuRegReport = new JButton("Student Registration Report");
        btnStuRegReport.setFont(new Font("", Font.BOLD, 25));
        btnStuRegReport.setBackground(Color.BLACK);
        btnStuRegReport.setForeground(Color.WHITE);
        btnStuRegReport.setFocusPainted(false);
        btnStuRegReport.addActionListener(evt -> {
            new AllStudentReport(studentColection).setVisible(true);
        });
        buttonPanel.add(btnStuRegReport);

        btnBatchReport = new JButton("Batch-wise Student Report");
        btnBatchReport.setFont(new Font("", Font.BOLD, 25));
        btnBatchReport.setBackground(Color.BLACK);
        btnBatchReport.setForeground(Color.WHITE);
        btnBatchReport.setFocusPainted(false);
        btnBatchReport.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent evt) {
			new BatchStudentsReport(studentColection, batchCollection).setVisible(true);
			}
		});
        buttonPanel.add(btnBatchReport);

        btnIndustryTraningEliReport = new JButton("Industry Training Eligibility Report");
        btnIndustryTraningEliReport.setFont(new Font("", Font.BOLD, 25));
        btnIndustryTraningEliReport.setBackground(Color.BLACK);
        btnIndustryTraningEliReport.setForeground(Color.WHITE);
        btnIndustryTraningEliReport.setFocusPainted(false);
        btnIndustryTraningEliReport.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent evt) {
			new IndustryStudentReport(studentColection).setVisible(true);
			}
		});
        buttonPanel.add(btnIndustryTraningEliReport);

        btnBack = new JButton("Back To Home Page");
        btnBack.setFont(new Font("", Font.BOLD, 25));
        btnBack.setBackground(Color.BLACK);
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusPainted(false);
        btnBack.addActionListener(evt -> {
            new StudentManagementHome(studentColection, batchCollection).setVisible(true);
            dispose();
        });
        buttonPanel.add(btnBack);

        backgroundPanel.add(buttonPanel, BorderLayout.EAST);
    }
}
