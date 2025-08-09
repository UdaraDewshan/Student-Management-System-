import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

class StudentManagement extends JFrame {
    private JLabel lblTitle;
    private JButton btnAddStu;
    private JButton btnUpdateStu;
    private JButton btnViewStu;
    private JButton btnDelateStu;
    private JButton btnBackHomePage;
	
	
    private StudentColection studentColection;
    private BatchCollection batchCollection;
	
    StudentManagement(StudentColection studentColectionLocal,BatchCollection batchCollectionLocal) {
		this.studentColection = studentColectionLocal;
		this.batchCollection = batchCollectionLocal;
		
        setSize(800, 600);
        setTitle("Student Management Main Page");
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

        
        setLayout(new BorderLayout());

        lblTitle = new JLabel("Student Management System");
        lblTitle.setFont(new Font("", Font.BOLD, 35));
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        lblTitle.setForeground(Color.YELLOW);
        add(lblTitle, BorderLayout.NORTH);
        

        JPanel buttonPanel = new JPanel(new GridLayout(5, 2, 20, 20));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        btnAddStu = new JButton("Add Student");
        btnAddStu.setFont(new Font("", Font.BOLD, 25));
        btnAddStu.setBackground(Color.BLACK);
        btnAddStu.setForeground(Color.WHITE);
        btnAddStu.setFocusPainted(false);
        btnAddStu.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent evt) {
			new AddStu(studentColection,batchCollection).setVisible(true);
			dispose();
			}
		});
        buttonPanel.add(btnAddStu);
        

        btnUpdateStu = new JButton("Update Student");
        btnUpdateStu.setFont(new Font("", Font.BOLD, 25));
        btnUpdateStu.setBackground(Color.BLACK);
        btnUpdateStu.setForeground(Color.WHITE);
        btnUpdateStu.setFocusPainted(false);
        btnUpdateStu.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new UpdateStu(studentColection,batchCollection).setVisible(true);
			}
		});
        buttonPanel.add(btnUpdateStu);
       

        btnViewStu = new JButton("View Student");
        btnViewStu.setFont(new Font("", Font.BOLD, 25));
        btnViewStu.setBackground(Color.BLACK);
        btnViewStu.setForeground(Color.WHITE);
        btnViewStu.setFocusPainted(false);
        btnViewStu.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new ViewStu(studentColection,batchCollection).setVisible(true);
			}
		});
        buttonPanel.add(btnViewStu);
       

        btnDelateStu = new JButton("Delate Student");
        btnDelateStu.setFont(new Font("", Font.BOLD, 25));
        btnDelateStu.setBackground(Color.BLACK);
        btnDelateStu.setForeground(Color.WHITE);
		btnDelateStu.setFocusPainted(false);
		btnDelateStu.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new DeleateStudent(studentColection,batchCollection).setVisible(true);
			}
		});
        buttonPanel.add(btnDelateStu);
        
        btnBackHomePage = new JButton("Back To Home Page");
        btnBackHomePage.setFont(new Font("", Font.BOLD, 25));
        btnBackHomePage.setBackground(Color.BLACK);
        btnBackHomePage.setForeground(Color.WHITE);
        btnBackHomePage.setFocusPainted(false);
        btnBackHomePage.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new StudentManagementHome(studentColection,batchCollection).setVisible(true);
			}
		});
        buttonPanel.add(btnBackHomePage);

        backgroundPanel.add(buttonPanel, BorderLayout.EAST);
        buttonPanel.setOpaque(false); 
    }

}
