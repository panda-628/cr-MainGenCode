import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Represents a film with a title, duration, and associated movie shows.
 */
 class Film {
    private String title;
    private int durationInMinutes;
    private List<MovieShow> shows;

public Film() {
        this.shows = new ArrayList<>();
    }
    public Film(String title, int durationInMinutes) {
        this.title = title;
        this.durationInMinutes = durationInMinutes;
        this.shows = new ArrayList<>();
    }

    // Getters and setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }

    public void setDurationInMinutes(int durationInMinutes) {
        this.durationInMinutes = durationInMinutes;
    }

    public List<MovieShow> getShows() {
        return shows;
    }

    public void setShows(List<MovieShow> shows) {
        this.shows = shows;
    }

    /**
     * Calculate the attendance rate for this film based on shows that have started.
     * @param currentTime The current time to determine which shows have started
     * @return Attendance rate as a decimal (0.0 to 1.0). Returns 0.0 if no shows qualify.
     */
    public double calculateAttendanceRate(LocalDateTime currentTime) {
        int totalOrderedTickets = 0;
        int totalPossibleTickets = 0;
        
        for (MovieShow show : shows) {
            if (!show.getStartTime().isAfter(currentTime)) {
                totalOrderedTickets += (30 - show.getAvailableTickets());
                totalPossibleTickets += 30;
            }
        }
        
        if (totalPossibleTickets == 0) {
            return 0.0;
        }
        return (double) totalOrderedTickets / totalPossibleTickets;
    }

    /**
     * Add a new movie show to this film after checking for scheduling conflicts.
     * @param startTimeStr Start time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if show was added, false if conflict exists or invalid time format
     */
    public boolean addMovieShow(String startTimeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime startTime = LocalDateTime.parse(startTimeStr, formatter);
            LocalDateTime endTime = startTime.plusMinutes(durationInMinutes);

            for (MovieShow existingShow : shows) {
                if (existingShow.overlaps(startTime, endTime)) {
                    return false;
                }
            }

            MovieShow newShow = new MovieShow(startTime, endTime, this);
            shows.add(newShow);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}

/**
 * Represents a movie show with timing, film association, and ticket inventory.
 */
 class MovieShow {
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Film film;
    private int availableTickets = 30;

public MovieShow() {
    }
    public MovieShow(LocalDateTime startTime, LocalDateTime endTime, Film film) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.film = film;
    }

    // Getters and setters
    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    public int getAvailableTickets() {
        return availableTickets;
    }

    public void setAvailableTickets(int availableTickets) {
        this.availableTickets = availableTickets;
    }

    /**
     * Check if this show overlaps with a proposed time range.
     * @param proposedStart Start time of proposed show
     * @param proposedEnd End time of proposed show
     * @return true if time ranges overlap, false otherwise
     */
    public boolean overlaps(LocalDateTime proposedStart, LocalDateTime proposedEnd) {
        return !startTime.isAfter(proposedEnd) && !proposedStart.isAfter(endTime);
    }

    /**
     * Reserve tickets for this show if possible.
     * @param numTickets Number of tickets to reserve
     * @return true if reservation was successful, false otherwise
     */
    public boolean reserveTickets(int numTickets) {
        if (numTickets > availableTickets || numTickets <= 0) {
            return false;
        }
        availableTickets -= numTickets;
        return true;
    }

    /**
     * Check if an order is feasible based on ticket availability and timing.
     * @param numTickets Number of tickets requested
     * @param currentTime Current time for validation
     * @return true if order is feasible, false otherwise
     */
    public boolean isOrderFeasible(int numTickets, LocalDateTime currentTime) {
        return numTickets > 0 && 
               numTickets <= availableTickets && 
               currentTime.isBefore(startTime.minusMinutes(15));
    }
}

/**
 * Represents a ticket order for a movie show.
 */
 class Order {
    private String customerName;
    private String customerEmail;
    private int numTickets;
    private boolean wantsReminder;
    private MovieShow show;
    private List<String> ticketIds;

public Order() {
        this.ticketIds = new ArrayList<>();
    }
    public Order(String customerName, String customerEmail, int numTickets, boolean wantsReminder, MovieShow show) {
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.numTickets = numTickets;
        this.wantsReminder = wantsReminder;
        this.show = show;
        this.ticketIds = new ArrayList<>();
    }

    // Getters and setters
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

    public int getNumTickets() {
        return numTickets;
    }

    public void setNumTickets(int numTickets) {
        this.numTickets = numTickets;
    }

    public boolean isWantsReminder() {
        return wantsReminder;
    }

    public void setWantsReminder(boolean wantsReminder) {
        this.wantsReminder = wantsReminder;
    }

    public MovieShow getShow() {
        return show;
    }

    public void setShow(MovieShow show) {
        this.show = show;
    }

    public List<String> getTicketIds() {
        return ticketIds;
    }

    public void setTicketIds(List<String> ticketIds) {
        this.ticketIds = ticketIds;
    }

    /**
     * Validate order information completeness.
     * @return true if all required fields are present, false otherwise
     */
    public boolean isValid() {
        return customerName != null && !customerName.isEmpty() &&
               customerEmail != null && !customerEmail.isEmpty() &&
               numTickets > 0 &&
               show != null;
    }

    /**
     * Generate unique ticket IDs for this order.
     */
    public void generateTicketIds() {
        for (int i = 0; i < numTickets; i++) {
            ticketIds.add(UUID.randomUUID().toString());
        }
    }
}

/**
 * Represents a booking confirmation with order details.
 */
 class Confirmation {
    private Order order;

public Confirmation() {
    }
    public Confirmation(Order order) {
        this.order = order;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    /**
     * Format the confirmation details for display.
     * @return Formatted confirmation message
     */
    public String getConfirmationMessage() {
        return "Confirmation for: " + order.getCustomerName() + "\n" +
               "Email: " + order.getCustomerEmail() + "\n" +
               "Movie: " + order.getShow().getFilm().getTitle() + "\n" +
               "Show Time: " + order.getShow().getStartTime() + "\n" +
               "Tickets: " + order.getNumTickets() + "\n" +
               "Ticket IDs: " + String.join(", ", order.getTicketIds()) + "\n" +
               (order.isWantsReminder() ? "Reminder email will be sent" : "No reminder requested");
    }
}

/**
 * Manages movie booking operations and state.
 */
 class MovieBookingSystem {
    private List<Film> films = new ArrayList<>();
    private List<Order> orders = new ArrayList<>();

public MovieBookingSystem() {
    }
    public List<Film> getFilms() {
        return films;
    }

    public void setFilms(List<Film> films) {
        this.films = films;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    /**
     * Process a movie ticket order with validation and reservation.
     * @param order Order to process
     * @param currentTime Current time for validation
     * @return Confirmation if successful, null if order fails
     */
    public Confirmation processOrder(Order order, LocalDateTime currentTime) {
        // Validate order information
        if (!order.isValid()) {
            return null;
        }
        
        // Check order feasibility
        MovieShow show = order.getShow();
        if (!show.isOrderFeasible(order.getNumTickets(), currentTime)) {
            return null;
        }
        
        // Attempt reservation
        if (!show.reserveTickets(order.getNumTickets())) {
            return null;
        }
        
        try {
            // Generate tickets
            order.generateTicketIds();
            
            // Create confirmation
            Confirmation confirmation = new Confirmation(order);
            orders.add(order);
            return confirmation;
        } catch (Exception e) {
            // Rollback reservation on error
            show.setAvailableTickets(show.getAvailableTickets() + order.getNumTickets());
            return null;
        }
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:16:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
