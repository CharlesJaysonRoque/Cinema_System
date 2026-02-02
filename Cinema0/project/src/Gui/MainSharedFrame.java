package Gui;

import javax.swing.*;
import java.awt.*;
import customTools.*;

public class MainSharedFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private BookingData bookingdata;

    private AdminPanel adminPanel;
    private HomePanel homePanel;
    private MoviePanel moviePanel;
    private ReschedCancelPanel reschedulePanel;
    private LoginPanel loginPanel;

    private BookingStep1Panel bookingStep1Panel;
    private BookingStep2Panel bookingStep2Panel;
    private BookingStep3Panel bookingStep3Panel;

    private CustomQueue<BookingData> waitlist;

    public MainSharedFrame() {
        setTitle("WOW CINEMA SYSTEM");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        waitlist = new CustomQueue<>();

        adminPanel = new AdminPanel(this);
        homePanel = new HomePanel(this);
        moviePanel = new MoviePanel(this);
        reschedulePanel = new ReschedCancelPanel(this);
        loginPanel = new LoginPanel(this);

        mainPanel.add(adminPanel, "ADMIN");
        mainPanel.add(homePanel, "HOME");
        mainPanel.add(moviePanel, "MOVIE");
        mainPanel.add(reschedulePanel, "RESCHEDULE");
        mainPanel.add(loginPanel, "LOGIN");

        cardLayout.show(mainPanel, "HOME");

        add(mainPanel, BorderLayout.CENTER);
    }

    public void switchPanel(String name) {
        cardLayout.show(mainPanel, name);
    }

    //Step1
    public void showBookingStep1(String movieTitle, String desc, String path) {
        if (bookingStep1Panel != null) {
            mainPanel.remove(bookingStep1Panel);
        }

        BookingData data = new BookingData();
        data.movieTitle = movieTitle;

        bookingStep1Panel = new BookingStep1Panel(cardLayout, mainPanel, data, waitlist, movieTitle, desc, path);
        mainPanel.add(bookingStep1Panel, "BOOKING_STEP1");
        cardLayout.show(mainPanel, "BOOKING_STEP1");

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    //Step2
    public void showBookingStep2(BookingData data) {
        if (bookingStep2Panel != null) {
            mainPanel.remove(bookingStep2Panel);
        }

        bookingStep2Panel = new BookingStep2Panel(cardLayout, mainPanel, data, waitlist);
        mainPanel.add(bookingStep2Panel, "BOOKING_STEP2");
        cardLayout.show(mainPanel, "BOOKING_STEP2");

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    //Step3
    public void showBookingStep3(BookingData data) {
        if (bookingStep3Panel != null) {
            mainPanel.remove(bookingStep3Panel);
        }

        bookingStep3Panel = new BookingStep3Panel(this, data);
        mainPanel.add(bookingStep3Panel, "BOOKING_STEP3");
        cardLayout.show(mainPanel, "BOOKING_STEP3");

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public MoviePanel getMoviePanel() {
        return moviePanel;
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainSharedFrame frame = new MainSharedFrame();
            frame.setVisible(true);
        });
    }
}
