package Gui;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;
import customTools.*; // BookingData, CustomQueue

public class BookingStep2Panel extends JPanel {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private BookingData bookingData;
    private CustomQueue<BookingData> waitlist;

    private JPanel seatPanel, screenPanel;
    private JLabel totalLabel, screenLabel;

    private static final String DATA_FILE =
            "C:\\Users\\charl\\OneDrive\\Desktop\\IntelliJ-workspace\\Cinema0\\Data.txt";

    public BookingStep2Panel(CardLayout cardLayout, JPanel mainPanel,
                             BookingData bookingData, CustomQueue<BookingData> waitlist) {
        this.cardLayout = cardLayout;
        this.mainPanel = mainPanel;
        this.bookingData = bookingData;
        this.waitlist = waitlist;

        setLayout(null);
        setBackground(Color.WHITE);

        bookingData.selectedSeats = new ArrayList<>();

        buildUI();
        loadSeats();
        updateTotal();
    }

    private void buildUI() {
        JLabel header = new JLabel("Step 2: Select Seats for -Movie: " + bookingData.movieTitle + "-");
        header.setFont(new Font("Arial Black", Font.BOLD, 18));
        header.setBounds(20, 20, 600, 30);
        add(header);

        JButton backBtn = new JButton("← Back");
        backBtn.setBounds(20, 520, 120, 30);
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "BOOKING_STEP1"));
        add(backBtn);

        JButton nextBtn = new JButton("Next →");
        nextBtn.setBounds(700, 520, 120, 30);
        nextBtn.addActionListener(e -> goToStep3());
        add(nextBtn);

        totalLabel = new JLabel("Total: $0.00");
        totalLabel.setFont(new Font("Arial Black", Font.BOLD, 16));
        totalLabel.setBounds(350, 520, 200, 30);
        add(totalLabel);

        screenPanel = new JPanel();
        screenPanel.setBackground(new Color(0xfc7c38));
        screenPanel.setBounds(300, 50, 300, 30);
        add(screenPanel);


        screenLabel = new JLabel("SCREEN");
        screenLabel.setFont(new Font("Arial Black", Font.BOLD, 16));
        screenLabel.setForeground(Color.WHITE);
        screenLabel.setBounds(100, 15, 50, 50);
        screenPanel.add(screenLabel);

        seatPanel = new JPanel(new GridLayout(5, 5, 10, 10)); // 5x5 layout
        seatPanel.setBounds(300, 180, 300, 300);
        add(seatPanel);
    }

    private void loadSeats() {
        seatPanel.removeAll();

        Set<Integer> reservedSeats = getReservedSeatsFromData();

        for (int i = 1; i <= 25; i++) {
            JButton btn = new JButton(String.valueOf(i));
            final int seatNo = i;

            if (reservedSeats.contains(seatNo)) {
                btn.setBackground(Color.RED);
                btn.setEnabled(false);
            } else {
                btn.setBackground(Color.GREEN);
                btn.addActionListener(e -> toggleSeat(seatNo, btn));
            }

            seatPanel.add(btn);
        }
    }

    private Set<Integer> getReservedSeatsFromData() {
        Set<Integer> reserved = new HashSet<>();
        File file = new File(DATA_FILE);
        if (!file.exists()) return reserved;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length < 10) continue;

                String movie = parts[0].trim();
                String date = parts[1].trim();
                String place = parts[2].trim();
                String time = parts[3].trim();
                String ticket = parts[4].trim();

                if (movie.equalsIgnoreCase(bookingData.movieTitle) &&
                        date.equals(bookingData.date) &&
                        place.equalsIgnoreCase(bookingData.place) &&
                        time.equalsIgnoreCase(bookingData.time) &&
                        ticket.equalsIgnoreCase(bookingData.ticketType)) {

                    String[] seatNumbers = parts[9].split(",");
                    for (String s : seatNumbers) {
                        try {
                            reserved.add(Integer.parseInt(s.trim()));
                        } catch (NumberFormatException ignored) {}
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return reserved;
    }

    private void toggleSeat(int seatNo, JButton btn) {
        if (bookingData.selectedSeats.contains(seatNo)) {
            bookingData.selectedSeats.remove((Integer) seatNo);
            btn.setBackground(Color.GREEN);
        } else {
            bookingData.selectedSeats.add(seatNo);
            btn.setBackground(Color.YELLOW);
        }
        updateTotal();
    }

    private void updateTotal() {
        double price = 0;
        switch (bookingData.ticketType) {
            case "Normal": price = 1.99; break;
            case "Gold-VIP": price = 4.99; break;
            case "Diamond-Pass": price = 9.99; break;
        }
        double total = price * bookingData.selectedSeats.size();
        bookingData.price = total;
        bookingData.qty = bookingData.selectedSeats.size();
        totalLabel.setText(String.format("Total: $%.2f", total));
    }

    private void goToStep3() {
        if (bookingData.selectedSeats.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select at least one seat.");
            return;
        }

        ((MainSharedFrame) SwingUtilities.getWindowAncestor(this))
                .showBookingStep3(bookingData);
    }
}
