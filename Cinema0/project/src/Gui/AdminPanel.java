package Gui;

import javax.swing.*;
import java.awt.*;

public class AdminPanel extends JPanel {

    private final MainSharedFrame frame;
    private JTabbedPane tabbedPane;

    public AdminPanel(MainSharedFrame frame) {
        this.frame = frame;

        setLayout(null);
        setBackground(Color.WHITE);
        setBounds(0, 0, 900, 600);

        buildUI();
    }

    private void buildUI() {
        JLabel header = new JLabel("Admin Panel");
        header.setFont(new Font("Arial Black", Font.BOLD, 20));
        header.setBounds(20, 20, 400, 30);
        add(header);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(750, 20, 120, 30);
        logoutBtn.addActionListener(e -> {
                    int choice = JOptionPane.showConfirmDialog(this,
                            "Are you sure you want to log out?",
                            "Confirm Logout",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.WARNING_MESSAGE
                    );

                    if (choice == JOptionPane.YES_OPTION) {
                        frame.switchPanel("LOGIN");
                    }
                }
        );



        add(logoutBtn);

        tabbedPane = new JTabbedPane();
        tabbedPane.setBounds(20, 70, 850, 500);

        BookingListPanel requestsPanel = new BookingListPanel();
        tabbedPane.addTab("Requests", requestsPanel);

        ManageMoviesPanel manageMoviesPanel = new ManageMoviesPanel(frame.getMoviePanel());
        tabbedPane.addTab("Manage Movies", manageMoviesPanel);

        add(tabbedPane);
    }
}
