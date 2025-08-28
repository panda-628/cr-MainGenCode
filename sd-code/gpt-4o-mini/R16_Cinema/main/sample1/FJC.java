import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a movie with a title and a list of shows.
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
        this.shows.add(show);
    }

    /**
     * Adds a new show for the movie.
     * @param newShow The new movie show to be added.
     * @return true if the show was added successfully, false if there was a conflict.
     */
    public boolean addMovieShow(MovieShow newShow) {
        for (MovieShow show : shows) {
            if (show.conflictsWith(newShow)) {
                return false; // Conflict exists
            }
        }
        shows.add(newShow);
        return true; // Show added successfully
    }
}

/**
 * Represents a movie show with a start time, total tickets, and orders.
 */
class MovieShow {
    private String startTime;
    private int totalTickets;
    private int bookedTickets;
    private Movie movie;

public MovieShow() {
        this.bookedTickets = 0;
    }
    public MovieShow(String startTime, int totalTickets, Movie movie) {
        this.startTime = startTime;
        this.totalTickets = totalTickets;
        this.bookedTickets = 0;
        this.movie = movie;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public int getAvailableTickets() {
        return totalTickets - bookedTickets;
    }

    public boolean orderTickets(int quantity) {
        if (quantity <= getAvailableTickets()) {
            bookedTickets += quantity;
            return true; // Tickets successfully booked
        }
        return false; // Not enough tickets
    }

    /**
     * Checks if the new show conflicts with this show.
     * @param newShow The new movie show to check against.
     * @return true if there is a conflict, false otherwise.
     */
    public boolean conflictsWith(MovieShow newShow) {
        // Assuming the start time format is "yyyy-MM-dd HH:mm:ss"
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date thisStartTime = sdf.parse(this.startTime);
            Date newStartTime = sdf.parse(newShow.getStartTime());
            return thisStartTime.equals(newStartTime); // Simple conflict check
        } catch (ParseException e) {
            return false; // In case of parsing error, no conflict
        }
    }
}

/**
 * Represents a ticket order made by a user.
 */
class TicketOrder {
    private String userName;
    private String userEmail;
    private int ticketQuantity;
    private boolean reminderNeeded;
    private MovieShow movieShow;

public TicketOrder() {
    }
    public TicketOrder(String userName, String userEmail, int ticketQuantity, boolean reminderNeeded, MovieShow movieShow) {
        this.userName = userName;
        this.userEmail = userEmail;
        this.ticketQuantity = ticketQuantity;
        this.reminderNeeded = reminderNeeded;
        this.movieShow = movieShow;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public int getTicketQuantity() {
        return ticketQuantity;
    }

    public void setTicketQuantity(int ticketQuantity) {
        this.ticketQuantity = ticketQuantity;
    }

    public boolean isReminderNeeded() {
        return reminderNeeded;
    }

    public void setReminderNeeded(boolean reminderNeeded) {
        this.reminderNeeded = reminderNeeded;
    }

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public void setMovieShow(MovieShow movieShow) {
        this.movieShow = movieShow;
    }

    /**
     * Processes the ticket order for a user.
     * @return true if the order was processed successfully, false otherwise.
     */
    public boolean processOrder() {
        if (isOrderValid() && movieShow.orderTickets(ticketQuantity)) {
            // Here we would generate tickets and confirmations
            return true; // Order processed successfully
        }
        return false; // Order could not be processed
    }

    /**
     * Validates the order information.
     * @return true if the order information is valid, false otherwise.
     */
    private boolean isOrderValid() {
        if (userName == null || userEmail == null || ticketQuantity <= 0 || ticketQuantity > movieShow.getAvailableTickets()) {
            return false; // Invalid order information
        }
        // Additional validation can be added here
        return true;
    }
}

/**
 * Represents an individual ticket.
 */
class Ticket {
    private TicketOrder order;

public Ticket() {
    }
    public Ticket(TicketOrder order) {
        this.order = order;
    }

    public TicketOrder getOrder() {
        return order;
    }

    public void setOrder(TicketOrder order) {
        this.order = order;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:59:21
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
