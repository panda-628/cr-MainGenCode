import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a movie show with details such as title, start time, and ticket information.
 */
class MovieShow {
    private String title;
    private LocalDateTime startTime;
    private int totalTickets;
    private int orderedTickets;
    private List<Order> orders;

public MovieShow() {
        this.orderedTickets = 0;
        this.orders = new ArrayList<>();
    }
    public MovieShow(String title, String startTime, int totalTickets) {
        this.title = title;
        this.startTime = LocalDateTime.parse(startTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.totalTickets = totalTickets;
        this.orderedTickets = 0;
        this.orders = new ArrayList<>();
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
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

    public List<Order> getOrders() {
        return orders;
    }

    /**
     * Adds an order to the movie show and updates the ordered ticket count.
     * @param order The order to add.
     */
    public void addOrder(Order order) {
        orders.add(order);
        orderedTickets += order.getNumberOfTickets();
    }

    /**
     * Removes an order from the movie show and adjusts the ordered ticket count.
     * @param order The order to remove.
     */
    public void removeOrder(Order order) {
        orders.remove(order);
        orderedTickets -= order.getNumberOfTickets();
    }
}

/**
 * Represents a user's ticket order with details such as name, email, and number of tickets.
 */
class Order {
    private String name;
    private String email;
    private int numberOfTickets;
    private boolean reminderNeeded;
    private MovieShow movieShow;

public Order() {
    }
    public Order(String name, String email, int numberOfTickets, boolean reminderNeeded, MovieShow movieShow) {
        this.name = name;
        this.email = email;
        this.numberOfTickets = numberOfTickets;
        this.reminderNeeded = reminderNeeded;
        this.movieShow = movieShow;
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

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public void setNumberOfTickets(int numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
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
 * Manages the movie theater system, including adding shows, processing orders, and calculating attendance rates.
 */
class MovieTheaterSystem {
    private List<MovieShow> movieShows;

    public MovieTheaterSystem() {
        this.movieShows = new ArrayList<>();
    }

    /**
     * Checks if an order is feasible based on ticket availability and timing constraints.
     * @param order The order to check.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasibility(Order order) {
        MovieShow show = order.getMovieShow();
        LocalDateTime currentTime = LocalDateTime.now();
        LocalDateTime showTimeMinus15 = show.getStartTime().minusMinutes(15);

        if (order.getNumberOfTickets() <= 0 || order.getNumberOfTickets() > (show.getTotalTickets() - show.getOrderedTickets())) {
            return false;
        }
        return currentTime.isBefore(showTimeMinus15);
    }

    /**
     * Calculates the attendance rate for a specific film.
     * @param filmTitle The title of the film.
     * @return The attendance rate as a percentage.
     */
    public double calculateAttendanceRate(String filmTitle) {
        int totalTickets = 0;
        int orderedTickets = 0;
        LocalDateTime currentTime = LocalDateTime.now();

        for (MovieShow show : movieShows) {
            if (show.getTitle().equals(filmTitle)) {
                totalTickets += show.getTotalTickets();
                if (show.getStartTime().isBefore(currentTime)) {
                    orderedTickets += show.getOrderedTickets();
                }
            }
        }
        return totalTickets == 0 ? 0 : (double) orderedTickets / totalTickets * 100;
    }

    /**
     * Processes a movie show order for a user.
     * @param order The order to process.
     * @return true if the order is successfully processed, false otherwise.
     */
    public boolean processOrder(Order order) {
        if (!isValidEmail(order.getEmail()) || order.getNumberOfTickets() <= 0 || !checkOrderFeasibility(order)) {
            return false;
        }

        MovieShow show = order.getMovieShow();
        try {
            show.addOrder(order);
            createConfirmation(order);
            return true;
        } catch (Exception e) {
            show.removeOrder(order); // Rollback changes
            return false;
        }
    }

    /**
     * Creates a confirmation message for a successful order.
     * @param order The order for which to create the confirmation.
     * @return A confirmation message summarizing the order details.
     */
    public String createConfirmation(Order order) {
        MovieShow show = order.getMovieShow();
        return "Confirmation\n" +
                "Name: " + order.getName() + "\n" +
                "Email: " + order.getEmail() + "\n" +
                "Number of Tickets: " + order.getNumberOfTickets() + "\n" +
                "Reminder Needed: " + (order.isReminderNeeded() ? "Yes" : "No") + "\n" +
                "Movie Show: " + show.getTitle() + " at " + show.getStartTime();
    }

    /**
     * Adds a new movie show if there are no conflicts with existing shows.
     * @param newShow The new movie show to add.
     * @return true if the show is added successfully, false otherwise.
     */
    public boolean addNewMovieShow(MovieShow newShow) {
        for (MovieShow show : movieShows) {
            if (show.getStartTime().isEqual(newShow.getStartTime())) {
                return false; // Conflict detected
            }
        }
        movieShows.add(newShow);
        return true;
    }

    // Helper method to validate email format
    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$");
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:27:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
