package Gui;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import customTools.*;

public class BookingStep1Panel extends JPanel {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private BookingData bookingData;
    private CustomQueue<BookingData> waitlist;

    private JTextField nameField, phoneField;
    private JComboBox<String> timeBox, placeBox, ticketBox;
    private JSpinner dateSpinner;

    private String movieTitle;
    private String movieDesc;
    private ImageIcon posterIcon;
    private MainSharedFrame frame;

    public BookingStep1Panel(CardLayout cardLayout, JPanel mainPanel,
                             BookingData bookingData, CustomQueue<BookingData> waitlist,
                             String movieTitle, String movieDesc, String posterPath) {
        this.cardLayout = cardLayout;
        this.mainPanel = mainPanel;
        this.bookingData = bookingData;
        this.waitlist = waitlist;
        this.movieTitle = movieTitle;
        this.movieDesc = movieDesc;

        if (posterPath != null && !posterPath.isEmpty()) {
            posterIcon = new ImageIcon(new ImageIcon(posterPath)
                    .getImage().getScaledInstance(140, 200, Image.SCALE_SMOOTH));
        }

        setLayout(null);
        setBackground(Color.WHITE);
        buildUI();
    }

    private void buildUI() {
        // Movie Poster
        if (posterIcon != null) {
            JLabel posterLabel = new JLabel(posterIcon);
            posterLabel.setBounds(30, 30, 140, 200);
            add(posterLabel);
        }

        // Title
        JLabel titleLbl = new JLabel(movieTitle);
        titleLbl.setFont(new Font("Arial Black", Font.BOLD, 18));
        titleLbl.setBounds(200, 30, 500, 30);
        add(titleLbl);

        // Description
        JLabel descLbl = new JLabel("<html><p style='width:500px;'>" + movieDesc + "</p></html>");
        descLbl.setBounds(200, 70, 500, 100);
        add(descLbl);

        int left = 40, top = 280;

        // Name & Phone
        JLabel nameLbl = new JLabel("Name:");
        nameLbl.setBounds(left, top, 100, 25);
        add(nameLbl);
        nameField = new JTextField();
        nameField.setBounds(left + 120, top, 200, 25);
        add(nameField);

        JLabel phoneLbl = new JLabel("Phone:");
        phoneLbl.setBounds(left + 360, top, 100, 25);
        add(phoneLbl);
        phoneField = new JTextField();
        phoneField.setBounds(left + 480, top, 200, 25);
        add(phoneField);

        // Date & Time
        JLabel dateLbl = new JLabel("Date:");
        dateLbl.setBounds(left, top + 40, 100, 25);
        add(dateLbl);
        dateSpinner = new JSpinner(new SpinnerDateModel(new Date(), null, null, java.util.Calendar.DAY_OF_MONTH));
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
        dateSpinner.setEditor(dateEditor);
        dateSpinner.setBounds(left + 120, top + 40, 200, 25);
        add(dateSpinner);

        JLabel timeLbl = new JLabel("Time:");
        timeLbl.setBounds(left + 360, top + 40, 100, 25);
        add(timeLbl);
        timeBox = new JComboBox<>(new String[]{
                "7AM - 10AM", "10AM - 1PM", "1PM - 4PM", "4PM - 7PM", "7PM - 10PM"
        });
        timeBox.setBounds(left + 480, top + 40, 200, 25);
        add(timeBox);

        // Place & Ticket
        JLabel placeLbl = new JLabel("Cinema:");
        placeLbl.setBounds(left, top + 80, 100, 25);
        add(placeLbl);
        placeBox = new JComboBox<>(new String[]{"Cinema 1 - Bolton", "Cinema 2 - Matina"});
        placeBox.setBounds(left + 120, top + 80, 200, 25);
        add(placeBox);

        JLabel ticketLbl = new JLabel("Ticket:");
        ticketLbl.setBounds(left + 360, top + 80, 100, 25);
        add(ticketLbl);
        ticketBox = new JComboBox<>(new String[]{"Normal", "Gold-VIP", "Diamond-Pass"});
        ticketBox.setBounds(left + 480, top + 80, 200, 25);
        add(ticketBox);

        // Next Button
        JButton nextBtn = new JButton("Next → Pick Seats");
        nextBtn.setBounds(650, 500, 200, 30);
        nextBtn.setBackground(Color.RED);
        nextBtn.setForeground(Color.WHITE);
        nextBtn.addActionListener(e -> goToStep2());
        add(nextBtn);

        // Back Button
        JButton backBtn = new JButton("Back → Movie Selection");
        backBtn.setBounds(80, 500, 200, 30);
        backBtn.setBackground(Color.RED);
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(e -> {
            Window w = SwingUtilities.getWindowAncestor(this);
            if (w instanceof MainSharedFrame) {
                ((MainSharedFrame) w).switchPanel("MOVIE");
            }
        });

        add(backBtn);
    }

    private void goToStep2() {
        if (nameField.getText().trim().isEmpty() || phoneField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter name and phone.");
            return;
        }

        bookingData.name = nameField.getText().trim();
        bookingData.phone = phoneField.getText().trim();
        bookingData.date = new SimpleDateFormat("yyyy-MM-dd").format((Date) dateSpinner.getValue());
        bookingData.time = (String) timeBox.getSelectedItem();
        bookingData.place = (String) placeBox.getSelectedItem();
        bookingData.ticketType = (String) ticketBox.getSelectedItem();
        bookingData.movieTitle = movieTitle; // just title

        Window w = SwingUtilities.getWindowAncestor(this);
        if (w instanceof MainSharedFrame) {
            ((MainSharedFrame) w).showBookingStep2(bookingData);
        }
    }
}
