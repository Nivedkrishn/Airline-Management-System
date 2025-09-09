package airline_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;

public class Home extends JFrame implements ActionListener {

    public Home() {
        setLayout(null);

        // Load image safely
        URL imgURL = getClass().getClassLoader().getResource("airline_management_system/icons/front.jpg");
        if (imgURL == null) {
            System.out.println("Image not found! Check the file path.");
        } else {
            System.out.println("Image found at: " + imgURL.toExternalForm());
        }

        ImageIcon i1 = imgURL != null ? new ImageIcon(imgURL) : new ImageIcon();
        JLabel image = new JLabel(i1);
        image.setBounds(0, 0, 1600, 800);
        add(image);

        JLabel heading = new JLabel("AIR INDIA WELCOMES YOU");
        heading.setBounds(500, 40, 1000, 40);
        heading.setForeground(Color.BLUE);
        heading.setFont(new Font("Tahoma", Font.BOLD, 36));
        image.add(heading);

        // Menu Bar
        JMenuBar menubar = new JMenuBar();
        setJMenuBar(menubar);

        // Flight Menu
        JMenu flightMenu = new JMenu("Flight");
        menubar.add(flightMenu);
        
        JMenuItem addFlight = new JMenuItem("Add New Flight");
        addFlight.addActionListener(this);
        flightMenu.add(addFlight);
        
        JMenuItem deleteFlight = new JMenuItem("Delete Flight");
        deleteFlight.addActionListener(this);
        flightMenu.add(deleteFlight);

        JMenuItem flightDetails = new JMenuItem("Flight Details");
        flightDetails.addActionListener(this);
        flightMenu.add(flightDetails);


        // Customer Menu
        JMenu customerMenu = new JMenu("Customer");
        menubar.add(customerMenu);

        JMenuItem addCustomer = new JMenuItem("Add Customer Details");
        addCustomer.addActionListener(this);
        customerMenu.add(addCustomer);

        JMenuItem showCustomer = new JMenuItem("Show Customer Details");
        showCustomer.addActionListener(this);
        customerMenu.add(showCustomer);

        JMenuItem journeyDetails = new JMenuItem("Journey Details");
        journeyDetails.addActionListener(this);
        customerMenu.add(journeyDetails);

        // Ticket Menu
        JMenu ticketMenu = new JMenu("Ticket");
        menubar.add(ticketMenu);
        
        JMenuItem bookFlight = new JMenuItem("Book Flight");
        bookFlight.addActionListener(this);
        ticketMenu.add(bookFlight);

        JMenuItem boardingPass = new JMenuItem("Boarding Pass");
        boardingPass.addActionListener(this);
        ticketMenu.add(boardingPass);

        JMenuItem reservationDetails = new JMenuItem("Reservation Details");
        reservationDetails.addActionListener(this);
        ticketMenu.add(reservationDetails);
        
        // Cancellation Menu
        JMenu cancellationMenu = new JMenu("Cancellation");
        menubar.add(cancellationMenu);

        JMenuItem ticketCancellation = new JMenuItem("Cancel Ticket");
        ticketCancellation.addActionListener(this);
        cancellationMenu.add(ticketCancellation);

        JMenuItem cancelledDetails = new JMenuItem("Cancelled Details");
        cancelledDetails.addActionListener(this);
        cancellationMenu.add(cancelledDetails);

        // Set frame properties
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String text = ae.getActionCommand();

        if (text.equals("Add Customer Details")) {
            new AddCustomer();
        } else if (text.equals("Show Customer Details")) {
            new AllCustomers();
        } else if (text.equals("Add New Flight")) {
            new AddFlight();
        } else if (text.equals("Delete Flight")) {
            new DeleteFlight();
        } else if (text.equals("Flight Details")) {
            new FlightInfo();
        } else if (text.equals("Book Flight")) {
            new BookFlight();
        } else if (text.equals("Reservation Details")) {
            new ReservationDetails();
        } else if (text.equals("Journey Details")) {
            new JourneyDetails();
        } else if (text.equals("Cancel Ticket")) {
            new CancelFlight();
        } else if (text.equals("Cancelled Details")) {
            new CancelledDetails();
        } else if (text.equals("Boarding Pass")) {
            new BoardingPass();
        }
    }

    public static void main(String[] args) {
        new Home();
    }
}
