import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Class representing a Film with associated movie shows.
 */
class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    public Film(String title) {
        this.title = title;
    }

    /**
     * Adds a movie show to the film if there are no date conflicts.
     * @param show The MovieShow to be added.
     * @return true if the show was added, false if there was a conflict.
     */
    public boolean addMovieShow(MovieShow show) {
        for (MovieShow existingShow : shows) {
            if (existingShow.getDate().equals(show.getDate())) {
                return false; // Conflict detected
            }
        }
        shows.add(show);
        return true;
    }

    /**
     * Gets the list of movie shows associated with this film.
     * @return List of MovieShow objects.
     */
    public List<MovieShow> getMovieShows() {
        return shows;
    }

    /**
     * Calculates the attendance rate based on ordered tickets.
     * @param currentDate The current date to compare with show times.
     * @return The attendance rate as a double.
     */
    public double calculateAttendanceRate(Date currentDate) {
        int totalTickets = 0;
        int orderedTickets = 0;

        for (MovieShow show : shows) {
            if (show.getDate().before(currentDate)) {
                totalTickets += show.getTotalTickets();
                orderedTickets += show.getTotalTickets() - show.getTicketsLeft();
            }
        }

        return totalTickets == 0 ? 0 : (double) orderedTickets / totalTickets;
    }
}

/**
 * Class representing a movie show with date and available tickets.
 */
class MovieShow {
    private Date date;
    private int ticketsLeft;
    private int totalTickets = 30; // Fixed number of tickets

    public MovieShow(Date date) {
        this.date = date;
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
     * Updates the number of tickets left after an order is placed.
     * @param orderQuantity The number of tickets to deduct.
     * @return Updated tickets left.
     */
    public int calculateRemainingTickets(int orderQuantity) {
        this.ticketsLeft -= orderQuantity;
        return this.ticketsLeft;
    }
}

/**
 * Class representing a ticket order by a user.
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
     * Processes the user's order if all checks pass.
     * @param currentDate Current date to validate the order.
     * @return true if order processed successfully, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (verifyOrderInfo() && checkOrderFeasible(currentDate)) {
            show.calculateRemainingTickets(numberOfTickets);
            confirmation = new Confirmation();
            confirmation.createConfirmation();
            return true;
        }
        return false;
    }

    /**
     * Checks if the order can be fulfilled.
     * @param currentDate Current date to check against the show time.
     * @return true if order is feasible, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        if (numberOfTickets <= 0 || numberOfTickets > show.getTicketsLeft()) {
            return false;
        }
        
        Date showTime = show.getDate();
        long timeDifference = (showTime.getTime() - currentDate.getTime()) / 1000 / 60; // in minutes
        return timeDifference > 15; // Must be more than 15 minutes before show
    }

    /**
     * Validates the order information.
     * @return true if all information is valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() &&
               email != null && email.contains("@") && !email.isEmpty() &&
               numberOfTickets > 0;
    }
}

/**
 * Class representing a Ticket for a movie show.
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
 * Class representing a confirmation of an order.
 */
class Confirmation {
    private List<Ticket> tickets = new ArrayList<>();

    /**
     * Creates a confirmation with the reserved tickets.
     * @return The created Confirmation object.
     */
    public Confirmation createConfirmation() {
        // Logic to create tickets and add to confirmation
        return this;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }
}
/*=== COMPILE LOG ===
2025-06-30 15:55:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
