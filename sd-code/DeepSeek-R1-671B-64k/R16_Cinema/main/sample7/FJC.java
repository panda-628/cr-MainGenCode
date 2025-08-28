import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

class Cinema {
    private List<MovieShow> movieShows = new ArrayList<>();
    private List<Order> orders = new ArrayList<>();

    /**
     * Check order feasibility by verifying ticket quantity and timing constraints.
     * 
     * @param show        Movie show to book
     * @param numTickets  Number of tickets requested
     * @param currentTime Current time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if order is feasible, false otherwise
     * @throws DateTimeParseException if time parsing fails
     */
    public boolean checkOrderFeasibility(MovieShow show, int numTickets, String currentTime)
            throws DateTimeParseException {
public Cinema() {
        }
        if (numTickets <= 0 || numTickets > show.getAvailableTickets()) {
            return false;
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime showTime = LocalDateTime.parse(show.getShowTime(), formatter);
        LocalDateTime now = LocalDateTime.parse(currentTime, formatter);
        LocalDateTime latestBookingTime = showTime.minusMinutes(15);

        return !now.isAfter(latestBookingTime);
    }

    /**
     * Calculate attendance rate for a film.
     * 
     * @param filmTitle   Title of the film
     * @param currentTime Current time in "yyyy-MM-dd HH:mm:ss" format
     * @return Attendance rate (0.0 - 1.0) or 0.0 if no shows have started
     * @throws DateTimeParseException if time parsing fails
     */
    public double calculateAttendanceRate(String filmTitle, String currentTime) throws DateTimeParseException {
        double orderedSum = 0;
        double totalSum = 0;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime now = LocalDateTime.parse(currentTime, formatter);

        for (MovieShow show : movieShows) {
            if (show.getFilmTitle().equals(filmTitle)) {
                LocalDateTime showTime = LocalDateTime.parse(show.getShowTime(), formatter);
                if (!showTime.isAfter(now)) {
                    orderedSum += show.getBookedTickets();
                    totalSum += show.getTotalTickets();
                }
            }
        }

        return (totalSum == 0) ? 0.0 : orderedSum / totalSum;
    }

    /**
     * Process a movie show order after validating information and feasibility.
     * 
     * @param order       Order to process
     * @param currentTime Current time in "yyyy-MM-dd HH:mm:ss" format
     * @return Confirmation message if successful, null on failure
     */
    public String processOrder(Order order, String currentTime) {
        // Validate order information
        if (order.getCustomerName() == null || order.getCustomerName().isEmpty() ||
                order.getCustomerEmail() == null || order.getCustomerEmail().isEmpty() ||
                order.getNumberOfTickets() <= 0) {
            return null;
        }

        try {
            // Check feasibility
            if (!checkOrderFeasibility(order.getMovieShow(), order.getNumberOfTickets(), currentTime)) {
                return null;
            }

            // Book tickets
            order.getMovieShow().bookTickets(order.getNumberOfTickets());
            order.setOrderDate(currentTime);
            orders.add(order);

            // Generate tickets
            List<Ticket> tickets = new ArrayList<>();
            for (int i = 0; i < order.getNumberOfTickets(); i++) {
                tickets.add(new Ticket(UUID.randomUUID().toString(), order.getMovieShow()));
            }
            order.setTickets(tickets);

            return createConfirmation(order);
        } catch (Exception e) {
            // Rollback on any error
            if (orders.contains(order)) {
                orders.remove(order);
                order.getMovieShow().releaseTickets(order.getNumberOfTickets());
            }
            return null;
        }
    }

    /**
     * Create confirmation message with booking details.
     * 
     * @param order Successful order
     * @return Formatted confirmation message
     */
    public String createConfirmation(Order order) {
        return "Order Confirmation\n" +
                "Film: " + order.getMovieShow().getFilmTitle() + "\n" +
                "Show Time: " + order.getMovieShow().getShowTime() + "\n" +
                "Tickets: " + order.getNumberOfTickets() + "\n" +
                "Customer: " + order.getCustomerName() + "\n" +
                "Email: " + order.getCustomerEmail() + "\n" +
                "Reminder: " + (order.isReminderRequired() ? "Yes" : "No");
    }

    /**
     * Add new movie show after checking for schedule conflicts.
     * 
     * @param newShow Movie show to add
     * @return true if added successfully, false if conflict exists
     */
    public boolean addMovieShow(MovieShow newShow) {
        for (MovieShow existingShow : movieShows) {
            if (existingShow.getFilmTitle().equals(newShow.getFilmTitle()) &&
                    existingShow.getShowTime().equals(newShow.getShowTime())) {
                return false;
            }
        }
        movieShows.add(newShow);
        return true;
    }

    // Getters and Setters
    public List<MovieShow> getMovieShows() {
        return movieShows;
    }

    public void setMovieShows(List<MovieShow> movieShows) {
        this.movieShows = movieShows;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}

class MovieShow {
    private String filmTitle;
    private String showTime; // Format: "yyyy-MM-dd HH:mm:ss"
    private final int totalTickets = 30;
    private int bookedTickets;
    private List<Order> orders = new ArrayList<>();

public MovieShow() {
    }
    public MovieShow(String filmTitle, String showTime) {
        this.filmTitle = filmTitle;
        this.showTime = showTime;
    }

    /**
     * Book specified number of tickets.
     * 
     * @param numTickets Number of tickets to book
     * @throws IllegalStateException if not enough tickets available
     */
    public void bookTickets(int numTickets) {
        if (bookedTickets + numTickets > totalTickets) {
            throw new IllegalStateException("Not enough tickets available");
        }
        bookedTickets += numTickets;
    }

    /**
     * Release booked tickets.
     * 
     * @param numTickets Number of tickets to release
     * @throws IllegalStateException if releasing more than booked
     */
    public void releaseTickets(int numTickets) {
        if (numTickets > bookedTickets) {
            throw new IllegalStateException("Cannot release more tickets than booked");
        }
        bookedTickets -= numTickets;
    }

    // Helper method
    public int getAvailableTickets() {
        return totalTickets - bookedTickets;
    }

    // Getters and Setters
    public String getFilmTitle() {
        return filmTitle;
    }

    public void setFilmTitle(String filmTitle) {
        this.filmTitle = filmTitle;
    }

    public String getShowTime() {
        return showTime;
    }

    public void setShowTime(String showTime) {
        this.showTime = showTime;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public int getBookedTickets() {
        return bookedTickets;
    }

    public void setBookedTickets(int bookedTickets) {
        this.bookedTickets = bookedTickets;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}

class Order {
    private String id = UUID.randomUUID().toString();
    private String customerName;
    private String customerEmail;
    private MovieShow movieShow;
    private int numberOfTickets;
    private boolean reminderRequired;
    private String orderDate; // Format: "yyyy-MM-dd HH:mm:ss"
    private List<Ticket> tickets = new ArrayList<>();

    // Getters and Setters
public Order() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public void setMovieShow(MovieShow movieShow) {
        this.movieShow = movieShow;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public void setNumberOfTickets(int numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }

    public boolean isReminderRequired() {
        return reminderRequired;
    }

    public void setReminderRequired(boolean reminderRequired) {
        this.reminderRequired = reminderRequired;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }
}

class Ticket {
    private String id;
    private MovieShow movieShow;

public Ticket() {
    }
    public Ticket(String id, MovieShow movieShow) {
        this.id = id;
        this.movieShow = movieShow;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public void setMovieShow(MovieShow movieShow) {
        this.movieShow = movieShow;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-07-01 19:11:17
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
