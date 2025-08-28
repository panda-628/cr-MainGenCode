import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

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
     * Adds a new movie show to this film after checking for scheduling conflicts.
     * @param newShow The show to be added.
     * @return true if the show was added successfully, false if there's a conflict.
     */
    public boolean addShow(MovieShow newShow) {
        if (hasConflict(newShow)) {
            return false;
        }
        shows.add(newShow);
        newShow.setFilm(this);
        return true;
    }

    private boolean hasConflict(MovieShow newShow) {
        for (MovieShow existing : shows) {
            if (existing.overlapsWith(newShow)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Calculates the attendance rate for this film based on shows that have started by the current time.
     * @param currentTime The current date and time.
     * @return The attendance rate as a double (0.0 to 1.0), or 0.0 if no shows are eligible.
     */
    public double calculateAttendanceRate(LocalDateTime currentTime) {
        int totalOrderedTickets = 0;
        int totalPossibleTickets = 0;
        final int MAX_TICKETS_PER_SHOW = 30;

        for (MovieShow show : shows) {
            if (show.getStartTime().isAfter(currentTime)) {
                continue;
            }
            totalOrderedTickets += (MAX_TICKETS_PER_SHOW - show.getAvailableTickets());
            totalPossibleTickets += MAX_TICKETS_PER_SHOW;
        }

        return totalPossibleTickets == 0 ? 0.0 : (double) totalOrderedTickets / totalPossibleTickets;
    }
}

 class MovieShow {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    private Film film;
    private LocalDateTime startTime;
    private int durationMinutes;
    private int availableTickets = 30;
    private List<Order> orders = new ArrayList<>();

public MovieShow() {
    }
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

    /**
     * Sets the start time from a formatted string.
     * @param dateTimeString The date-time string in "yyyy-MM-dd HH:mm:ss" format.
     */
    public void setStartTime(String dateTimeString) {
        this.startTime = LocalDateTime.parse(dateTimeString, FORMATTER);
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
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
     * Checks if an order can be placed for the given ticket quantity at the current time.
     * @param ticketQuantity Number of tickets requested.
     * @param currentTime Current date and time.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasibility(int ticketQuantity, LocalDateTime currentTime) {
        if (ticketQuantity <= 0 || ticketQuantity > availableTickets) {
            return false;
        }
        LocalDateTime lastOrderTime = startTime.minusMinutes(15);
        return !currentTime.isAfter(lastOrderTime);
    }

    /**
     * Processes an order after validation and feasibility checks.
     * @param order The order to process.
     * @param currentTime Current date and time.
     * @return true if the order was processed successfully, false otherwise.
     */
    public boolean processOrder(Order order, LocalDateTime currentTime) {
        if (!order.isValid() || !checkOrderFeasibility(order.getNumberOfTickets(), currentTime)) {
            return false;
        }
        availableTickets -= order.getNumberOfTickets();
        orders.add(order);
        order.setMovieShow(this);
        order.setConfirmation(new Confirmation(order));
        return true;
    }

    /**
     * Checks if this show overlaps with another show.
     * @param other The other show to check against.
     * @return true if there is an overlap, false otherwise.
     */
    public boolean overlapsWith(MovieShow other) {
        LocalDateTime thisEnd = startTime.plusMinutes(durationMinutes);
        LocalDateTime otherEnd = other.startTime.plusMinutes(other.durationMinutes);
        return startTime.isBefore(otherEnd) && thisEnd.isAfter(other.startTime);
    }

    public void addOrder(Order order) {
        orders.add(order);
        order.setMovieShow(this);
    }
}

 class Order {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@]+@[^@]+\\.[^@]+$");
    
    private String name;
    private String email;
    private int numberOfTickets;
    private boolean wantsReminder;
    private MovieShow movieShow;
    private Confirmation confirmation;

public Order() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public boolean wantsReminder() {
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

    /**
     * Validates order details.
     * @return true if all required fields are valid, false otherwise.
     */
    public boolean isValid() {
        return name != null && !name.trim().isEmpty() &&
               email != null && EMAIL_PATTERN.matcher(email).matches() &&
               numberOfTickets > 0 &&
               movieShow != null;
    }
}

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
     * Generates a confirmation message summarizing the order details.
     * @return Formatted confirmation message.
     */
    public String generateMessage() {
        MovieShow show = order.getMovieShow();
        return String.format(
            "Confirmation Details:%n" +
            "Film: %s%n" +
            "Show Time: %s%n" +
            "Customer: %s%n" +
            "Email: %s%n" +
            "Tickets: %d%n" +
            "%s",
            show.getFilm().getTitle(),
            show.getStartTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
            order.getName(),
            order.getEmail(),
            order.getNumberOfTickets(),
            order.wantsReminder() ? "Reminder email will be sent." : ""
        );
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:10:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
