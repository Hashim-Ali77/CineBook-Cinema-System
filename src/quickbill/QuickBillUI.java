package quickbill;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import com.toedter.calendar.JDateChooser;

public class QuickBillUI extends JFrame {
    
    private JPanel cardPanel;
    private CardLayout cardLayout;
    
    // Auth Components
    private JTextField txtLoginUser, txtSignUser;
    private JPasswordField txtLoginPass, txtSignPass;
    
    // Homepage Components
    private JLabel lblWelcomeMessage, lblBookingDisplay;
    
    // Cinema Ticket Form Fields
    private JTextField txtGuestName;
    private JComboBox<String> cmbMovies, cmbRooms, cmbSeatTypes, cmbShowtimes;
    private JDateChooser dateChooser;
    private JLabel lblTotalCalculatedPrice, lblInlineError;

    public QuickBillUI() {
        setTitle("CineBook - Cinema Ticket Booking System");
        setSize(550, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color bgLight = new Color(245, 245, 248);
        UIManager.put("Panel.background", bgLight);
        UIManager.put("Label.font", new Font("Arial", Font.PLAIN, 14));

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        initLoginPanel();
        initSignupPanel();
        initHomepagePanel(); // New intermediate homepage view panel layout
        initCinemaBookingPanel();

        getContentPane().add(cardPanel);
        setVisible(true);
    }

    private void initLoginPanel() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createEmptyBorder(60, 40, 60, 40));
        panel.setLayout(null);

        JLabel lblTitle = new JLabel("CineBook – Ticket Booking System");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblTitle.setBounds(59, 54, 380, 51);
        panel.add(lblTitle);

        JLabel label = new JLabel("Username:");
        label.setBounds(40, 172, 85, 57);
        panel.add(label);
        txtLoginUser = new JTextField();
        txtLoginUser.setBounds(166, 185, 184, 31);
        panel.add(txtLoginUser);

        JLabel label_1 = new JLabel("Password:");
        label_1.setBounds(40, 240, 85, 57);
        panel.add(label_1);
        txtLoginPass = new JPasswordField();
        txtLoginPass.setBounds(166, 253, 184, 31);
        panel.add(txtLoginPass);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(101, 341, 128, 51);
        JButton btnGoToSignup = new JButton("Create Account");
        btnGoToSignup.setBounds(239, 341, 128, 51);
        panel.add(btnLogin);
        panel.add(btnGoToSignup);

        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String username = txtLoginUser.getText().trim();
                    String password = new String(txtLoginPass.getPassword());
                    
                    boolean success = DatabaseMock.loginUser(username, password);
                    if (success) {
                        JOptionPane.showMessageDialog(null, "Login Successful!");
                        refreshHomepageData(); // Safely render active profile stats 
                        cardLayout.show(cardPanel, "Homepage");
                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid credentials.", "Authentication Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Input Alert", JOptionPane.WARNING_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "An unexpected system error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnGoToSignup.addActionListener(e -> cardLayout.show(cardPanel, "Signup"));
        cardPanel.add(panel, "Login");
    }

