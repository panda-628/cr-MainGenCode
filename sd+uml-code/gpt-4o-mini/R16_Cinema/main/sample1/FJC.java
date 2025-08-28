import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a Film with multiple movie shows.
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
     * @param show The movie show to add.
     * @return true if the show was added successfully, false if there is a conflict.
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
     * Gets the list of movie shows for this film.
     * @return A list of movie shows.
     */
    public List<MovieShow> getMovieShows() {
        return shows;
    }

    /**
     * Calculates the attendance rate for this film.
     * @param currentDate The current date for checking attendance.
     * @return The attendance rate as a double.
     */
    public double calculateAttendanceRate(Date currentDate) {
        int totalOrderedTickets = 0;
        int totalTickets = 0;

        for (MovieShow show : shows) {
            if (show.getDate().before(currentDate)) {
                totalOrderedTickets += show.getOrderedTickets(); // Assuming this method exists
                totalTickets += show.getTotalTickets(); // Assuming this method exists
            }
        }
        return totalTickets == 0 ? 0 : (double) totalOrderedTickets / totalTickets;
    }
}

/**
 * Represents a Movie Show.
 */
class MovieShow {
    private Date date;
    private int ticketsLeft;
    private List<Order> orders;

    public MovieShow(Date date, int tickets) {
        this.date = date;
        this.ticketsLeft = tickets;
        this.orders = new ArrayList<>();
    }

    public Date getDate() {
        return date;
    }

    public int getTicketsLeft() {
        return ticketsLeft;
    }

    /**
     * Calculates the remaining tickets after an order.
     * @param order The order being processed.
     * @return The number of remaining tickets.
     */
    public int calculateRemainingTickets(Order order) {
        this.ticketsLeft -= order.getNumberOfTickets();
        return this.ticketsLeft;
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public List<Order> getOrders() {
        return orders;
    }
}

/**
 * Represents a ticket order from a user.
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
     * Processes the order, checking feasibility and reserving tickets if valid.
     * @param currentDate The current date for validation.
     * @return true if the order is processed successfully, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false;
        }

        show.calculateRemainingTickets(this);
        confirmation = new Confirmation();
        confirmation.createConfirmation(this);
        show.addOrder(this);
        return true;
    }

    /**
     * Checks if the order can be fulfilled.
     * @param currentDate The current date for validation.
     * @return true if the order can be fulfilled, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        if (numberOfTickets <= 0 || numberOfTickets > show.getTicketsLeft()) {
            return false;
        }
        Date orderDeadline = new Date(show.getDate().getTime() - 15 * 60 * 1000);
        return currentDate.before(orderDeadline);
    }

    /**
     * Verifies the order information.
     * @return true if the order information is valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() && email != null && !email.isEmpty() && numberOfTickets > 0;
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

    public MovieShow getShow() {
        return show;
    }
}

/**
 * Represents the confirmation of a ticket order.
 */
class Confirmation {
    private List<Ticket> tickets;

    public Confirmation() {
        this.tickets = new ArrayList<>();
    }

    /**
     * Creates a confirmation containing the ordered tickets.
     * @param order The order associated with this confirmation.
     * @return The created Confirmation object.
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
/*=== COMPILE LOG ===
2025-06-30 15:23:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R16_Cinema_sample1\src\FJC.java:51: 错误: 找不到符号
                totalOrderedTickets += show.getOrderedTickets(); // Assuming this method exists
                                           ^
  符号:   方法 getOrderedTickets()
  位置: 类型为MovieShow的变量 show
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R16_Cinema_sample1\src\FJC.java:52: 错误: 找不到符号
                totalTickets += show.getTotalTickets(); // Assuming this method exists
                                    ^
  符号:   方法 getTotalTickets()
  位置: 类型为MovieShow的变量 show
2 个错误
=== END COMPILE LOG ===*/
