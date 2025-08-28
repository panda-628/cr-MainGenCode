import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a Film that has multiple Movie Shows.
 */
class Film {
    private String title;
    private List<MovieShow> shows;

    public Film(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    /**
     * Adds a new movie show to the film.
     * @param show The MovieShow to be added.
     * @return True if the show was added successfully, false if there is a conflict.
     */
    public boolean addMovieShow(MovieShow show) {
        for (MovieShow existingShow : shows) {
            if (existingShow.getDate().equals(show.getDate())) {
                return false; // Conflict
            }
        }
        shows.add(show);
        return true;
    }

    /**
     * Returns the list of movie shows for this film.
     * @return A list of MovieShow objects.
     */
    public List<MovieShow> getMovieShows() {
        return shows;
    }

    /**
     * Calculates the attendance rate for the film up to the current date.
     * @param currentDate The current date to evaluate attendance rate.
     * @return The attendance rate as a double.
     */
    public double calculateAttendanceRate(Date currentDate) {
        int totalTickets = 0;
        int orderedTickets = 0;
        for (MovieShow show : shows) {
            if (show.getDate().before(currentDate)) {
                totalTickets += show.getTicketsLeft();
                orderedTickets += (30 - show.getTicketsLeft()); // Assuming 30 is total tickets
            }
        }
        return totalTickets == 0 ? 0 : (double) orderedTickets / totalTickets;
    }
}

/**
 * Represents a Movie Show with a specific date and tickets available.
 */
class MovieShow {
    private Date date;
    private int ticketsLeft;

    public MovieShow(Date date, int initialTickets) {
        this.date = date;
        this.ticketsLeft = initialTickets;
    }

    /**
     * Calculates the remaining tickets after an order.
     * @param orderedTickets Number of tickets ordered.
     * @return Number of tickets left after the order.
     */
    public int calculateRemainingTickets(int orderedTickets) {
        ticketsLeft -= orderedTickets;
        return ticketsLeft;
    }

    public Date getDate() {
        return date;
    }

    public int getTicketsLeft() {
        return ticketsLeft;
    }
}

/**
 * Represents an Order of tickets for a Movie Show.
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
     * Processes the order and attempts to reserve tickets.
     * @param currentDate The current date to check feasibility.
     * @return True if the order was processed successfully, otherwise false.
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false;
        }
        show.calculateRemainingTickets(numberOfTickets);
        confirmation = createConfirmation();
        return true;
    }

    /**
     * Checks if the order can be fulfilled.
     * @param currentDate The current date to check.
     * @return True if the order is feasible, otherwise false.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        return numberOfTickets > 0 && numberOfTickets <= show.getTicketsLeft() && 
               currentDate.before(new Date(show.getDate().getTime() - 15 * 60 * 1000));
    }

    /**
     * Verifies the order information.
     * @return True if order information is valid, otherwise false.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() && email != null && 
               !email.isEmpty() && numberOfTickets > 0;
    }

    /**
     * Creates a confirmation for the order.
     * @return A Confirmation object containing the order details.
     */
    private Confirmation createConfirmation() {
        Confirmation conf = new Confirmation();
        conf.createConfirmation(this);
        return conf;
    }
}

/**
 * Represents a Ticket for a movie show.
 */
class Ticket {
    private MovieShow show;

    public Ticket(MovieShow show) {
        this.show = show;
    }
}

/**
 * Represents a Confirmation that holds information about tickets ordered.
 */
class Confirmation {
    private List<Ticket> tickets;

    public Confirmation() {
        this.tickets = new ArrayList<>();
    }

    /**
     * Creates a confirmation from the provided order details.
     * @param order The order for which confirmation is created.
     */
    public void createConfirmation(Order order) {
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            tickets.add(new Ticket(order.getMovieShow()));
        }
        // Additional logic to store or process the confirmation can be added here.
    }
}
/*=== COMPILE LOG ===
2025-06-30 15:23:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R16_Cinema_sample6\src\FJC.java:178: 错误: 找不到符号
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
                                 ^
  符号:   方法 getNumberOfTickets()
  位置: 类型为Order的变量 order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R16_Cinema_sample6\src\FJC.java:179: 错误: 找不到符号
            tickets.add(new Ticket(order.getMovieShow()));
                                        ^
  符号:   方法 getMovieShow()
  位置: 类型为Order的变量 order
2 个错误
=== END COMPILE LOG ===*/
