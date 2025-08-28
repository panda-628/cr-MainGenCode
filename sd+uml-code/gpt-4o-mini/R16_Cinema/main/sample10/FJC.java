import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a film with associated movie shows.
 */
class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    public Film(String title) {
        this.title = title;
    }

    /**
     * Adds a new movie show to the film.
     * @param show The movie show to be added.
     * @return true if the show is added successfully; false if there is a conflict.
     */
    public boolean addMovieShow(MovieShow show) {
        for (MovieShow existingShow : shows) {
            if (existingShow.getDate().equals(show.getDate())) {
                return false; // Conflict with existing shows
            }
        }
        shows.add(show);
        show.setFilm(this); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Retrieves all movie shows associated with this film.
     * @return A list of movie shows.
     */
    public List<MovieShow> getMovieShows() {
        return shows;
    }

    /**
     * Calculates the attendance rate for the film.
     * @param currentDate The current date to check against the shows.
     * @return The attendance rate as a double.
     */
    public double calculateAttendanceRate(Date currentDate) {
        double totalTickets = 0;
        double orderedTickets = 0;

        for (MovieShow show : shows) {
            if (show.getDate().before(currentDate)) {
                totalTickets += show.getTotalTickets();
                orderedTickets += show.getOrderedTickets();
            }
        }
        return totalTickets == 0 ? 0 : orderedTickets / totalTickets;
    }
}

/**
 * Represents a movie show with a specific date and ticket availability.
 */
class MovieShow {
    private Date date;
    private int ticketsLeft;
    private Film film;

    public MovieShow(Date date, int tickets) {
        this.date = date;
        this.ticketsLeft = tickets;
    }

    public Date getDate() {
        return date;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    public int getTotalTickets() {
        return this.ticketsLeft + 30; // Assuming 30 is the total capacity
    }

    public int getOrderedTickets() {
        return 30 - ticketsLeft; // Number of tickets already ordered
    }

    /**
     * Updates the tickets left based on the order.
     * @param numberOfTickets The number of tickets to be deducted.
     * @return The remaining tickets after the order.
     */
    public int calculateRemainingTickets(int numberOfTickets) {
        if (numberOfTickets <= ticketsLeft) {
            ticketsLeft -= numberOfTickets;
            return ticketsLeft;
        }
        return -1; // Indicate error
    }
}

/**
 * Represents an order placed by a user for movie tickets.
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
     * Processes the order by checking feasibility and reserving tickets.
     * @param currentDate The current date for validation.
     * @return true if the order was successfully processed; false otherwise.
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false;
        }

        // Reserve tickets
        int remaining = show.calculateRemainingTickets(numberOfTickets);
        if (remaining >= 0) {
            confirmation = new Confirmation();
            confirmation.createConfirmation(this);
            return true;
        }
        return false;
    }

    /**
     * Checks if the order can be fulfilled.
     * @param currentDate The current date for validation.
     * @return true if the order can be fulfilled; false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        return numberOfTickets > 0 && numberOfTickets <= show.getTotalTickets() && 
               currentDate.before(new Date(show.getDate().getTime() - 15 * 60 * 1000));
    }

    /**
     * Verifies the order information for completeness.
     * @return true if the order info is valid; false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() && email != null && !email.isEmpty() &&
               numberOfTickets > 0;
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

    // Additional ticket details can be added here
}

/**
 * Represents a confirmation for an order containing ticket details.
 */
class Confirmation {
    private List<Ticket> tickets = new ArrayList<>();

    /**
     * Creates a confirmation containing the tickets for an order.
     * @param order The order for which the confirmation is created.
     */
    public void createConfirmation(Order order) {
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            tickets.add(new Ticket(order.getMovieShow()));
        }
        // Additional confirmation logic can be added here
    }
}
/*=== COMPILE LOG ===
2025-06-30 15:48:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
