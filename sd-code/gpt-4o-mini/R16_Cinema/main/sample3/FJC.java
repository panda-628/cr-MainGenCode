import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a movie show with associated details for ticket booking.
 */
class MovieShow {
    private String title;
    private Date startTime;
    private int totalTickets;
    private int orderedTickets;
    private boolean reminder;

public MovieShow() {
        this.orderedTickets = 0;
    }
    public MovieShow(String title, Date startTime, int totalTickets) {
        this.title = title;
        this.startTime = startTime;
        this.totalTickets = totalTickets;
        this.orderedTickets = 0;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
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

    public void setOrderedTickets(int orderedTickets) {
        this.orderedTickets = orderedTickets;
    }

    /**
     * Checks if tickets can be ordered based on the requested quantity.
     * @param quantity The number of tickets requested.
     * @return True if ordering is feasible, otherwise false.
     */
    public boolean canOrderTickets(int quantity) {
        return quantity > 0 && (orderedTickets + quantity) <= totalTickets;
    }

    /**
     * Reserves tickets for the show.
     * @param quantity The number of tickets to reserve.
     * @return True if tickets were successfully reserved, otherwise false.
     */
    public boolean reserveTickets(int quantity) {
        if (canOrderTickets(quantity)) {
            orderedTickets += quantity;
            return true;
        }
        return false;
    }
}

/**
 * Represents a user's booking order for tickets.
 */
class BookingOrder {
    private String userName;
    private String userEmail;
    private int ticketQuantity;
    private boolean reminderNeeded;

public BookingOrder() {
    }
    public BookingOrder(String userName, String userEmail, int ticketQuantity, boolean reminderNeeded) {
        this.userName = userName;
        this.userEmail = userEmail;
        this.ticketQuantity = ticketQuantity;
        this.reminderNeeded = reminderNeeded;
    }

    // Getters and Setters
    public String getUserName() {
        return userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public int getTicketQuantity() {
        return ticketQuantity;
    }

    public boolean isReminderNeeded() {
        return reminderNeeded;
    }
}

/**
 * Represents a cinema that manages movie shows and bookings.
 */
class Cinema {
    private List<MovieShow> movieShows;

    public Cinema() {
        this.movieShows = new ArrayList<>();
    }

    /**
     * Adds a new movie show if there are no date conflicts.
     * @param movieShow The movie show to add.
     * @return True if added successfully, otherwise false.
     */
    public boolean addMovieShow(MovieShow movieShow) {
        for (MovieShow show : movieShows) {
            if (show.getStartTime().equals(movieShow.getStartTime())) {
                return false; // Conflict found
            }
        }
        movieShows.add(movieShow);
        return true;
    }

    /**
     * Processes a booking order for a user.
     * @param order The booking order containing user information and ticket details.
     * @param movieShow The movie show for which tickets are being booked.
     * @return True if the order is successful, otherwise false.
     */
    public boolean processOrder(BookingOrder order, MovieShow movieShow) {
        // Check order feasibility
        String currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        if (!order.isReminderNeeded() || order.getTicketQuantity() <= 0) {
            return false; // Invalid order data
        }

        // Check if order can be fulfilled
        if (movieShow.canOrderTickets(order.getTicketQuantity())) {
            // Reserve tickets
            boolean success = movieShow.reserveTickets(order.getTicketQuantity());
            return success; // Return true if successfully reserved
        }
        return false; // Order could not be fulfilled
    }

    /**
     * Calculates the attendance rate for a film based on past shows.
     * @param currentDate The current date and time in "yyyy-MM-dd HH:mm:ss" format.
     * @return The attendance rate as a double.
     */
    public double calculateAttendanceRate(String currentDate) {
        int totalTickets = 0;
        int orderedTickets = 0;

        try {
            Date current = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(currentDate);
            for (MovieShow show : movieShows) {
                if (show.getStartTime().before(current)) {
                    totalTickets += show.getTotalTickets();
                    orderedTickets += show.getOrderedTickets();
                }
            }
        } catch (ParseException e) {
            return 0.0; // Error in date parsing
        }

        return totalTickets == 0 ? 0.0 : (double) orderedTickets / totalTickets;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:00:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