    private void initSignupPanel() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createEmptyBorder(60, 40, 60, 40));
        panel.setLayout(null);

        JLabel lblTitle = new JLabel("Create New Account");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblTitle.setBounds(140, 60, 184, 36);
        panel.add(lblTitle);

        JLabel label = new JLabel("Choose Username:");
        label.setBounds(40, 165, 149, 49);
        panel.add(label);
        txtSignUser = new JTextField();
        txtSignUser.setBounds(233, 171, 184, 36);
        panel.add(txtSignUser);

        JLabel label_1 = new JLabel("Choose Password:");
        label_1.setBounds(40, 225, 149, 49);
        panel.add(label_1);
        txtSignPass = new JPasswordField();
        txtSignPass.setBounds(233, 231, 184, 36);
        panel.add(txtSignPass);

        JButton btnRegister = new JButton("Register Account");
        btnRegister.setBounds(95, 304, 145, 49);
        JButton btnBack = new JButton("Back to Login");
        btnBack.setBounds(250, 304, 145, 49);
        panel.add(btnRegister);
        panel.add(btnBack);

        btnRegister.addActionListener(e -> {
            try {
                DatabaseMock.registerUser(txtSignUser.getText().trim(), new String(txtSignPass.getPassword()));
                JOptionPane.showMessageDialog(null, "Registration complete! You may now log in.");
                cardLayout.show(cardPanel, "Login");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Registration Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnBack.addActionListener(e -> cardLayout.show(cardPanel, "Login"));
        cardPanel.add(panel, "Signup");
    }

    // --- NEW INTERFACE VIEW PAGE: HOMEPAGE ---
    private void initHomepagePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        Color accentBlue = new Color(30, 100, 180);

        // Top Horizontal Header Area
        JPanel topHeaderBar = new JPanel();
        topHeaderBar.setBounds(0, 0, 535, 60);
        topHeaderBar.setBackground(accentBlue);
        topHeaderBar.setLayout(null);

        lblWelcomeMessage = new JLabel("Welcome!", SwingConstants.LEFT);
        lblWelcomeMessage.setForeground(Color.WHITE);
        lblWelcomeMessage.setFont(new Font("Arial", Font.BOLD, 16));
        lblWelcomeMessage.setBounds(20, 15, 300, 30);
        topHeaderBar.add(lblWelcomeMessage);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBounds(410, 15, 100, 30);
        topHeaderBar.add(btnLogout);
        panel.add(topHeaderBar);

        // Booking Center Dashboard View Box Container Area
        JPanel displayBox = new JPanel();
        displayBox.setBackground(Color.WHITE);
        displayBox.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        displayBox.setBounds(40, 120, 450, 220);
        displayBox.setLayout(new BorderLayout());

        lblBookingDisplay = new JLabel("No active bookings found.", SwingConstants.CENTER);
        lblBookingDisplay.setFont(new Font("Arial", Font.PLAIN, 14));
        lblBookingDisplay.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        displayBox.add(lblBookingDisplay, BorderLayout.CENTER);
        panel.add(displayBox);

        // Redirect Button navigating to visual ticketing sheet options
        JButton btnBookTicket = new JButton("Book Ticket");
        btnBookTicket.setFont(new Font("Arial", Font.BOLD, 14));
        btnBookTicket.setBackground(accentBlue);
        btnBookTicket.setForeground(Color.WHITE);
        btnBookTicket.setBounds(180, 400, 180, 45);
        panel.add(btnBookTicket);

        // Flow Action Events Links
        btnBookTicket.addActionListener(e -> cardLayout.show(cardPanel, "Dashboard"));

        btnLogout.addActionListener(e -> {
            DatabaseMock.setCurrentUserSession(null); // Wipe tracking pointers cleanly
            txtLoginUser.setText(""); txtLoginPass.setText("");
            cardLayout.show(cardPanel, "Login");
        });

        cardPanel.add(panel, "Homepage");
    }

    private void initCinemaBookingPanel() {
        JPanel outerPanel = new JPanel();
        outerPanel.setLayout(null);
        Color accentBlue = new Color(30, 100, 180);
        outerPanel.setPreferredSize(new Dimension(480, 650));

        JPanel headerBar = new JPanel();
        headerBar.setBounds(0, 0, 535, 60);
        headerBar.setBackground(accentBlue);
        headerBar.setLayout(new BorderLayout());
        JLabel lblHeaderTitle = new JLabel("Book a Movie Ticket", SwingConstants.CENTER);
        lblHeaderTitle.setForeground(Color.WHITE);
        lblHeaderTitle.setFont(new Font("Arial", Font.BOLD, 20));
        headerBar.add(lblHeaderTitle, BorderLayout.CENTER);
        outerPanel.add(headerBar);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(40, 95, 120, 25);
        outerPanel.add(lblName);
        
        txtGuestName = new JTextField(""); 
        txtGuestName.setBounds(180, 95, 290, 28);
        outerPanel.add(txtGuestName);

        lblInlineError = new JLabel("Name cannot be blank!");
        lblInlineError.setBounds(180, 125, 290, 15);
        lblInlineError.setForeground(new Color(190, 20, 20));
        lblInlineError.setFont(new Font("Arial", Font.ITALIC | Font.BOLD, 11));
        lblInlineError.setVisible(false);
        outerPanel.add(lblInlineError);

        JLabel lblMovie = new JLabel("Select Movie:");
        lblMovie.setBounds(40, 155, 120, 25);
        outerPanel.add(lblMovie);

        cmbMovies = new JComboBox<>(DatabaseMock.getMovies());
        cmbMovies.setBounds(180, 155, 290, 28);
        outerPanel.add(cmbMovies);

        JLabel lblRoom = new JLabel("Room Number:");
        lblRoom.setBounds(40, 215, 120, 25);
        outerPanel.add(lblRoom);

        cmbRooms = new JComboBox<>(DatabaseMock.getRooms());
        cmbRooms.setBounds(180, 215, 290, 28);
        outerPanel.add(cmbRooms);

        JLabel lblSeatType = new JLabel("Seat Type:");
        lblSeatType.setBounds(40, 275, 120, 25);
        outerPanel.add(lblSeatType);

        cmbSeatTypes = new JComboBox<>(DatabaseMock.getSeatTypes());
        cmbSeatTypes.setBounds(180, 275, 290, 28);
        outerPanel.add(cmbSeatTypes);

        JLabel lblDateText = new JLabel("Show Date:");
        lblDateText.setBounds(40, 335, 120, 25);
        outerPanel.add(lblDateText);

        dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("MM-dd-yy");
        dateChooser.setBounds(180, 335, 290, 28);
        outerPanel.add(dateChooser);

        JLabel lblTimeText = new JLabel("Showtime:");
        lblTimeText.setBounds(40, 395, 120, 25);
        outerPanel.add(lblTimeText);

        cmbShowtimes = new JComboBox<>(DatabaseMock.getShowtimes());
        cmbShowtimes.setBounds(180, 395, 290, 28);
        outerPanel.add(cmbShowtimes);

        JLabel lblPriceText = new JLabel("Total Price:");
        lblPriceText.setBounds(40, 455, 120, 25);
        outerPanel.add(lblPriceText);

        lblTotalCalculatedPrice = new JLabel("Rs. 800", SwingConstants.LEFT);
        lblTotalCalculatedPrice.setFont(new Font("Arial", Font.BOLD, 16));
        lblTotalCalculatedPrice.setForeground(accentBlue);
        lblTotalCalculatedPrice.setBounds(180, 455, 290, 25);
        outerPanel.add(lblTotalCalculatedPrice);

        cmbSeatTypes.addActionListener(e -> {
            String selectedSeat = (String) cmbSeatTypes.getSelectedItem();
            int currentBillPrice = DatabaseMock.calculateTicketPrice(selectedSeat);
            lblTotalCalculatedPrice.setText("Rs. " + currentBillPrice);
        });

        txtGuestName.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { runValidation(); }
            public void removeUpdate(DocumentEvent e) { runValidation(); }
            public void changedUpdate(DocumentEvent e) { runValidation(); }

            private void runValidation() {
                if (txtGuestName.getText().trim().isEmpty()) {
                    lblInlineError.setVisible(true);
                    txtGuestName.setBorder(BorderFactory.createLineBorder(new Color(190, 20, 20), 1));
                } else {
                    lblInlineError.setVisible(false);
                    txtGuestName.setBorder(UIManager.getLookAndFeelDefaults().getBorder("TextField.border"));
                }
            }
        });

        JPanel footerLayoutContainer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 0));
        footerLayoutContainer.setBounds(180, 520, 290, 45);
        footerLayoutContainer.setBackground(null);

        JButton btnCancel = new JButton("Cancel");
        JButton btnConfirmBooking = new JButton("Confirm Booking");
        btnConfirmBooking.setBackground(accentBlue);
        btnConfirmBooking.setForeground(Color.WHITE);
        btnConfirmBooking.setFont(new Font("Arial", Font.BOLD, 13));

        footerLayoutContainer.add(btnCancel);
        footerLayoutContainer.add(btnConfirmBooking);
        outerPanel.add(footerLayoutContainer);

        // Cancel Button returns to intermediate homepage instead of logging out
        btnCancel.addActionListener(e -> {
            clearBookingFormFields();
            cardLayout.show(cardPanel, "Homepage");
        });

        btnConfirmBooking.addActionListener(e -> {
            try {
                if (dateChooser.getDate() == null) {
                    throw new Exception("Please select a valid show date from the calendar dropdown picker.");
                }
                
                SimpleDateFormat dateFormat = new SimpleDateFormat("MM-dd-yy");
                String formattedDateStr = dateFormat.format(dateChooser.getDate());

                DatabaseMock.processBooking(
                    txtGuestName.getText(),
                    (String) cmbMovies.getSelectedItem(),
                    (String) cmbRooms.getSelectedItem(),
                    (String) cmbSeatTypes.getSelectedItem(),
                    formattedDateStr,
                    (String) cmbShowtimes.getSelectedItem()
                );
                
                JOptionPane.showMessageDialog(this, "Ticket Booking successfully confirmed!");
                refreshHomepageData(); // Instantly mirror fresh confirmation records
                clearBookingFormFields();
                cardLayout.show(cardPanel, "Homepage"); // Return safely to updated profile summary
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Booking Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JScrollPane scrollWrapper = new JScrollPane(outerPanel);
        scrollWrapper.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollWrapper.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollWrapper.setBorder(BorderFactory.createEmptyBorder());
        cardPanel.add(scrollWrapper, "Dashboard");
    }

    // --- REFACTORING HELPER OPERATIONS ---
    private void refreshHomepageData() {
        User currentSession = DatabaseMock.getCurrentUserSession();
        if (currentSession != null) {
            lblWelcomeMessage.setText("Welcome, " + currentSession.getUsername() + "!");
            lblBookingDisplay.setText(currentSession.getActiveBookingDetails());
        }
    }

    private void clearBookingFormFields() {
        txtGuestName.setText("");
        cmbMovies.setSelectedIndex(0);
        cmbRooms.setSelectedIndex(0);
        cmbSeatTypes.setSelectedIndex(0);
        cmbShowtimes.setSelectedIndex(0);
        dateChooser.setDate(null);
        lblTotalCalculatedPrice.setText("Rs. 800");
    }

    public static void runAutomatedUnitTests() {
        System.out.println("========== RUNNING AUTOMATED UNIT TESTS ==========");
        int passed = 0, failed = 0;

        int p1 = DatabaseMock.calculateTicketPrice("Regular (+Rs. 0)");
        if (p1 == 800) { passed++; System.out.println("[PASS] Test Case 1: Base calculation matching."); } 
        else { failed++; }

        int p2 = DatabaseMock.calculateTicketPrice("Ultra Comfort (+Rs. 500)");
        if (p2 == 1300) { passed++; System.out.println("[PASS] Test Case 2: Premium calculations offset matching."); } 
        else { failed++; }

        try {
            DatabaseMock.processBooking("Test Runner", "Inception", "1A", "Regular", "06-15-26", "03:00 PM");
            failed++;
        } catch (Exception e) {
            passed++; System.out.println("[PASS] Test Case 3: Successfully caught and prevented slot allocation clash.");
        }

        System.out.println("Results: " + passed + " Passed, " + failed + " Failed.\n================================================");
    }

    public static void main(String[] args) {
        runAutomatedUnitTests();
        SwingUtilities.invokeLater(() -> new QuickBillUI());
    }
}