package airline_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class ReservationDetails extends JFrame implements ActionListener {
    JTable table;
    JTextField searchField;
    JComboBox<String> filterCriteria;
    JButton searchButton, showAllButton;

    public ReservationDetails() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel lblFilter = new JLabel("Search By:");
        lblFilter.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblFilter.setBounds(30, 20, 80, 25);
        add(lblFilter);

        // Dropdown to choose filter type
        filterCriteria = new JComboBox<>(new String[]{"PNR", "Flight Code", "Passenger Name", "Source/Destination"});
        filterCriteria.setBounds(120, 20, 150, 25);
        add(filterCriteria);

        searchField = new JTextField();
        searchField.setBounds(280, 20, 150, 25);
        add(searchField);

        searchButton = new JButton("Search");
        searchButton.setBackground(Color.BLACK);
        searchButton.setForeground(Color.WHITE);
        searchButton.setBounds(450, 20, 100, 25);
        searchButton.addActionListener(this);
        add(searchButton);

        showAllButton = new JButton("Show All");
        showAllButton.setBackground(Color.GRAY);
        showAllButton.setForeground(Color.WHITE);
        showAllButton.setBounds(570, 20, 100, 25);
        showAllButton.addActionListener(this);
        add(showAllButton);

        table = new JTable();

        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 70, 800, 400);
        add(jsp);

        loadAllReservations();

        setSize(800, 500);
        setLocation(400, 150);
        setVisible(true);
    }

    private void loadAllReservations() {
        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("SELECT * FROM reservation");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == showAllButton) {
            loadAllReservations();
        } else if (ae.getSource() == searchButton) {
            String criteria = (String) filterCriteria.getSelectedItem();
            String searchValue = searchField.getText().trim();
            
            if (searchValue.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Enter a search value.");
                return;
            }

            String query = "";

            if (criteria.equals("PNR")) {
                query = "SELECT * FROM reservation WHERE PNR = '" + searchValue + "'";
            } else if (criteria.equals("Flight Code")) {
                query = "SELECT * FROM reservation WHERE flightcode = '" + searchValue + "'";
            } else if (criteria.equals("Passenger Name")) {
                query = "SELECT * FROM reservation WHERE name LIKE '%" + searchValue + "%'";
            } else if (criteria.equals("Source/Destination")) {
                query = "SELECT * FROM reservation WHERE src LIKE '%" + searchValue + "%' OR des LIKE '%" + searchValue + "%'";
            }

            try {
                Conn conn = new Conn();
                ResultSet rs = conn.s.executeQuery(query);
                
                if (!rs.isBeforeFirst()) {
                    JOptionPane.showMessageDialog(null, "No matching records found.");
                    return;
                }
                
                table.setModel(DbUtils.resultSetToTableModel(rs));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new ReservationDetails();
    }
}
