package airline_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class AllCustomers extends JFrame implements ActionListener {
    JTable table;
    JButton back;
    
    public AllCustomers() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("ALL CUSTOMER DETAILS");
        heading.setBounds(350, 20, 400, 30);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 26));
        heading.setForeground(Color.BLUE);
        add(heading);
        
        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 80, 800, 400);
        add(scrollPane);
        
        try {
            Conn conn = new Conn();
            String query = "SELECT * FROM passenger";
            ResultSet rs = conn.s.executeQuery(query);
            
            // Use rs2xml to populate the JTable
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        back = new JButton("BACK");
        back.setBounds(400, 500, 100, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);
        
        setSize(900, 600);
        setLocation(300, 150);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
    }
    
    public static void main(String[] args) {
        new AllCustomers();
    }
}
