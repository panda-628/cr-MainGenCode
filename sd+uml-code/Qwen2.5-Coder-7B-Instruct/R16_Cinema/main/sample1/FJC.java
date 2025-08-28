import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a movie show.
 */
 class MovieShow {
    private Date date;
    private int ticketsLeft;

    /**
     * Creates a new movie show with the specified date and total tickets.
     * @param date The date and time of the movie show.
     * @param totalTickets The total number of tickets available for this show.
     */
    public MovieShow(Date date, int totalTickets) {
        this.date = date;
        this.ticketsLeft = totalTickets;
    }

    /**
     * Calculates the remaining tickets after a given order is processed.
     * @param order The order to process.
     * @return The number of tickets left after processing the order.
     */
    public int calculateRemainingTickets(Order order) {
        if (order.getNumberOfTickets() > ticketsLeft) {
            return 0;
        }
        return ticketsLeft - order.getNumberOfTickets();
    }

    // Getters and Setters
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
}

/**
 * Represents a film and its associated movie shows.
 */
 class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    /**
     * Adds a new movie show to the film.
     * @param show The movie show to add.
     * @return true if the show is successfully added, false otherwise.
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
     * Calculates the attendance rate of the film based on current date.
     * @param currentDate The current date and time.
     * @return The attendance rate of the film.
     */
    public double calculateAttendanceRate(Date currentDate) {
        int totalTickets = 0;
        int orderedTickets = 0;
        for (MovieShow show : shows) {
            if (show.getDate().before(currentDate)) {
                totalTickets += show.getTicketsLeft();
                orderedTickets += show.getTicketsLeft() - show.calculateRemainingTickets(null);
            }
        }
        if (totalTickets == 0) {
            return 0;
        }
        return (double) orderedTickets / totalTickets;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<MovieShow> getMovieShows() {
        return shows;
    }

    public void setMovieShows(List<MovieShow> shows) {
        this.shows = shows;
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

    /**
     * Processes the order and reserves tickets if possible.
     * @param currentDate The current date and time.
     * @return true if the order is successfully processed, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false;
        }
        show.setTicketsLeft(show.calculateRemainingTickets(this));
        ticketsLeft -= numberOfTickets;
        confirmation = createConfirmation();
        return true;
    }

    /**
     * Checks if the order is feasible based on current date and ticket availability.
     * @param currentDate The current date and time.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        return numberOfTickets > 0 && currentDate.before(new Date(show.getDate().getTime() - 15 * 60 * 1000));
    }

    /**
     * Verifies if all necessary order information is valid.
     * @return true if all information is valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() && email != null && !email.isEmpty() && numberOfTickets > 0;
    }

    // Getters and Setters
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
}

/**
 * Represents a confirmation for a movie ticket order.
 */
 class Confirmation {
    private List<Ticket> tickets = new ArrayList<>();

    /**
     * Creates a new confirmation with the given tickets.
     * @return The created confirmation.
     */
    public Confirmation createConfirmation() {
        Confirmation confirmation = new Confirmation();
        confirmation.tickets.addAll(tickets);
        return confirmation;
    }

    // Getters and Setters
    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }
}

/**
 * Represents a movie ticket.
 */
 class Ticket {
    private MovieShow show;

    /**
     * Creates a new ticket for the given movie show.
     * @param show The movie show for which the ticket is created.
     */
    public Ticket(MovieShow show) {
        this.show = show;
    }

    // Getters and Setters
    public MovieShow getShow() {
        return show;
    }

    public void setShow(MovieShow show) {
        this.show = show;
    }
}
/*=== COMPILE LOG ===
2025-06-29 13:36:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_133556_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample1\src\FJC.java:133: 错误: 找不到符号
        ticketsLeft -= numberOfTickets;
        ^
  符号:   变量 ticketsLeft
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_133556_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample1\src\FJC.java:134: 错误: 找不到符号
        confirmation = createConfirmation();
                       ^
  符号:   方法 createConfirmation()
  位置: 类 Order
2 个错误
=== END COMPILE LOG ===*/
