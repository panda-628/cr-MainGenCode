import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;

/**
 * Represents a film with multiple shows.
 */
 class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

public Film() {
    }
    public Film(String title) {
        this.title = title;
    }

    // Getters and setters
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
     * 
     * @param newShow The new movie show to be added
     * @return true if the show was added successfully, false if there's a conflict
     */
    public boolean addMovieShow(MovieShow newShow) {
        for (MovieShow existingShow : shows) {
            LocalDateTime newStart = newShow.getStartTime();
            LocalDateTime newEnd = newStart.plusMinutes(newShow.getDurationInMinutes());
            LocalDateTime existingStart = existingShow.getStartTime();
            LocalDateTime existingEnd = existingStart.plusMinutes(existingShow.getDurationInMinutes());
            
            if (newStart.isBefore(existingEnd) && newEnd.isAfter(existingStart)) {
                return false; // Conflict detected
            }
        }
        shows.add(newShow);
        newShow.setFilm(this);
        return true;
    }

    /**
     * Calculates the attendance rate for this film based on completed shows.
     * 
     * @param currentTime The current time to determine completed shows
     * @return Attendance rate as a decimal (0.0 - 1.0)
     */
    public double calculateAttendanceRate(LocalDateTime currentTime) {
        int totalOrderedTickets = 0;
        int totalPossibleTickets = 0;

        for (MovieShow show : shows) {
            if (!show.getStartTime().isAfter(currentTime)) { // Show has started or completed
                totalOrderedTickets += show.getTotalTickets() - show.getAvailableTickets();
                totalPossibleTickets += show.getTotalTickets();
            }
        }

        return totalPossibleTickets > 0 ? (double) totalOrderedTickets / totalPossibleTickets : 0.0;
    }
}

/**
 * Represents a movie show with time, duration, and ticket information.
 */
 class MovieShow {
    private Film film;
    private LocalDateTime startTime;
    private int durationInMinutes;
    private int totalTickets;
    private int availableTickets;
    private List<Order> orders = new ArrayList<>();
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

public MovieShow() {
    }
    public MovieShow(LocalDateTime startTime, int durationInMinutes, int totalTickets) {
        this.startTime = startTime;
        this.durationInMinutes = durationInMinutes;
        this.totalTickets = totalTickets;
        this.availableTickets = totalTickets;
    }

    // Getters and setters
    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }

    public void setDurationInMinutes(int durationInMinutes) {
        this.durationInMinutes = durationInMinutes;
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

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    /**
     * Checks if an order can be fulfilled based on ticket availability and timing.
     * 
     * @param requestedTickets Number of tickets requested
     * @param currentTime Current time for validation
     * @return true if order is feasible, false otherwise
     */
    public boolean isOrderFeasible(int requestedTickets, LocalDateTime currentTime) {
        return requestedTickets > 0 && 
               requestedTickets <= availableTickets && 
               !currentTime.isAfter(startTime.minusMinutes(15));
    }

    /**
     * Reserves tickets for an order if feasible.
     * 
     * @param requestedTickets Number of tickets to reserve
     * @return true if reservation was successful, false otherwise
     */
    public boolean reserveTickets(int requestedTickets) {
        if (requestedTickets <= availableTickets && requestedTickets > 0) {
            availableTickets -= requestedTickets;
            return true;
        }
        return false;
    }

    /**
     * Adds an order to this show and maintains bidirectional relationship.
     * 
     * @param order The order to add
     */
    public void addOrder(Order order) {
        if (!orders.contains(order)) {
            orders.add(order);
            order.setMovieShow(this);
        }
    }

    /**
     * Removes an order from this show and maintains bidirectional relationship.
     * 
     * @param order The order to remove
     */
    public void removeOrder(Order order) {
        if (orders.remove(order)) {
            order.setMovieShow(null);
        }
    }
}

