import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;

/**
 * Represents a movie with title and duration.
 */
 class Movie {
    private String title;
    private int durationMinutes; // Movie duration in minutes

public Movie() {
    }
    public Movie(String title, int durationMinutes) {
        this.title = title;
        this.durationMinutes = durationMinutes;
    }

    // Getters and setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }
}

/**
 * Represents a movie showing at a specific time.
 */
 class MovieShow {
    private Movie movie;
    private String startTime; // Format: yyyy-MM-dd HH:mm:ss
    private int totalTickets = 30; // Fixed capacity
    private int availableTickets = 30;
    private List<Ticket> tickets = new ArrayList<>();

public MovieShow() {
    }
    public MovieShow(Movie movie, String startTime) {
        this.movie = movie;
        this.startTime = startTime;
    }

    /**
     * Checks if an order can be fulfilled for this show.
     * 
     * @param ticketCount Number of tickets requested
     * @param currentTimeStr Current time (yyyy-MM-dd HH:mm:ss format)
     * @return true if order is feasible, false otherwise
     * @throws DateTimeParseException If time format is invalid
     */
    public boolean isOrderFeasible(int ticketCount, String currentTimeStr) throws DateTimeParseException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime showTime = LocalDateTime.parse(this.startTime, formatter);
        LocalDateTime currentTime = LocalDateTime.parse(currentTimeStr, formatter);
        
        // Calculate cutoff time (15 minutes before show)
        LocalDateTime cutoffTime = showTime.minusMinutes(15);
        
        return ticketCount > 0 && 
               ticketCount <= availableTickets && 
               !currentTime.isAfter(cutoffTime);
    }

    // Getters and setters
    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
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

    public int getAvailableTickets() {
        return availableTickets;
    }

    public void setAvailableTickets(int availableTickets) {
        this.availableTickets = availableTickets;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void addTicket(Ticket ticket) {
        this.tickets.add(ticket);
        ticket.setMovieShow(this);
    }

    public void removeTicket(Ticket ticket) {
        this.tickets.remove(ticket);
        ticket.setMovieShow(null);
    }
}

