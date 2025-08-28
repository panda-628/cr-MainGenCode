import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/**
 * Represents a Film with its shows and related operations.
 */
class Film {
    private String title;
    private List<MovieShow> shows;

    public Film(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    /**
     * Adds a new movie show to this film if no date conflict exists.
     * @param show The MovieShow to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addMovieShow(MovieShow show) {
        for (MovieShow existingShow : shows) {
            if (existingShow.getDate().equals(show.getDate())) {
                return false;
            }
        }
        shows.add(show);
        return true;
    }

    /**
     * Retrieves all movie shows for this film.
     * @return List of MovieShow objects.
     */
    public List<MovieShow> getMovieShows() {
        return shows;
    }

    /**
     * Calculates the attendance rate for this film based on the current date.
     * @param currentDate The date to consider for attendance calculation.
     * @return The attendance rate as a double.
     */
    public double calculateAttendanceRate(Date currentDate) {
        int totalOrdered = 0;
        int totalTickets = 0;

        for (MovieShow show : shows) {
            if (show.getDate().before(currentDate) || show.getDate().equals(currentDate)) {
                totalOrdered += show.getTicketsLeft();
            }
            totalTickets += MovieShow.TOTAL_TICKETS_PER_SHOW;
        }

        if (totalTickets == 0) {
            return 0.0;
        }
        return (double) totalOrdered / totalTickets;
    }
}

/**
 * Represents a MovieShow with its date and ticket information.
 */
class MovieShow {
    public static final int TOTAL_TICKETS_PER_SHOW = 30;
    private Date date;
    private int ticketsLeft;
    private List<Order> orders;

    public MovieShow(Date date) {
        this.date = date;
        this.ticketsLeft = TOTAL_TICKETS_PER_SHOW;
        this.orders = new ArrayList<>();
    }

    public Date getDate() {
        return date;
    }

    public int getTicketsLeft() {
        return ticketsLeft;
    }

    public void setTicketsLeft(int ticketsLeft) {
        if (ticketsLeft >= 0 && ticketsLeft <= TOTAL_TICKETS_PER_SHOW) {
            this.ticketsLeft = ticketsLeft;
        }
    }

    public void addOrder(Order order) {
        orders.add(order);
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

    public Order(String name, String email, int numberOfTickets, boolean needsReminder) {
        this.name = name;
        this.email = email;
        this.numberOfTickets = numberOfTickets;
        this.needsReminder = needsReminder;
    }

    public MovieShow getMovieShow() {
        return show;
    }

    public void setMovieShow(MovieShow show) {
        this.show = show;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public boolean verifyOrderInfo() {
        if (name == null || name.isEmpty() || email == null || email.isEmpty()) {
            return false;
        }
        return numberOfTickets > 0;
    }

    /**
     * Checks if the order is feasible based on ticket availability and time constraints.
     * @param currentDate The current date to check against.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        if (numberOfTickets < 1 || numberOfTickets > show.getTicketsLeft()) {
            return false;
        }

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(show.getDate());
        calendar.add(Calendar.MINUTE, -15);
        Date cutoffDate = calendar.getTime();

        return currentDate.before(cutoffDate) || currentDate.equals(cutoffDate);
    }

    /**
     * Processes the order and reserves tickets if possible.
     * @param currentDate The current date.
     * @return true if successful, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false;
        }

        try {
            if (show.getTicketsLeft() >= numberOfTickets) {
                show.setTicketsLeft(show.getTicketsLeft() - numberOfTickets);
                show.addOrder(this);

                Confirmation conf = new Confirmation();
                conf.createConfirmation(this);
                this.confirmation = conf;
                return true;
            }
        } catch (Exception e) {
            // Rollback changes if any step fails
            show.setTicketsLeft(show.getTicketsLeft() + numberOfTickets);
        }
        return false;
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

    public MovieShow getShow() {
        return show;
    }
}

/**
 * Represents a confirmation of an order with ticket details.
 */
class Confirmation {
    private List<Ticket> tickets;

    public Confirmation() {
        this.tickets = new ArrayList<>();
    }

    /**
     * Creates the confirmation with the ordered tickets.
     * @param order The order to create confirmation for.
     */
    public void createConfirmation(Order order) {
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            tickets.add(new Ticket(order.getMovieShow()));
        }
    }

    public List<Ticket> getTickets() {
        return tickets;
    }
}
/*=== COMPILE LOG ===
2025-06-28 17:46:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
