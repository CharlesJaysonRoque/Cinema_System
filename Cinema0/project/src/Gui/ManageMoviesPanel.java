package Gui;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ManageMoviesPanel extends JPanel {

    private JPanel moviesContainer;
    private final String MOVIE_FILE = "C:\\Users\\charl\\OneDrive\\Desktop\\IntelliJ-workspace\\Cinema0\\project\\src\\movie.txt";
    private final String BOOKING_FILE = "C:\\Users\\charl\\OneDrive\\Desktop\\IntelliJ-workspace\\Cinema0\\project\\src\\Data.txt";

    private final String PASS1 = "456";
    private final String PASS2 = "789";

    private MoviePanel moviePanel;

    public ManageMoviesPanel(MoviePanel moviePanel) {
        this.moviePanel = moviePanel;

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        moviesContainer = new JPanel();
        moviesContainer.setLayout(new BoxLayout(moviesContainer, BoxLayout.Y_AXIS));
        moviesContainer.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(moviesContainer);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        add(scrollPane, BorderLayout.CENTER);

        JPanel adminPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton addBtn = new JButton("Add Movie");
        addBtn.addActionListener(e -> addMovie());
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> loadMovies());
        adminPanel.add(addBtn);
        adminPanel.add(refreshBtn);
        add(adminPanel, BorderLayout.NORTH);

        loadMovies();
    }

    private void loadMovies() {
        moviesContainer.removeAll();

        List<String[]> movieList = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(MOVIE_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\\|");
                if (parts.length >= 3) movieList.add(parts);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading movies: " + e.getMessage());
            return;
        }

        for (String[] m : movieList) {
            addMoviePanel(m[2], m[0], m[1]);
        }

        moviesContainer.revalidate();
        moviesContainer.repaint();
    }

    private void addMoviePanel(String imagePath, String titleText, String descText) {
        JPanel moviePanelUI = new JPanel(new BorderLayout(15, 15));
        moviePanelUI.setPreferredSize(new Dimension(800, 200));
        moviePanelUI.setMaximumSize(new Dimension(Short.MAX_VALUE, 200));
        moviePanelUI.setBackground(Color.WHITE);
        moviePanelUI.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));

        JLabel img = new JLabel(new ImageIcon(new ImageIcon(imagePath)
                .getImage().getScaledInstance(140, 200, Image.SCALE_SMOOTH)));
        moviePanelUI.add(img, BorderLayout.WEST);

        JPanel info = new JPanel(null);
        info.setBackground(Color.WHITE);

        JLabel title = new JLabel(titleText);
        title.setFont(new Font("Arial Black", Font.BOLD, 18));
        title.setBounds(10, 10, 500, 30);

        JLabel description = new JLabel("<html><p style='width:500px;'>" + descText + "</p></html>");
        description.setFont(new Font("Arial", Font.PLAIN, 14));
        description.setBounds(10, 50, 500, 80);

        JButton editBtn = new JButton("Edit");
        editBtn.setBounds(10, 140, 80, 30);
        editBtn.addActionListener(e -> editMovie(titleText, descText, imagePath));

        JButton deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(100, 140, 80, 30);
        deleteBtn.addActionListener(e -> deleteMovie(titleText, descText, imagePath));

        info.add(title);
        info.add(description);
        info.add(editBtn);
        info.add(deleteBtn);

        moviePanelUI.add(info, BorderLayout.CENTER);

        moviesContainer.add(moviePanelUI);
        moviesContainer.add(Box.createVerticalStrut(15));
    }

    private boolean checkPasswords() {
        String p1 = JOptionPane.showInputDialog(this, "Enter Password 1:");
        if (!PASS1.equals(p1)) return false;
        String p2 = JOptionPane.showInputDialog(this, "Enter Password 2:");
        return PASS2.equals(p2);
    }

    private void addMovie() {
        if (!checkPasswords()) return;

        String title = JOptionPane.showInputDialog(this, "Enter movie title:");
        if (title == null || title.trim().isEmpty()) return;

        String desc = JOptionPane.showInputDialog(this, "Enter movie description:");
        if (desc == null) desc = "";

        JFileChooser chooser = new JFileChooser();
        int option = chooser.showOpenDialog(this);
        if (option != JFileChooser.APPROVE_OPTION) return;
        String poster = chooser.getSelectedFile().getAbsolutePath();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(MOVIE_FILE, true))) {
            bw.write(title + "|" + desc + "|" + poster);
            bw.newLine();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving movie: " + e.getMessage());
        }

        loadMovies();
    }

    private void editMovie(String oldTitle, String oldDesc, String oldPoster) {
        if (!checkPasswords()) return;

        String newTitle = JOptionPane.showInputDialog(this, "Edit title:", oldTitle);
        if (newTitle == null) return;

        String newDesc = JOptionPane.showInputDialog(this, "Edit description:", oldDesc);
        if (newDesc == null) newDesc = oldDesc;

        int choice = JOptionPane.showConfirmDialog(this, "Change poster?", "Poster", JOptionPane.YES_NO_OPTION);
        String newPoster = oldPoster;
        if (choice == JOptionPane.YES_OPTION) {
            JFileChooser chooser = new JFileChooser();
            int option = chooser.showOpenDialog(this);
            if (option == JFileChooser.APPROVE_OPTION) newPoster = chooser.getSelectedFile().getAbsolutePath();
        }

        updateMovieFile(oldTitle, oldDesc, oldPoster, newTitle, newDesc, newPoster);

        if (!oldTitle.equals(newTitle)) renameBookingsMovie(oldTitle, newTitle);

        loadMovies();
    }

    private void deleteMovie(String title, String desc, String poster) {
        if (!checkPasswords()) return;

        int confirm = JOptionPane.showConfirmDialog(this, "Delete this movie and all its bookings?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        updateMovieFile(title, desc, poster, null, null, null);

        deleteBookingsMovie(title);

        loadMovies();
    }

    private void updateMovieFile(String oldTitle, String oldDesc, String oldPoster,
                                 String newTitle, String newDesc, String newPoster) {
        try {
            File inputFile = new File(MOVIE_FILE);
            File tempFile = new File("temp_movie.txt");

            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 3) {
                    if (parts[0].equals(oldTitle) && parts[1].equals(oldDesc) && parts[2].equals(oldPoster)) {
                        if (newTitle != null) {
                            writer.write(newTitle + "|" + newDesc + "|" + newPoster);
                            writer.newLine();
                        }
                    } else {
                        writer.write(line);
                        writer.newLine();
                    }
                }
            }

            writer.close();
            reader.close();

            inputFile.delete();
            tempFile.renameTo(inputFile);

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error updating movie: " + e.getMessage());
        }
    }

    private void renameBookingsMovie(String oldTitle, String newTitle) {
        File inputFile = new File(BOOKING_FILE);
        File tempFile = new File("temp_booking.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(oldTitle + "|")) {
                    line = newTitle + line.substring(oldTitle.length());
                }
                writer.write(line + System.lineSeparator());
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error renaming bookings: " + e.getMessage());
            return;
        }

        inputFile.delete();
        tempFile.renameTo(inputFile);
    }

    private void deleteBookingsMovie(String title) {
        File inputFile = new File(BOOKING_FILE);
        File tempFile = new File("temp_booking.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(title + "|")) continue;
                writer.write(line + System.lineSeparator());
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error deleting bookings: " + e.getMessage());
            return;
        }

        inputFile.delete();
        tempFile.renameTo(inputFile);
    }
}
