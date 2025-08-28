import java.util.*;
import java.util.stream.Collectors;

class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    /**
     * Adds a new movie show to the film's list of shows.
     * @param show The movie show to be added.
     * @return true if the show was added successfully, false otherwise.
     */
    public boolean addMovieShow(MovieShow show) {
        return shows.add(show);
    }

    /**
     * Returns the list of movie shows for the film.
     * @return The list of movie shows.
     */
    public List<MovieShow> getMovieShows() {
        return new ArrayList<>(shows);
    }

    /**
     * Calculates the attendance rate for the film based on the current date.
     * @param currentDate The current date.
     * @return The attendance rate.
     */
    public double calculateAttendanceRate(Date currentDate) {
        long totalTickets = shows.stream().mapToLong(show -> show.ticketsLeft + show.calculateRemainingTickets(null)).sum();
        long orderedTickets = shows.stream().filter(show -> show.date.before(currentDate)).mapToLong(show -> show.calculateRemainingTickets(null)).sum();
        return totalTickets == 0 ? 0 : (double) orderedTickets / totalTickets;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

class MovieShow {
    private Date date;
    private int ticketsLeft;

    /**
     * Calculates the remaining tickets after an order is placed.
     * @param order The order to calculate remaining tickets for.
     * @return The remaining tickets.
     */
    public int calculateRemainingTickets(Order order) {
        if (order != null) {
            ticketsLeft -= order.getNumberOfTickets();
        }
        return ticketsLeft;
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

class Order {
    private String name;
    private String email;
    private int numberOfTickets;
    private boolean needsReminder;
    private MovieShow show;
    private Confirmation confirmation;

    /**
     * Returns the movie show associated with the order.
     * @return The movie show.
     */
    public MovieShow getMovieShow() {
        return show;
    }

    /**
     * Returns the number of tickets in the order.
     * @return The number of tickets.
     */
    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    /**
     * Returns the confirmation object for the order.
     * @return The confirmation.
     */
    public Confirmation getConfirmation() {
        return confirmation;
    }

    /**
     * Processes the order, verifies information, and checks feasibility.
     * @param currentDate The current date.
     * @return true if the order was processed successfully, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false;
        }

        confirmation = new Confirmation();
        for (int i = 0; i < numberOfTickets; i++) {
            Ticket ticket = new Ticket();
            ticket.setShow(show);
            confirmation.getTickets().add(ticket);
        }

        show.setTicketsLeft(show.getTicketsLeft() - numberOfTickets);
        return true;
    }

    /**
     * Checks if the order is feasible based on ticket quantity and timing.
     * @param currentDate The current date.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        return numberOfTickets > 0 && currentDate.before(Date.from(show.getDate().toInstant().minus(15, ChronoUnit.MINUTES)));
    }

    /**
     * Verifies that all required information in the order is valid.
     * @return true if the order information is valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() && email != null && !email.isEmpty() && show != null;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setNumberOfTickets(int numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }

    public void setNeedsReminder(boolean needsReminder) {
        this.needsReminder = needsReminder;
    }

    public void setShow(MovieShow show) {
        this.show = show;
    }
}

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

class Confirmation {
    private List<Ticket> tickets = new ArrayList<>();

    /**
     * Creates a confirmation.
     * @return The confirmation object.
     */
    public Confirmation createConfirmation() {
        return new Confirmation();
    }

    // Getters and Setters
    public List<Ticket> getTickets() {
        return new ArrayList<>(tickets);
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }
}
/*=== COMPILE LOG ===
2025-06-29 13:36:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_133556_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample9\src\FJC.java:31: 错误: ticketsLeft 在 MovieShow 中是 private 访问控制
        long totalTickets = shows.stream().mapToLong(show -> show.ticketsLeft + show.calculateRemainingTickets(null)).sum();
                                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_133556_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample9\src\FJC.java:32: 错误: date 在 MovieShow 中是 private 访问控制
        long orderedTickets = shows.stream().filter(show -> show.date.before(currentDate)).mapToLong(show -> show.calculateRemainingTickets(null)).sum();
                                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_133556_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample9\src\FJC.java:139: 错误: 找不到符号
        return numberOfTickets > 0 && currentDate.before(Date.from(show.getDate().toInstant().minus(15, ChronoUnit.MINUTES)));
                                                                                                        ^
  符号:   变量 ChronoUnit
  位置: 类 Order
3 个错误
=== END COMPILE LOG ===*/