/**
 * Represents a ticket order made by a customer.
 */
 class Order {
    private String id;
    private String customerName;
    private String customerEmail;
    private int numberOfTickets;
    private boolean wantsReminder;
    private MovieShow movieShow;
    private List<Ticket> tickets = new ArrayList<>();
    private Confirmation confirmation;
    private static final Pattern EMAIL_REGEX = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    public Order() {
        this.id = UUID.randomUUID().toString();
    }

    // Getters and setters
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
            this.movieShow.removeOrder(this);
        }
        this.movieShow = movieShow;
        if (movieShow != null && !movieShow.getOrders().contains(this)) {
            movieShow.addOrder(this);
        }
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }

    public Confirmation getConfirmation() {
        return confirmation;
    }

    public void setConfirmation(Confirmation confirmation) {
        this.confirmation = confirmation;
    }

    /**
     * Processes the movie ticket order with validation and ticket generation.
     * 
     * @param currentTime Current time for order validation
     * @return true if order was processed successfully, false otherwise
     */
    public boolean processOrder(LocalDateTime currentTime) {
        // Validate order information
        if (!isValidOrderInfo()) {
            return false;
        }

        // Check order feasibility
        if (movieShow == null || !movieShow.isOrderFeasible(numberOfTickets, currentTime)) {
            return false;
        }

        // Attempt to reserve tickets
        if (!movieShow.reserveTickets(numberOfTickets)) {
            return false;
        }

        try {
            generateTickets();
            confirmation = new Confirmation(this);
            return true;
        } catch (Exception e) {
            // Rollback reservation on failure
            movieShow.setAvailableTickets(movieShow.getAvailableTickets() + numberOfTickets);
            return false;
        }
    }

    /**
     * Validates order information completeness and format.
     * 
     * @return true if order info is valid, false otherwise
     */
    private boolean isValidOrderInfo() {
        return customerName != null && !customerName.trim().isEmpty() &&
               customerEmail != null && EMAIL_REGEX.matcher(customerEmail).matches() &&
               numberOfTickets > 0;
    }

    /**
     * Generates individual ticket instances for this order.
     */
    private void generateTickets() {
        tickets = new ArrayList<>();
        for (int i = 0; i < numberOfTickets; i++) {
            Ticket ticket = new Ticket();
            ticket.setOrder(this);
            tickets.add(ticket);
        }
    }
}

/**
 * Represents an individual movie ticket.
 */
 class Ticket {
    private String id;
    private Order order;

    public Ticket() {
        this.id = UUID.randomUUID().toString();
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
 * Represents a booking confirmation with order details.
 */
 class Confirmation {
    private Order order;
    private String confirmationCode;

public Confirmation() {
        this.confirmationCode = UUID.randomUUID().toString();
    }
    public Confirmation(Order order) {
        this.order = order;
        this.confirmationCode = UUID.randomUUID().toString();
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

    /**
     * Generates a summary of the booking confirmation.
     * 
     * @return Formatted confirmation details
     */
    public String generateConfirmationDetails() {
        MovieShow show = order.getMovieShow();
        return "Confirmation Code: " + confirmationCode + "\n" +
               "Film: " + show.getFilm().getTitle() + "\n" +
               "Show Time: " + show.getStartTime().format(MovieShow.formatter) + "\n" +
               "Customer: " + order.getCustomerName() + "\n" +
               "Email: " + order.getCustomerEmail() + "\n" +
               "Tickets: " + order.getNumberOfTickets() + "\n" +
               "Reminder: " + (order.isWantsReminder() ? "Yes" : "No");
    }
}
/*=== COMPILE LOG ===
2025-07-01 18:52:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R16_Cinema_sample4\src\FJC.java:411: 错误: formatter 在 MovieShow 中是 private 访问控制
               "Show Time: " + show.getStartTime().format(MovieShow.formatter) + "\n" +
                                                                   ^
1 个错误
=== END COMPILE LOG ===*/
