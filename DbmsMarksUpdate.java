import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

class DbmsMarksUpdate extends JFrame {
    private JLabel lblTitle;
    private JButton btnUpdate, btnCancel, btnSearch;
    private JLabel lblId, lblName, lblNic, lblDbms, lblNewDbms;
    private JTextField txtId, txtName, txtNic, txtDbms, txtNewDbms;
	
	private StudentColection studentColection;
    private BatchCollection batchCollection;
    
    DbmsMarksUpdate(StudentColection studentColectionLocal,BatchCollection batchCollectionLocal) {
        this.studentColection = studentColectionLocal;
		this.batchCollection = batchCollectionLocal;
        
        setTitle("Update Student DBMS Marks");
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


        lblTitle = new JLabel("DBMS Marks Update");
        lblTitle.setFont(new Font("", Font.BOLD, 35));
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        lblTitle.setForeground(Color.YELLOW);
        backgroundPanel.add(lblTitle, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 50, 50));
		
        btnSearch = new JButton("Search");
        btnSearch.setFont(new Font("", Font.BOLD, 25));
        btnSearch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String id=txtId.getText();
				
				if(studentColection.indexOf(id)!=-1){
					Student student=studentColection.searchStudent(id);
					
					txtNic.setText(student.getNic());
					txtName.setText(student.getName());
					txtDbms.setText(String.valueOf(student.getDbmsMarks()));
					
					txtNewDbms.setEditable(true);
					btnUpdate.setEnabled(true);
					
				}else{
					JOptionPane.showMessageDialog(null,"Invalid Registration Number");
					txtId.setText("");
					txtId.setEditable(true);
					
				}
				txtId.setEditable(false);
				txtNic.setEditable(true);
				txtName.setEditable(true);
				txtDbms.setEditable(true);
				
				
			}
		});
        buttonPanel.add(btnSearch);

        btnUpdate = new JButton("Update");
        btnUpdate.setFont(new Font("", Font.BOLD, 25));
        btnUpdate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String id=txtId.getText();
				
				String name=studentColection.searchStudent(id).getName();
				String nic=studentColection.searchStudent(id).getNic();
				int upDbmsMarks=Integer.parseInt(txtNewDbms.getText());
				int batch=studentColection.searchStudent(id).getBatch();
				int prfMarks=studentColection.searchStudent(id).getPrfMarks();
				
				
						Student student=new Student(id,nic,name,batch,prfMarks,upDbmsMarks);
						studentColection.updateStudent(student);
						JOptionPane.showMessageDialog(null,"Successfully Updated");				
						clearTextField();
						
						txtId.setEditable(true);
						txtNic.setEditable(false);
						txtName.setEditable(false);
						txtDbms.setEditable(false);
						txtNewDbms.setEditable(false);
						btnUpdate.setEnabled(false);	
			}
		});
        buttonPanel.add(btnUpdate);

        btnCancel = new JButton("Back");
        btnCancel.setFont(new Font("", Font.BOLD, 25));
        btnCancel.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new GradeManagement(studentColection,batchCollection).setVisible(true);
			}
		});
        buttonPanel.add(btnCancel);

        backgroundPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Center panel
        JPanel centerPanel = new JPanel(new GridLayout(1, 2));
        centerPanel.setOpaque(false);
		
		
        // Labels panel
        JPanel labelPanel = new JPanel(new GridLayout(5, 1, 10, 15));
        labelPanel.setOpaque(false);
        labelPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 20));

     
		lblId = new JLabel("Enter Student RegNO And Search");
		lblId.setFont(new Font("", Font.BOLD, 18));
		lblId.setForeground(Color.WHITE);
		labelPanel.add(lblId);
		
		lblName = new JLabel("Name");
		lblName.setFont(new Font("", Font.BOLD, 18));
		lblName.setForeground(Color.WHITE);
		labelPanel.add(lblName);
		
		lblNic = new JLabel("NIC");
		lblNic.setFont(new Font("", Font.BOLD, 18));
		lblNic.setForeground(Color.WHITE);
		labelPanel.add(lblNic);
		
		lblDbms = new JLabel("DBMS Marks");
		lblDbms.setFont(new Font("", Font.BOLD, 18));
		lblDbms.setForeground(Color.WHITE);
		labelPanel.add(lblDbms);
		
		lblNewDbms = new JLabel("Enter New DBMS Marks");
		lblNewDbms.setFont(new Font("", Font.BOLD, 18));
		lblNewDbms.setForeground(Color.WHITE);
		labelPanel.add(lblNewDbms);


        // Text fields panel
        JPanel textPanel = new JPanel(new GridLayout(5, 1, 10, 25));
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
        
        txtDbms = new JTextField(10);
        txtDbms.setFont(new Font("", Font.PLAIN, 18));
        txtDbms.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
        textPanel.add(txtDbms);
        
        txtNewDbms = new JTextField(10);
        txtNewDbms.setFont(new Font("", Font.PLAIN, 18));
        txtNewDbms.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
		textPanel.add(txtNewDbms);


        centerPanel.add(labelPanel);
        centerPanel.add(textPanel);
        backgroundPanel.add(centerPanel, BorderLayout.CENTER);
    }
     private void clearTextField(){
		txtId.setText("");
		txtNic.setText("");
		txtName.setText("");
		txtDbms.setText("");
		txtNewDbms.setText("");
	}
}
