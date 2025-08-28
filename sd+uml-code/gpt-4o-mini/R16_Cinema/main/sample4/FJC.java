import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a film with a title and its associated movie shows.
 */
class Film {
    private String title;
    private List<MovieShow> shows;

    public Film(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    /**
     * Adds a new movie show to the film if there are no conflicts.
     * 
     * @param show The movie show to be added
     * @return true if the show was added successfully, false if there was a conflict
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
     * Returns the list of movie shows for this film.
     * 
     * @return List of movie shows
     */
    public List<MovieShow> getMovieShows() {
        return shows;
    }

    /**
     * Calculates the attendance rate for the film based on the ordered tickets.
     * 
     * @param currentDate The current date to check shows
     * @return The attendance rate as a double
     */
    public double calculateAttendanceRate(Date currentDate) {
        double totalOrdered = 0;
        double totalTickets = 0;

        for (MovieShow show : shows) {
            if (!show.getDate().after(currentDate)) {
                totalOrdered += show.getOrderedTickets(); // Assuming this method exists in MovieShow
                totalTickets += show.getTotalTickets(); // Assuming this method exists in MovieShow
            }
        }

        return totalTickets == 0 ? 0 : totalOrdered / totalTickets;
    }
}

/**
 * Represents a movie show with a date and the number of tickets left.
 */
class MovieShow {
    private Date date;
    private int ticketsLeft;
    private List<Order> orders;

    public MovieShow(Date date, int totalTickets) {
        this.date = date;
        this.ticketsLeft = totalTickets;
        this.orders = new ArrayList<>();
    }

    public Date getDate() {
        return date;
    }

    public int getTicketsLeft() {
        return ticketsLeft;
    }

    public void addOrder(Order order) {
        orders.add(order);
        this.ticketsLeft -= order.getNumberOfTickets();
    }

    public int getOrderedTickets() {
        return orders.stream().mapToInt(Order::getNumberOfTickets).sum();
    }

    public int getTotalTickets() {
        return ticketsLeft + getOrderedTickets();
    }

    /**
     * Calculates the remaining tickets after an order has been placed.
     * 
     * @param order The order to consider
     * @return The number of remaining tickets
     */
    public int calculateRemainingTickets(Order order) {
        return ticketsLeft - order.getNumberOfTickets();
    }
}

/**
 * Represents an order for movie tickets.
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
     * Processes the order by verifying the order information and checking feasibility.
     * 
     * @param currentDate The current date to perform checks against
     * @return true if the order was processed successfully, false otherwise
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false;
        }

        show.addOrder(this);
        confirmation = new Confirmation(this);
        return true;
    }

    /**
     * Checks if the order can be fulfilled based on ticket availability and timing.
     * 
     * @param currentDate The current date to check against the show time
     * @return true if the order can be fulfilled, false otherwise
     */
    public boolean checkOrderFeasible(Date currentDate) {
        if (numberOfTickets <= 0 || numberOfTickets > show.getTicketsLeft()) {
            return false;
        }
        Date showTime = show.getDate();
        long diff = showTime.getTime() - currentDate.getTime();
        return diff > 15 * 60 * 1000; // 15 minutes
    }

    /**
     * Verifies that all required order information is valid.
     * 
     * @return true if all information is valid, false otherwise
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() &&
               email != null && email.contains("@") &&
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
}

/**
 * Represents the confirmation of a ticket order.
 */
class Confirmation {
    private List<Ticket> tickets;

    public Confirmation(Order order) {
        this.tickets = new ArrayList<>();
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            tickets.add(new Ticket(order.getMovieShow()));
        }
        createConfirmation();
    }

    /**
     * Creates the confirmation details for the order.
     */
    public void createConfirmation() {
        // Logic to create confirmation details
    }
}
/*=== COMPILE LOG ===
2025-06-30 15:54:46
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
