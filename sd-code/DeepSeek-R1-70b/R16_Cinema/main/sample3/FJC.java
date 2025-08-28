import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a movie show with its details and operations.
 */
class MovieShow {
    private int id;
    private Film film;
    private LocalDateTime startTime;
    private int totalTickets;
    private int availableTickets;

public MovieShow() {
        this.availableTickets = totalTickets;
    }
    public MovieShow(int id, Film film, String startTimeStr) {
        this.id = id;
        this.film = film;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.startTime = LocalDateTime.parse(startTimeStr, formatter);
        this.totalTickets = 30; // Default total tickets per show
        this.availableTickets = totalTickets;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Film getFilm() { return film; }
    public void setFilm(Film film) { this.film = film; }
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public int getTotalTickets() { return totalTickets; }
    public void setTotalTickets(int totalTickets) { this.totalTickets = totalTickets; }
    public int getAvailableTickets() { return availableTickets; }
    public void setAvailableTickets(int availableTickets) { this.availableTickets = availableTickets; }

    /**
     * Reserves a specified number of tickets for this movie show.
     * @param quantity Number of tickets to reserve
     * @return True if reservation is successful, false otherwise
     */
    public boolean reserveTickets(int quantity) {
        if (quantity > availableTickets) {
            return false;
        }
        availableTickets -= quantity;
        return true;
    }

    /**
     * Checks if this movie show's time conflicts with another show.
     * @param other Another MovieShow object
     * @return True if shows are conflicting, false otherwise
     */
    public boolean isTimeConflicting(MovieShow other) {
        return !this.startTime.plusMinutes(15).isBefore(other.startTime) &&
               !other.startTime.plusMinutes(15).isBefore(this.startTime);
    }
}

/**
 * Represents a film with its movie shows and operations.
 */
class Film {
    private String title;
    private List<MovieShow> shows;

public Film() {
        this.shows = new ArrayList<>();
    }
    public Film(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public List<MovieShow> getShows() { return shows; }
    public void setShows(List<MovieShow> shows) { this.shows = shows; }

    /**
     * Adds a new movie show to this film if there's no time conflict.
     * @param show The movie show to add
     * @return True if added successfully, false otherwise
     */
    public boolean addShow(MovieShow show) {
        for (MovieShow existingShow : shows) {
            if (existingShow.isTimeConflicting(show)) {
                return false;
            }
        }
        shows.add(show);
        return true;
    }

    /**
     * Calculates the attendance rate for this film.
     * @param currentDateTime Current date and time
     * @return Attendance rate as a percentage
     */
    public double calculateAttendanceRate(LocalDateTime currentDateTime) {
        double sumOrdered = 0;
        double sumTotal = 0;

        for (MovieShow show : shows) {
            if (show.getStartTime().isBefore(currentDateTime) || 
                show.getStartTime().equals(currentDateTime)) {
                sumOrdered += (show.getTotalTickets() - show.getAvailableTickets());
                sumTotal += show.getTotalTickets();
            }
        }

        if (sumTotal == 0) {
            return 0;
        }
        return (sumOrdered / sumTotal) * 100;
    }
}

/**
 * Represents an order for movie tickets with related operations.
 */
class Order {
    private String name;
    private String email;
    private int quantity;
    private boolean reminder;
    private MovieShow movieShow;
    private Confirmation confirmation;
    private List<Ticket> tickets;

public Order() {
        this.tickets = new ArrayList<>();
    }
    public Order(String name, String email, int quantity, boolean reminder, MovieShow movieShow) {
        this.name = name;
        this.email = email;
        this.quantity = quantity;
        this.reminder = reminder;
        this.movieShow = movieShow;
        this.tickets = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public boolean isReminder() { return reminder; }
    public void setReminder(boolean reminder) { this.reminder = reminder; }
    public MovieShow getMovieShow() { return movieShow; }
    public void setMovieShow(MovieShow movieShow) { this.movieShow = movieShow; }
    public Confirmation getConfirmation() { return confirmation; }
    public void setConfirmation(Confirmation confirmation) { this.confirmation = confirmation; }
    public List<Ticket> getTickets() { return tickets; }
    public void setTickets(List<Ticket> tickets) { this.tickets = tickets; }

    /**
     * Validates order information and processes the order.
     * @param currentDateTime Current date and time
     * @return True if order is successful, false otherwise
     */
    public boolean processOrder(LocalDateTime currentDateTime) {
        if (!isValidOrderInfo()) {
            return false;
        }
        if (!checkOrderFeasibility(currentDateTime)) {
            return false;
        }

        try {
            // Reserve tickets
            if (!movieShow.reserveTickets(quantity)) {
                return false;
            }

            // Create individual tickets
            for (int i = 0; i < quantity; i++) {
                Ticket ticket = new Ticket();
                ticket.setOrder(this);
                ticket.setMovieShow(movieShow);
                this.tickets.add(ticket);
            }

            // Create confirmation
            this.confirmation = createConfirmation();
            return true;
        } catch (Exception e) {
            // Rollback changes
            movieShow.reserveTickets(-quantity);
            return false;
        }
    }

    private boolean isValidOrderInfo() {
        return name != null && !name.isEmpty() &&
               email != null && !email.isEmpty() &&
               quantity > 0;
    }

    /**
     * Checks if the order can be fulfilled.
     * @param currentDateTime Current date and time
     * @return True if order is feasible, false otherwise
     */
    private boolean checkOrderFeasibility(LocalDateTime currentDateTime) {
        if (quantity <= 0 || quantity > movieShow.getAvailableTickets()) {
            return false;
        }

        LocalDateTime latestTime = movieShow.getStartTime().minusMinutes(15);
        return currentDateTime.isBefore(latestTime) || currentDateTime.equals(latestTime);
    }

    /**
     * Creates a confirmation for this order.
     * @return Confirmation object
     */
    private Confirmation createConfirmation() {
        Confirmation confirmation = new Confirmation();
        confirmation.setOrder(this);
        confirmation.setShowInfo(movieShow.getFilm().getTitle() + " - " + 
                               movieShow.getStartTime().toString());
        for (Ticket ticket : tickets) {
            confirmation.addTicket(ticket);
        }
        return confirmation;
    }
}

/**
 * Represents a ticket for a movie show.
 */
class Ticket {
    private Order order;
    private MovieShow movieShow;

public Ticket() {
    }
    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
    public MovieShow getMovieShow() { return movieShow; }
    public void setMovieShow(MovieShow movieShow) { this.movieShow = movieShow; }
}

/**
 * Represents a confirmation of an order.
 */
class Confirmation {
    private Order order;
    private String showInfo;
    private List<Ticket> tickets;