/**
 * Represents an individual movie ticket.
 */
 class Ticket {
    private String id;
    private MovieShow movieShow;
    private Order order;

    public Ticket() {
        this.id = UUID.randomUUID().toString();
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public void setMovieShow(MovieShow movieShow) {
        this.movieShow = movieShow;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}

/**
 * Represents a ticket booking order.
 */
 class Order {
    private String customerName;
    private String customerEmail;
    private int numberOfTickets;
    private boolean reminderRequested;
    private MovieShow movieShow;
    private List<Ticket> tickets = new ArrayList<>();
    private Confirmation confirmation;

    /**
     * Validates order information.
     * 
     * @return true if valid, false otherwise
     */
public Order() {
    }
    public boolean isValid() {
        if (customerName == null || customerName.trim().isEmpty()) return false;
        if (!isValidEmail(customerEmail)) return false;
        if (numberOfTickets <= 0) return false;
        return movieShow != null;
    }

    private boolean isValidEmail(String email) {
        String regex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return email != null && Pattern.compile(regex).matcher(email).matches();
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

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public void setNumberOfTickets(int numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }

    public boolean isReminderRequested() {
        return reminderRequested;
    }

    public void setReminderRequested(boolean reminderRequested) {
        this.reminderRequested = reminderRequested;
    }

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public void setMovieShow(MovieShow movieShow) {
        this.movieShow = movieShow;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void addTicket(Ticket ticket) {
        this.tickets.add(ticket);
        ticket.setOrder(this);
    }

    public void removeTicket(Ticket ticket) {
        this.tickets.remove(ticket);
        ticket.setOrder(null);
    }

    public Confirmation getConfirmation() {
        return confirmation;
    }

    public void setConfirmation(Confirmation confirmation) {
        this.confirmation = confirmation;
    }
}

/**
 * Represents a booking confirmation.
 */
 class Confirmation {
    private Order order;
    private String confirmationCode;
    private String creationDate; // Format: yyyy-MM-dd HH:mm:ss

public Confirmation() {
        this.confirmationCode = UUID.randomUUID().toString();
    }
    public Confirmation(Order order, String creationDate) {
        this.order = order;
        this.confirmationCode = UUID.randomUUID().toString();
        this.creationDate = creationDate;
    }

    /**
     * Generates confirmation summary.
     * 
     * @return Formatted confirmation details
     */
    public String generateSummary() {
        return "Confirmation Code: " + confirmationCode + "\n" +
               "Movie: " + order.getMovieShow().getMovie().getTitle() + "\n" +
               "Show Time: " + order.getMovieShow().getStartTime() + "\n" +
               "Tickets: " + order.getNumberOfTickets() + "\n" +
               "Customer: " + order.getCustomerName() + "\n" +
               "Email: " + order.getCustomerEmail() + "\n" +
               "Reminder Requested: " + (order.isReminderRequested() ? "Yes" : "No");
    }

    // Getters and setters
    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public String getConfirmationCode() {
        return confirmationCode;
    }

    public void setConfirmationCode(String confirmationCode) {
        this.confirmationCode = confirmationCode;
    }

    public String getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(String creationDate) {
        this.creationDate = creationDate;
    }
}

/**
 * Manages theater operations and implements business logic.
 */
 class TheaterSystem {
    private List<Movie> movies = new ArrayList<>();
    private List<MovieShow> shows = new ArrayList<>();
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Calculates attendance rate for a movie.
     * 
     * @param movie Movie to calculate for
     * @param currentTimeStr Current time (yyyy-MM-dd HH:mm:ss)
     * @return Attendance rate (0.0 - 1.0)
     * @throws DateTimeParseException If time format is invalid
     */
public TheaterSystem() {
    }
    public double calculateAttendanceRate(Movie movie, String currentTimeStr) throws DateTimeParseException {
        LocalDateTime currentTime = LocalDateTime.parse(currentTimeStr, formatter);
        int totalOrdered = 0;
        int totalCapacity = 0;
        
        for (MovieShow show : shows) {
            if (show.getMovie().equals(movie)) {
                LocalDateTime showTime = LocalDateTime.parse(show.getStartTime(), formatter);
                
                if (!showTime.isAfter(currentTime)) {
                    int ordered = show.getTotalTickets() - show.getAvailableTickets();
                    totalOrdered += ordered;
                    totalCapacity += show.getTotalTickets();
                }
            }
        }
        
        return totalCapacity > 0 ? (double) totalOrdered / totalCapacity : 0.0;
    }

    /**
     * Processes a movie ticket order.
     * 
     * @param order Order to process
     * @param currentTimeStr Current time (yyyy-MM-dd HH:mm:ss)
     * @return Confirmation summary if successful, error message otherwise
     */
    public String processOrder(Order order, String currentTimeStr) {
        // Validate order information
        if (!order.isValid()) {
            return "Invalid order information. Please check name, email, and ticket quantity.";
        }
        
        try {
            // Check order feasibility
            MovieShow show = order.getMovieShow();
            if (!show.isOrderFeasible(order.getNumberOfTickets(), currentTimeStr)) {
                return "Order not feasible. Either not enough tickets or past booking cutoff.";
            }
            
            int originalAvailable = show.getAvailableTickets();
            try {
                // Update available tickets
                show.setAvailableTickets(originalAvailable - order.getNumberOfTickets());
                
                // Create tickets
                for (int i = 0; i < order.getNumberOfTickets(); i++) {
                    Ticket ticket = new Ticket();
                    order.addTicket(ticket);
                    show.addTicket(ticket);
                }
                
                // Create confirmation
                Confirmation confirmation = new Confirmation(order, currentTimeStr);
                order.setConfirmation(confirmation);
                
                return confirmation.generateSummary();
            } catch (Exception e) {
                // Rollback on error
                show.setAvailableTickets(originalAvailable);
                order.getTickets().clear();
                return "Order processing failed: " + e.getMessage();
            }
        } catch (DateTimeParseException e) {
            return "Invalid time format: " + e.getMessage();
        }
    }

    /**
     * Adds a new movie show with conflict checking.
     * 
     * @param movie Movie for the show
     * @param startTimeStr Show start time (yyyy-MM-dd HH:mm:ss)
     * @return true if added successfully, false if conflict exists
     * @throws DateTimeParseException If time format is invalid
     */
    public boolean addMovieShow(Movie movie, String startTimeStr) throws DateTimeParseException {
        LocalDateTime newStart = LocalDateTime.parse(startTimeStr, formatter);
        LocalDateTime newEnd = newStart.plusMinutes(movie.getDurationMinutes());
        
        for (MovieShow show : shows) {
            if (show.getMovie().equals(movie)) {
                LocalDateTime existingStart = LocalDateTime.parse(show.getStartTime(), formatter);
                LocalDateTime existingEnd = existingStart.plusMinutes(show.getMovie().getDurationMinutes());
                
                // Check for time overlap
                if (newStart.isBefore(existingEnd) && newEnd.isAfter(existingStart)) {
                    return false;
                }
            }
        }
        
        shows.add(new MovieShow(movie, startTimeStr));
        return true;
    }

    // Getters and setters
    public List<Movie> getMovies() {
        return movies;
    }

    public List<MovieShow> getShows() {
        return shows;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:12:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
