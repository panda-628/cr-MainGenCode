import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;

 class Movie {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

public Movie() {
    }
    public Movie(String title) {
        this.title = title;
    }

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public List<MovieShow> getShows() { return shows; }

    /**
     * Add a new movie show for this film after checking for schedule conflicts.
     * @param newShow The new movie show to add
     * @return true if show was added successfully, false if scheduling conflict exists
     * @throws DateTimeParseException if date format is invalid
     */
    public boolean addMovieShow(MovieShow newShow) throws DateTimeParseException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime newStart = LocalDateTime.parse(newShow.getStartTime(), formatter);
        LocalDateTime newEnd = newStart.plusHours(2); // Assuming 2 hour duration

        for (MovieShow show : shows) {
            LocalDateTime existingStart = LocalDateTime.parse(show.getStartTime(), formatter);
            LocalDateTime existingEnd = existingStart.plusHours(2);

            if (newStart.isBefore(existingEnd) && newEnd.isAfter(existingStart)) {
                return false; // Scheduling conflict
            }
        }

        shows.add(newShow);
        newShow.setMovie(this); // Set back-reference
        return true;
    }

    /**
     * Calculate attendance rate for this film based on completed shows.
     * @param currentTime Reference time in "yyyy-MM-dd HH:mm:ss" format
     * @return Attendance rate (0.0 - 1.0) or 0 if no completed shows
     * @throws DateTimeParseException if date format is invalid
     */
    public double calculateAttendanceRate(String currentTime) throws DateTimeParseException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime now = LocalDateTime.parse(currentTime, formatter);
        
        int totalOrdered = 0;
        int totalCapacity = 0;

        for (MovieShow show : shows) {
            LocalDateTime showTime = LocalDateTime.parse(show.getStartTime(), formatter);
            if (showTime.isAfter(now)) continue; // Skip future shows
            
            totalOrdered += show.getBookedTickets();
            totalCapacity += show.getTotalTickets();
        }

        return totalCapacity > 0 ? (double) totalOrdered / totalCapacity : 0.0;
    }
}

 class MovieShow {
    private Movie movie;
    private String startTime;
    private int totalTickets;
    private int bookedTickets;
    
public MovieShow() {
        this.bookedTickets = 0;
    }
    public MovieShow(String startTime, int totalTickets) {
        this.startTime = startTime;
        this.totalTickets = totalTickets;
        this.bookedTickets = 0;
    }

    // Getters and setters
    public Movie getMovie() { return movie; }
    public void setMovie(Movie movie) { this.movie = movie; }
    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }
    public int getTotalTickets() { return totalTickets; }
    public void setTotalTickets(int totalTickets) { this.totalTickets = totalTickets; }
    public int getBookedTickets() { return bookedTickets; }
    public void setBookedTickets(int bookedTickets) { this.bookedTickets = bookedTickets; }
    
    public int getAvailableTickets() {
        return totalTickets - bookedTickets;
    }
}

 class Order {
    private MovieShow movieShow;
    private String customerName;
    private String customerEmail;
    private int numberOfTickets;
    private boolean wantsReminder;
    private List<Ticket> tickets = new ArrayList<>();
    private Confirmation confirmation;

    // Getters and setters
public Order() {
    }
    public MovieShow getMovieShow() { return movieShow; }
    public void setMovieShow(MovieShow movieShow) { this.movieShow = movieShow; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
    public int getNumberOfTickets() { return numberOfTickets; }
    public void setNumberOfTickets(int numberOfTickets) { this.numberOfTickets = numberOfTickets; }
    public boolean isWantsReminder() { return wantsReminder; }
    public void setWantsReminder(boolean wantsReminder) { this.wantsReminder = wantsReminder; }
    public List<Ticket> getTickets() { return tickets; }
    public void setTickets(List<Ticket> tickets) { this.tickets = tickets; }
    public Confirmation getConfirmation() { return confirmation; }
    public void setConfirmation(Confirmation confirmation) { this.confirmation = confirmation; }
}

 class Ticket {
    private String ticketId;
    private Order order;

public Ticket() {
    }
    public Ticket(String ticketId, Order order) {
        this.ticketId = ticketId;
        this.order = order;
    }

    // Getters and setters
    public String getTicketId() { return ticketId; }
    public void setTicketId(String ticketId) { this.ticketId = ticketId; }
    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
}

 class Confirmation {
    private String confirmationNumber;
    private Order order;

public Confirmation() {
        this.confirmationNumber = UUID.randomUUID().toString();
    }
    public Confirmation(Order order) {
        this.confirmationNumber = UUID.randomUUID().toString();
        this.order = order;
    }

    // Getters and setters
    public String getConfirmationNumber() { return confirmationNumber; }
    public Order getOrder() { return order; }
}

 class OrderService {
    private static final Pattern EMAIL_REGEX = 
public OrderService() {
        }
        Pattern.compile("^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$");
    private static final DateTimeFormatter DATE_FORMATTER = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Process a movie show order including validation, feasibility check, and ticket reservation.
     * @param order The order to process
     * @param currentTime Reference time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if order succeeded, false if failed
     * @throws DateTimeParseException if date format is invalid
     * @throws IllegalArgumentException if order data is invalid
     */
    public boolean processOrder(Order order, String currentTime) 
        throws DateTimeParseException, IllegalArgumentException {
        
        // Validate order information
        validateOrderData(order);
        
        // Check order feasibility
        if (!checkFeasibility(order, currentTime)) {
            return false;
        }
        
        try {
            // Generate tickets
            List<Ticket> tickets = new ArrayList<>();
            for (int i = 0; i < order.getNumberOfTickets(); i++) {
                tickets.add(new Ticket(UUID.randomUUID().toString(), order));
            }
            order.setTickets(tickets);
            
            // Update show inventory
            MovieShow show = order.getMovieShow();
            show.setBookedTickets(show.getBookedTickets() + order.getNumberOfTickets());
            
            // Create confirmation
            order.setConfirmation(new Confirmation(order));
            return true;
            
        } catch (Exception e) {
            // Rollback in case of failure
            rollbackOrder(order);
            throw e;
        }
    }

    /**
     * Validate order data integrity
     * @param order Order to validate
     * @throws IllegalArgumentException if validation fails
     */
    private void validateOrderData(Order order) {
        if (order.getCustomerName() == null || order.getCustomerName().trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name is required");
        }
        
        if (order.getCustomerEmail() == null || 
            !EMAIL_REGEX.matcher(order.getCustomerEmail()).matches()) {
            throw new IllegalArgumentException("Invalid email address");
        }
        
        if (order.getNumberOfTickets() <= 0) {
            throw new IllegalArgumentException("Ticket quantity must be positive");
        }
        
        if (order.isWantsReminder() && order.getCustomerEmail() == null) {
            throw new IllegalArgumentException("Email required for reminder");
        }
    }

    /**
     * Check if an order can be fulfilled based on availability and timing constraints
     * @param order Order to check
     * @param currentTime Reference time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if order is feasible, false otherwise
     * @throws DateTimeParseException if date format is invalid
     */
    public boolean checkFeasibility(Order order, String currentTime) 
        throws DateTimeParseException {
        
        // Check ticket quantity
        if (order.getNumberOfTickets() > order.getMovieShow().getAvailableTickets()) {
            return false;
        }
        
        // Check timing constraint (15 min buffer)
        LocalDateTime showTime = LocalDateTime.parse(order.getMovieShow().getStartTime(), DATE_FORMATTER);
        LocalDateTime current = LocalDateTime.parse(currentTime, DATE_FORMATTER);
        LocalDateTime latestOrderTime = showTime.minusMinutes(15);
        
        return !current.isAfter(latestOrderTime);
    }

    /**
     * Rollback order changes in case of processing failure
     * @param order Order to rollback
     */
    private void rollbackOrder(Order order) {
        if (order.getMovieShow() != null) {
            MovieShow show = order.getMovieShow();
            show.setBookedTickets(show.getBookedTickets() - order.getNumberOfTickets());
        }
        order.setTickets(null);
        order.setConfirmation(null);
    }

    /**
     * Create confirmation details for successful orders
     * @param order Successful order
     * @return Formatted confirmation details
     */
    public String createConfirmation(Order order) {
        Confirmation conf = order.getConfirmation();
        MovieShow show = order.getMovieShow();
        
        return String.format(
            "Confirmation #%s\n\n" +
            "Movie: %s\n" +
            "Showtime: %s\n" +
            "Tickets: %d\n\n" +
            "Customer: %s\n" +
            "Email: %s\n" +
            "Reminder: %s",
            conf.getConfirmationNumber(),
            show.getMovie().getTitle(),
            show.getStartTime(),
            order.getNumberOfTickets(),
            order.getCustomerName(),
            order.getCustomerEmail(),
            order.isWantsReminder() ? "Yes" : "No"
        );
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:17:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
