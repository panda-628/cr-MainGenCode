import java.util.ArrayList;
import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

/**
 * Represents a movie show with a title and showtime.
 */
class MovieShow {
    private String title;
    private String startTime; // Format: "yyyy-MM-dd HH:mm:ss"
    private int totalTickets;
    private int orderedTickets;

public MovieShow() {
        this.orderedTickets = 0;
    }
    public MovieShow(String title, String startTime, int totalTickets) {
        this.title = title;
        this.startTime = startTime;
        this.totalTickets = totalTickets;
        this.orderedTickets = 0;
    }

    public String getTitle() {
        return title;
    }

    public String getStartTime() {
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
     * Add a new show for this movie. Checks for date conflict.
     * @param newShowTime The start time of the new show.
     * @return true if the show is added, false if there is a conflict.
     */
    public boolean addShow(String newShowTime) {
        // Check for conflicts - simplistically compare strings for this example
        return !this.startTime.equals(newShowTime);
    }

    /**
     * Get the available tickets for the show.
     * @return The number of available tickets.
     */
    public int getAvailableTickets() {
        return totalTickets - orderedTickets;
    }

    /**
     * Check if the order can be fulfilled.
     * @param requestedTickets The number of tickets requested.
     * @param currentTime The current date and time in the specified format.
     * @return true if the order can be fulfilled, false otherwise.
     */
    public boolean isOrderFeasible(int requestedTickets, String currentTime) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date showTime = sdf.parse(startTime);
            Date now = sdf.parse(currentTime);
            long timeDifference = showTime.getTime() - now.getTime();
            return requestedTickets > 0 
                    && requestedTickets <= getAvailableTickets() 
                    && timeDifference > 15 * 60 * 1000; // 15 minutes in milliseconds
        } catch (ParseException e) {
            return false;
        }
    }
}

/**
 * Represents a ticket order for a movie show.
 */
class TicketOrder {
    private String userName;
    private String userEmail;
    private int numberOfTickets;
    private boolean reminderNeeded;
    private MovieShow movieShow;

public TicketOrder() {
    }
    public TicketOrder(String userName, String userEmail, int numberOfTickets, boolean reminderNeeded, MovieShow movieShow) {
        this.userName = userName;
        this.userEmail = userEmail;
        this.numberOfTickets = numberOfTickets;
        this.reminderNeeded = reminderNeeded;
        this.movieShow = movieShow;
    }

    /**
     * Process the ticket order.
     * @return true if the order is processed successfully, false otherwise.
     */
    public boolean processOrder() {
        if (isValidOrder()) {
            if (movieShow.isOrderFeasible(numberOfTickets, getCurrentTime())) {
                movieShow.setOrderedTickets(movieShow.getOrderedTickets() + numberOfTickets);
                createConfirmation();
                return true;
            }
        }
        return false;
    }

    private boolean isValidOrder() {
        return userName != null && !userName.isEmpty() 
                && userEmail != null && !userEmail.isEmpty() 
                && numberOfTickets > 0;
    }

    private void createConfirmation() {
        // In a real application, here you would create a confirmation record
        System.out.println("Confirmation: " + userName + " booked " + numberOfTickets + " tickets for " + movieShow.getTitle());
    }

    private String getCurrentTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(new Date());
    }
}

/**
 * Manages movie shows and ticket orders.
 */
class MovieBookingSystem {
    private List<MovieShow> movieShows;

    public MovieBookingSystem() {
        this.movieShows = new ArrayList<>();
    }

    /**
     * Calculate the attendance rate for a film.
     * @param movieShow The movie show to calculate the attendance for.
     * @return The attendance rate as a percentage.
     */
    public double calculateAttendanceRate(MovieShow movieShow) {
        int totalTickets = movieShow.getTotalTickets();
        int orderedTickets = movieShow.getOrderedTickets();
        return totalTickets > 0 ? (double) orderedTickets / totalTickets * 100 : 0.0;
    }

    /**
     * Add a movie show to the system.
     * @param show The movie show to add.
     * @return true if the show was added successfully, false if there was a conflict.
     */
    public boolean addMovieShow(MovieShow show) {
        for (MovieShow existingShow : movieShows) {
            if (!existingShow.addShow(show.getStartTime())) {
                return false; // Conflict found
            }
        }
        movieShows.add(show);
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:58:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
