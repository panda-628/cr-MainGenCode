import java.util.ArrayList;
import java.util.List;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Represents a movie with associated shows.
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

    public List<MovieShow> getShows() {
        return shows;
    }

    public void addShow(MovieShow show) {
        shows.add(show);
        show.setMovie(this); // Set back-reference
    }

    public List<MovieShow> getShowsByDate(String date) {
        List<MovieShow> result = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date targetDate = sdf.parse(date);
            for (MovieShow show : shows) {
                if (show.getStartTime().compareTo(targetDate) == 0) {
                    result.add(show);
                }
            }
        } catch (ParseException e) {
            // Handle parsing error
        }
        return result;
    }
}

/**
 * Represents a specific show of a movie.
 */
class MovieShow {
    private Date startTime;
    private int totalTickets;
    private int orderedTickets = 0;
    private Movie movie;

public MovieShow() {
    }
    public MovieShow(Date startTime, int totalTickets) {
        this.startTime = startTime;
        this.totalTickets = totalTickets;
    }

    public Date getStartTime() {
        return startTime;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public int getOrderedTickets() {
        return orderedTickets;
    }

    public Movie getMovie() {
        return movie;
    }

    void setMovie(Movie movie) {
        this.movie = movie;
    }

    /**
     * Check if an order can be fulfilled.
     * @param numberOfTickets The number of tickets to order.
     * @param currentDate The current date and time.
     * @return True if the order can be fulfilled, false otherwise.
     */
    public boolean checkOrderFeasibility(int numberOfTickets, Date currentDate) {
        long difference = startTime.getTime() - currentDate.getTime();
        long minutesUntilShow = difference / (1000 * 60);
        return numberOfTickets > 0 && numberOfTickets <= (totalTickets - orderedTickets)
                && minutesUntilShow > 15; // Must be at least 15 minutes before show
    }

    /**
     * Reserve the tickets for the show.
     * @param numberOfTickets The number of tickets to reserve.
     * @return True if tickets were successfully reserved, false otherwise.
     */
    public boolean reserveTickets(int numberOfTickets) {
        if (checkOrderFeasibility(numberOfTickets, new Date())) {
            orderedTickets += numberOfTickets;
            return true;
        }
        return false;
    }

    /**
     * Calculate the attendance rate for the show.
     * @return The attendance rate as a double.
     */
    public double calculateAttendanceRate() {
        if (startTime.after(new Date())) {
            return 0.0; // Unstarted shows count as 0 tickets
        }
        return totalTickets == 0 ? 0.0 : (double) orderedTickets / totalTickets;
    }
}

/**
 * Represents a user who can place ticket orders.
 */
class User {
    private String name;
    private String email;
    private boolean reminderNeeded;
    private List<TicketOrder> ticketOrders;

public User() {
        this.ticketOrders = new ArrayList<>();
    }
    public User(String name, String email, boolean reminderNeeded) {
        this.name = name;
        this.email = email;
        this.reminderNeeded = reminderNeeded;
        this.ticketOrders = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public boolean isReminderNeeded() {
        return reminderNeeded;
    }

    public List<TicketOrder> getTicketOrders() {
        return ticketOrders;
    }

    /**
     * Create a ticket order for a specific movie show.
     * @param movieShow The movie show for which tickets are being ordered.
     * @param numberOfTickets The number of tickets to order.
     * @return A confirmation message if successful, or an error message if not.
     */
    public String createOrder(MovieShow movieShow, int numberOfTickets) {
        TicketOrder order = new TicketOrder(this, movieShow, numberOfTickets);
        boolean success = order.processOrder();
        ticketOrders.add(order);
        return success ? order.createConfirmation() : "Order could not be processed.";
    }
}

/**
 * Represents a ticket order made by a user.
 */
class TicketOrder {
    private User user;
    private MovieShow movieShow;
    private int numberOfTickets;

public TicketOrder() {
    }
    public TicketOrder(User user, MovieShow movieShow, int numberOfTickets) {
        this.user = user;
        this.movieShow = movieShow;
        this.numberOfTickets = numberOfTickets;
    }

    /**
     * Process the order for tickets.
     * @return True if the order was processed successfully, false otherwise.
     */
    public boolean processOrder() {
        return movieShow.reserveTickets(numberOfTickets);
    }

    /**
     * Create a confirmation message for the order.
     * @return A string summarizing the order details.
     */
    public String createConfirmation() {
        return "Order confirmed for " + numberOfTickets + " tickets for " +
               movieShow.getMovie().getTitle() + " on " + movieShow.getStartTime() +
               ". User: " + user.getName() + ", Email: " + user.getEmail();
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:00:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
