import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

 class Film {
    private String title;
    private List<MovieShow> movieShows = new ArrayList<>();
    public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

public Film() {
    }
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

    /**
     * Adds a new movie show to this film after checking for time conflicts.
     * Parses the start time string and checks against existing shows.
     * 
     * @param startTimeStr Start time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if added successfully, false on conflict or parsing error
     */
    public boolean addMovieShow(String startTimeStr) {
        LocalDateTime startTime;
        try {
            startTime = LocalDateTime.parse(startTimeStr, FORMATTER);
        } catch (DateTimeParseException e) {
            return false;
        }

        for (MovieShow show : movieShows) {
            if (show.getStartTime().equals(startTime)) {
                return false; // Time conflict
            }
        }

        MovieShow newShow = new MovieShow();
        newShow.setFilm(this);
        newShow.setStartTime(startTime);
        movieShows.add(newShow);
        return true;
    }

    /**
     * Calculates attendance rate for this film across past shows.
     * Only considers shows that have already started. If no shows exist, returns 0.
     * 
     * @param currentTime The current date/time for reference
     * @return Attendance rate as a ratio (0.0 to 1.0), or 0 if inapplicable
     */
    public double calculateAttendanceRate(LocalDateTime currentTime) {
        int totalOrderedTickets = 0;
        int totalPossibleTickets = 0;

        for (MovieShow show : movieShows) {
            if (!show.getStartTime().isAfter(currentTime)) { // Past shows only
                totalOrderedTickets += show.getOrderedTickets();
                totalPossibleTickets += MovieShow.TOTAL_TICKETS;
            }
        }

        if (totalPossibleTickets == 0) {
            return 0.0;
        }
        return (double) totalOrderedTickets / totalPossibleTickets;
    }
}

 class MovieShow {
    public static final int TOTAL_TICKETS = 30;
    private Film film;
    private LocalDateTime startTime;
    private int orderedTickets;
    private List<Order> orders = new ArrayList<>();

public MovieShow() {
    }
    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        if (this.film != film) {
            if (this.film != null) {
                this.film.getMovieShows().remove(this);
            }
            this.film = film;
            if (film != null && !film.getMovieShows().contains(this)) {
                film.getMovieShows().add(this);
            }
        }
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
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

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    /**
     * Checks if an order is feasible based on ticket availability and timing.
     * 
     * @param numTickets Requested number of tickets
     * @param currentTime Current date/time for deadline validation
     * @return true if order is feasible, false otherwise
     */
    public boolean checkFeasibility(int numTickets, LocalDateTime currentTime) {
        if (numTickets <= 0 || numTickets > (TOTAL_TICKETS - orderedTickets)) {
            return false;
        }
        LocalDateTime deadline = startTime.minusMinutes(15);
        return !currentTime.isAfter(deadline);
    }

    /**
     * Processes an order after validating details and feasibility.
     * Updates show capacity and creates order on success.
     * 
     * @param order Order containing customer details
     * @param currentTime Current date/time for validation
     * @return true if order processed successfully, false on failure
     */
    public boolean processOrder(Order order, LocalDateTime currentTime) {
        if (order == null || !order.isValid()) {
            return false;
        }
        if (!checkFeasibility(order.getNumTickets(), currentTime)) {
            return false;
        }

        orderedTickets += order.getNumTickets();
        orders.add(order);
        order.setMovieShow(this);
        return true;
    }
}

 class Order {
    private String customerName;
    private String email;
    private int numTickets;
    private boolean needsReminder;
    private MovieShow movieShow;

public Order() {
    }
    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getNumTickets() {
        return numTickets;
    }

    public void setNumTickets(int numTickets) {
        this.numTickets = numTickets;
    }

    public boolean isNeedsReminder() {
        return needsReminder;
    }

    public void setNeedsReminder(boolean needsReminder) {
        this.needsReminder = needsReminder;
    }

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public void setMovieShow(MovieShow movieShow) {
        if (this.movieShow != movieShow) {
            if (this.movieShow != null) {
                this.movieShow.getOrders().remove(this);
            }
            this.movieShow = movieShow;
            if (movieShow != null && !movieShow.getOrders().contains(this)) {
                movieShow.getOrders().add(this);
            }
        }
    }

    /**
     * Validates order field correctness.
     * 
     * @return true if all fields are valid, false otherwise
     */
    public boolean isValid() {
        return customerName != null && !customerName.trim().isEmpty() &&
               email != null && email.contains("@") && 
               numTickets > 0;
    }

    /**
     * Generates a confirmation message with booking details.
     * 
     * @return Formatted confirmation string
     */
    public String generateConfirmation() {
        String timeStr = movieShow.getStartTime().format(Film.FORMATTER);
        return "Order Confirmation:\n" +
               "Customer: " + customerName + "\n" +
               "Email: " + email + "\n" +
               "Tickets: " + numTickets + "\n" +
               "Reminder: " + (needsReminder ? "Yes" : "No") + "\n" +
               "Film: " + movieShow.getFilm().getTitle() + "\n" +
               "Time: " + timeStr;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:17:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
