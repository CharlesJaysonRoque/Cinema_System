package Gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class HomePanel extends JPanel {

    private MainSharedFrame frame;

    public HomePanel(MainSharedFrame frame) {
        this.frame = frame;

        setLayout(null);
        setBackground(Color.WHITE);

        JPanel top = new JPanel(null);
        top.setBounds(0, 0, 900, 100);
        top.setBackground(Color.RED);

        JLabel cinemaTitle = new JLabel("CINEMA");
        cinemaTitle.setBounds(20, 25, 150, 50);
        cinemaTitle.setFont(new Font("Arial Black", Font.BOLD, 28));
        cinemaTitle.setForeground(Color.WHITE);
        top.add(cinemaTitle);

        JButton homeBtn = makeNavButton("HOME", 200, 50, e -> frame.switchPanel("HOME"));
        JButton movieBtn = makeNavButton("MOVIE", 370, 50, e -> frame.switchPanel("MOVIE"));
        JButton reschedBtn = makeNavButton("RESCHEDULE", 540, 50, e -> frame.switchPanel("RESCHEDULE"));
        JButton loginBtn = makeNavButton("LOGIN", 740, 10, e -> frame.switchPanel("LOGIN"));

        top.add(homeBtn);
        top.add(movieBtn);
        top.add(reschedBtn);
        top.add(loginBtn);

        add(top);

        JLabel logo = new JLabel();
        logo.setBounds(300, 150, 300, 300);
        logo.setHorizontalAlignment(SwingConstants.CENTER);

        ImageIcon logoIcon = new ImageIcon("C:\\Users\\charl\\OneDrive\\Desktop\\Pictures 4 Final Proj\\Logo.png");
        Image scaled = logoIcon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
        logo.setIcon(new ImageIcon(scaled));

        add(logo);

        JLabel introText = new JLabel("Welcome to WOW Cinema! Your All-In-One Cinema");
        introText.setBounds(200, 470, 500, 30);
        introText.setFont(new Font("Arial", Font.BOLD, 20));
        introText.setForeground(Color.BLACK);
        introText.setHorizontalAlignment(SwingConstants.CENTER);
        add(introText);
    }

    private JButton makeNavButton(String text, int x, int y, java.awt.event.ActionListener action) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, 150, 35);
        btn.setBackground(Color.red);
        btn.setFont(new Font("Arial Black", Font.PLAIN, 14));
        btn.setForeground(Color.WHITE);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setOpaque(true);

        btn.addActionListener(action);

        return btn;
    }
}
