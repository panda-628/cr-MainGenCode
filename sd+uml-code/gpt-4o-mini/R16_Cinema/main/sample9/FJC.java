import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class Film {
    private String title;
    private List<MovieShow> shows;

    public Film(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    /**
     * Adds a movie show to the film after checking for date conflicts.
     * @param show The MovieShow to be added.
     * @return True if the show was added successfully, false if there is a conflict.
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
     * Returns a list of movie shows for the film.
     * @return A list of MovieShow objects.
     */
    public List<MovieShow> getMovieShows() {
        return shows;
    }

    /**
     * Calculates the attendance rate for the film.
     * @param currentDate The current date for the calculation.
     * @return The attendance rate as a double.
     */
    public double calculateAttendanceRate(Date currentDate) {
        int totalTickets = 0;
        int orderedTickets = 0;

        for (MovieShow show : shows) {
            if (!show.getDate().after(currentDate)) {
                totalTickets += show.getTotalTickets();
                orderedTickets += show.getTotalTickets() - show.getTicketsLeft();
            }
        }
        return totalTickets == 0 ? 0 : (double) orderedTickets / totalTickets;
    }
}

class MovieShow {
    private Date date;
    private int totalTickets;
    private int ticketsLeft;

    public MovieShow(Date date, int totalTickets) {
        this.date = date;
        this.totalTickets = totalTickets;
        this.ticketsLeft = totalTickets;
    }

    public Date getDate() {
        return date;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public int getTicketsLeft() {
        return ticketsLeft;
    }

    /**
     * Calculates remaining tickets after an order is processed.
     * @param order The order for which tickets are being calculated.
     * @return The number of remaining tickets.
     */
    public int calculateRemainingTickets(Order order) {
        int requestedTickets = order.getNumberOfTickets();
        if (requestedTickets <= ticketsLeft) {
            ticketsLeft -= requestedTickets;
            return ticketsLeft;
        }
        return -1; // Not enough tickets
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
     * Processes the order to reserve tickets.
     * @param currentDate The current date and time.
     * @return True if the order was processed successfully, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false;
        }
        int remainingTickets = show.calculateRemainingTickets(this);
        if (remainingTickets == -1) {
            return false; // Not enough tickets available
        }
        this.confirmation = new Confirmation(this);
        return true;
    }

    /**
     * Checks if the order can be fulfilled based on various criteria.
     * @param currentDate The current date and time.
     * @return True if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        // Ensure the order is not in the past and tickets quantity is valid
        return numberOfTickets > 0 && numberOfTickets <= show.getTicketsLeft() 
                && !currentDate.after(new Date(show.getDate().getTime() - 15 * 60 * 1000));
    }

    /**
     * Verifies the order information provided by the user.
     * @return True if order information is valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() && email != null && !email.isEmpty() && numberOfTickets > 0;
    }
}

class Ticket {
    private MovieShow show;

    public Ticket(MovieShow show) {
        this.show = show;
    }
}

class Confirmation {
    private List<Ticket> tickets;

    public Confirmation(Order order) {
        tickets = new ArrayList<>();
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            tickets.add(new Ticket(order.getMovieShow()));
        }
    }

    /**
     * Creates a confirmation for the tickets ordered.
     * @return The current Confirmation object.
     */
    public Confirmation createConfirmation() {
        return this;
    }
}
/*=== COMPILE LOG ===
2025-06-30 15:39:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
