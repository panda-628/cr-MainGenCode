import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a film with its associated movie shows.
 */
 class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    /**
     * Adds a new movie show to the film if there is no date conflict.
     * @param newShow The new movie show to add.
     * @return true if the show was added successfully, false if there was a date conflict.
     */
    public boolean addMovieShow(MovieShow newShow) {
        for (MovieShow show : shows) {
            if (show.getDate().equals(newShow.getDate())) {
                return false; // Date conflict
            }
        }
        shows.add(newShow);
        newShow.setFilm(this); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Calculates the attendance rate for the film.
     * Formula: (Σ ordered_tickets / Σ total_tickets) for shows where start_time ≤ current time.
     * @param currentDate The current date and time.
     * @return The attendance rate as a percentage (0.0 to 1.0).
     */
    public double calculateAttendanceRate(LocalDateTime currentDate) {
        int totalTickets = 0;
        int orderedTickets = 0;

        for (MovieShow show : shows) {
            if (!show.getDate().isAfter(currentDate)) { // Include only past or current shows
                int total = show.getTotalTickets();
                int remaining = show.getTicketsLeft();
                totalTickets += total;
                orderedTickets += (total - remaining);
            }
        }

        return totalTickets == 0 ? 0.0 : (double) orderedTickets / totalTickets;
    }

    // Getters and Setters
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
}

/**
 * Represents a specific showing of a film.
 */
 class MovieShow {
    private LocalDateTime date;
    private int ticketsLeft;
    private int totalTickets;
    private Film film;

    public MovieShow(LocalDateTime date, int totalTickets) {
        this.date = date;
        this.totalTickets = totalTickets;
        this.ticketsLeft = totalTickets;
    }

    /**
     * Calculates the remaining tickets after deducting those in an order.
     * @param order The order to process.
     * @return The number of remaining tickets after the order.
     */
    public int calculateRemainingTickets(Order order) {
        return ticketsLeft - order.getNumberOfTickets();
    }

    /**
     * Deducts tickets from the available pool for this show.
     * @param order The order to process.
     * @return true if tickets were successfully deducted, false otherwise.
     */
    public boolean reserveTickets(Order order) {
        int remaining = calculateRemainingTickets(order);
        if (remaining >= 0) {
            ticketsLeft = remaining;
            return true;
        }
        return false;
    }

    // Getters and Setters
    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public int getTicketsLeft() {
        return ticketsLeft;
    }

    public void setTicketsLeft(int ticketsLeft) {
        this.ticketsLeft = ticketsLeft;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public void setTotalTickets(int totalTickets) {
        this.totalTickets = totalTickets;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }
}

/**
 * Represents a user's order for movie tickets.
 */
 class Order {
    private String name;
    private String email;
    private int numberOfTickets;
    private boolean needsReminder;
    private MovieShow show;
    private Confirmation confirmation;

    /**
     * Checks if the order is feasible.
     * Criteria: Ticket quantity ≤ available tickets, and current date ≤ (movie show time - 15 minutes).
     * @param currentDate The current date and time.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasible(LocalDateTime currentDate) {
        if (numberOfTickets <= 0 || numberOfTickets > show.getTicketsLeft()) {
            return false; // Insufficient tickets
        }
        LocalDateTime deadline = show.getDate().minusMinutes(15);
        return !currentDate.isAfter(deadline);
    }

    /**
     * Verifies that all required order information is valid.
     * @return true if the order information is valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() &&
               email != null && email.contains("@") &&
               numberOfTickets > 0;
    }

    /**
     * Processes the order by validating, reserving tickets, and creating a confirmation.
     * @param currentDate The current date and time.
     * @return true if the order was successfully processed, false otherwise.
     */
    public boolean process(LocalDateTime currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false; // Validation failed
        }

        if (!show.reserveTickets(this)) {
            return false; // Ticket reservation failed
        }

        confirmation = new Confirmation();
        confirmation.createConfirmation(this);
        return true;
    }

    // Getters and Setters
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

    public boolean isNeedsReminder() {
        return needsReminder;
    }

    public void setNeedsReminder(boolean needsReminder) {
        this.needsReminder = needsReminder;
    }

    public MovieShow getShow() {
        return show;
    }

    public void setShow(MovieShow show) {
        this.show = show;
    }

    public Confirmation getConfirmation() {
        return confirmation;
    }

    public void setConfirmation(Confirmation confirmation) {
        this.confirmation = confirmation;
    }
}

/**
 * Represents a confirmation for a successful order.
 */
 class Confirmation {
    private List<Ticket> tickets = new ArrayList<>();

    /**
     * Creates a confirmation with individual tickets for the order.
     * @param order The order for which the confirmation is created.
     */
    public void createConfirmation(Order order) {
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            Ticket ticket = new Ticket(order.getShow());
            tickets.add(ticket);
        }
    }

    // Getters and Setters
    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }
}

/**
 * Represents an individual ticket for a movie show.
 */
 class Ticket {
    private MovieShow show;

    public Ticket(MovieShow show) {
        this.show = show;
    }

    // Getters and Setters
    public MovieShow getShow() {
        return show;
    }

    public void setShow(MovieShow show) {
        this.show = show;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:40:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
