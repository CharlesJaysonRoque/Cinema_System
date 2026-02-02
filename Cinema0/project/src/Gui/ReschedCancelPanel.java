package Gui;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class ReschedCancelPanel extends JPanel {

    private MainSharedFrame frame;
    private JComboBox<String> movieBox, placeBox, timeBox, ticketBox, seatBox;
    private JTextField nameField, phoneField;
    private JSpinner dateSpinner;

    private static final String DATA_FILE = "C:\\Users\\charl\\OneDrive\\Desktop\\IntelliJ-workspace\\Cinema0\\Data.txt";

    public ReschedCancelPanel(MainSharedFrame frame) {
        this.frame = frame;
        setLayout(null);
        setBackground(Color.WHITE);

        setupTopNav();
        setupForm();
        setupButtons();
        refreshMoviesTimer();
    }

    private void setupTopNav() {
        JPanel top = new JPanel(null);
        top.setBounds(0, 0, 900, 100);
        top.setBackground(Color.RED);
        add(top);

        JLabel title = new JLabel("CINEMA");
        title.setBounds(20, 25, 150, 50);
        title.setFont(new Font("Arial Black", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        top.add(title);

        JButton homeBtn = makeNavButton("HOME", 200, 50, () -> frame.switchPanel("HOME"));
        JButton movieBtn = makeNavButton("MOVIE", 370, 50, () -> frame.switchPanel("MOVIE"));
        JButton reschedBtnNav = makeNavButton("RESCHEDULE", 540, 50, () -> frame.switchPanel("RESCHEDULE"));
        JButton loginBtn = makeNavButton("LOGIN", 740, 10, () -> frame.switchPanel("LOGIN"));
        top.add(homeBtn); top.add(movieBtn); top.add(reschedBtnNav); top.add(loginBtn);
    }

    private void setupForm() {
        int left = 50, topY = 130;

        addLabel("Name:", left, topY); nameField = addTextField(left + 130, topY);
        addLabel("Phone:", left, topY + 40); phoneField = addTextField(left + 130, topY + 40);
        addLabel("Movie:", left, topY + 80); movieBox = addComboBox(left + 130, topY + 80, new String[]{});
        addLabel("Date:", left, topY + 120);
        dateSpinner = new JSpinner(new SpinnerDateModel());
        dateSpinner.setEditor(new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd"));
        dateSpinner.setBounds(left + 130, topY + 120, 200, 25);
        add(dateSpinner);

        addLabel("Place:", left, topY + 160);
        placeBox = addComboBox(left + 130, topY + 160, new String[]{"Cinema 1 - Bolton", "Cinema 2 - Matina"});
        addLabel("Time:", left, topY + 200);
        timeBox = addComboBox(left + 130, topY + 200,
                new String[]{"7AM - 10AM", "10AM - 1PM", "1PM - 4PM", "4PM - 7PM", "7PM - 10PM"});
        addLabel("Ticket Type:", left, topY + 240);
        ticketBox = addComboBox(left + 130, topY + 240, new String[]{"Normal", "Gold-VIP", "Diamond-Pass"});

        addLabel("Select Seat:", left, topY + 280);
        seatBox = addComboBox(left + 130, topY + 280, new String[]{});

        JButton loadSeatsBtn = new JButton("Load Seats");
        loadSeatsBtn.setBounds(left + 350, topY + 280, 120, 25);
        loadSeatsBtn.addActionListener(e -> loadSeatsForCustomer());
        add(loadSeatsBtn);
    }

    private void clearFields() {
        nameField.setText("");
        phoneField.setText("");
    }

    private void setupButtons() {
        int left = 50, topY = 450;

        JButton cancelButton = new JButton("Cancel Seat");
        cancelButton.setBounds(left, topY, 150, 25);
        cancelButton.addActionListener(e -> handleCancel());
        add(cancelButton);

        JButton cancelAllButton = new JButton("Cancel All");
        cancelAllButton.setBounds(left + 160, topY, 150, 25);
        cancelAllButton.addActionListener(e -> {handleCancelAll(); clearFields();});
        add(cancelAllButton);

        JButton reschedButton = new JButton("Reschedule");
        reschedButton.setBounds(left + 320, topY, 150, 25);
        reschedButton.addActionListener(e -> handleReschedule());
        add(reschedButton);
    }

    private void refreshMoviesTimer() {
        new javax.swing.Timer(1000, e -> loadMoviesFromData()).start();
    }

    private void addLabel(String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setBounds(x, y, 120, 25);
        add(lbl);
    }

    private JTextField addTextField(int x, int y) {
        JTextField tf = new JTextField();
        tf.setBounds(x, y, 200, 25);
        add(tf);
        return tf;
    }

    private JComboBox<String> addComboBox(int x, int y, String[] items) {
        JComboBox<String> cb = new JComboBox<>(items);
        cb.setBounds(x, y, 200, 25);
        add(cb);
        return cb;
    }

    private JButton makeNavButton(String text, int x, int y, Runnable action) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, 150, 35);
        btn.setBackground(Color.RED); btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial Black", Font.PLAIN, 14));
        btn.setBorderPainted(false); btn.setFocusPainted(false); btn.setOpaque(true);
        btn.addActionListener(e -> {
            action.run();
            clearFields();
        });
        return btn;
    }

    private void loadMoviesFromData() {
        movieBox.removeAllItems();
        File file = new File(DATA_FILE);
        if (!file.exists()) return;

        Set<String> movies = new HashSet<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length < 3) continue;
                movies.add(parts[0].trim());
            }
        } catch (IOException e) { e.printStackTrace(); }

        for (String m : movies) movieBox.addItem(m);
    }

    private void loadSeatsForCustomer() {
        seatBox.removeAllItems();
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String movie = (String) movieBox.getSelectedItem();
        String date = new SimpleDateFormat("yyyy-MM-dd").format((Date) dateSpinner.getValue());
        String place = (String) placeBox.getSelectedItem();
        String time = (String) timeBox.getSelectedItem();
        String ticket = (String) ticketBox.getSelectedItem();

        if (name.isEmpty() || phone.isEmpty() || movie == null) {
            JOptionPane.showMessageDialog(this, "Enter all required fields first!");
            return;
        }

        Set<Integer> seats = new TreeSet<>();
        try (BufferedReader br = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length < 10) continue;
                if (parts[7].equalsIgnoreCase(name) &&
                        parts[8].equals(phone) &&
                        parts[0].equalsIgnoreCase(movie) &&
                        parts[1].equals(date) &&
                        parts[2].equalsIgnoreCase(place) &&
                        parts[3].equals(time) &&
                        parts[4].equalsIgnoreCase(ticket)) {

                    String[] seatArr = parts[9].split(",");
                    for (String s : seatArr) seats.add(Integer.parseInt(s.trim()));
                }
            }
        } catch (IOException e) { e.printStackTrace(); }

        if (seats.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No seats found for this customer!");
            return;
        }
        for (Integer s : seats) seatBox.addItem(String.valueOf(s));
    }

    private void handleCancel() {
        String seatStr = (String) seatBox.getSelectedItem();
        if (seatStr == null) {
            JOptionPane.showMessageDialog(this, "Select a seat to cancel first!");
            return;
        }
        int seatNum = Integer.parseInt(seatStr);

        ArrayList<Integer> oneSeatList = new ArrayList<>();
        oneSeatList.add(seatNum);
        cancelSeats(oneSeatList);
    }

    private void handleCancelAll() {
        ArrayList<Integer> allSeats = new ArrayList<>();
        for (int i = 0; i < seatBox.getItemCount(); i++)
            allSeats.add(Integer.parseInt((String) seatBox.getItemAt(i)));
        if (!allSeats.isEmpty()) cancelSeats(allSeats);
    }

    private void cancelSeats(ArrayList<Integer> seatsToCancel) {
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String movie = (String) movieBox.getSelectedItem();
        String date = new SimpleDateFormat("yyyy-MM-dd").format((Date) dateSpinner.getValue());
        String place = (String) placeBox.getSelectedItem();
        String time = (String) timeBox.getSelectedItem();
        String ticket = (String) ticketBox.getSelectedItem();

        boolean removedFromData = removeSeatsFromData(name, phone, movie, date, place, time, ticket, seatsToCancel);

        if (removedFromData) {
            JOptionPane.showMessageDialog(this, "Seat(s) successfully canceled!");
            loadSeatsForCustomer();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Seat cancellation failed!");
        }
    }

    private boolean removeSeatsFromData(String name, String phone, String movie, String date, String place,
                                        String time, String ticket, ArrayList<Integer> seatsToCancel) {
        boolean changed = false;
        ArrayList<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length < 10) { lines.add(line); continue; }
                if (parts[7].equalsIgnoreCase(name) &&
                        parts[8].equals(phone) &&
                        parts[0].equalsIgnoreCase(movie) &&
                        parts[1].equals(date) &&
                        parts[2].equalsIgnoreCase(place) &&
                        parts[3].equals(time) &&
                        parts[4].equalsIgnoreCase(ticket)) {

                    ArrayList<String> seatList = new ArrayList<>(Arrays.asList(parts[9].split(",")));
                    seatList.removeIf(s -> seatsToCancel.contains(Integer.parseInt(s.trim())));
                    if (seatList.isEmpty()) {
                        changed = true;
                        JOptionPane.showMessageDialog(this, "Last seat is canceled. Booking removed!");
                        continue;
                    }
                    parts[9] = String.join(",", seatList);
                    line = String.join("|", parts);
                    changed = true;

                }
                lines.add(line);
            }
        } catch (IOException e) { e.printStackTrace(); }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(DATA_FILE))) {
            for (String l : lines) { bw.write(l); bw.newLine(); }
        } catch (IOException e) { e.printStackTrace(); }
        return changed;
    }

    private void handleReschedule() {
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String movie = (String) movieBox.getSelectedItem();
        String date = new SimpleDateFormat("yyyy-MM-dd").format((Date) dateSpinner.getValue());
        String place = (String) placeBox.getSelectedItem();
        String time = (String) timeBox.getSelectedItem();
        String ticket = (String) ticketBox.getSelectedItem();

        if (name.isEmpty() || phone.isEmpty() || movie == null) {
            JOptionPane.showMessageDialog(this, "Enter all required fields first!");
            return;
        }

        JPanel panel = new JPanel(new GridLayout(2,2));
        panel.add(new JLabel("New Date:"));
        JSpinner newDateSpinner = new JSpinner(new SpinnerDateModel());
        newDateSpinner.setEditor(new JSpinner.DateEditor(newDateSpinner, "yyyy-MM-dd"));
        panel.add(newDateSpinner);

        panel.add(new JLabel("New Time:"));
        JComboBox<String> newTimeBox = new JComboBox<>(new String[]{
                "7AM - 10AM", "10AM - 1PM", "1PM - 4PM", "4PM - 7PM", "7PM - 10PM"});
        panel.add(newTimeBox);

        int res = JOptionPane.showConfirmDialog(this, panel, "Select new date & time", JOptionPane.OK_CANCEL_OPTION);
        if (res != JOptionPane.OK_OPTION) return;

        String newDate = new SimpleDateFormat("yyyy-MM-dd").format((Date) newDateSpinner.getValue());
        String newTime = (String) newTimeBox.getSelectedItem();

        boolean dataChanged = updateBookingInData(name, phone, movie, date, place, time, ticket, newDate, newTime);

        if (dataChanged) {
            JOptionPane.showMessageDialog(this, "Booking successfully rescheduled!");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Reschedule failed! Booking not found.");
        }
    }

    private boolean updateBookingInData(String name, String phone, String movie, String oldDate,
                                        String place, String oldTime, String ticket,
                                        String newDate, String newTime) {
        boolean changed = false;
        ArrayList<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length < 10) { lines.add(line); continue; }
                if (parts[7].equalsIgnoreCase(name) &&
                        parts[8].equals(phone) &&
                        parts[0].equalsIgnoreCase(movie) &&
                        parts[1].equals(oldDate) &&
                        parts[2].equalsIgnoreCase(place) &&
                        parts[3].equals(oldTime) &&
                        parts[4].equalsIgnoreCase(ticket)) {

                    parts[1] = newDate; parts[3] = newTime; changed = true;
                    line = String.join("|", parts);
                }
                lines.add(line);
            }
        } catch (IOException e) { e.printStackTrace(); }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(DATA_FILE))) {
            for (String l : lines) { bw.write(l); bw.newLine(); }
        } catch (IOException e) { e.printStackTrace(); }
        return changed;
    }
}
