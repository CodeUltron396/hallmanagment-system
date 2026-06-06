import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminDashboard extends JFrame {

    JPanel sidebar;
    JPanel mainPanel;
    CardLayout cardLayout;

    JButton dashboardBtn;
    JButton staffBtn;
    JButton usersBtn;
    JButton bookingsBtn;
    JButton analyticsBtn;
    JButton logoutBtn;

    public AdminDashboard(){

        setTitle("Hall Management System - Admin Dashboard");
        setSize(1100,650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        /* HEADER */

        JLabel header = new JLabel("Hall Management System - Admin Dashboard");
        header.setFont(new Font("Arial",Font.BOLD,22));
        header.setBorder(BorderFactory.createEmptyBorder(10,20,10,10));

        add(header,BorderLayout.NORTH);

        /* SIDEBAR */

        sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(7,1,10,10));
        sidebar.setPreferredSize(new Dimension(220,0));
        sidebar.setBackground(new Color(40,40,40));

        dashboardBtn = createMenuButton("Dashboard");
        staffBtn = createMenuButton("Staff Management");
        usersBtn = createMenuButton("User Management");
        bookingsBtn = createMenuButton("Booking Management");
        analyticsBtn = createMenuButton("Analytics");
        logoutBtn = createMenuButton("Logout");

        sidebar.add(dashboardBtn);
        sidebar.add(staffBtn);
        sidebar.add(usersBtn);
        sidebar.add(bookingsBtn);
        sidebar.add(analyticsBtn);
        sidebar.add(new JLabel());
        sidebar.add(logoutBtn);

        add(sidebar,BorderLayout.WEST);

        /* MAIN PANEL */

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(new DashboardStatsPanel(cardLayout, mainPanel),"dashboard");
        mainPanel.add(new StaffManagementPanel(),"staff");
        mainPanel.add(new UserManagementPanel(),"users");
        mainPanel.add(new BookingManagementPanel(),"bookings");
        mainPanel.add(new BookingAnalyticsPanel(),"analytics");

        add(mainPanel,BorderLayout.CENTER);

        /* BUTTON EVENTS */

        dashboardBtn.addActionListener(e ->
                cardLayout.show(mainPanel,"dashboard"));

        staffBtn.addActionListener(e ->
                cardLayout.show(mainPanel,"staff"));

        usersBtn.addActionListener(e ->
                cardLayout.show(mainPanel,"users"));

        bookingsBtn.addActionListener(e ->
                cardLayout.show(mainPanel,"bookings"));

        analyticsBtn.addActionListener(e ->
                cardLayout.show(mainPanel,"analytics"));

        logoutBtn.addActionListener(e -> {

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION
            );

            if(confirm == JOptionPane.YES_OPTION){

                dispose();
                new LoginGUI();
            }
        });

        setVisible(true);
    }

    /* SIDEBAR BUTTON STYLE */

    JButton createMenuButton(String text){

        JButton btn = new JButton(text);

        btn.setFocusPainted(false);
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(60,60,60));
        btn.setFont(new Font("Arial",Font.BOLD,14));

        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(BorderFactory.createEmptyBorder(10,20,10,10));

        /* Hover Effect */

        btn.addMouseListener(new MouseAdapter(){

            public void mouseEntered(MouseEvent e){

                btn.setBackground(new Color(80,80,80));
            }

            public void mouseExited(MouseEvent e){

                btn.setBackground(new Color(60,60,60));
            }
        });

        return btn;
    }
}