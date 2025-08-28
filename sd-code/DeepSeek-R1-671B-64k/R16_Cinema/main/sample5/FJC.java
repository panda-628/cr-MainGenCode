import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a film with a title and associated movie shows.
 */
 class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    // Getters and setters
public Film() {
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

    public void setShows(List<MovieShow> shows) {
        this.shows = shows;
    }

    /**
     * Adds a new movie show to this film after checking for scheduling conflicts.
     * Conflict exists if any existing show has the same start time.
     *
     * @param newShow The movie show to be added
     * @return true if show was added successfully, false if a conflict exists
     */
    public boolean addMovieShow(MovieShow newShow) {
        for (MovieShow show : shows) {
            if (show.getStartTime().equals(newShow.getStartTime())) {
                return false; // Scheduling conflict
            }
        }
        shows.add(newShow);
        newShow.setFilm(this); // Set back-reference
        return true;
    }

    /**
     * Calculates the attendance rate for this film considering only shows that have started.
     * Attendance Rate = (Sum of booked tickets) / (Sum of total tickets) for started shows.
     * Unstarted shows contribute 0 to both numerator and denominator.
     *
     * @param currentTime Current time in "yyyy-MM-dd HH:mm:ss" format
     * @return Attendance rate as double (0 if denominator is 0)
     * @throws DateTimeParseException if time format is invalid
     */
    public double calculateAttendanceRate(String currentTime) throws DateTimeParseException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime now = LocalDateTime.parse(currentTime, formatter);
        
        int bookedSum = 0;
        int totalSum = 0;
        
        for (MovieShow show : shows) {
            LocalDateTime showTime = LocalDateTime.parse(show.getStartTime(), formatter);
            if (!showTime.isAfter(now)) { // Show has started
                bookedSum += show.getBookedTickets();
                totalSum += MovieShow.TOTAL_TICKETS;
            }
        }
        
        return totalSum > 0 ? (double) bookedSum / totalSum : 0.0;
    }
}

/**
 * Represents a movie showing with scheduling and ticket information.
 */
 class MovieShow {
    public static final int TOTAL_TICKETS = 30; // Constant total tickets per show
    private String startTime; // Format: yyyy-MM-dd HH:mm:ss
    private int bookedTickets = 0;
    private Film film;
    private List<Order> orders = new ArrayList<>();

    // Getters and setters
public MovieShow() {
    }
    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public int getBookedTickets() {
        return bookedTickets;
    }

    public void setBookedTickets(int bookedTickets) {
        this.bookedTickets = bookedTickets;
    }

    public Film getFilm() {
        return film;
    }

    /**
     * Sets the associated film while maintaining bidirectional integrity.
     * Removes from previous film's show list if exists.
     *
     * @param film New associated film
     */
    public void setFilm(Film film) {
        if (this.film != null) {
            this.film.getShows().remove(this);
        }
        this.film = film;
        if (film != null && !film.getShows().contains(this)) {
            film.getShows().add(this);
        }
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    /**
     * Reserves tickets for this show.
     *
     * @param quantity Number of tickets to reserve
     */
    public void reserveTickets(int quantity) {
        bookedTickets += quantity;
    }

    /**
     * Cancels a ticket reservation.
     *
     * @param quantity Number of tickets to cancel
     */
    public void cancelReservation(int quantity) {
        bookedTickets = Math.max(0, bookedTickets - quantity);
    }

    /**
     * Determines if an order is feasible based on ticket availability and time constraints.
     *
     * @param ticketQuantity Number of tickets requested
     * @param currentTime Current time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if order is feasible, false otherwise
     * @throws DateTimeParseException if time format is invalid
     */
    public boolean isOrderFeasible(int ticketQuantity, String currentTime) throws DateTimeParseException {
        // Validate ticket quantity
        if (ticketQuantity <= 0 || ticketQuantity > (TOTAL_TICKETS - bookedTickets)) {
            return false;
        }
        
        // Validate timing constraint
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime now = LocalDateTime.parse(currentTime, formatter);
        LocalDateTime showTime = LocalDateTime.parse(startTime, formatter);
        LocalDateTime cutoffTime = showTime.minusMinutes(15);
        
        return !now.isAfter(cutoffTime);
    }
}

/**
 * Represents a ticket order for a movie show.
 */
 class Order {
    private String customerName;
    private String customerEmail;
    private int numberOfTickets;
    private boolean wantsReminder;
    private MovieShow movieShow;
    private Confirmation confirmation;
    private List<Ticket> tickets = new ArrayList<>();

    // Getters and setters
public Order() {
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

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public void setNumberOfTickets(int numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }

    public boolean isWantsReminder() {
        return wantsReminder;
    }

    public void setWantsReminder(boolean wantsReminder) {
        this.wantsReminder = wantsReminder;
    }

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public void setMovieShow(MovieShow movieShow) {
        this.movieShow = movieShow;
    }

    public Confirmation getConfirmation() {
        return confirmation;
    }

    public void setConfirmation(Confirmation confirmation) {
        this.confirmation = confirmation;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }

    /**
     * Validates order information completeness.
     *
     * @return true if all required fields are present, false otherwise
     */
    private boolean isValid() {
        return customerName != null && !customerName.trim().isEmpty() &&
               customerEmail != null && !customerEmail.trim().isEmpty() &&
               numberOfTickets > 0 &&
               movieShow != null;
    }

    /**
     * Processes the order including validation, feasibility check, ticket generation, and confirmation.
     *
     * @param currentTime Current time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if order processed successfully, false otherwise
     * @throws DateTimeParseException if time format is invalid
     */
    public boolean process(String currentTime) throws DateTimeParseException {
        if (!isValid()) {
            return false;
        }
        
        if (!movieShow.isOrderFeasible(numberOfTickets, currentTime)) {
            return false;
        }
        
        try {
            // Reserve tickets
            movieShow.reserveTickets(numberOfTickets);
            
            // Generate tickets
            generateTickets();
            
            // Create confirmation
            createConfirmation();
            
            // Add to show's order list
            movieShow.getOrders().add(this);
            
            return true;
        } catch (Exception e) {
            // Rollback on failure
            movieShow.cancelReservation(numberOfTickets);
            tickets.clear();
            confirmation = null;
            return false;
        }
    }

    /**
     * Generates individual tickets for this order.
     */
    private void generateTickets() {
        for (int i = 0; i < numberOfTickets; i++) {
            tickets.add(new Ticket(this));
        }
    }

    /**
     * Creates a confirmation record for this order.
     */
    private void createConfirmation() {
        this.confirmation = new Confirmation(this);
    }
}

/**
 * Represents a ticket for an order.
 */
 class Ticket {
    private String id;
    private Order order;
    
public Ticket() {
    }
    public Ticket(Order order) {
        this.id = "TKT-" + System.currentTimeMillis() + "-" + (order.getTickets().size() + 1);
        this.order = order;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}

/**
 * Represents an order confirmation with booking details.
 */
 class Confirmation {
    private Order order;

public Confirmation() {
    }
    public Confirmation(Order order) {
        this.order = order;
    }

    // Getters and setters
    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
    
    /**
     * @return Formatted string containing all booking details
     */
    public String getDetails() {
        return "Confirmation for: " + order.getCustomerName() + "\n" +
               "Email: " + order.getCustomerEmail() + "\n" +
               "Movie: " + order.getMovieShow().getFilm().getTitle() + "\n" +
               "Showtime: " + order.getMovieShow().getStartTime() + "\n" +
               "Tickets: " + order.getNumberOfTickets() + "\n" +
               "Reminder: " + (order.isWantsReminder() ? "Yes" : "No");
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:11:16
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
