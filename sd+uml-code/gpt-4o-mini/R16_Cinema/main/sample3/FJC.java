import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a film that has multiple movie shows.
 */
class Film {
    private String title;
    private List<MovieShow> shows;

    public Film(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    /**
     * Adds a movie show to the film if there are no date conflicts.
     * @param show The movie show to be added.
     * @return true if the movie show was added successfully, false if there was a conflict.
     */
    public boolean addMovieShow(MovieShow show) {
        for (MovieShow existingShow : shows) {
            if (existingShow.getDate().equals(show.getDate())) {
                return false; // Conflict exists
            }
        }
        shows.add(show);
        return true;
    }

    /**
     * Gets the list of movie shows for this film.
     * @return A list of movie shows.
     */
    public List<MovieShow> getMovieShows() {
        return shows;
    }

    /**
     * Calculates the attendance rate for the film based on ordered tickets.
     * @param currentDate The current date to evaluate attendance.
     * @return The attendance rate as a double.
     */
    public double calculateAttendanceRate(Date currentDate) {
        double totalTickets = 0;
        double orderedTickets = 0;

        for (MovieShow show : shows) {
            if (show.getDate().before(currentDate)) {
                totalTickets += show.getTicketsLeft(); // Assuming ticketsLeft is total - ordered
                orderedTickets += (show.getTotalTickets() - show.getTicketsLeft());
            }
        }
        return totalTickets == 0 ? 0 : orderedTickets / totalTickets;
    }
}

/**
 * Represents a movie show with a specific date and available tickets.
 */
class MovieShow {
    private Date date;
    private int ticketsLeft;
    private int totalTickets;

    public MovieShow(Date date, int totalTickets) {
        this.date = date;
        this.totalTickets = totalTickets;
        this.ticketsLeft = totalTickets;
    }

    public Date getDate() {
        return date;
    }

    public int getTicketsLeft() {
        return ticketsLeft;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    /**
     * Calculates the remaining tickets after an order.
     * @param order The order to process.
     * @return The remaining tickets after the order.
     */
    public int calculateRemainingTickets(Order order) {
        if (order.getNumberOfTickets() <= ticketsLeft) {
            ticketsLeft -= order.getNumberOfTickets();
            return ticketsLeft;
        }
        return ticketsLeft; // No change if order can't be fulfilled
    }
}

/**
 * Represents an order made by a user for movie tickets.
 */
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

    public MovieShow getMovieShow() {
        return show;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public Confirmation getConfirmation() {
        return confirmation;
    }

    /**
     * Processes the order by verifying information and checking feasibility.
     * @param currentDate The current date to validate against.
     * @return true if the order was processed successfully, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (verifyOrderInfo() && checkOrderFeasible(currentDate)) {
            show.calculateRemainingTickets(this);
            confirmation = new Confirmation();
            confirmation.createConfirmation(this);
            return true;
        }
        return false;
    }

    /**
     * Checks if the order can be fulfilled based on ticket availability and timing.
     * @param currentDate The current date to evaluate against the show time.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        return numberOfTickets > 0 && numberOfTickets <= show.getTicketsLeft() && 
               currentDate.before(new Date(show.getDate().getTime() - 15 * 60 * 1000));
    }

    /**
     * Verifies if the order information is valid.
     * @return true if all required information is valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() && email != null && email.contains("@") && numberOfTickets > 0;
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

    public MovieShow getShow() {
        return show;
    }
}

/**
 * Represents the confirmation of an order which includes ticket details.
 */
class Confirmation {
    private List<Ticket> tickets;

    public Confirmation() {
        this.tickets = new ArrayList<>();
    }

    /**
     * Creates a confirmation for the given order.
     * @param order The order for which the confirmation is created.
     */
    public void createConfirmation(Order order) {
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            tickets.add(new Ticket(order.getMovieShow()));
        }
        // Here you would also typically generate a confirmation message or receipt
    }
}
/*=== COMPILE LOG ===
2025-06-30 15:58:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
