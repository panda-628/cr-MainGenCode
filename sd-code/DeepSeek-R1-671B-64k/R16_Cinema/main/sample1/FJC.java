import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a film with a title and associated movie shows.
 */
 class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

public Film() {
    }
    public Film(String title) {
        this.title = title;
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
     * Add a new movie show for this film after checking for scheduling conflicts.
     * @param newShow The new movie show to add
     * @return true if show was added successfully, false if conflict exists
     */
    public boolean addShow(MovieShow newShow) {
        LocalDateTime newStart = newShow.getStartTime();
        for (MovieShow existingShow : shows) {
            if (existingShow.getStartTime().equals(newStart)) {
                return false; // Conflict found
            }
        }
        shows.add(newShow);
        newShow.setFilm(this); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Calculate attendance rate for this film.
     * @param currentTime Current timestamp
     * @return Attendance rate as decimal value [0-1]
     */
    public double calculateAttendanceRate(LocalDateTime currentTime) {
        int totalOrderedTickets = 0;
        int totalPossibleTickets = 0;

        for (MovieShow show : shows) {
            if (!show.getStartTime().isAfter(currentTime)) { // Only consider started shows
                int orderedTickets = MovieShow.TOTAL_TICKETS - show.getAvailableTickets();
                totalOrderedTickets += orderedTickets;
                totalPossibleTickets += MovieShow.TOTAL_TICKETS;
            }
        }

        return totalPossibleTickets > 0 ? (double) totalOrderedTickets / totalPossibleTickets : 0.0;
    }
}

/**
 * Represents a movie show with start time and ticket information.
 */
 class MovieShow {
    public static final int TOTAL_TICKETS = 30;
    public static final int MIN_MINUTES_BEFORE_SHOW = 15;
    
    private Film film;
    private LocalDateTime startTime;
    private int availableTickets = TOTAL_TICKETS;
    private List<Order> orders = new ArrayList<>();

    public MovieShow() {}

    public MovieShow(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        // Maintain bidirectional relationship
        if (this.film != film) {
            Film oldFilm = this.film;
            this.film = film;
            
            if (oldFilm != null) {
                oldFilm.getShows().remove(this);
            }
            
            if (film != null && !film.getShows().contains(this)) {
                film.getShows().add(this);
            }
        }
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public void setStartTime(String startTimeStr) throws DateTimeParseException {
        this.startTime = parseDateTime(startTimeStr);
    }

    public int getAvailableTickets() {
        return availableTickets;
    }

    public void setAvailableTickets(int availableTickets) {
        this.availableTickets = availableTickets;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    /**
     * Reserve tickets for an order with rollback on failure.
     * @param order Order containing ticket count
     * @throws IllegalArgumentException If reservation fails validation
     */
    public void reserveTickets(Order order) {
        int numTickets = order.getNumberOfTickets();
        
        // Validate before making changes
        if (numTickets <= 0) {
            throw new IllegalArgumentException("Ticket count must be positive");
        }
        if (numTickets > availableTickets) {
            throw new IllegalArgumentException("Not enough tickets available");
        }

        // Perform reservation
        availableTickets -= numTickets;
        try {
            orders.add(order);
        } catch (Exception e) {
            // Rollback on failure
            availableTickets += numTickets;
            throw e;
        }
    }

    /**
     * Cancel a ticket reservation.
     * @param order Order to cancel
     */
    public void cancelReservation(Order order) {
        if (orders.remove(order)) {
            availableTickets += order.getNumberOfTickets();
        }
    }

    /**
     * Check if an order can be fulfilled.
     * @param numTickets Number of tickets requested
     * @param currentTime Current timestamp
     * @return true if order is feasible, false otherwise
     */
    public boolean isOrderFeasible(int numTickets, LocalDateTime currentTime) {
        if (numTickets <= 0 || numTickets > availableTickets) {
            return false;
        }
        LocalDateTime latestBookingTime = startTime.minusMinutes(MIN_MINUTES_BEFORE_SHOW);
        return !currentTime.isAfter(latestBookingTime);
    }

    private LocalDateTime parseDateTime(String dateTimeStr) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return LocalDateTime.parse(dateTimeStr, formatter);
    }
}

/**
 * Represents a ticket order from a customer.
 */
 class Order {
    private String customerName;
    private String customerEmail;
    private int numberOfTickets;
    private boolean wantsReminder;
    private MovieShow movieShow;

    public Order() {}

    public Order(String customerName, String customerEmail, int numberOfTickets, boolean wantsReminder) {
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.numberOfTickets = numberOfTickets;
        this.wantsReminder = wantsReminder;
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
        // Maintain bidirectional relationship
        if (this.movieShow != movieShow) {
            MovieShow oldShow = this.movieShow;
            this.movieShow = movieShow;
            
            if (oldShow != null) {
                oldShow.getOrders().remove(this);
            }
            
            if (movieShow != null && !movieShow.getOrders().contains(this)) {
                movieShow.getOrders().add(this);
            }
        }
    }

    /**
     * Validate order information.
     * @return true if all required fields are valid, false otherwise
     */
    public boolean isValid() {
        return customerName != null && !customerName.trim().isEmpty() &&
               customerEmail != null && !customerEmail.trim().isEmpty() &&
               customerEmail.contains("@") &&
               numberOfTickets > 0 &&
               movieShow != null;
    }
}

/**
 * Represents a booking confirmation with order details.
 */
 class Confirmation {
    private Order order;
    private LocalDateTime confirmationTime;

public Confirmation() {
    }
    public Confirmation(Order order, LocalDateTime confirmationTime) {
        this.order = order;
        this.confirmationTime = confirmationTime;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public LocalDateTime getConfirmationTime() {
        return confirmationTime;
    }

    public void setConfirmationTime(LocalDateTime confirmationTime) {
        this.confirmationTime = confirmationTime;
    }

    /**
     * Generate formatted confirmation message.
     * @return Confirmation details as string
     */
    @Override
    public String toString() {
        MovieShow show = order.getMovieShow();
        String showTime = show.getStartTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        
        return "CONFIRMATION DETAILS\n" +
               "Film: " + show.getFilm().getTitle() + "\n" +
               "Show Time: " + showTime + "\n" +
               "Customer: " + order.getCustomerName() + "\n" +
               "Email: " + order.getCustomerEmail() + "\n" +
               "Tickets: " + order.getNumberOfTickets() + "\n" +
               "Reminder: " + (order.isWantsReminder() ? "Yes" : "No") + "\n" +
               "Confirmed At: " + confirmationTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}

/**
 * Manages the movie ticket booking system.
 */
 class BookingSystem {
    private List<Film> films = new ArrayList<>();
    private List<Confirmation> confirmations = new ArrayList<>();
    
public BookingSystem() {
    }
    public List<Film> getFilms() {
        return films;
    }

    public void setFilms(List<Film> films) {
        this.films = films;
    }

    public List<Confirmation> getConfirmations() {
        return confirmations;
    }

    public void setConfirmations(List<Confirmation> confirmations) {
        this.confirmations = confirmations;
    }

    /**
     * Process a movie ticket order.
     * @param order Order to process
     * @param currentTime Current timestamp
     * @return Confirmation message on success
     * @throws IllegalArgumentException If order validation fails
     * @throws IllegalStateException If tickets cannot be reserved
     */
    public String processOrder(Order order, LocalDateTime currentTime) {
        // Validate order information
        if (!order.isValid()) {
            throw new IllegalArgumentException("Invalid order information");
        }
        
        MovieShow show = order.getMovieShow();
        
        // Check order feasibility
        if (!show.isOrderFeasible(order.getNumberOfTickets(), currentTime)) {
            throw new IllegalStateException("Order not feasible");
        }
        
        try {
            // Reserve tickets
            show.reserveTickets(order);
            
            // Create and store confirmation
            Confirmation confirmation = new Confirmation(order, currentTime);
            confirmations.add(confirmation);
            
            return confirmation.toString();
        } catch (Exception e) {
            // Handle partial success cases
            if (show.getOrders().contains(order)) {
                show.cancelReservation(order);
            }
            throw new IllegalStateException("Reservation failed: " + e.getMessage(), e);
        }
    }
    
    /**
     * Get shows by film title.
     * @param title Film title to search
     * @return List of matching movie shows
     */
    public List<MovieShow> getShowsByFilm(String title) {
        return films.stream()
            .filter(film -> film.getTitle().equalsIgnoreCase(title))
            .flatMap(film -> film.getShows().stream())
            .collect(Collectors.toList());
    }
    
    /**
     * Get shows by date.
     * @param date Date to match (yyyy-MM-dd format)
     * @return List of shows on specified date
     */
    public List<MovieShow> getShowsByDate(String date) {
        return films.stream()
            .flatMap(film -> film.getShows().stream())
            .filter(show -> show.getStartTime().toLocalDate().toString().equals(date))
            .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:13:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
