import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

class ViewBatch extends JFrame {

    private JLabel lblTitle;

    private JLabel lblBatchNo;

    private JTextField txtBatchNo;

    private JButton btnHomePage;
    
	private JTable tblBatchDetails;
	private DefaultTableModel dtm;
    
    private StudentColection studentColection;
    private BatchCollection batchCollection;

    ViewBatch(StudentColection studentColectionLocal,BatchCollection batchCollectionLocal) {
        this.studentColection = studentColectionLocal;
		this.batchCollection = batchCollectionLocal;
        
        setTitle("View Batch Form");
        setSize(800, 600);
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

       
        JPanel colorPanel = new JPanel();
        colorPanel.setBackground(new Color(25, 50, 100)); 
        colorPanel.setPreferredSize(new Dimension(600, 80));
        colorPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 20));

        lblTitle = new JLabel("View Batch");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 35));
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        lblTitle.setForeground(Color.YELLOW);
        backgroundPanel.add(lblTitle, BorderLayout.NORTH);


		String[] columnsName={"No","Batch No","Student Count","Status"};
		dtm=new DefaultTableModel(columnsName,0);
		tblBatchDetails=new JTable(dtm);
		JScrollPane tablePane=new JScrollPane(tblBatchDetails);
		add("Center",tablePane);
		
		reload();
		
     
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        btnHomePage = new JButton("Back");
        btnHomePage.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new BatchManagement(studentColection,batchCollection).setVisible(true); // open new form
				dispose(); 
			}
		});
        Color deepBlue = new Color(25, 50, 100);
        Dimension buttonSize = new Dimension(200, 40);

        JButton[] buttons = {btnHomePage};
        for (JButton btn : buttons) {
            btn.setBackground(Color.BLACK);
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font("SansSerif", Font.BOLD, 16));
            btn.setPreferredSize(buttonSize);
            btn.setFocusPainted(false);
            btn.setOpaque(true);
        }

        buttonPanel.add(btnHomePage);
        add(buttonPanel, BorderLayout.SOUTH);

        // Clear button action
        btnHomePage.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new BatchManagement(studentColection,batchCollection).setVisible(true);
            }
        });
    }
   	
	private void reload(){
		Batch[] batchArray=batchCollection.toBatchArray();
		dtm.setRowCount(0);
		for (int i = 0; i < batchArray.length; i++)
		{
			Object[] rowData={i+1,batchArray[i].getBatchNo(),batchArray[i].getCount(),batchArray[i].printStatus()};
			dtm.addRow(rowData);
		}
	}
		
    
}




