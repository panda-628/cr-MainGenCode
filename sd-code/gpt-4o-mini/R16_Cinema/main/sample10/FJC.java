import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a movie with a title and associated movie shows.
 */
class Movie {
    private String title;
    private List<MovieShow> shows;

public Movie() {
        this.shows = new ArrayList<>();
    }
    public Movie(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<MovieShow> getShows() {
        return shows;
    }

    public void addShow(MovieShow show) {
        shows.add(show);
        show.setMovie(this);
    }
}

/**
 * Represents a specific movie show with a date, total tickets, and booked tickets.
 */
class MovieShow {
    private Movie movie;
    private Date startTime;
    private int totalTickets;
    private int bookedTickets;

public MovieShow() {
        this.bookedTickets = 0;
    }
    public MovieShow(Date startTime, int totalTickets) {
        this.startTime = startTime;
        this.totalTickets = totalTickets;
        this.bookedTickets = 0;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public int getBookedTickets() {
        return bookedTickets;
    }

    public boolean reserveTickets(int quantity) {
        if (quantity > 0 && (bookedTickets + quantity <= totalTickets)) {
            bookedTickets += quantity;
            return true;
        }
        return false;
    }

    public int availableTickets() {
        return totalTickets - bookedTickets;
    }
}

/**
 * Represents a ticket for a movie show.
 */
class Ticket {
    private MovieShow movieShow;
    private String userName;
    private String userEmail;

public Ticket() {
    }
    public Ticket(MovieShow movieShow, String userName, String userEmail) {
        this.movieShow = movieShow;
        this.userName = userName;
        this.userEmail = userEmail;
    }

    // getters and setters
}

/**
 * Represents an order made by a user for movie tickets.
 */
class Order {
    private String userName;
    private String userEmail;
    private int ticketQuantity;
    private boolean needsReminder;
    private MovieShow movieShow;

public Order() {
    }
    public Order(String userName, String userEmail, int ticketQuantity, boolean needsReminder) {
        this.userName = userName;
        this.userEmail = userEmail;
        this.ticketQuantity = ticketQuantity;
        this.needsReminder = needsReminder;
    }

    public boolean isOrderFeasible(MovieShow movieShow) {
        Date currentDate = new Date();
        long timeDifference = movieShow.getStartTime().getTime() - currentDate.getTime();
        return ticketQuantity > 0 && ticketQuantity <= movieShow.availableTickets() && timeDifference > 15 * 60 * 1000;
    }

    public boolean processOrder(MovieShow movieShow) {
        if (isOrderFeasible(movieShow)) {
            if (movieShow.reserveTickets(ticketQuantity)) {
                // Create tickets
                for (int i = 0; i < ticketQuantity; i++) {
                    new Ticket(movieShow, userName, userEmail);
                }
                return true; // Order processed successfully
            }
        }
        return false; // Order processing failed
    }

    public String createConfirmation() {
        return "Order for " + ticketQuantity + " tickets for " + movieShow.getMovie().getTitle() +
               " at " + movieShow.getStartTime() + " confirmed for user " + userName + ".";
    }

    // getters and setters
}

/**
 * Utility class for date handling.
 */
class DateUtil {
public DateUtil() {
    }
    public static Date parseDate(String dateStr) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.parse(dateStr);
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:58:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
