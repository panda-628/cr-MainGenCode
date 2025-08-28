import java.util.*;

class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    /**
     * Adds a new movie show to the film.
     * @param show The movie show to add.
     * @return true if the show is added successfully, false otherwise.
     */
    public boolean addMovieShow(MovieShow show) {
        if (show == null) {
            return false;
        }
        shows.add(show);
        return true;
    }

    /**
     * Retrieves the list of movie shows.
     * @return List of movie shows.
     */
    public List<MovieShow> getMovieShows() {
        return shows;
    }

    /**
     * Calculates the attendance rate for the film based on the current date.
     * @param currentDate The current date.
     * @return The attendance rate.
     */
    public double calculateAttendanceRate(Date currentDate) {
        double orderedTickets = 0;
        double totalTickets = 0;

        for (MovieShow show : shows) {
            if (show.getDate().before(currentDate)) {
                orderedTickets += show.calculateRemainingTickets(null);
                totalTickets += show.getTicketsLeft();
            }
        }

        if (totalTickets == 0) {
            return 0;
        }

        return orderedTickets / totalTickets;
    }
}

class MovieShow {
    private Date date;
    private int ticketsLeft = 30;

    /**
     * Calculates the remaining tickets after processing an order.
     * @param order The order to process (can be null if not processing an order).
     * @return The remaining tickets.
     */
    public int calculateRemainingTickets(Order order) {
        if (order != null) {
            ticketsLeft -= order.getNumberOfTickets();
        }
        return ticketsLeft;
    }

    /**
     * Retrieves the date of the movie show.
     * @return The date of the movie show.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Sets the date of the movie show.
     * @param date The date of the movie show.
     */
    public void setDate(Date date) {
        this.date = date;
    }

    /**
     * Retrieves the number of tickets left.
     * @return The number of tickets left.
     */
    public int getTicketsLeft() {
        return ticketsLeft;
    }

    /**
     * Sets the number of tickets left.
     * @param ticketsLeft The number of tickets left.
     */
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
     * Retrieves the movie show associated with the order.
     * @return The movie show.
     */
    public MovieShow getMovieShow() {
        return show;
    }

    /**
     * Sets the movie show associated with the order.
     * @param show The movie show.
     */
    public void setMovieShow(MovieShow show) {
        this.show = show;
    }

    /**
     * Retrieves the number of tickets ordered.
     * @return The number of tickets.
     */
    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    /**
     * Sets the number of tickets ordered.
     * @param numberOfTickets The number of tickets.
     */
    public void setNumberOfTickets(int numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }

    /**
     * Retrieves the confirmation associated with the order.
     * @return The confirmation.
     */
    public Confirmation getConfirmation() {
        return confirmation;
    }

    /**
     * Processes the order, verifying information and reserving tickets.
     * @param currentDate The current date.
     * @return true if the order is processed successfully, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false;
        }

        Confirmation confirmation = new Confirmation();
        for (int i = 0; i < numberOfTickets; i++) {
            Ticket ticket = new Ticket();
            ticket.setShow(show);
            confirmation.getTickets().add(ticket);
        }

        this.confirmation = confirmation;
        return true;
    }

    /**
     * Checks if the order is feasible based on the current date and ticket availability.
     * @param currentDate The current date.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        if (numberOfTickets <= 0 || numberOfTickets > show.getTicketsLeft()) {
            return false;
        }
        if (currentDate.after(show.getDate()) || currentDate.equals(show.getDate())) {
            return false;
        }
        return true;
    }

    /**
     * Verifies if the order information is valid.
     * @return true if the order information is valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() && email != null && !email.isEmpty();
    }
}

class Ticket {
    private MovieShow show;

    /**
     * Retrieves the movie show associated with the ticket.
     * @return The movie show.
     */
    public MovieShow getShow() {
        return show;
    }

    /**
     * Sets the movie show associated with the ticket.
     * @param show The movie show.
     */
    public void setShow(MovieShow show) {
        this.show = show;
    }
}

class Confirmation {
    private List<Ticket> tickets = new ArrayList<>();

    /**
     * Creates a confirmation with the booked tickets.
     * @return The confirmation.
     */
    public Confirmation createConfirmation() {
        return this;
    }

    /**
     * Retrieves the list of tickets in the confirmation.
     * @return The list of tickets.
     */
    public List<Ticket> getTickets() {
        return tickets;
    }
}
/*=== COMPILE LOG ===
2025-06-29 13:59:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
