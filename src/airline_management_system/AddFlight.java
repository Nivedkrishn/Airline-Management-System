package airline_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddFlight extends JFrame implements ActionListener {
    
    JTextField tfCode, tfName, tfSource, tfDestination, tfDeparture, tfArrival, tfDuration, tfSeats, tfPrice;
    JButton add, cancel;

    public AddFlight() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("ADD FLIGHT DETAILS");
        heading.setBounds(220, 20, 500, 35);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 32));
        heading.setForeground(Color.BLUE);
        add(heading);

        JLabel lblCode = new JLabel("Flight Code:");
        lblCode.setBounds(60, 80, 150, 25);
        lblCode.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblCode);
        
        tfCode = new JTextField();
        tfCode.setBounds(220, 80, 150, 25);
        add(tfCode);

        JLabel lblName = new JLabel("Flight Name:");
        lblName.setBounds(60, 120, 150, 25);
        lblName.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblName);
        
        tfName = new JTextField();
        tfName.setBounds(220, 120, 150, 25);
        add(tfName);

        JLabel lblSource = new JLabel("Source:");
        lblSource.setBounds(60, 160, 150, 25);
        lblSource.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblSource);
        
        tfSource = new JTextField();
        tfSource.setBounds(220, 160, 150, 25);
        add(tfSource);
        
        JLabel lblDestination = new JLabel("Destination:");
        lblDestination.setBounds(60, 200, 150, 25);
        lblDestination.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblDestination);
        
        tfDestination = new JTextField();
        tfDestination.setBounds(220, 200, 150, 25);
        add(tfDestination);

        JLabel lblDeparture = new JLabel("Departure Time (HH:MM:SS):");
        lblDeparture.setBounds(60, 240, 200, 25);
        lblDeparture.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblDeparture);
        
        tfDeparture = new JTextField();
        tfDeparture.setBounds(260, 240, 150, 25);
        add(tfDeparture);

        JLabel lblArrival = new JLabel("Arrival Time (HH:MM:SS):");
        lblArrival.setBounds(60, 280, 200, 25);
        lblArrival.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblArrival);
        
        tfArrival = new JTextField();
        tfArrival.setBounds(260, 280, 150, 25);
        add(tfArrival);
        
        JLabel lblDuration = new JLabel("Duration (HH:MM:SS):");
        lblDuration.setBounds(60, 320, 200, 25);
        lblDuration.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblDuration);
        
        tfDuration = new JTextField();
        tfDuration.setBounds(260, 320, 150, 25);
        add(tfDuration);

        JLabel lblSeats = new JLabel("Seats Available:");
        lblSeats.setBounds(60, 360, 150, 25);
        lblSeats.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblSeats);
        
        tfSeats = new JTextField();
        tfSeats.setBounds(220, 360, 150, 25);
        add(tfSeats);

        JLabel lblPrice = new JLabel("Ticket Price:");
        lblPrice.setBounds(60, 400, 150, 25);
        lblPrice.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblPrice);
        
        tfPrice = new JTextField();
        tfPrice.setBounds(220, 400, 150, 25);
        add(tfPrice);
        
        add = new JButton("ADD FLIGHT");
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.setBounds(60, 450, 150, 30);
        add.addActionListener(this);
        add(add);
        
        cancel = new JButton("CANCEL");
        cancel.setBackground(Color.RED);
        cancel.setForeground(Color.WHITE);
        cancel.setBounds(220, 450, 150, 30);
        cancel.addActionListener(this);
        add(cancel);

        setSize(600, 550);
        setLocation(450, 200);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == add) {
            String code = tfCode.getText();
            String name = tfName.getText();
            String source = tfSource.getText();
            String destination = tfDestination.getText();
            String departure = tfDeparture.getText();
            String arrival = tfArrival.getText();
            String duration = tfDuration.getText();
            String seatsStr = tfSeats.getText();
            String priceStr = tfPrice.getText();

            if (code.isEmpty() || name.isEmpty() || source.isEmpty() || destination.isEmpty() || 
                departure.isEmpty() || arrival.isEmpty() || duration.isEmpty() || seatsStr.isEmpty() || priceStr.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all fields");
                return;
            }

            try {
                int seats = Integer.parseInt(seatsStr);
                double price = Double.parseDouble(priceStr);

                Conn conn = new Conn();
                String query = "INSERT INTO flights (flight_code, airline_name, source, destination, departure_time, arrival_time, duration, seats_available, ticket_price) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement pstmt = conn.c.prepareStatement(query);
                pstmt.setString(1, code);
                pstmt.setString(2, name);
                pstmt.setString(3, source);
                pstmt.setString(4, destination);
                pstmt.setString(5, departure);
                pstmt.setString(6, arrival);
                pstmt.setString(7, duration);
                pstmt.setInt(8, seats);
                pstmt.setDouble(9, price);
                
                pstmt.executeUpdate();
                
                JOptionPane.showMessageDialog(null, "Flight Details Added Successfully");
                setVisible(false);
                
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Please enter valid numerical values for Seats and Ticket Price");
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error while adding flight details");
            }
        } else if (ae.getSource() == cancel) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new AddFlight();
    }
}
