import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a film that can have multiple movie shows.
 */
class Film {
    private String title;
    private List<MovieShow> shows;

    public Film(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    /**
     * Adds a new movie show to the film if there is no date conflict.
     * @param show The movie show to add.
     * @return true if the show was added successfully, false if there was a conflict.
     */
    public boolean addMovieShow(MovieShow show) {
        for (MovieShow existingShow : shows) {
            if (existingShow.getDate().equals(show.getDate())) {
                return false; // Conflict found
            }
        }
        shows.add(show);
        return true;
    }

    /**
     * Retrieves the list of movie shows for this film.
     * @return A list of movie shows.
     */
    public List<MovieShow> getMovieShows() {
        return shows;
    }

    /**
     * Calculates the attendance rate for the film based on ordered tickets.
     * @param currentDate The current date to evaluate the attendance rate.
     * @return The attendance rate as a double.
     */
    public double calculateAttendanceRate(Date currentDate) {
        int totalOrdered = 0;
        int totalTickets = 0;

        for (MovieShow show : shows) {
            if (show.getDate().before(currentDate)) {
                totalOrdered += show.getOrderedTickets();
                totalTickets += show.getTotalTickets();
            }
        }

        return totalTickets == 0 ? 0 : (double) totalOrdered / totalTickets;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

/**
 * Represents a movie show with a specific date and available tickets.
 */
class MovieShow {
    private Date date;
    private int ticketsLeft;
    private int totalTickets;
    private List<Order> orders;

    public MovieShow(Date date, int totalTickets) {
        this.date = date;
        this.ticketsLeft = totalTickets;
        this.totalTickets = totalTickets;
        this.orders = new ArrayList<>();
    }

    /**
     * Calculates the remaining tickets after orders are processed.
     * @return The remaining tickets count.
     */
    public int calculateRemainingTickets(Order order) {
        if (order.getNumberOfTickets() <= ticketsLeft) {
            ticketsLeft -= order.getNumberOfTickets();
            orders.add(order);
            return ticketsLeft;
        }
        return -1; // Not enough tickets
    }

    // Getters and Setters
    public Date getDate() {
        return date;
    }

    public int getTicketsLeft() {
        return ticketsLeft;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public int getOrderedTickets() {
        return totalTickets - ticketsLeft;
    }
}

/**
 * Represents a ticket order from a user for a specific movie show.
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

    /**
     * Processes the order by verifying information and checking feasibility.
     * @param currentDate The current date for validation.
     * @return true if the order is processed successfully, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (verifyOrderInfo() && checkOrderFeasible(currentDate)) {
            int remainingTickets = show.calculateRemainingTickets(this);
            if (remainingTickets >= 0) {
                confirmation = new Confirmation();
                confirmation.createConfirmation(this);
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if the order can be fulfilled based on ticket availability and time constraints.
     * @param currentDate The current date to check against.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        long timeDifference = show.getDate().getTime() - currentDate.getTime();
        return numberOfTickets > 0 && numberOfTickets <= show.getTicketsLeft() && timeDifference > 15 * 60 * 1000;
    }

    /**
     * Verifies that all order information is valid.
     * @return true if all information is valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() && email != null && !email.isEmpty() && numberOfTickets > 0;
    }

    // Getters and Setters
    public MovieShow getMovieShow() {
        return show;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public Confirmation getConfirmation() {
        return confirmation;
    }
}

/**
 * Represents a ticket for a movie show.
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
}

/**
 * Represents a confirmation of a ticket order.
 */
class Confirmation {
    private List<Ticket> tickets;

    public Confirmation() {
        this.tickets = new ArrayList<>();
    }

    /**
     * Creates a confirmation with the ordered tickets.
     * @param order The order for which the confirmation is created.
     */
    public void createConfirmation(Order order) {
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            tickets.add(new Ticket(order.getMovieShow()));
        }
    }

    // Getters and Setters
    public List<Ticket> getTickets() {
        return tickets;
    }
}
/*=== COMPILE LOG ===
2025-06-30 15:53:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
