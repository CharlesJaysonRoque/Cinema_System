package Gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class BookingListPanel extends JPanel {

    private final String DATA_FILE = "C:\\Users\\charl\\OneDrive\\Desktop\\IntelliJ-workspace\\Cinema0\\Data.txt";
    private JTable table;
    private DefaultTableModel model;
    private JComboBox<String> filterTypeBox;
    private JComboBox<String> timeBox;
    private JSpinner dateSpinner;

    public BookingListPanel() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JLabel header = new JLabel("Booking List / Waitlist");
        header.setFont(new Font("Arial Black", Font.PLAIN, 16));
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(header, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"Movie","Date","Place","Time","Ticket","Qty","Price","Name","Phone","Seats"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        filterTypeBox = new JComboBox<>(new String[]{"All", "By Time", "By Date"});
        controlPanel.add(new JLabel("Filter:"));
        controlPanel.add(filterTypeBox);

        timeBox = new JComboBox<>(new String[]{
                "7am-10am","10am-1pm","1pm-4pm","4pm-7pm","7pm-10pm"
        });
        timeBox.setVisible(false);
        controlPanel.add(timeBox);

        dateSpinner = new JSpinner(new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH));
        dateSpinner.setEditor(new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd"));
        dateSpinner.setVisible(false);
        controlPanel.add(dateSpinner);

        JButton applyBtn = new JButton("Apply and Refresh");
        applyBtn.addActionListener(e -> applyFilter());
        controlPanel.add(applyBtn);

        add(controlPanel, BorderLayout.SOUTH);

        filterTypeBox.addActionListener(e -> {
            String type = (String) filterTypeBox.getSelectedItem();
            timeBox.setVisible("By Time".equals(type));
            dateSpinner.setVisible("By Date".equals(type));
            revalidate();
            repaint();
        });

        loadBookings(null, null, null);
    }

    private void loadBookings(String filterType, String filterValue, String filterDate) {
        model.setRowCount(0);
        File file = new File(DATA_FILE);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\\|");
                if (parts.length >= 10) {
                    String movie = parts[0];
                    String date = parts[1];
                    String place = parts[2];
                    String time = parts[3];
                    String ticket = parts[4];
                    String qty = parts[5];
                    String price = parts[6];
                    String name = parts[7];
                    String phone = parts[8];
                    String seats = parts[9];

                    boolean include = true;
                    if ("By Time".equals(filterType) && !time.equals(filterValue)) {
                        include = false;
                    } else if ("By Date".equals(filterType) && !date.equals(filterDate)) {
                        include = false;
                    }

                    if (include) {
                        model.addRow(new Object[]{
                                movie, date, place, time, ticket, qty, price, name, phone, seats
                        });
                    }
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading bookings: " + e.getMessage());
        }
    }

    private void applyFilter() {
        String type = (String) filterTypeBox.getSelectedItem();
        if ("All".equals(type)) {
            loadBookings(null, null, null);
        } else if ("By Time".equals(type)) {
            String time = (String) timeBox.getSelectedItem();
            loadBookings("By Time", time, null);
        } else if ("By Date".equals(type)) {
            String date = new SimpleDateFormat("yyyy-MM-dd").format((Date) dateSpinner.getValue());
            loadBookings("By Date", null, date);
        }
    }
}
