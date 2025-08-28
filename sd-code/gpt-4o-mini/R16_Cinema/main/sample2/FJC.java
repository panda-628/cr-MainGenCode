import java.util.ArrayList;
import java.util.List;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Represents a movie with its title and associated shows.
 */
class Movie {
    private String title;
    private List<Show> shows;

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

    public List<Show> getShows() {
        return shows;
    }

    public void addShow(Show show) {
        if (addShowWithConflictCheck(show)) {
            shows.add(show);
            show.setMovie(this);
        }
    }

    /**
     * Adds a new show if there is no conflict.
     * @param show The show to add.
     * @return True if the show was added, false if there was a conflict.
     */
    private boolean addShowWithConflictCheck(Show show) {
        for (Show existingShow : shows) {
            if (existingShow.getStartTime().equals(show.getStartTime())) {
                return false; // Conflict detected
            }
        }
        return true; // No conflict
    }
}

/**
 * Represents a movie show with a specific start time and available tickets.
 */
class Show {
    private String startTime; // Format: yyyy-MM-dd HH:mm:ss
    private int totalTickets;
    private int orderedTickets;
    private Movie movie;

public Show() {
        this.orderedTickets = 0;
    }
    public Show(String startTime, int totalTickets) {
        this.startTime = startTime;
        this.totalTickets = totalTickets;
        this.orderedTickets = 0;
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

    public int getOrderedTickets() {
        return orderedTickets;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    /**
     * Checks if the order can be fulfilled.
     * @param quantity The number of tickets requested.
     * @return True if the order can be fulfilled, false otherwise.
     */
    public boolean checkOrderFeasibility(int quantity) {
        Date currentTime = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date showTime = sdf.parse(startTime);
            long timeDifference = showTime.getTime() - currentTime.getTime();

            return (quantity > 0 && quantity <= (totalTickets - orderedTickets) && timeDifference > 15 * 60 * 1000);
        } catch (ParseException e) {
            return false;
        }
    }

    /**
     * Processes the order for a specified quantity of tickets.
     * @param quantity The number of tickets to order.
     * @return True if the order is processed successfully, false otherwise.
     */
    public boolean processOrder(int quantity) {
        if (checkOrderFeasibility(quantity)) {
            orderedTickets += quantity;
            return true;
        }
        return false;
    }

    /**
     * Calculates the attendance rate for this show.
     * @return The attendance rate as a percentage, or 0 if no tickets are available.
     */
    public double calculateAttendanceRate() {
        if (totalTickets == 0) {
            return 0.0;
        }
        return (double) orderedTickets / totalTickets * 100;
    }
}

/**
 * Represents a user's order for movie tickets.
 */
class Order {
    private String userName;
    private String userEmail;
    private int ticketQuantity;
    private boolean needsReminder;
    private Show show;

    public Order(String userName, String userEmail, int ticketQuantity, boolean needsReminder, Show show) {
        this.userName = userName;
        this.userEmail = userEmail;
        this.ticketQuantity = ticketQuantity;
        this.needsReminder = needsReminder;
        this.show = show;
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

    public boolean isNeedsReminder() {
        return needsReminder;
    }

    public void setNeedsReminder(boolean needsReminder) {
        this.needsReminder = needsReminder;
    }

    public Show getShow() {
        return show;
    }

    public void setShow(Show show) {
        this.show = show;
    }

    /**
     * Processes the order and attempts to reserve tickets.
     * @return A confirmation message if successful, otherwise an error message.
     */
    public String processOrder() {
        if (show.processOrder(ticketQuantity)) {
            return Confirmation.createConfirmation(this);
        }
        return "Order could not be processed. Please check ticket availability or reduce the quantity.";
    }
}

/**
 * Represents the confirmation of a successful ticket order.
 */
class Confirmation {
    /**
     * Creates a confirmation message for the order.
     * @param order The order for which confirmation is to be created.
     * @return A confirmation message with the order details.
     */
public Confirmation() {
    }
    public static String createConfirmation(Order order) {
        return String.format("Order Confirmation:\n" +
                "Name: %s\n" +
                "Email: %s\n" +
                "Tickets: %d\n" +
                "Show Time: %s\n" +
                "Reminder: %s",
                order.getUserName(),
                order.getUserEmail(),
                order.getTicketQuantity(),
                order.getShow().getStartTime(),
                order.isNeedsReminder() ? "Yes" : "No");
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:07:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
