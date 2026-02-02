package Gui;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import customTools.BookingData;

public class BookingStep3Panel extends JPanel {

    private MainSharedFrame frame;
    private BookingData bookingData;

    private static final String BOOKING_FILE = "C:\\Users\\charl\\OneDrive\\Desktop\\IntelliJ-workspace\\Cinema0\\Data.txt";

    public BookingStep3Panel(MainSharedFrame frame, BookingData bookingData) {
        this.frame = frame;
        this.bookingData = bookingData;

        setLayout(null);
        setBackground(Color.WHITE);

        JLabel title = new JLabel("Booking Confirmation");
        title.setBounds(50, 30, 400, 30);
        title.setFont(new Font("Arial Black", Font.BOLD, 24));
        add(title);

        ImageIcon originalIcon = new ImageIcon("C:\\Users\\charl\\OneDrive\\Desktop\\Pictures 4 Final Proj\\QR.jpeg");
        Image originalImage = originalIcon.getImage();
        Image resizedImage = originalImage.getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon resizedIcon = new ImageIcon(resizedImage);
        JLabel qrLabel = new JLabel(resizedIcon);
        qrLabel.setBounds(100, 120  + 50, 200, 200);
        add(qrLabel);

        String noteText1 = "Cancellation of bookings will only grant `75% REFUND`,";
        String noteText2 = "and tickets that is not consumed has NO refund";

        JLabel note1 = new JLabel("Scan To Pay And Reserve Your Seats");
        note1.setFont(new Font("Arial", Font.BOLD, 14));
        note1.setBounds(75, 90 + 50, 600, 28);
        add(note1);

        JTextArea detailsArea = new JTextArea();
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Consolas", Font.BOLD, 15));
        detailsArea.setBounds(400, 100, 700, 300);

        //Receipt
        StringBuilder sb = new StringBuilder();
        sb.append("Booking Confirmation and Details: ").append("\n\n");
        sb.append("Movie: ").append(bookingData.movieTitle).append("\n");
        sb.append("Date: ").append(bookingData.date).append("\n");
        sb.append("Time: ").append(bookingData.time).append("\n");
        sb.append("Cinema: ").append(bookingData.place).append("\n");
        sb.append("Ticket Type: ").append(bookingData.ticketType).append("\n");
        sb.append("Quantity: ").append(bookingData.qty).append("\n");
        sb.append("Seats Chosen: ").append(getSeatList(bookingData.selectedSeats)).append("\n");
        sb.append("Total Price: $").append(bookingData.price).append("\n");
        sb.append("Name: ").append(bookingData.name).append("\n");
        sb.append("Phone: ").append(bookingData.phone).append("\n");
        sb.append("\n");
        sb.append("Note to Customers: ").append("\n");
        sb.append(noteText1).append("\n");
        sb.append(noteText2).append("\n");

        detailsArea.setText(sb.toString());
        add(detailsArea);

        JButton confirmBtn = new JButton("Confirm Booking");
        confirmBtn.setBounds(200, 480, 200, 40);
        confirmBtn.setBackground(Color.RED);
        confirmBtn.setForeground(Color.WHITE);
        confirmBtn.setFont(new Font("Arial Black", Font.PLAIN, 16));
        confirmBtn.addActionListener(e -> saveBooking());
        add(confirmBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(450, 480, 150, 40);
        backBtn.addActionListener(e -> frame.switchPanel("BOOKING_STEP2"));
        add(backBtn);
    }

    private void saveBooking() {
        String movie = bookingData.movieTitle;
        String date = bookingData.date;
        String place = bookingData.place;
        String time = bookingData.time;
        String ticketType = bookingData.ticketType;
        String qty = String.valueOf(bookingData.qty);
        String price = String.valueOf(bookingData.price);
        String name = bookingData.name;
        String phone = bookingData.phone;
        String seatList = getSeatList(bookingData.selectedSeats);

        try {
            java.util.List<String> lines = new java.util.ArrayList<>(java.nio.file.Files.readAllLines(java.nio.file.Paths.get(BOOKING_FILE)));
            boolean merged = false;

            for (int i = 0; i < lines.size(); i++) {
                String line = lines.get(i).trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split("\\|");
                if (parts.length != 10)  continue;

                String existingMovie = parts[0];
                String existingDate = parts[1];
                String existingPlace = parts[2];
                String existingTime = parts[3];
                String existingTicketType = parts[4];
                String existingQty = parts[5];
                String existingPrice = parts[6];
                String existingName = parts[7];
                String existingPhone = parts[8];
                String existingSeats = parts[9];

                if (existingMovie.equals(movie) &&
                        existingDate.equals(date) &&
                        existingPlace.equals(place) &&
                        existingTime.equals(time) &&
                        existingTicketType.equals(ticketType) &&
                        existingName.equals(name) &&
                        existingPhone.equals(phone)) {

                    java.util.Set<String> seatSet = new java.util.LinkedHashSet<>();
                    if (!existingSeats.isEmpty()) {
                        for (String s : existingSeats.split(",")) {
                            seatSet.add(s.trim());
                        }
                    }
                    for (int s : bookingData.selectedSeats) {
                        seatSet.add(String.valueOf(s));
                    }

                    int newQty = seatSet.size();
                    double unitPrice = bookingData.price / bookingData.qty;
                    double newPrice = unitPrice * newQty;

                    String updatedLine = String.join("|",
                            movie, date, place, time, ticketType,
                            String.valueOf(newQty), String.valueOf(newPrice),
                            name, phone,
                            String.join(",", seatSet));

                    lines.set(i, updatedLine);
                    merged = true;
                    break;
                }
            }

            if (!merged) {
                lines.add(String.join("|", movie, date, place, time, ticketType, qty, price, name, phone, seatList));
            }

            java.nio.file.Files.write(java.nio.file.Paths.get(BOOKING_FILE), lines);

            JOptionPane.showMessageDialog(this, merged ? "Booking updated!" : "Booking Confirmed!");
            frame.switchPanel("HOME");

        } catch (IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving booking.");
        }
    }



    private String getSeatList(List<Integer> seats) {
        String result = "";
        for (int i = 0; i < seats.size(); i++) {
            result += seats.get(i);
            if (i < seats.size() - 1) result += ",";
        }
        return result;
    }


}
