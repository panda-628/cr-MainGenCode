import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

class Film {
    private String title;
    private List<MovieShow> shows;

    public Film(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    /**
     * Adds a new movie show to the film's list of shows.
     * @param show The MovieShow to be added.
     * @return true if the show was successfully added, false if there is a date conflict.
     */
    public boolean addMovieShow(MovieShow show) {
        for (MovieShow existingShow : shows) {
            if (existingShow.getDate().equals(show.getDate())) {
                return false; // Conflict detected
            }
        }
        shows.add(show);
        show.setFilm(this); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Calculates the attendance rate for the film.
     * @param currentDate The current date and time.
     * @return The attendance rate as a percentage (0 if no shows have started).
     */
    public double calculateAttendanceRate(Date currentDate) {
        int totalTickets = 0;
        int orderedTickets = 0;
        for (MovieShow show : shows) {
            if (show.getDate().compareTo(currentDate) <= 0) { // Show has started
                totalTickets += 30; // Assuming each show starts with 30 tickets
                orderedTickets += (30 - show.getTicketsLeft());
            }
        }
        return totalTickets == 0 ? 0 : (double) orderedTickets / totalTickets;
    }

    public List<MovieShow> getMovieShows() {
        return shows;
    }

    public String getTitle() {
        return title;
    }
}

class MovieShow {
    private Date date;
    private int ticketsLeft;
    private Film film;

    public MovieShow(Date date) {
        this.date = date;
        this.ticketsLeft = 30; // Each show starts with 30 tickets
    }

    /**
     * Calculates the remaining tickets after an order.
     * @param order The order to process.
     * @return The number of tickets left after the order.
     */
    public int calculateRemainingTickets(Order order) {
        return ticketsLeft - order.getNumberOfTickets();
    }

    public Date getDate() {
        return date;
    }

    public int getTicketsLeft() {
        return ticketsLeft;
    }

    public void setTicketsLeft(int ticketsLeft) {
        this.ticketsLeft = ticketsLeft;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    public Film getFilm() {
        return film;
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

    /**
     * Checks if the order is feasible.
     * @param currentDate The current date and time.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(show.getDate());
        calendar.add(Calendar.MINUTE, -15); // Subtract 15 minutes
        Date cutoffTime = calendar.getTime();

        return numberOfTickets > 0 && numberOfTickets <= show.getTicketsLeft() && currentDate.compareTo(cutoffTime) <= 0;
    }

    /**
     * Verifies the user-provided order information.
     * @return true if all information is valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() &&
               email != null && email.contains("@") &&
               numberOfTickets > 0;
    }

    /**
     * Processes the order by verifying feasibility, validating information, and reserving tickets.
     * @param currentDate The current date and time.
     * @return true if the order is successfully processed, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (!checkOrderFeasible(currentDate) || !verifyOrderInfo()) {
            return false; // Rollback changes
        }

        // Reserve tickets
        int remainingTickets = show.calculateRemainingTickets(this);
        if (remainingTickets < 0) {
            return false; // Insufficient tickets
        }
        show.setTicketsLeft(remainingTickets);

        // Create confirmation
        confirmation = new Confirmation();
        confirmation.createConfirmation(this);
        return true;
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
}

class Ticket {
    private MovieShow show;

    public Ticket(MovieShow show) {
        this.show = show;
    }

    public MovieShow getShow() {
        return show;
    }
}

class Confirmation {
    private List<Ticket> tickets;

    public Confirmation() {
        this.tickets = new ArrayList<>();
    }

    /**
     * Creates a confirmation for the order.
     * @param order The order to confirm.
     * @return The created confirmation.
     */
    public Confirmation createConfirmation(Order order) {
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            tickets.add(new Ticket(order.getMovieShow()));
        }
        return this;
    }

    public List<Ticket> getTickets() {
        return tickets;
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
2025-07-02 15:40:00
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
