package Gui;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.List;
import java.util.ArrayList;

public class MoviePanel extends JPanel {

    private MainSharedFrame frame;
    private JPanel moviesContainer;
    private long lastModified = 0;

    public MoviePanel(MainSharedFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JPanel top = new JPanel(null);
        top.setPreferredSize(new Dimension(900, 100));
        top.setBackground(Color.RED);

        JLabel titleLabel = new JLabel("CINEMA");
        titleLabel.setBounds(20, 25, 150, 50);
        titleLabel.setFont(new Font("Arial Black", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        top.add(titleLabel);

        JButton homeBtn = makeNavButton("HOME", 200, 50, () -> frame.switchPanel("HOME"));
        JButton movieBtn = makeNavButton("MOVIE", 370, 50, () -> frame.switchPanel("MOVIE"));
        JButton reschedBtn = makeNavButton("RESCHEDULE", 540, 50, () -> frame.switchPanel("RESCHEDULE"));
        JButton loginBtn = makeNavButton("LOGIN", 740, 10, () -> frame.switchPanel("LOGIN"));

        top.add(homeBtn);
        top.add(movieBtn);
        top.add(reschedBtn);
        top.add(loginBtn);

        add(top, BorderLayout.NORTH);

        moviesContainer = new JPanel();
        moviesContainer.setLayout(new BoxLayout(moviesContainer, BoxLayout.Y_AXIS));
        moviesContainer.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(moviesContainer);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        add(scrollPane, BorderLayout.CENTER);

        loadMoviesFromFile();

        Timer timer = new Timer(2000, e -> autoRefresh());
        timer.start();
    }

    public void loadMoviesFromFile() {
        moviesContainer.removeAll();

        List<String[]> movieList = new ArrayList<>();
        File movieFile = new File("C:\\Users\\charl\\OneDrive\\Desktop\\IntelliJ-workspace\\Cinema0\\project\\src\\movie.txt");
        if (!movieFile.exists()) return;

        lastModified = movieFile.lastModified();

        try (BufferedReader br = new BufferedReader(new FileReader(movieFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\\|");
                if (parts.length >= 3) movieList.add(parts);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        for (String[] m : movieList) {
            addMoviePanel(m[2], m[0], m[1]);
        }

        moviesContainer.revalidate();
        moviesContainer.repaint();
    }

    private void autoRefresh() {
        File movieFile = new File("C:\\Users\\charl\\OneDrive\\Desktop\\IntelliJ-workspace\\Cinema0\\project\\src\\movie.txt");
        if (!movieFile.exists()) return;

        long mod = movieFile.lastModified();
        if (mod != lastModified) {
            loadMoviesFromFile();
        }
    }

    private void addMoviePanel(String imagePath, String titleText, String descText) {
        JPanel moviePanel = new JPanel(new BorderLayout(15, 15));
        moviePanel.setPreferredSize(new Dimension(800, 200));
        moviePanel.setMaximumSize(new Dimension(Short.MAX_VALUE, 200));
        moviePanel.setBackground(Color.WHITE);
        moviePanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));

        JLabel img = new JLabel(new ImageIcon(new ImageIcon(imagePath)
                .getImage().getScaledInstance(140, 200, Image.SCALE_SMOOTH)));
        moviePanel.add(img, BorderLayout.WEST);

        JPanel info = new JPanel(null);
        info.setBackground(Color.WHITE);

        JLabel title = new JLabel(titleText);
        title.setFont(new Font("Arial Black", Font.BOLD, 18));
        title.setBounds(10, 10, 500, 30);

        JLabel description = new JLabel("<html><p style='width:500px;'>" + descText + "</p></html>");
        description.setFont(new Font("Arial", Font.PLAIN, 14));
        description.setBounds(10, 50, 500, 80);

        JButton bookBtn = new JButton("Book This Movie");
        bookBtn.setBounds(10, 140, 190, 30);
        bookBtn.setBackground(Color.RED);
        bookBtn.setForeground(Color.WHITE);
        bookBtn.setFont(new Font("Arial Black", Font.PLAIN, 16));
        bookBtn.setFocusPainted(false);
        bookBtn.setBorderPainted(false);
        bookBtn.setOpaque(true);
        bookBtn.addActionListener(e -> frame.showBookingStep1(titleText,descText,imagePath));

        info.add(title);
        info.add(description);
        info.add(bookBtn);

        moviePanel.add(info, BorderLayout.CENTER);

        moviesContainer.add(moviePanel);
        moviesContainer.add(Box.createVerticalStrut(15));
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
