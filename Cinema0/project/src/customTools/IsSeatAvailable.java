package customTools;

import java.util.Objects;

public class IsSeatAvailable {
    private String movie;
    private String date;
    private String time;
    private String place;
    private String ticketType;

    public IsSeatAvailable(String movie, String date, String time, String place, String ticketType) {
        this.movie = movie;
        this.date = date;
        this.time = time;
        this.place = place;
        this.ticketType = ticketType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof IsSeatAvailable)) return false;
        IsSeatAvailable key = (IsSeatAvailable) o;
        return movie.equals(key.movie) &&
                date.equals(key.date) &&
                time.equals(key.time) &&
                place.equals(key.place) &&
                ticketType.equals(key.ticketType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(movie, date, time, place, ticketType);
    }
}

