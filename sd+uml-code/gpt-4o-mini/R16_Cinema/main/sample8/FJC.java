import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a film with a title and associated movie shows.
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
     * @param show The MovieShow to add.
     * @return true if the show is added successfully, false if there is a conflict.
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
     * Retrieves the list of movie shows for the film.
     * @return A list of MovieShow objects.
     */
    public List<MovieShow> getMovieShows() {
        return shows;
    }

    /**
     * Calculates the attendance rate for the film based on current date.
     * @param currentDate The current date to compare against.
     * @return The attendance rate as a double.
     */
    public double calculateAttendanceRate(Date currentDate) {
        int totalTickets = 0;
        int orderedTickets = 0;

        for (MovieShow show : shows) {
            if (show.getDate().before(currentDate)) {
                totalTickets += show.getTotalTickets();
                orderedTickets += show.getOrderedTickets();
            }
        }

        return totalTickets == 0 ? 0 : (double) orderedTickets / totalTickets;
    }
}

/**
 * Represents a movie show with a date and tickets available.
 */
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
     * Calculates the remaining tickets after an order is processed.
     * @param order The Order being processed.
     * @return The number of tickets left after processing the order.
     */
    public int calculateRemainingTickets(Order order) {
        int requestedTickets = order.getNumberOfTickets();
        if (requestedTickets <= ticketsLeft) {
            ticketsLeft -= requestedTickets;
            return ticketsLeft;
        }
        return ticketsLeft; // Return current tickets left if order can't be fulfilled
    }
}

/**
 * Represents an order made by a user for a movie show.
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
     * Processes the order, checking feasibility and reserving tickets if possible.
     * @param currentDate The current date for validation.
     * @return true if the order is processed successfully, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false;
        }

        show.calculateRemainingTickets(this); // Reserve tickets
        confirmation = new Confirmation(this);
        return true; // Successful order processing
    }

    /**
     * Checks if the order can be fulfilled based on the ticket request.
     * @param currentDate The current date for time checks.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        if (numberOfTickets <= 0 || numberOfTickets > show.getTicketsLeft()) {
            return false;
        }
        Date orderTimeLimit = new Date(show.getDate().getTime() - 15 * 60 * 1000);
        return !currentDate.after(orderTimeLimit);
    }

    /**
     * Verifies that all order information is valid.
     * @return true if all information is valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() && email != null && !email.isEmpty() && numberOfTickets > 0;
    }
}

/**
 * Represents an individual ticket for a movie show.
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
 * Represents a confirmation for an order that includes ticket details.
 */
class Confirmation {
    private List<Ticket> tickets;

    public Confirmation(Order order) {
        this.tickets = new ArrayList<>();
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            tickets.add(new Ticket(order.getMovieShow())); // Create tickets for the order
        }
    }

    /**
     * Creates and returns a confirmation for the order.
     * @return The created Confirmation object.
     */
    public Confirmation createConfirmation() {
        return this;
    }
}
/*=== COMPILE LOG ===
2025-06-30 15:23:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R16_Cinema_sample8\src\FJC.java:52: 错误: 找不到符号
                orderedTickets += show.getOrderedTickets();
                                      ^
  符号:   方法 getOrderedTickets()
  位置: 类型为MovieShow的变量 show
1 个错误
=== END COMPILE LOG ===*/
