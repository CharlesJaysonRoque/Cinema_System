package customTools;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    private static final String BOOKING_FILE = "C:\\Users\\charl\\OneDrive\\Desktop\\IntelliJ-workspace\\Cinema0\\project\\src\\Data.txt";
    private static final String MOVIE_FILE = "C:\\Users\\charl\\OneDrive\\Desktop\\IntelliJ-workspace\\Cinema0\\project\\src\\movie.txt";

    public static void saveBooking(String name, String phone, String place,
                                   String time, String ticketType, int quantity, double total) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(BOOKING_FILE, true))) {
            bw.write(name + "|" + phone + "|" + place + "|" + time + "|" + ticketType + "|" + quantity + "|" + total);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<String[]> loadBookings() {
        List<String[]> bookings = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(BOOKING_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 7) {
                    bookings.add(parts);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return bookings;
    }

    public static void overwriteBookings(List<String[]> updatedBookings) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(BOOKING_FILE))) {
            for (String[] booking : updatedBookings) {
                bw.write(String.join("|", booking));
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void saveMovie(String title, String desc, String posterPath) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(MOVIE_FILE, true))) {
            bw.write(title + "|" + desc + "|" + posterPath);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<String[]> loadMovies() {
        List<String[]> movies = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(MOVIE_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 3) {
                    movies.add(parts);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return movies;
    }

    public static void overwriteMovies(List<String[]> updatedMovies) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(MOVIE_FILE))) {
            for (String[] movie : updatedMovies) {
                bw.write(String.join("|", movie));
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
