/*
 package gui;

	import model.Flight;

	import model.Passenger;
	import service.FlightService;
	import service.PassengerService;

	import javax.swing.*;
	import javax.swing.table.DefaultTableModel;
	import java.awt.*;
	import java.awt.event.*;
	import java.sql.SQLException;
	import java.util.List;

	public class MainGUI extends JFrame {

	    private CardLayout cardLayout;
	    private JPanel mainPanel;

	    private FlightService flightService;
	    private PassengerService passengerService;

	    public MainGUI() {
	        // Initialize services
	        flightService = new FlightService();
	        passengerService = new PassengerService();

	        // JFrame setup
	        setTitle("✈ AeroAdmin Panel - Swing Edition ✈");
	        setSize(800, 600);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);

	        // Menu panel (side bar)
	        JPanel menuPanel = new JPanel();
	        menuPanel.setLayout(new GridLayout(4, 1, 10, 10));
	        JButton flightBtn = new JButton("Manage Flights");
	        JButton passengerBtn = new JButton("Manage Passengers");
	        JButton exitBtn = new JButton("Exit");

	        menuPanel.add(flightBtn);
	        menuPanel.add(passengerBtn);
	        menuPanel.add(exitBtn);

	        // Card layout for main screens
	        cardLayout = new CardLayout();
	        mainPanel = new JPanel(cardLayout);

	        // Add cards
	        mainPanel.add(flightPanel(), "Flights");
	        mainPanel.add(passengerPanel(), "Passengers");

	        // Button actions
	        flightBtn.addActionListener(e -> cardLayout.show(mainPanel, "Flights"));
	        passengerBtn.addActionListener(e -> cardLayout.show(mainPanel, "Passengers"));
	        exitBtn.addActionListener(e -> System.exit(0));

	        // Main layout
	        getContentPane().setLayout(new BorderLayout());
	        getContentPane().add(menuPanel, BorderLayout.WEST);
	        getContentPane().add(mainPanel, BorderLayout.CENTER);
	    }

	    // ================== FLIGHT PANEL ==================
	    private JPanel flightPanel() {
	        JPanel panel = new JPanel(new BorderLayout());

	        // Table
	        String[] columns = {"ID", "Name", "Source", "Destination", "Departure", "Arrival", "Seats"};
	        DefaultTableModel model = new DefaultTableModel(columns, 0);
	        JTable table = new JTable(model);
	        JScrollPane scrollPane = new JScrollPane(table);

	        // Form panel
	        JPanel formPanel = new JPanel(new GridLayout(2, 4, 5, 5));
	        JTextField nameField = new JTextField();
	        JTextField sourceField = new JTextField();
	        JTextField destField = new JTextField();
	        JButton addBtn = new JButton("Add Flight");

	        formPanel.add(new JLabel("Flight Name:"));
	        formPanel.add(nameField);
	        formPanel.add(new JLabel("Source:"));
	        formPanel.add(sourceField);
	        formPanel.add(new JLabel("Destination:"));
	        formPanel.add(destField);
	        formPanel.add(new JLabel(""));
	        formPanel.add(addBtn);

	        // Load table data
	        loadFlights(model);

	        // Add flight action
	        addBtn.addActionListener(e -> {
	            try {
	                Flight flight = new Flight();
	                flight.setFlightName(nameField.getText());
	                flight.setSource(sourceField.getText());
	                flight.setDestination(destField.getText());
	                flight.setDepartureTime("10:00");
	                flight.setArrivalTime("12:00");
	                flight.setTotalSeats(100);
	                flight.setAvailableSeats(100);

	                flightService.addFlight(flight);
	                JOptionPane.showMessageDialog(this, "Flight Added Successfully!");
	                loadFlights(model);
	            } catch (SQLException ex) {
	                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
	            }
	        });

	        panel.add(scrollPane, BorderLayout.CENTER);
	        panel.add(formPanel, BorderLayout.SOUTH);

	        return panel;
	    }

	    private void loadFlights(DefaultTableModel model) {
	        try {
	            model.setRowCount(0);
	            List<Flight> flights = flightService.getAllFlights();
	            for (Flight f : flights) {
	                model.addRow(new Object[]{
	                        f.getFlightId(), f.getFlightName(), f.getSource(),
	                        f.getDestination(), f.getDepartureTime(), f.getArrivalTime(),
	                        f.getAvailableSeats()
	                });
	            }
	        } catch (SQLException e) {
	            JOptionPane.showMessageDialog(this, "Error loading flights: " + e.getMessage());
	        }
	    }

	    // ================== PASSENGER PANEL ==================
	    private JPanel passengerPanel() {
	        JPanel panel = new JPanel(new BorderLayout());

	        // Table
	        String[] columns = {"ID", "Name", "Contact", "Email"};
	        DefaultTableModel model = new DefaultTableModel(columns, 0);
	        JTable table = new JTable(model);
	        JScrollPane scrollPane = new JScrollPane(table);

	        // Form panel
	        JPanel formPanel = new JPanel(new GridLayout(2, 4, 5, 5));
	        JTextField nameField = new JTextField();
	        JTextField contactField = new JTextField();
	        JTextField emailField = new JTextField();
	        JButton addBtn = new JButton("Add Passenger");

	        formPanel.add(new JLabel("Name:"));
	        formPanel.add(nameField);
	        formPanel.add(new JLabel("Contact:"));
	        formPanel.add(contactField);
	        formPanel.add(new JLabel("Email:"));
	        formPanel.add(emailField);
	        formPanel.add(new JLabel(""));
	        formPanel.add(addBtn);

	        // Load table data
	        loadPassengers(model);

	        // Add passenger action
	        addBtn.addActionListener(e -> {
	            try {
	                Passenger p = new Passenger();
	                p.setName(nameField.getText());
	                p.setContact(contactField.getText());
	                p.setEmail(emailField.getText());

	                passengerService.addPassenger(p);
	                JOptionPane.showMessageDialog(this, "Passenger Added Successfully!");
	                loadPassengers(model);
	            } catch (SQLException ex) {
	                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
	            }
	        });

	        panel.add(scrollPane, BorderLayout.CENTER);
	        panel.add(formPanel, BorderLayout.SOUTH);

	        return panel;
	    }

	    private void loadPassengers(DefaultTableModel model) {
	        try {
	            model.setRowCount(0);
	            List<Passenger> passengers = passengerService.getAllPassengers();
	            for (Passenger p : passengers) {
	                model.addRow(new Object[]{
	                        p.getPassengerId(), p.getName(), p.getContact(), p.getEmail()
	                });
	            }
	        } catch (SQLException e) {
	            JOptionPane.showMessageDialog(this, "Error loading passengers: " + e.getMessage());
	        }
	    }

	    // ================== MAIN METHOD ==================
	    public static void main(String[] args) {
	        SwingUtilities.invokeLater(() -> {
	            new MainGUI().setVisible(true);
	        });
	    }
	}

*/
package gui;

