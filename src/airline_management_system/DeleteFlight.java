package airline_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class DeleteFlight extends JFrame implements ActionListener {
    JTextField tfCode;
    JButton delete, cancel;

    public DeleteFlight() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("DELETE FLIGHT");
        heading.setBounds(220, 20, 400, 35);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 32));
        heading.setForeground(Color.RED);
        add(heading);
        
        JLabel lblCode = new JLabel("Flight Code:");
        lblCode.setBounds(60, 100, 150, 25);
        lblCode.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblCode);
        
        tfCode = new JTextField();
        tfCode.setBounds(220, 100, 150, 25);
        add(tfCode);
        
        delete = new JButton("DELETE FLIGHT");
        delete.setBackground(Color.BLACK);
        delete.setForeground(Color.WHITE);
        delete.setBounds(60, 160, 150, 30);
        delete.addActionListener(this);
        add(delete);
        
        cancel = new JButton("CANCEL");
        cancel.setBackground(Color.RED);
        cancel.setForeground(Color.WHITE);
        cancel.setBounds(220, 160, 150, 30);
        cancel.addActionListener(this);
        add(cancel);
        
        setSize(500, 300);
        setLocation(450, 250);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == delete) {
            String code = tfCode.getText();
            
            if (code.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter a Flight Code");
                return;
            }
            
            try {
                Conn conn = new Conn();
                String query = "DELETE FROM flights WHERE flight_code = ?";
                PreparedStatement pstmt = conn.c.prepareStatement(query);
                pstmt.setString(1, code);
                
                int rowsAffected = pstmt.executeUpdate();
                
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(null, "Flight Deleted Successfully");
                } else {
                    JOptionPane.showMessageDialog(null, "Flight Code Not Found");
                }
                setVisible(false);
                
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error while deleting flight");
            }
        } else if (ae.getSource() == cancel) {
            setVisible(false);
        }
    }
    
    public static void main(String[] args) {
        new DeleteFlight();
    }
}