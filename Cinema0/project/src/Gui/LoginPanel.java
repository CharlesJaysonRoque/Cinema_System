package Gui;

import javax.swing.*;
import java.awt.*;

public class LoginPanel extends JPanel {

    private MainSharedFrame frame;

    private JTextField userField;
    private JPasswordField passField;

    public LoginPanel(MainSharedFrame frame) {
        this.frame = frame;

        setLayout(null);
        setBackground(Color.WHITE);

        JPanel top = new JPanel(null);
        top.setBounds(0, 0, 900, 100);
        top.setBackground(Color.RED);

        JLabel title = new JLabel("CINEMA");
        title.setBounds(20, 25, 150, 50);
        title.setFont(new Font("Arial Black", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        top.add(title);

        JButton homeBtn = makeNavButton("HOME", 200, 50, () -> frame.switchPanel("HOME"));
        JButton movieBtn = makeNavButton("MOVIE", 370, 50, () -> frame.switchPanel("MOVIE"));
        JButton reschedBtn = makeNavButton("RESCHEDULE", 540, 50, () -> frame.switchPanel("RESCHEDULE"));
        JButton loginBtn = makeNavButton("LOGIN", 740, 10, () -> frame.switchPanel("LOGIN"));

        top.add(homeBtn);
        top.add(movieBtn);
        top.add(reschedBtn);
        top.add(loginBtn);

        add(top);

        JLabel userLbl = new JLabel("Username:");
        userLbl.setBounds(250, 180, 120, 30);
        add(userLbl);

        userField = new JTextField();
        userField.setBounds(370, 180, 200, 30);
        add(userField);

        JLabel passLbl = new JLabel("Password:");
        passLbl.setBounds(250, 230, 120, 30);
        add(passLbl);

        passField = new JPasswordField();
        passField.setBounds(370, 230, 200, 30);
        add(passField);

        JButton loginBtnAction = new JButton("Login");
        loginBtnAction.setBounds(370, 300, 120, 40);
        loginBtnAction.setBackground(Color.RED);
        loginBtnAction.setForeground(Color.WHITE);
        loginBtnAction.setFont(new Font("Arial Black", Font.PLAIN, 16));
        loginBtnAction.setFocusPainted(false);
        loginBtnAction.setBorderPainted(false);
        loginBtnAction.setOpaque(true);

        loginBtnAction.addActionListener(e -> handleLogin());

        add(loginBtnAction);
    }

    private void handleLogin() {
        String username = userField.getText().trim();
        String password = new String(passField.getPassword());

        if (username.equals("123") && password.equals("123")) {
            JOptionPane.showMessageDialog(this, "Login Successful!");
            userField.setText("");
            passField.setText("");
            frame.switchPanel("ADMIN");
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Username or Password!");
        }
    }

    private JButton makeNavButton(String text, int x, int y, Runnable action) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, 150, 35);
        btn.setBackground(Color.RED);
        btn.setFont(new Font("Arial Black", Font.PLAIN, 14));
        btn.setForeground(Color.WHITE);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setOpaque(true);

        btn.addActionListener(e -> action.run());
        return btn;
    }
}
