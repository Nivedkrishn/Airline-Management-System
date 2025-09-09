package airline_management_system;

import javax.swing.*;
import net.proteanit.sql.DbUtils;
import java.awt.*;
import java.sql.*;

public class CancelledDetails extends JFrame {
    JTable table;

    public CancelledDetails() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("Cancelled Flight Details");
        heading.setBounds(250, 20, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 22));
        add(heading);

        table = new JTable();
        
        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("SELECT * FROM cancel");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(20, 80, 760, 400);
        add(jsp);

        setSize(800, 550);
        setLocation(350, 150);
        setVisible(true);
    }

    public static void main(String[] args) {
        new CancelledDetails();
    }
}
