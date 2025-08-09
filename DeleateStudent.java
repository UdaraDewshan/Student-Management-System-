import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

class DeleateStudent extends JFrame {
    private JLabel lblTitle;
    private JButton btnView, btnBack, btnDelete;
    private JLabel lblId;    
    private JLabel lblNic;
    private JLabel lblName;    
    private JLabel lblPrfMarks;
    private JLabel lblDbmsMarks;
    private JLabel lblGpa;
    
    private JTextField txtId;    
    private JTextField txtNic;
    private JTextField txtName;   
    private JTextField txtPrfMarks;
    private JTextField txtDbmsMarks;
    private JTextField txtGpa;
	
	private StudentColection studentColection;
    private BatchCollection batchCollection;
    
    DeleateStudent(StudentColection studentColectionLocal,BatchCollection batchCollectionLocal){
		
		this.studentColection = studentColectionLocal;
		this.batchCollection = batchCollectionLocal;
		
        setTitle("Delete Student Form");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

		//-------------------------------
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


        lblTitle = new JLabel("Delete Student");
        lblTitle.setFont(new Font("", Font.BOLD, 35));
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        lblTitle.setForeground(Color.YELLOW);
        backgroundPanel.add(lblTitle, BorderLayout.NORTH);

   
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 50, 50));

        btnView = new JButton("Search");
        btnView.setFont(new Font("", Font.BOLD, 25));
        btnView.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String id=txtId.getText();
				
				if(studentColection.indexOf(id)!=-1){
					Student student=studentColection.searchStudent(id);
					
					txtId.setEditable(false);
					txtNic.setText(student.getNic());
					txtName.setText(student.getName());
					txtPrfMarks.setText(String.valueOf(student.getPrfMarks()));
					txtDbmsMarks.setText(String.valueOf(student.getDbmsMarks()));
					txtGpa.setText(String.valueOf(student.getGpa()));
					
					btnDelete.setEnabled(true);
					
				}else{
					JOptionPane.showMessageDialog(null,id+" Registration Number not found!");
					txtId.setText("");
				}
			}
		});
        buttonPanel.add(btnView);

        btnDelete = new JButton("Delete");
        btnDelete.setFont(new Font("", Font.BOLD, 25));
        btnDelete.setEnabled(false);
        btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String id=txtId.getText();
				if(studentColection.deleteStudent(id)){
					JOptionPane.showMessageDialog(null,"Successfully Deleted!");
					clearTextField();
					txtId.setEditable(true);
					btnDelete.setEnabled(false);
					
				}else{
					JOptionPane.showMessageDialog(null,"Attempt Failed!");
					txtId.setText("");
				}
			}
		});
        buttonPanel.add(btnDelete);
        
        btnBack = new JButton("Back");
        btnBack.setFont(new Font("", Font.BOLD, 25));
        btnBack.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new StudentManagement(studentColection,batchCollection).setVisible(true);
				dispose();
			}
		});
        buttonPanel.add(btnBack);

        backgroundPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Center panel
        JPanel centerPanel = new JPanel(new GridLayout(1, 2));
        centerPanel.setOpaque(false);
		
        // Labels panel
        JPanel labelPanel = new JPanel(new GridLayout(6, 1, 10, 15));
        labelPanel.setOpaque(false);
        labelPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 20));

     
		lblId = new JLabel("Enter Student RegNo And Search");
		lblId.setFont(new Font("", Font.BOLD, 18));
		lblId.setForeground(Color.WHITE);
		labelPanel.add(lblId);
		
		lblName = new JLabel("Name");
		lblName.setFont(new Font("", Font.BOLD, 18));
		lblName.setForeground(Color.WHITE);
		labelPanel.add(lblName);
		
		lblNic = new JLabel("NIC No");
		lblNic.setFont(new Font("", Font.BOLD, 18));
		lblNic.setForeground(Color.WHITE);
		labelPanel.add(lblNic);
		
		lblPrfMarks = new JLabel("PRF Marks");
		lblPrfMarks.setFont(new Font("", Font.BOLD, 18));
		lblPrfMarks.setForeground(Color.WHITE);
		labelPanel.add(lblPrfMarks);
		
		lblDbmsMarks = new JLabel("Dbms Marks");
		lblDbmsMarks.setFont(new Font("", Font.BOLD, 18));
		lblDbmsMarks.setForeground(Color.WHITE);
		labelPanel.add(lblDbmsMarks);
		
		lblGpa = new JLabel("GPA");
		lblGpa.setFont(new Font("", Font.BOLD, 18));
		lblGpa.setForeground(Color.WHITE);
		labelPanel.add(lblGpa);

        // Text fields panel
        JPanel textPanel = new JPanel(new GridLayout(6, 1, 10, 25));
        textPanel.setOpaque(false);
        textPanel.setBorder(BorderFactory.createEmptyBorder(50, 20, 50, 50));

        txtId = new JTextField(10);
        txtId.setFont(new Font("", Font.PLAIN, 18));
        txtId.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
        textPanel.add(txtId);
        
        txtName = new JTextField(10);
		txtName.setFont(new Font("", Font.PLAIN, 18));
		txtName.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
		textPanel.add(txtName);
        
        txtNic = new JTextField(12);
        txtNic.setFont(new Font("", Font.PLAIN, 18));
        txtNic.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
        textPanel.add(txtNic);
        
        txtPrfMarks = new JTextField(10);
        txtPrfMarks.setFont(new Font("", Font.PLAIN, 18));
        txtPrfMarks.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
        textPanel.add(txtPrfMarks);
        
        txtDbmsMarks = new JTextField(10);
        txtDbmsMarks.setFont(new Font("", Font.PLAIN, 18));
        txtDbmsMarks.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
		textPanel.add(txtDbmsMarks);
		
		txtGpa = new JTextField(10);
        txtGpa.setFont(new Font("", Font.PLAIN, 18));
        txtGpa.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
		textPanel.add(txtGpa);

        centerPanel.add(labelPanel);
        centerPanel.add(textPanel);
        backgroundPanel.add(centerPanel, BorderLayout.CENTER);
        
		txtNic.setEditable(false);
		txtName.setEditable(false);
		txtPrfMarks.setEditable(false);
		txtDbmsMarks.setEditable(false);
		txtGpa.setEditable(false);
		
		txtId.requestFocusInWindow();

	}
    private void clearTextField(){
		txtPrfMarks.setText("");
		txtDbmsMarks.setText("");
		txtGpa.setText("");
		txtNic.setText("");
		txtName.setText("");
		txtId.setText("");
		
	}
    
}

