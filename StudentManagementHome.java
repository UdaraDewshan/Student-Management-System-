import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

class StudentManagementHome extends JFrame{
    private JLabel lblTitle;
    private JButton btnStuMgt;
    private JButton btnBatchMgt;
    private JButton btnGradeMgt;
    private JButton btnReportMgt;
    
	
    private StudentColection studentColection;
	private BatchCollection batchCollection;
	
    StudentManagementHome(StudentColection studentColectionLocal,BatchCollection batchCollectionLocal){
		this.studentColection = studentColectionLocal;
		this.batchCollection = batchCollectionLocal;
        setSize(800, 600);
        setTitle("Student Management Main Page");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
		
		//---------------------------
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
		//----------------------------
	

        lblTitle = new JLabel("Student Management System");
        lblTitle.setFont(new Font("", Font.BOLD, 35));
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        backgroundPanel.add(lblTitle, BorderLayout.NORTH);
        lblTitle.setForeground(Color.YELLOW);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 2, 20, 20));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
		
		//get full background in image  
		buttonPanel.setOpaque(false); 
		
        btnStuMgt = new JButton("Student Management");
        btnStuMgt.setFont(new Font("", Font.BOLD, 25));
        btnStuMgt.setBackground(Color.BLACK);
        btnStuMgt.setForeground(Color.WHITE);
        btnStuMgt.setFocusPainted(false);
        btnStuMgt.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new StudentManagement(studentColection,batchCollection).setVisible(true);
			}
		});
        buttonPanel.add(btnStuMgt);
        

        btnBatchMgt = new JButton("Batch Management");
        btnBatchMgt.setFont(new Font("", Font.BOLD, 25));
        btnBatchMgt.setBackground(Color.BLACK);
        btnBatchMgt.setForeground(Color.WHITE);
        btnBatchMgt.setFocusPainted(false);
        btnBatchMgt.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new BatchManagement(studentColection,batchCollection).setVisible(true);
			}
		});
        buttonPanel.add(btnBatchMgt);
       
		
        btnGradeMgt = new JButton("Grade Management");
        btnGradeMgt.setFont(new Font("", Font.BOLD, 25));
        btnGradeMgt.setBackground(Color.BLACK);
        btnGradeMgt.setForeground(Color.WHITE);
        btnGradeMgt.setFocusPainted(false);
        btnGradeMgt.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new GradeManagement(studentColection,batchCollection).setVisible(true);
			}
		});
        buttonPanel.add(btnGradeMgt);
        
  

        btnReportMgt = new JButton("Reports Management");
        btnReportMgt.setFont(new Font("", Font.BOLD, 25));
        btnReportMgt.setBackground(Color.BLACK);
        btnReportMgt.setForeground(Color.WHITE);
		btnReportMgt.setFocusPainted(false);
		btnReportMgt.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new ReportManagementHome(studentColection,batchCollection).setVisible(true);
			}
		});
        buttonPanel.add(btnReportMgt);

        backgroundPanel.add(buttonPanel, BorderLayout.EAST);
    }
    
    public static void main(String[] args) {
		StudentColection stOb=new StudentColection();
		BatchCollection bc0b=new BatchCollection();
		
		new StudentManagementHome(stOb,bc0b).setVisible(true);
		
    }
}
