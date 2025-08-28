import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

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
     * Adds a new movie show for this film after checking for scheduling conflicts.
     * A conflict occurs if any existing show has the same start time.
     * 
     * @param newShow The new movie show to add
     * @return true if show was added successfully, false if conflict exists
     */
    public boolean addMovieShow(MovieShow newShow) {
        for (MovieShow show : shows) {
            if (show.getStartTime().equals(newShow.getStartTime())) {
                return false;
            }
        }
        shows.add(newShow);
        newShow.setFilm(this);
        return true;
    }

    /**
     * Calculates the attendance rate for this film.
     * Only considers shows that have already started (start time <= current time).
     * Formula: (Sum of ordered tickets) / (Total possible tickets)
     * 
     * @param currentTimeStr Current time in "yyyy-MM-dd HH:mm:ss" format
     * @return Attendance rate (0.0 if no shows meet criteria)
     * @throws DateTimeParseException if time format is invalid
     */
    public double calculateAttendanceRate(String currentTimeStr) throws DateTimeParseException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime currentTime = LocalDateTime.parse(currentTimeStr, formatter);
        
        int orderedTickets = 0;
        int totalTickets = 0;
        
        for (MovieShow show : shows) {
            LocalDateTime showTime = LocalDateTime.parse(show.getStartTime(), formatter);
            if (showTime.isAfter(currentTime)) {
                continue; // Skip future shows
            }
            
            orderedTickets += (30 - show.getAvailableTickets());
            totalTickets += 30;
        }
        
        return totalTickets > 0 ? (double) orderedTickets / totalTickets : 0.0;
    }
}

 class MovieShow {
    private String startTime;
    private int availableTickets = 30; // All shows start with 30 tickets
    private Film film;
    private List<Order> orders = new ArrayList<>();

public MovieShow() {
    }
    public MovieShow(String startTime) {
        this.startTime = startTime;
    }

    // Standard getters and setters
    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public int getAvailableTickets() {
        return availableTickets;
    }

    public void setAvailableTickets(int availableTickets) {
        this.availableTickets = availableTickets;
    }

    public Film getFilm() {
        return film;
    }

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
     * Checks if an order can be fulfilled based on ticket availability and timing.
     * 
     * @param numberOfTickets Requested ticket quantity
     * @param currentTimeStr Current time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if order is feasible, false otherwise
     * @throws DateTimeParseException if time format is invalid
     */
    public boolean canFulfillOrder(int numberOfTickets, String currentTimeStr) throws DateTimeParseException {
        // Validate ticket quantity
        if (numberOfTickets <= 0 || numberOfTickets > availableTickets) {
            return false;
        }
        
        // Validate timing constraints
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime showTime = LocalDateTime.parse(startTime, formatter);
        LocalDateTime currentTime = LocalDateTime.parse(currentTimeStr, formatter);
        LocalDateTime latestBookingTime = showTime.minusMinutes(15);
        
        return !currentTime.isAfter(latestBookingTime);
    }
}

 class Order {
    private String customerName;
    private String email;
    private int numberOfTickets;
    private boolean wantsReminder;
    private MovieShow movieShow;
    private Confirmation confirmation;

    /**
     * Validates order fields:
     * - Customer name must be non-empty
     * - Email must contain '@'
     * - Ticket count must be positive
     * 
     * @return true if all validations pass
     */
public Order() {
    }
    public boolean isValid() {
        return customerName != null && !customerName.trim().isEmpty() &&
               email != null && email.contains("@") &&
               numberOfTickets > 0;
    }

    // Standard getters and setters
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
        if (this.movieShow != null) {
            this.movieShow.getOrders().remove(this);
        }
        this.movieShow = movieShow;
        if (movieShow != null && !movieShow.getOrders().contains(this)) {
            movieShow.getOrders().add(this);
        }
    }

    public Confirmation getConfirmation() {
        return confirmation;
    }

    public void setConfirmation(Confirmation confirmation) {
        this.confirmation = confirmation;
    }
}

 class Confirmation {
    private String confirmationId;
    private Order order;

public Confirmation() {
        this.confirmationId = generateConfirmationId();
    }
    public Confirmation(Order order) {
        this.confirmationId = generateConfirmationId();
        this.order = order;
    }

    private String generateConfirmationId() {
        return UUID.randomUUID().toString();
    }

    /**
     * Generates summary of booking details.
     * 
     * @return Formatted confirmation details
     */
    public String getSummary() {
        MovieShow show = order.getMovieShow();
        Film film = show != null ? show.getFilm() : null;
        
        return "CONFIRMATION ID: " + confirmationId + "\n" +
               "Customer: " + order.getCustomerName() + "\n" +
               "Email: " + order.getEmail() + "\n" +
               "Film: " + (film != null ? film.getTitle() : "N/A") + "\n" +
               "Show Time: " + (show != null ? show.getStartTime() : "N/A") + "\n" +
               "Tickets: " + order.getNumberOfTickets() + "\n" +
               "Reminder: " + (order.isWantsReminder() ? "Yes" : "No");
    }
}

 class MovieService {
    /**
     * Processes a movie show order with validation and atomic execution.
     * 
     * Steps:
     * 1. Validate order fields
     * 2. Check order feasibility
     * 3. Reserve tickets
     * 4. Create confirmation
     * 
     * Rolls back changes if any step fails.
     * 
     * @param order Order to process
     * @param currentTimeStr Current time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if successful, false otherwise
     */
public MovieService() {
    }
    public boolean processOrder(Order order, String currentTimeStr) {
        // Input validation
        if (order == null || !order.isValid()) {
            return false;
        }
        
        MovieShow show = order.getMovieShow();
        if (show == null) {
            return false;
        }
        
        try {
            // Check feasibility
            if (!show.canFulfillOrder(order.getNumberOfTickets(), currentTimeStr)) {
                return false;
            }
            
            // Preserve state for rollback
            int originalTickets = show.getAvailableTickets();
            
            // Reserve tickets
            show.setAvailableTickets(originalTickets - order.getNumberOfTickets());
            
            // Create confirmation
            order.setConfirmation(new Confirmation(order));
            
            return true;
        } catch (DateTimeParseException e) {
            return false; // Invalid time format
        } catch (Exception e) {
            // Rollback ticket reservation on unexpected errors
            if (show != null) {
                show.setAvailableTickets(show.getAvailableTickets() + order.getNumberOfTickets());
            }
            return false;
        }
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:09:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