    public Confirmation() {
        this.tickets = new ArrayList<>();
    }

    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
    public String getShowInfo() { return showInfo; }
    public void setShowInfo(String showInfo) { this.showInfo = showInfo; }
    public List<Ticket> getTickets() { return tickets; }
    public void addTicket(Ticket ticket) { this.tickets.add(ticket); }

    /**
     * Gets a detailed confirmation message.
     * @return Confirmation details as a string
     */
    public String getDetails() {
        return "Order Confirmation:\n" +
               "Name: " + order.getName() + "\n" +
               "Email: " + order.getEmail() + "\n" +
               "Show Info: " + showInfo + "\n" +
               "Number of Tickets: " + order.getQuantity() + "\n" +
               "Reminder: " + (order.isReminder() ? "Yes" : "No");
    }
}

 class CinemaSystem {
public CinemaSystem() {
    }
    public static void main(String[] args) {
        // Example usage
        Film film = new Film("Sample Movie");
        MovieShow show = new MovieShow(1, film, "2023-12-31 18:00:00");
        film.addShow(show);

        Order order = new Order("John Doe", "john@example.com", 2, true, show);
        LocalDateTime current = LocalDateTime.parse("2023-12-31 17:45:00", 
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        
        if (order.processOrder(current)) {
            System.out.println("Order successful: " + order.getConfirmation().getDetails());
        } else {
            System.out.println("Order failed");
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:26:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
