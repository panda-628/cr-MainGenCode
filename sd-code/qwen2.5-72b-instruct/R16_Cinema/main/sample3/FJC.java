import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a single movie show.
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

    /**
     * Check if an order is feasible.
     * @param ticketQuantity The number of tickets requested.
     * @param currentDate The current date and time in "yyyy-MM-dd HH:mm:ss" format.
     * @return true if the order is feasible, false otherwise.
     * @throws IllegalArgumentException if ticketQuantity or currentDate is invalid.
     */
    public boolean checkOrderFeasibility(int ticketQuantity, String currentDate) {
        if (ticketQuantity <= 0 || ticketQuantity > (totalTickets - orderedTickets)) {
            return false;
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime currentDateTime = LocalDateTime.parse(currentDate, formatter);
        LocalDateTime showTime = LocalDateTime.parse(startTime, formatter);

        // Check if the current time is within 15 minutes before the show starts
        if (currentDateTime.isAfter(showTime.minusMinutes(15))) {
            return false;
        }

        return true;
    }

    /**
     * Reserve tickets for the show.
     * @param ticketQuantity The number of tickets to reserve.
     * @return true if tickets are successfully reserved, false otherwise.
     */
    public boolean reserveTickets(int ticketQuantity) {
        if (ticketQuantity > 0 && ticketQuantity <= (totalTickets - orderedTickets)) {
            orderedTickets += ticketQuantity;
            return true;
        }
        return false;
    }

    /**
     * Calculate the attendance rate for the show.
     * @param currentTime The current date and time in "yyyy-MM-dd HH:mm:ss" format.
     * @return The attendance rate as a percentage.
     */
    public double calculateAttendanceRate(String currentTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime currentDateTime = LocalDateTime.parse(currentTime, formatter);
        LocalDateTime showTime = LocalDateTime.parse(startTime, formatter);

        if (currentDateTime.isAfter(showTime)) {
            return totalTickets == 0 ? 0 : (double) orderedTickets / totalTickets;
        }
        return 0;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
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

    public void setTotalTickets(int totalTickets) {
        this.totalTickets = totalTickets;
    }

    public int getOrderedTickets() {
        return orderedTickets;
    }

    public void setOrderedTickets(int orderedTickets) {
        this.orderedTickets = orderedTickets;
    }
}

/**
 * Represents a film with multiple movie shows.
 */
class Film {
    private String title;
    private List<MovieShow> movieShows;

public Film() {
        this.movieShows = new ArrayList<>();
    }
    public Film(String title) {
        this.title = title;
        this.movieShows = new ArrayList<>();
    }

    /**
     * Add a new movie show if there is no conflict.
     * @param newShow The new movie show to add.
     * @return true if the show is added successfully, false otherwise.
     */
    public boolean addNewMovieShow(MovieShow newShow) {
        for (MovieShow show : movieShows) {
            if (show.getStartTime().equals(newShow.getStartTime())) {
                return false; // Conflict detected
            }
        }
        movieShows.add(newShow);
        return true;
    }

    /**
     * Get movie shows by film title.
     * @param title The title of the film.
     * @return A list of movie shows matching the title.
     */
    public List<MovieShow> getShowsByTitle(String title) {
        List<MovieShow> result = new ArrayList<>();
        for (MovieShow show : movieShows) {
            if (show.getTitle().equalsIgnoreCase(title)) {
                result.add(show);
            }
        }
        return result;
    }

    /**
     * Get movie shows by date.
     * @param date The date in "yyyy-MM-dd" format.
     * @return A list of movie shows on the specified date.
     */
    public List<MovieShow> getShowsByDate(String date) {
        List<MovieShow> result = new ArrayList<>();
        for (MovieShow show : movieShows) {
            if (show.getStartTime().startsWith(date)) {
                result.add(show);
            }
        }
        return result;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<MovieShow> getMovieShows() {
        return movieShows;
    }

    public void setMovieShows(List<MovieShow> movieShows) {
        this.movieShows = movieShows;
    }
}

/**
 * Represents a user's order.
 */
class Order {
    private String name;
    private String email;
    private int ticketQuantity;
    private boolean reminderNeeded;
    private MovieShow movieShow;

public Order() {
    }
    public Order(String name, String email, int ticketQuantity, boolean reminderNeeded, MovieShow movieShow) {
        this.name = name;
        this.email = email;
        this.ticketQuantity = ticketQuantity;
        this.reminderNeeded = reminderNeeded;
        this.movieShow = movieShow;
    }

    /**
     * Process the order by validating information and reserving tickets.
     * @param currentDate The current date and time in "yyyy-MM-dd HH:mm:ss" format.
     * @return true if the order is processed successfully, false otherwise.
     */
    public boolean processOrder(String currentDate) {
        if (name == null || email == null || ticketQuantity <= 0 || movieShow == null) {
            return false; // Invalid data
        }

        if (!movieShow.checkOrderFeasibility(ticketQuantity, currentDate)) {
            return false; // Feasibility check failed
        }

        if (!movieShow.reserveTickets(ticketQuantity)) {
            return false; // Ticket reservation failed
        }

        return true;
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
}

/**
 * Represents a confirmation record.
 */
class Confirmation {
    /**
     * Create a confirmation message for a successful order.
     * @param order The processed order.
     * @return A confirmation message summarizing the order details.
     */
public Confirmation() {
    }
    public String createConfirmation(Order order) {
        MovieShow show = order.getMovieShow();
        return "Order Confirmation:\n" +
               "Name: " + order.getName() + "\n" +
               "Email: " + order.getEmail() + "\n" +
               "Ticket Quantity: " + order.getTicketQuantity() + "\n" +
               "Reminder Needed: " + order.isReminderNeeded() + "\n" +
               "Movie Title: " + show.getTitle() + "\n" +
               "Show Time: " + show.getStartTime();
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:09:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
