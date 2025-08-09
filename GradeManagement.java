import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

class GradeManagement extends JFrame{
    private JLabel lblTitle;
    private JButton btnPrf;
    private JButton btnDbms;
    private JButton btnBack;
    
    private StudentColection studentColection;
    private BatchCollection batchCollection;

    GradeManagement(StudentColection studentColectionLocal,BatchCollection batchCollectionLocal){
        this.studentColection = studentColectionLocal;
		this.batchCollection = batchCollectionLocal;
    
        setSize(800, 600);
        setTitle("Grade Management Main Page");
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
        
        
        setLayout(new BorderLayout());

        lblTitle = new JLabel("Grade Management");
        lblTitle.setFont(new Font("", Font.BOLD, 35));
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        backgroundPanel.add(lblTitle, BorderLayout.NORTH);
        lblTitle.setForeground(Color.YELLOW);

        JPanel buttonPanel = new JPanel(new GridLayout(5, 2, 20, 20));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
		
		//get full background in image  
		buttonPanel.setOpaque(false); 
		
        btnPrf = new JButton("PRF Marks Update");
        btnPrf.setFont(new Font("", Font.BOLD, 25));
        btnPrf.setBackground(Color.BLACK);
        btnPrf.setForeground(Color.WHITE);
        btnPrf.setFocusPainted(false);
        btnPrf.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new PrfMarksUpdate(studentColection,batchCollection).setVisible(true);
			}
		});
        buttonPanel.add(btnPrf);
        

        btnDbms = new JButton("DBMS Marks Update");
        btnDbms.setFont(new Font("", Font.BOLD, 25));
        btnDbms.setBackground(Color.BLACK);
        btnDbms.setForeground(Color.WHITE);
        btnDbms.setFocusPainted(false);
        btnDbms.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new DbmsMarksUpdate(studentColection,batchCollection).setVisible(true);
			}
		});
        buttonPanel.add(btnDbms);
       
		btnBack = new JButton("Back To Home Page");
        btnBack.setFont(new Font("", Font.BOLD, 25));
        btnBack.setBackground(Color.BLACK);
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusPainted(false);
        btnBack.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new StudentManagementHome(studentColection,batchCollection).setVisible(true);
			}
		});
        buttonPanel.add(btnBack);

        backgroundPanel.add(buttonPanel, BorderLayout.EAST);
    }
}