import model.Flight;
import model.Passenger;
import service.FlightService;
import service.PassengerService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.List;

public class MainGUI extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private FlightService flightService;
    private PassengerService passengerService;

    public MainGUI() {
        // Initialize services (same as before)
        flightService = new FlightService();
        passengerService = new PassengerService();

        // Frame setup
        setTitle("✈ AeroAdmin Panel - Stylish Edition ✈");
        setSize(1100, 740);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Top header
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(10, 132, 255),
                        getWidth(), 0, new Color(3, 169, 244));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        header.setPreferredSize(new Dimension(getWidth(), 72));
        header.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 18));
        JLabel title = new JLabel("AeroAdmin Panel");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        header.add(title);

        // Sidebar (left)
        JPanel menuPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(33, 150, 243),
                        0, getHeight(), new Color(3, 169, 244));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        menuPanel.setLayout(new GridLayout(6, 1, 12, 12));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(30, 12, 30, 12));
        menuPanel.setPreferredSize(new Dimension(240, 0));

        JButton flightBtn = styledButton("🛫 Manage Flights");
        JButton passengerBtn = styledButton("👤 Manage Passengers");
        JButton exitBtn = styledButton("❌ Exit");

        menuPanel.add(flightBtn);
        menuPanel.add(passengerBtn);
        menuPanel.add(Box.createVerticalGlue());
        menuPanel.add(exitBtn);

        // Main content with CardLayout (same field names)
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Add the panels (methods names retained)
        mainPanel.add(flightPanel(), "Flights");
        mainPanel.add(passengerPanel(), "Passengers");

        // Button actions (same)
        flightBtn.addActionListener(e -> cardLayout.show(mainPanel, "Flights"));
        passengerBtn.addActionListener(e -> cardLayout.show(mainPanel, "Passengers"));
        exitBtn.addActionListener(e -> System.exit(0));

        // Layout
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(header, BorderLayout.NORTH);
        getContentPane().add(menuPanel, BorderLayout.WEST);
        getContentPane().add(mainPanel, BorderLayout.CENTER);
    }

    // Keep the same method name so user's code remains compatible
    private JButton styledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(0, 121, 191));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(new Color(0, 150, 200));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(new Color(0, 121, 191));
            }
        });
        return btn;
    }

    // Keep the same method name so your tables still use the same style
    private JTable styledTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(26);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        table.getTableHeader().setBackground(new Color(0, 121, 191));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setSelectionBackground(new Color(220, 240, 255));
        return table;
    }

    // -------------------- FLIGHT PANEL (MakeMyTrip-style top card + existing table/form) --------------------
    private JPanel flightPanel() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(new EmptyBorder(14, 14, 14, 14));
        panel.setBackground(new Color(245, 247, 250));

        // Top search-card (MakeMyTrip style)
        JPanel searchCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // round white card background
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);

                // subtle border
                g2.setColor(new Color(220, 225, 230));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 18, 18);
            }
        };
        searchCard.setLayout(new BorderLayout());
        searchCard.setPreferredSize(new Dimension(800, 160));
        searchCard.setBorder(new EmptyBorder(14, 14, 14, 14));

        // Left: From / To big inputs
        JPanel inputsPanel = new JPanel(new GridLayout(1, 3, 12, 12));
        inputsPanel.setOpaque(false);

        // From box
        JPanel fromBox = inputBox("From", "DEL, Delhi Airport India");
        // Swap button (center floating)
        JPanel centerSwap = new JPanel(new GridBagLayout());
        centerSwap.setOpaque(false);
        JButton swapBtn = new JButton("⇄");
        swapBtn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        swapBtn.setFocusPainted(false);
        swapBtn.setBackground(new Color(255,255,255));
        swapBtn.setBorder(BorderFactory.createLineBorder(new Color(200,200,200)));
        swapBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        centerSwap.add(swapBtn);

        // To box
        JPanel toBox = inputBox("To", "BOM, Chhatrapati Shivaji Intl...");

        inputsPanel.add(fromBox);
        inputsPanel.add(toBox);
        inputsPanel.add(centerSwap);

        // Right: Date + Travellers + Search
        JPanel rightPanel = new JPanel(new GridLayout(1, 2, 12, 12));
        rightPanel.setOpaque(false);

        // date & travellers vertical
        JPanel dtPanel = new JPanel(new GridLayout(2, 1, 8, 8));
        dtPanel.setOpaque(false);
        dtPanel.add(smallBox("Departure", "19 Nov'25"));
        dtPanel.add(smallBox("Travellers & Class", "1 Traveller"));

        // Search big button area
        JPanel searchBtnPanel = new JPanel(new GridBagLayout());
        searchBtnPanel.setOpaque(false);
        JButton searchBtn = new JButton("SEARCH");
        searchBtn.setPreferredSize(new Dimension(220, 46));
        searchBtn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        searchBtn.setForeground(Color.WHITE);
        searchBtn.setBackground(new Color(11, 102, 255));
        searchBtn.setFocusPainted(false);
        searchBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        searchBtnPanel.add(searchBtn);

        // add dtPanel and searchBtnPanel to rightPanel
        rightPanel.add(dtPanel);
        rightPanel.add(searchBtnPanel);

        // Top-left area (inputs) and right area
        JPanel topRow = new JPanel(new BorderLayout(12, 12));
        topRow.setOpaque(false);
        topRow.add(inputsPanel, BorderLayout.CENTER);
        topRow.add(rightPanel, BorderLayout.EAST);

        // Special fares row (below inputs)
        JPanel faresRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        faresRow.setOpaque(false);
        faresRow.add(chip("Regular"));
        faresRow.add(chip("Student"));
        faresRow.add(chip("Senior Citizen"));
        faresRow.add(chip("Armed Forces"));
        faresRow.add(chip("Flight Tracker"));

        searchCard.add(topRow, BorderLayout.CENTER);
        searchCard.add(faresRow, BorderLayout.SOUTH);

        // Hook search button (UI only - currently shows a dialog)
        searchBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Search clicked (UI only). Hook this to search logic if needed.",
                    "Search", JOptionPane.INFORMATION_MESSAGE);
        });

        swapBtn.addActionListener(e -> {
            // swap texts inside the From and To sample labels (simple visual swap)
            String a = getBoxValue(fromBox);
            String b = getBoxValue(toBox);
            setBoxValue(fromBox, b);
            setBoxValue(toBox, a);
        });

        // Middle area — put the previous table + form (keeps same method names / logic)
        JPanel midPanel = new JPanel(new GridLayout(1, 2, 14, 14));
        midPanel.setOpaque(false);

        // Left: Flights Table
        JPanel flightsCard = new JPanel(new BorderLayout());
        flightsCard.setBackground(Color.WHITE);
        flightsCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
                new EmptyBorder(10, 10, 10, 10)
        ));
        String[] columns = {"ID", "Name", "Source", "Destination", "Departure", "Arrival", "Seats"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = styledTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        flightsCard.add(scrollPane, BorderLayout.CENTER);

        // Right: Add Flight form (keeps same names & flow)
        JPanel formCard = new JPanel(new BorderLayout());
        formCard.setBackground(Color.WHITE);
        formCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
                new EmptyBorder(10, 10, 10, 10)
        ));
        JPanel formPanel = new JPanel(new GridLayout(4, 1, 8, 8));
        formPanel.setOpaque(false);

        JPanel row1 = new JPanel(new GridLayout(1, 2, 8, 8));
        row1.setOpaque(false);
        JTextField nameField = new JTextField();
        row1.add(labeledPanel("Flight Name:", nameField));
        JTextField sourceField = new JTextField();
        row1.add(labeledPanel("Source:", sourceField));

        JPanel row2 = new JPanel(new GridLayout(1, 2, 8, 8));
        row2.setOpaque(false);
        JTextField destField = new JTextField();
        row2.add(labeledPanel("Destination:", destField));
        // placeholder for departure time input
        JTextField depField = new JTextField("10:00");
        row2.add(labeledPanel("Departure:", depField));

        JPanel row3 = new JPanel(new GridLayout(1, 2, 8, 8));
        row3.setOpaque(false);
        JTextField arrField = new JTextField("12:00");
        row3.add(labeledPanel("Arrival:", arrField));
        JTextField seatsField = new JTextField("100");
        row3.add(labeledPanel("Seats:", seatsField));

        JButton addBtn = styledButton("➕ Add Flight");

        // Hook original add logic (keeps same method names & service call)
        addBtn.addActionListener(e -> {
            try {
                Flight flight = new Flight();
                flight.setFlightName(nameField.getText());
                flight.setSource(sourceField.getText());
                flight.setDestination(destField.getText());
                flight.setDepartureTime(depField.getText());
                flight.setArrivalTime(arrField.getText());
                int total = 100;
                try {
                    total = Integer.parseInt(seatsField.getText());
                } catch (Exception ex) { /* ignore parse */ }
                flight.setTotalSeats(total);
                flight.setAvailableSeats(total);

                flightService.addFlight(flight);
                JOptionPane.showMessageDialog(this, "✅ Flight Added Successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                loadFlights(model);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        formPanel.add(row1);
        formPanel.add(row2);
        formPanel.add(row3);
        JPanel addRow = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        addRow.setOpaque(false);
        addRow.add(addBtn);
        formPanel.add(addRow);

        formCard.add(formPanel, BorderLayout.CENTER);

        midPanel.add(flightsCard);
        midPanel.add(formCard);

        // Load flights into table (same method name)
        loadFlights(model);

        // Compose final layout
        panel.add(searchCard, BorderLayout.NORTH);
        panel.add(midPanel, BorderLayout.CENTER);

        return panel;
    }

    // helper: small stylized chip
    private JLabel chip(String text) {
        JLabel l = new JLabel(text);
        l.setOpaque(true);
        l.setBackground(new Color(245, 245, 250));
        l.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                new EmptyBorder(6, 10, 6, 10)
        ));
        l.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        return l;
    }

    // helper: create large input box style
    private JPanel inputBox(String label, String sample) {
        JPanel p = new JPanel(new BorderLayout(6, 6));
        p.setOpaque(false);
        JPanel inner = new JPanel(new BorderLayout());
        inner.setOpaque(true);
        inner.setBackground(new Color(250, 250, 250));
        inner.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                new EmptyBorder(12, 12, 12, 12)
        ));

        JLabel lbl = new JLabel("<html><b>" + label + "</b><br/><span style='font-size:11px;color:#666666'>" + sample + "</span></html>");
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        inner.add(lbl, BorderLayout.CENTER);
        p.add(inner, BorderLayout.CENTER);
        return p;
    }

    // helper: small box for date/traveller
    private JPanel smallBox(String label, String value) {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(true);
        p.setBackground(new Color(250,250,250));
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220,220,220)),
                new EmptyBorder(10,10,10,10)
        ));
        JLabel l = new JLabel("<html><b>" + label + "</b><br/><span style='font-size:12px;color:#333333'>" + value + "</span></html>");
        l.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        p.add(l, BorderLayout.CENTER);
        return p;
    }

    // helper: get sample text from inputBox (reads inner label html)
    private String getBoxValue(JPanel box) {
        for (Component c : box.getComponents()) {
            if (c instanceof JPanel) {
                for (Component cc : ((JPanel) c).getComponents()) {
                    if (cc instanceof JLabel) {
                        String html = ((JLabel) cc).getText();
                        // naive extraction of second line text from html
                        int br = html.indexOf("<br/>");
                        if (br >= 0) {
                            String rest = html.substring(br + 5);
                            rest = rest.replaceAll("<.*?>", "").trim();
                            return rest;
                        }
                    }
                }
            }
        }
        return "";
    }

    private void setBoxValue(JPanel box, String value) {
        for (Component c : box.getComponents()) {
            if (c instanceof JPanel) {
                for (Component cc : ((JPanel) c).getComponents()) {
                    if (cc instanceof JLabel) {
                        String html = ((JLabel) cc).getText();
                        int start = html.indexOf("<br/>");
                        if (start >= 0) {
                            String first = html.substring(0, start + 5); // keep label and br
                            String newHtml = first + "<span style='font-size:11px;color:#666666'>" + value + "</span></html>";
                            ((JLabel) cc).setText(newHtml);
                        }
                    }
                }
            }
        }
    }

    // helper: labeled panel for form fields
    private JPanel labeledPanel(String label, JComponent comp) {
        JPanel p = new JPanel(new BorderLayout(6,6));
        p.setOpaque(false);
        JLabel l = new JLabel(label);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        p.add(l, BorderLayout.NORTH);
        p.add(comp, BorderLayout.CENTER);
        return p;
    }

    // -------------------- PASSENGER PANEL (styled similarly) --------------------
    private JPanel passengerPanel() {
        JPanel panel = new JPanel(new BorderLayout(12,12));
        panel.setBorder(new EmptyBorder(14, 14, 14, 14));
        panel.setBackground(new Color(245, 247, 250));

        // top card title
        JLabel heading = new JLabel("Passenger Management");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 20));
        heading.setBorder(new EmptyBorder(6,6,18,6));

        // main split: table left, form right
        JPanel midPanel = new JPanel(new GridLayout(1, 2, 14, 14));
        midPanel.setOpaque(false);

        // table card
        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(Color.WHITE);
        tableCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220,220,220),1),
                new EmptyBorder(10,10,10,10)
        ));
        String[] cols = {"ID", "Name", "Contact", "Email"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = styledTable(model);
        JScrollPane sp = new JScrollPane(table);
        tableCard.add(sp, BorderLayout.CENTER);

        // form card
        JPanel formCard = new JPanel(new BorderLayout());
        formCard.setBackground(Color.WHITE);
        formCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220,220,220),1),
                new EmptyBorder(10,10,10,10)
        ));

        JPanel formPanel = new JPanel(new GridLayout(4,1,8,8));
        formPanel.setOpaque(false);
        JTextField nameField = new JTextField();
        JTextField contactField = new JTextField();
        JTextField emailField = new JTextField();
        JButton addBtn = styledButton("➕ Add Passenger");

        formPanel.add(labeledPanel("Name:", nameField));
        formPanel.add(labeledPanel("Contact:", contactField));
        formPanel.add(labeledPanel("Email:", emailField));
        JPanel addRow = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        addRow.setOpaque(false);
        addRow.add(addBtn);
        formPanel.add(addRow);

        formCard.add(formPanel, BorderLayout.CENTER);

        // add action (keeps same method names & service call)
        addBtn.addActionListener(e -> {
            try {
                Passenger p = new Passenger();
                p.setName(nameField.getText());
                p.setContact(contactField.getText());
                p.setEmail(emailField.getText());

                passengerService.addPassenger(p);
                JOptionPane.showMessageDialog(this, "✅ Passenger Added Successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                // refresh table model
                loadPassengers(model);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        midPanel.add(tableCard);
        midPanel.add(formCard);

        // load initial data
        loadPassengers(model);

        panel.add(heading, BorderLayout.NORTH);
        panel.add(midPanel, BorderLayout.CENTER);

        return panel;
    }

    // keep the same method name as before
    private void loadFlights(DefaultTableModel model) {
        try {
            model.setRowCount(0);
            List<Flight> flights = flightService.getAllFlights();
            for (Flight f : flights) {
                model.addRow(new Object[]{
                        f.getFlightId(), f.getFlightName(), f.getSource(),
                        f.getDestination(), f.getDepartureTime(), f.getArrivalTime(),
                        f.getAvailableSeats()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading flights: " + e.getMessage());
        }
    }

    // keep the same method name as before
    private void loadPassengers(DefaultTableModel model) {
        try {
            model.setRowCount(0);
            List<Passenger> passengers = passengerService.getAllPassengers();
            for (Passenger p : passengers) {
                model.addRow(new Object[]{
                        p.getPassengerId(), p.getName(), p.getContact(), p.getEmail()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading passengers: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainGUI().setVisible(true);
        });
    }
}
