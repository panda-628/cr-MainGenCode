import java.util.*;

/**
 * Represents a film and its movie shows.
 */
 class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    /**
     * Adds a new movie show to the film's schedule.
     * @param show The movie show to add.
     * @return true if the show was added successfully, false otherwise.
     */
    public boolean addMovieShow(MovieShow show) {
        for (MovieShow existingShow : shows) {
            if (existingShow.getDate().equals(show.getDate())) {
                return false; // Conflict in show dates
            }
        }
        shows.add(show);
        return true;
    }

    /**
     * Calculates the attendance rate for the film based on the number of tickets ordered and total tickets.
     * @param currentDate The current date.
     * @return The attendance rate as a double.
     */
    public double calculateAttendanceRate(Date currentDate) {
        double totalTickets = 0;
        double orderedTickets = 0;
        for (MovieShow show : shows) {
            if (show.getDate().before(currentDate)) {
                totalTickets += show.getTicketsLeft();
                orderedTickets += show.getTotalTickets() - show.getTicketsLeft();
            }
        }
        return totalTickets == 0 ? 0 : orderedTickets / totalTickets;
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
 * Represents a movie show.
 */
 class MovieShow {
    private Date date;
    private int ticketsLeft;
    private int totalTickets = 30; // Maximum 30 tickets

    /**
     * Calculates the remaining tickets after processing an order.
     * @param order The order to process.
     * @return The remaining tickets.
     */
    public int calculateRemainingTickets(Order order) {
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

    public int getTotalTickets() {
        return totalTickets;
    }

    public void setTotalTickets(int totalTickets) {
        this.totalTickets = totalTickets;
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
     * Processes the order, checks feasibility, and reserves tickets.
     * @param currentDate The current date.
     * @return true if the order was processed successfully, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false;
        }
        show.setTicketsLeft(show.calculateRemainingTickets(this));
        confirmation = new Confirmation();
        confirmation.createConfirmation(this);
        return true;
    }

    /**
     * Checks if the order can be fulfilled based on ticket availability and timing.
     * @param currentDate The current date.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        return numberOfTickets > 0 && numberOfTickets <= show.getTicketsLeft() && currentDate.before(show.getDate().getTime() - 15 * 60 * 1000);
    }

    /**
     * Verifies if the order information is valid.
     * @return true if the order information is valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() && email != null && !email.isEmpty() && numberOfTickets > 0;
    }

    // Getters and Setters
    public MovieShow getMovieShow() {
        return show;
    }

    public void setMovieShow(MovieShow show) {
        this.show = show;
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

    public Confirmation getConfirmation() {
        return confirmation;
    }

    public void setConfirmation(Confirmation confirmation) {
        this.confirmation = confirmation;
    }
}

/**
 * Represents a confirmation of the order.
 */
 class Confirmation {
    private List<Ticket> tickets = new ArrayList<>();

    /**
     * Creates a confirmation with correct tickets.
     * @param order The order to confirm.
     */
    public void createConfirmation(Order order) {
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            Ticket ticket = new Ticket();
            ticket.setShow(order.getMovieShow());
            tickets.add(ticket);
        }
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
 * Represents a single ticket.
 */
 class Ticket {
    private MovieShow show;

    // Getters and Setters
    public MovieShow getShow() {
        return show;
    }

    public void setShow(MovieShow show) {
        this.show = show;
    }
}
/*=== COMPILE LOG ===
2025-06-29 13:36:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_133556_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample6\src\FJC.java:135: 错误: 不兼容的类型: long无法转换为Date
        return numberOfTickets > 0 && numberOfTickets <= show.getTicketsLeft() && currentDate.before(show.getDate().getTime() - 15 * 60 * 1000);
                                                                                                                              ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
1 个错误
=== END COMPILE LOG ===*/
