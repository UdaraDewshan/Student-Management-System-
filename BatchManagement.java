import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

class BatchManagement extends JFrame{
    private JLabel lblTitle;
    private JButton btnAddBatch;
    private JButton btnUpdateBatch;
    private JButton btnViewBatch;
    private JButton btnBack;
    
    //---------------------------------------
    private StudentColection studentColection;
    private BatchCollection batchCollection;


    BatchManagement(StudentColection studentColectionLocal,BatchCollection batchCollectionLocal){
		this.studentColection = studentColectionLocal;
		this.batchCollection = batchCollectionLocal;
		
        setSize(800, 600);
        setTitle("Batch Management Main Page");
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

        lblTitle = new JLabel("Batch Management");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 25));
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        backgroundPanel.add(lblTitle, BorderLayout.NORTH);
        lblTitle.setForeground(Color.YELLOW);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 2, 20, 20));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
		
		//get full background in image  
		buttonPanel.setOpaque(false); 
		
        btnAddBatch = new JButton("Add Batch");
        btnAddBatch.setFont(new Font("", Font.BOLD, 25));
        btnAddBatch.setBackground(Color.BLACK);
        btnAddBatch.setForeground(Color.WHITE);
        btnAddBatch.setFocusPainted(false);
        btnAddBatch.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new AddBatch(studentColection,batchCollection).setVisible(true);
			}
		});
        buttonPanel.add(btnAddBatch);
        

        btnUpdateBatch = new JButton("Update Batch ");
        btnUpdateBatch.setFont(new Font("", Font.BOLD, 25));
        btnUpdateBatch.setBackground(Color.BLACK);
        btnUpdateBatch.setForeground(Color.WHITE);
        btnUpdateBatch.setFocusPainted(false);
        btnUpdateBatch.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new UpdateBatch(studentColection,batchCollection).setVisible(true);
			}
		});
        buttonPanel.add(btnUpdateBatch);
       

        btnViewBatch = new JButton("Veiw batch");
        btnViewBatch.setFont(new Font("", Font.BOLD, 25));
        btnViewBatch.setBackground(Color.BLACK);
        btnViewBatch.setForeground(Color.WHITE);
        btnViewBatch.setFocusPainted(false);
        btnViewBatch.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new ViewBatch(studentColection,batchCollection).setVisible(true); 
				dispose();
			}
		});   
        buttonPanel.add(btnViewBatch);
        
       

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
