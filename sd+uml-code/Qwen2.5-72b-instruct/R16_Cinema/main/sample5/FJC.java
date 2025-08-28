import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    /**
     * Adds a new MovieShow to the Film's list of shows.
     * @param show The MovieShow to be added.
     * @return true if the show was successfully added, false if there is a date conflict.
     */
    public boolean addMovieShow(MovieShow show) {
        for (MovieShow existingShow : shows) {
            if (existingShow.getDate().equals(show.getDate())) {
                return false; // Date conflict
            }
        }
        shows.add(show);
        return true;
    }

    /**
     * Calculates the attendance rate for the film.
     * Formula: (Σ ordered_tickets / Σ total_tickets) for shows where start_time ≤ current time.
     * @param currentDate The current date and time.
     * @return The attendance rate as a double. Returns 0 if no shows have started.
     */
    public double calculateAttendanceRate(Date currentDate) {
        int totalTickets = 0;
        int orderedTickets = 0;

        for (MovieShow show : shows) {
            if (show.getDate().before(currentDate) || show.getDate().equals(currentDate)) {
                totalTickets += show.getTotalTickets();
                orderedTickets += show.getOrderedTickets();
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

class MovieShow {
    private Date date;
    private int ticketsLeft;
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public MovieShow(String dateStr, int totalTickets) throws ParseException {
        this.date = DATE_FORMAT.parse(dateStr);
        this.ticketsLeft = totalTickets;
    }

    /**
     * Calculates the remaining tickets after an order.
     * @param order The order requesting tickets.
     * @return The number of tickets left after the order.
     */
    public int calculateRemainingTickets(Order order) {
        return ticketsLeft - order.getNumberOfTickets();
    }

    /**
     * Deducts tickets from the available pool.
     * @param numberOfTickets The number of tickets to deduct.
     */
    public void deductTickets(int numberOfTickets) {
        this.ticketsLeft -= numberOfTickets;
    }

    /**
     * Gets the total number of tickets for the show.
     * @return The total number of tickets.
     */
    public int getTotalTickets() {
        return ticketsLeft + getOrderedTickets();
    }

    /**
     * Gets the number of ordered tickets for the show.
     * @return The number of ordered tickets.
     */
    public int getOrderedTickets() {
        return getTotalTickets() - ticketsLeft;
    }

    // Getters and Setters
    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public int getTicketsLeft() {
        return ticketsLeft;
    }

    public void setTicketsLeft(int ticketsLeft) {
        this.ticketsLeft = ticketsLeft;
    }
}

class Order {
    private String name;
    private String email;
    private int numberOfTickets;
    private boolean needsReminder;
    private MovieShow show;
    private Confirmation confirmation;

    /**
     * Checks if the order is feasible.
     * Conditions: Ticket quantity ≤ available tickets, and current date ≤ (movie show time - 15 minutes).
     * @param currentDate The current date and time.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        if (numberOfTickets <= 0 || numberOfTickets > show.getTicketsLeft()) {
            return false; // Invalid ticket quantity
        }

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(show.getDate());
        calendar.add(Calendar.MINUTE, -15); // Subtract 15 minutes

        return currentDate.before(calendar.getTime());
    }

    /**
     * Verifies the order information.
     * @return true if all required fields are valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() &&
               email != null && email.contains("@") &&
               numberOfTickets > 0;
    }

    /**
     * Processes the order by verifying information, checking feasibility, reserving tickets, and creating a confirmation.
     * @param currentDate The current date and time.
     * @return true if the order was successfully processed, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false; // Rollback changes
        }

        show.deductTickets(numberOfTickets);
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

class Confirmation {
    private List<Ticket> tickets = new ArrayList<>();

    /**
     * Creates a confirmation for the order.
     * @param order The order being confirmed.
     */
    public void createConfirmation(Order order) {
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            Ticket ticket = new Ticket(order.getShow());
            tickets.add(ticket);
        }
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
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

    public void setShow(MovieShow show) {
        this.show = show;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:39:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
