import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a single movie show with its details.
 */
class MovieShow {
    private String title;
    private LocalDateTime showTime;
    private int totalTickets;
    private int orderedTickets;

public MovieShow() {
        this.orderedTickets = 0;
    }
    public MovieShow(String title, String showTime, int totalTickets) {
        this.title = title;
        this.showTime = LocalDateTime.parse(showTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.totalTickets = totalTickets;
        this.orderedTickets = 0;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDateTime getShowTime() {
        return showTime;
    }

    public void setShowTime(LocalDateTime showTime) {
        this.showTime = showTime;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public void setTotalTickets(int totalTickets) {
        this.totalTickets = totalTickets;
    }

    public int getOrderedTickets() {
        return orderedTickets;
    }

    public void setOrderedTickets(int orderedTickets) {
        this.orderedTickets = orderedTickets;
    }

    /**
     * Reserves tickets for this movie show.
     * @param tickets The number of tickets to reserve.
     * @return True if tickets were successfully reserved, false otherwise.
     */
    public boolean reserveTickets(int tickets) {
        if (tickets > 0 && orderedTickets + tickets <= totalTickets) {
            orderedTickets += tickets;
            return true;
        }
        return false;
    }

    /**
     * Releases reserved tickets for this movie show.
     * @param tickets The number of tickets to release.
     */
    public void releaseTickets(int tickets) {
        if (tickets > 0 && orderedTickets - tickets >= 0) {
            orderedTickets -= tickets;
        }
    }
}

/**
 * Represents a user's order for movie tickets.
 */
class Order {
    private String name;
    private String email;
    private int tickets;
    private boolean reminder;

public Order() {
    }
    public Order(String name, String email, int tickets, boolean reminder) {
        this.name = name;
        this.email = email;
        this.tickets = tickets;
        this.reminder = reminder;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getTickets() {
        return tickets;
    }

    public void setTickets(int tickets) {
        this.tickets = tickets;
    }

    public boolean isReminder() {
        return reminder;
    }

    public void setReminder(boolean reminder) {
        this.reminder = reminder;
    }
}

/**
 * Manages movie shows and processes orders.
 */
class TicketSystem {
    private List<MovieShow> movieShows;

    public TicketSystem() {
        this.movieShows = new ArrayList<>();
    }

    /**
     * Adds a new movie show if there is no conflict with existing shows.
     * @param title The title of the movie.
     * @param showTime The show time in "yyyy-MM-dd HH:mm:ss" format.
     * @param totalTickets The total number of tickets available for the show.
     * @return True if the show was added successfully, false otherwise.
     */
    public boolean addNewMovieShow(String title, String showTime, int totalTickets) {
        LocalDateTime newShowTime = LocalDateTime.parse(showTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        for (MovieShow show : movieShows) {
            if (show.getShowTime().equals(newShowTime)) {
                return false; // Conflict detected
            }
        }
        movieShows.add(new MovieShow(title, showTime, totalTickets));
        return true;
    }

    /**
     * Checks if an order is feasible based on ticket availability and timing.
     * @param show The movie show for which the order is being placed.
     * @param tickets The number of tickets requested.
     * @param currentTime The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasibility(MovieShow show, int tickets, String currentTime) {
        LocalDateTime now = LocalDateTime.parse(currentTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        LocalDateTime cutoffTime = show.getShowTime().minusMinutes(15);

        if (tickets > 0 && tickets <= (show.getTotalTickets() - show.getOrderedTickets()) && !now.isAfter(cutoffTime)) {
            return true;
        }
        return false;
    }

    /**
     * Processes a user's order for movie tickets.
     * @param show The movie show for which the order is being placed.
     * @param order The user's order details.
     * @param currentTime The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the order was processed successfully, false otherwise.
     */
    public boolean processOrder(MovieShow show, Order order, String currentTime) {
        if (order.getName() == null || order.getEmail() == null || order.getTickets() <= 0) {
            return false; // Invalid order details
        }

        if (!checkOrderFeasibility(show, order.getTickets(), currentTime)) {
            return false; // Order not feasible
        }

        if (!show.reserveTickets(order.getTickets())) {
            return false; // Failed to reserve tickets
        }

        createConfirmation(show, order);
        return true;
    }

    /**
     * Calculates the attendance rate for a film.
     * @param currentTime The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return The attendance rate as a percentage.
     */
    public double calculateAttendanceRate(String currentTime) {
        LocalDateTime now = LocalDateTime.parse(currentTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        int totalTickets = 0;
        int orderedTickets = 0;

        for (MovieShow show : movieShows) {
            if (!show.getShowTime().isAfter(now)) {
                totalTickets += show.getTotalTickets();
                orderedTickets += show.getOrderedTickets();
            }
        }

        return totalTickets == 0 ? 0.0 : (double) orderedTickets / totalTickets * 100;
    }

    /**
     * Creates a confirmation message for a successful order.
     * @param show The movie show for which the order was placed.
     * @param order The user's order details.
     * @return A confirmation message summarizing the order.
     */
    private String createConfirmation(MovieShow show, Order order) {
        return "Order Confirmation:\n" +
               "Name: " + order.getName() + "\n" +
               "Email: " + order.getEmail() + "\n" +
               "Tickets: " + order.getTickets() + "\n" +
               "Reminder: " + (order.isReminder() ? "Yes" : "No") + "\n" +
               "Movie: " + show.getTitle() + "\n" +
               "Show Time: " + show.getShowTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:01:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
