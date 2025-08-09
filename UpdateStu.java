import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

class UpdateStu extends JFrame {
    private JLabel lbTitle;
    private JButton btnSearch, btnBack ,btnUpdate;
    private JLabel lblId, lblName, lblNic;
    private JTextField txtId, txtName, txtNic;
	
	private StudentColection studentColection;
    private BatchCollection batchCollection;
    
    UpdateStu(StudentColection studentColectionLocal,BatchCollection batchCollectionLocal){
		this.studentColection = studentColectionLocal;
		this.batchCollection = batchCollectionLocal;
		
        setTitle("Update Student Form");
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


        lbTitle = new JLabel("Update Student");
        lbTitle.setFont(new Font("", Font.BOLD, 35));
        lbTitle.setHorizontalAlignment(JLabel.CENTER);
        lbTitle.setForeground(Color.YELLOW);
        backgroundPanel.add(lbTitle, BorderLayout.NORTH);

   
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
					btnUpdate.setEnabled(true);
					btnSearch.setEnabled(false);
				}else{
					JOptionPane.showMessageDialog(null,"Invalid Registration Number");
					txtId.setText("");
					txtId.setEditable(true);
					txtNic.setEditable(false);
					txtName.setEditable(false);
					
				}
				txtId.setEditable(false);
				txtNic.setEditable(true);
				txtName.setEditable(true);
			}
		});
        buttonPanel.add(btnSearch);
        
        btnUpdate = new JButton("Update");
        btnUpdate.setFont(new Font("", Font.BOLD, 25));
        btnUpdate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String id=txtId.getText();
				
				String upNic=txtNic.getText();
				String name=txtName.getText();
				String nic=studentColection.searchStudent(id).getNic();
				int batch=studentColection.searchStudent(id).getBatch();
				int prfMarks=studentColection.searchStudent(id).getPrfMarks();
				int dbmsMarks=studentColection.searchStudent(id).getDbmsMarks();
				if((studentColection.indexOfNic(upNic)==-1)||(nic.equals(upNic))){
						Student student=new Student(id,upNic,name,batch,prfMarks,dbmsMarks);
						studentColection.updateStudent(student);
						JOptionPane.showMessageDialog(null,name+" Successfully Updated");				
						clearTextField();
						
						txtId.setEditable(true);
						txtNic.setEditable(false);
						txtName.setEditable(false);
						btnUpdate.setEnabled(false);
						btnSearch.setEnabled(true);
									
					}else{
						JOptionPane.showMessageDialog(null,"Invalid NIC Input!");
						txtNic.setText("");
					}
			}
		});
        buttonPanel.add(btnUpdate);

        btnBack = new JButton("Back");
        btnBack.setFont(new Font("", Font.BOLD, 25));
        btnBack.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new StudentManagement(studentColection,batchCollection).setVisible(true);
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

     
		lblId = new JLabel("Enter Student RegNo");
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


        centerPanel.add(labelPanel);
        centerPanel.add(textPanel);
        backgroundPanel.add(centerPanel, BorderLayout.CENTER);
    }
     private void clearTextField(){
		txtNic.setText("");
		txtName.setText("");
		txtId.setText("");
	}
}

