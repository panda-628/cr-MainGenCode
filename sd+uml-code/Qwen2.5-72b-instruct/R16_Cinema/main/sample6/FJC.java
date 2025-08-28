import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

class Film {
    private String title;
    private List<MovieShow> shows;

    public Film(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    /**
     * Adds a new movie show if there is no date conflict.
     * 
     * @param newShow The new MovieShow to be added.
     * @return true if the show was added successfully, false if there is a date
     *         conflict.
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
     * Formula: (Σ ordered_tickets / Σ total_tickets) for shows where start_time ≤
     * current time.
     * 
     * @param currentDate The current date and time.
     * @return The attendance rate as a double. Returns 0 if no shows have started.
     */
    public double calculateAttendanceRate(Date currentDate) {
        int totalTickets = 0;
        int orderedTickets = 0;

        for (MovieShow show : shows) {
            if (show.getDate().compareTo(currentDate) <= 0) { // Show has started
                totalTickets += 30; // Assuming total tickets per show is 30
                orderedTickets += (30 - show.getTicketsLeft());
            }
        }

        return totalTickets == 0 ? 0.0 : (double) orderedTickets / totalTickets;
    }

    public List<MovieShow> getMovieShows() {
        return shows;
    }

    public String getTitle() {
        return title;
    }
}

class MovieShow {
    private Date date;
    private int ticketsLeft;
    private Film film;

    public MovieShow(Date date) {
        this.date = date;
        this.ticketsLeft = 30; // Assuming 30 tickets per show
    }

    /**
     * Calculates the remaining tickets after an order.
     * 
     * @param order The order to be processed.
     * @return The number of tickets left after the order.
     */
    public int calculateRemainingTickets(Order order) {
        return ticketsLeft - order.getNumberOfTickets();
    }

    public Date getDate() {
        return date;
    }

    public int getTicketsLeft() {
        return ticketsLeft;
    }

    public void setTicketsLeft(int ticketsLeft) {
        this.ticketsLeft = ticketsLeft;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }
}

class Order {
    private String name;
    private String email;
    private int numberOfTickets;
    private boolean needsReminder;
    private MovieShow show;
    private Confirmation confirmation;

    public Order(String name, String email, int numberOfTickets, boolean needsReminder, MovieShow show) {
        this.name = name;
        this.email = email;
        this.numberOfTickets = numberOfTickets;
        this.needsReminder = needsReminder;
        this.show = show;
    }

    /**
     * Checks if the order is feasible.
     * Conditions: Ticket quantity is a positive integer ≤ available tickets;
     * current date ≤ (movie show time - 15 minutes).
     * 
     * @param currentDate The current date and time.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(show.getDate());
        calendar.add(Calendar.MINUTE, -15);

        return numberOfTickets > 0 && numberOfTickets <= show.getTicketsLeft() &&
                currentDate.compareTo(calendar.getTime()) <= 0;
    }

    /**
     * Verifies if all required information in the order is valid.
     * 
     * @return true if all fields are valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() &&
                email != null && !email.isEmpty() &&
                numberOfTickets > 0;
    }

    /**
     * Processes the movie show order.
     * Steps: Verify order info, check feasibility, reserve tickets, generate
     * confirmation.
     * 
     * @param currentDate The current date and time.
     * @return true if the order is successful, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false; // Rollback due to invalid data or infeasibility
        }

        // Reserve tickets
        int remainingTickets = show.calculateRemainingTickets(this);
        if (remainingTickets < 0) {
            return false; // Insufficient tickets
        }
        show.setTicketsLeft(remainingTickets);

        // Generate confirmation
        confirmation = new Confirmation();
        List<Ticket> tickets = new ArrayList<>();
        for (int i = 0; i < numberOfTickets; i++) {
            tickets.add(new Ticket(show));
        }
        confirmation.setTickets(tickets);

        return true;
    }

    public MovieShow getMovieShow() {
        return show;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public Confirmation getConfirmation() {
        return confirmation;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public boolean isNeedsReminder() {
        return needsReminder;
    }
}

class Ticket {
    private MovieShow show;

    public Ticket(MovieShow show) {
        this.show = show;
    }

    public MovieShow getShow() {
        return show;
    }
}

class Confirmation {
    private List<Ticket> tickets;

    public Confirmation() {
        this.tickets = new ArrayList<>();
    }

    /**
     * Creates a confirmation with correct tickets.
     * 
     * @return A string summarizing the confirmation details.
     */
    public String createConfirmation() {
        StringBuilder sb = new StringBuilder("Confirmation Details:\n");
        for (Ticket ticket : tickets) {
            sb.append("- Ticket for show at ").append(ticket.getShow().getDate()).append("\n");
        }
        return sb.toString();
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 03:25:01
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
/*=== COMPILE LOG ===
2025-07-02 15:39:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
