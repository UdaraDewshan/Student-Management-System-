import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

class AddBatch extends JFrame {
    private JLabel lbTitle;
    private JButton btnAddBatch;
    private JButton btnBack;
    private JLabel lblbatch;
    private JTextField txtbatch;
    
    private StudentColection studentColection;
    private BatchCollection batchCollection;

    AddBatch(StudentColection studentColectionLocal,BatchCollection batchCollectionLocal){
		this.studentColection = studentColectionLocal;
		this.batchCollection = batchCollectionLocal;
		
        setTitle("Add Batch");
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


        lbTitle = new JLabel("Add batch");
        lbTitle.setFont(new Font("Arial", Font.BOLD, 35));
        lbTitle.setHorizontalAlignment(JLabel.CENTER);
        lbTitle.setForeground(Color.YELLOW);
        backgroundPanel.add(lbTitle, BorderLayout.NORTH);

   
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 50, 50));

        btnAddBatch = new JButton("Add");
        btnAddBatch.setFont(new Font("", Font.BOLD, 25));
		btnAddBatch.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
			try {
				int batch = Integer.parseInt(txtbatch.getText().trim());
				if (batch > 100 && batchCollection.indexOf(batch) == -1) {
					Batch b1 = new Batch(batch, 0, false);
					batchCollection.addBatch(b1);
					JOptionPane.showMessageDialog(null, batch + " Successfully Added!");
					txtbatch.setText("");
				} else {
					JOptionPane.showMessageDialog(null, "Invalid or Duplicate Batch Number");
				}
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(null, "Please enter a valid numeric batch number.");
			}
		}
	});

        
        buttonPanel.add(btnAddBatch);

        btnBack = new JButton("Back");
        btnBack.setFont(new Font("", Font.BOLD, 25));
        btnBack.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new BatchManagement(studentColection,batchCollection).setVisible(true);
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

     
		lblbatch = new JLabel("Enter new batch No");
		lblbatch.setFont(new Font("", Font.BOLD, 18));
		lblbatch.setForeground(Color.WHITE);
		labelPanel.add(lblbatch);
		
		
		

        // Text fields panel
        JPanel textPanel = new JPanel(new GridLayout(5, 1, 10, 25));
        textPanel.setOpaque(false);
        textPanel.setBorder(BorderFactory.createEmptyBorder(50, 20, 50, 50));

        txtbatch = new JTextField(10);
        txtbatch.setFont(new Font("", Font.PLAIN, 18));
        txtbatch.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
        textPanel.add(txtbatch);
        
 


        centerPanel.add(labelPanel);
        centerPanel.add(textPanel);
        backgroundPanel.add(centerPanel, BorderLayout.CENTER);
    }
}

