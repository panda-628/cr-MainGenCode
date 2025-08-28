import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

/**
 * Represents a film and its associated movie shows.
 */
class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    /**
     * Adds a new movie show if there is no date conflict with existing shows.
     * @param show The movie show to add.
     * @return true if the show was added successfully, false otherwise.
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
     * Calculates the attendance rate for the film based on completed shows.
     * @param currentDate The current date and time.
     * @return The attendance rate as a percentage (0.0 to 1.0).
     */
    public double calculateAttendanceRate(Date currentDate) {
        int totalTickets = 0, orderedTickets = 0;
        for (MovieShow show : shows) {
            if (show.getDate().before(currentDate)) { // Completed shows
                totalTickets += 30; // Assuming max tickets per show is 30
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

    public void setTitle(String title) {
        this.title = title;
    }
}

/**
 * Represents a specific movie show with a date and available tickets.
 */
class MovieShow {
    private Date date;
    private int ticketsLeft = 30;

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

    /**
     * Calculates the remaining tickets after processing an order.
     * @param order The order to process.
     * @return The number of tickets left after the order.
     */
    public int calculateRemainingTickets(Order order) {
        return ticketsLeft - order.getNumberOfTickets();
    }
}

/**
 * Represents a user's ticket order for a specific movie show.
 */
class Order {
    private String name;
    private String email;
    private int numberOfTickets;
    private boolean needsReminder;
    private MovieShow show;
    private Confirmation confirmation;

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

    public MovieShow getMovieShow() {
        return show;
    }

    public void setMovieShow(MovieShow show) {
        this.show = show;
    }

    public Confirmation getConfirmation() {
        return confirmation;
    }

    public void setConfirmation(Confirmation confirmation) {
        this.confirmation = confirmation;
    }

    /**
     * Checks if the order is feasible based on ticket availability and timing constraints.
     * @param currentDate The current date and time.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(show.getDate());
        calendar.add(Calendar.MINUTE, -15); // Subtract 15 minutes from show time

        return numberOfTickets > 0 && numberOfTickets <= show.getTicketsLeft() &&
               currentDate.before(calendar.getTime());
    }

    /**
     * Validates the user's input (name, email, number of tickets, etc.).
     * @return true if the order information is valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() &&
               email != null && email.contains("@") &&
               numberOfTickets > 0;
    }

    /**
     * Processes the order by verifying feasibility, reserving tickets, and generating a confirmation.
     * @param currentDate The current date and time.
     * @return true if the order was processed successfully, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false; // Invalid or infeasible order
        }

        // Reserve tickets
        int remainingTickets = show.calculateRemainingTickets(this);
        if (remainingTickets < 0) {
            return false; // Insufficient tickets
        }
        show.setTicketsLeft(remainingTickets);

        // Generate confirmation
        List<Ticket> tickets = new ArrayList<>();
        for (int i = 0; i < numberOfTickets; i++) {
            Ticket ticket = new Ticket();
            ticket.setMovieShow(show);
            tickets.add(ticket);
        }
        confirmation = new Confirmation();
        confirmation.createConfirmation(tickets);

        return true;
    }
}

/**
 * Represents a confirmation for a successful ticket reservation.
 */
class Confirmation {
    private List<Ticket> tickets = new ArrayList<>();

    /**
     * Creates a confirmation object with the reserved tickets.
     * @param tickets The list of reserved tickets.
     * @return The confirmation object.
     */
    public Confirmation createConfirmation(List<Ticket> tickets) {
        this.tickets = tickets;
        return this;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }
}

/**
 * Represents an individual ticket for a specific movie show.
 */
class Ticket {
    private MovieShow movieShow;

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public void setMovieShow(MovieShow movieShow) {
        this.movieShow = movieShow;
    }
}

// Utility class for date parsing
class DateUtils {
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static Date parseDate(String dateStr) throws ParseException {
        return dateFormat.parse(dateStr);
    }

    public static String formatDate(Date date) {
        return dateFormat.format(date);
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:40:27
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
