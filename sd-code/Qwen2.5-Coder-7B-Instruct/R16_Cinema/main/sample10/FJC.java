import java.util.*;

/**
 * Represents a user in the system.
 */
 class User {
    private String name;
    private String email;

    // Getters and Setters
public User() {
    }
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
}

/**
 * Represents a movie in the system.
 */
 class Movie {
    private String title;
    private List<MovieShow> movieShows;

    // Getters and Setters
public Movie() {
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<MovieShow> getMovieShows() {
        return movieShows;
    }

    public void setMovieShows(List<MovieShow> movieShows) {
        this.movieShows = movieShows;
    }

    public void addMovieShow(MovieShow movieShow) {
        if (movieShows == null) {
            movieShows = new ArrayList<>();
        }
        movieShows.add(movieShow);
        movieShow.setMovie(this);
    }

    public void removeMovieShow(MovieShow movieShow) {
        movieShows.remove(movieShow);
        movieShow.setMovie(null);
    }
}

/**
 * Represents a movie show in the system.
 */
 class MovieShow {
    private String startTime;
    private List<Ticket> tickets;
    private int orderableTickets;
    private boolean reminderNeeded;
    private Set<Order> confirmedOrders;

    // Getters and Setters
public MovieShow() {
    }
    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }

    public int getOrderableTickets() {
        return orderableTickets;
    }

    public void setOrderableTickets(int orderableTickets) {
        this.orderableTickets = orderableTickets;
    }

    public boolean isReminderNeeded() {
        return reminderNeeded;
    }

    public void setReminderNeeded(boolean reminderNeeded) {
        this.reminderNeeded = reminderNeeded;
    }

    public Set<Order> getConfirmedOrders() {
        return confirmedOrders;
    }

    public void setConfirmedOrders(Set<Order> confirmedOrders) {
        this.confirmedOrders = confirmedOrders;
    }

    public void addConfirmedOrder(Order order) {
        if (confirmedOrders == null) {
            confirmedOrders = new HashSet<>();
        }
        confirmedOrders.add(order);
        order.setMovieShow(this);
    }

    public void removeConfirmedOrder(Order order) {
        confirmedOrders.remove(order);
        order.setMovieShow(null);
    }

    /**
     * Check if the order can be fulfilled.
     * @param numberOfTickets The number of tickets to order.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasibility(int numberOfTickets) {
        return numberOfTickets > 0 && numberOfTickets <= orderableTickets && isFutureStartTime();
    }

    /**
     * Calculate the attendance rate for the movie.
     * @return The attendance rate.
     */
    public double calculateAttendanceRate() {
        int totalTickets = 0;
        int orderedTickets = 0;
        for (MovieShow show : getMovie().getMovieShows()) {
            totalTickets += show.getOrderableTickets();
            orderedTickets += show.getConfirmedOrders().size();
        }
        return totalTickets == 0 ? 0 : (double) orderedTickets / totalTickets;
    }

    /**
     * Process an order for the movie show.
     * @param user The user making the order.
     * @param numberOfTickets The number of tickets to order.
     * @param reminderNeeded Whether a reminder is needed.
     * @return true if the order is processed successfully, false otherwise.
     */
    public boolean processOrder(User user, int numberOfTickets, boolean reminderNeeded) {
        if (!checkOrderFeasibility(numberOfTickets)) {
            return false;
        }
        orderableTickets -= numberOfTickets;
        for (int i = 0; i < numberOfTickets; i++) {
            Ticket ticket = new Ticket();
            ticket.setMovieShow(this);
            tickets.add(ticket);
        }
        Order order = new Order();
        order.setMovieShow(this);
        order.setUserId(user.getEmail());
        order.setNumberOfTickets(numberOfTickets);
        order.setReminderNeeded(reminderNeeded);
        order.setConfirmation(new Confirmation());
        confirmedOrders.add(order);
        return true;
    }

    /**
     * Create a confirmation for the order.
     * @param user The user making the order.
     * @param numberOfTickets The number of tickets to order.
     * @return A confirmation message.
     */
    public String createConfirmation(User user, int numberOfTickets) {
        StringBuilder confirmationMessage = new StringBuilder();
        confirmationMessage.append("Order Confirmation:\n");
        confirmationMessage.append("User: ").append(user.getName()).append("\n");
        confirmationMessage.append("Email: ").append(user.getEmail()).append("\n");
        confirmationMessage.append("Movie Show: ").append(getStartTime()).append("\n");
        confirmationMessage.append("Tickets: ").append(numberOfTickets).append("\n");
        confirmationMessage.append("Reminder Needed: ").append(reminderNeeded).append("\n");
        return confirmationMessage.toString();
    }

    /**
     * Check if the start time is in the future.
     * @return true if the start time is in the future, false otherwise.
     */
    public boolean isFutureStartTime() {
        // Assuming current time is obtained from a method getCurrentTime()
        return getCurrentTime().compareTo(getStartTime()) < 0;
    }

    /**
     * Add a new movie show for the movie.
     * @param newShowTime The start time of the new movie show.
     * @return true if the new show is added successfully, false otherwise.
     */
    public boolean addNewMovieShow(String newShowTime) {
        for (MovieShow show : getMovie().getMovieShows()) {
            if (newShowTime.equals(show.getStartTime())) {
                return false;
            }
        }
        MovieShow newMovieShow = new MovieShow();
        newMovieShow.setStartTime(newShowTime);
        newMovieShow.setMovie(this);
        newMovieShow.setOrderableTickets(30);
        newMovieShow.setReminderNeeded(false);
        newMovieShow.setConfirmedOrders(new HashSet<>());
        newMovieShow.setTickets(new ArrayList<>());
        addMovieShow(newMovieShow);
        return true;
    }

    /**
     * Get the current time.
     * @return The current time.
     */
    private String getCurrentTime() {
        // Placeholder implementation for getting current time
        return "2023-10-01 12:00:00";
    }
}

/**
 * Represents a ticket in the system.
 */
 class Ticket {
    private String ticketId;
    private MovieShow movieShow;

    // Getters and Setters
public Ticket() {
    }
    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public void setMovieShow(MovieShow movieShow) {
        this.movieShow = movieShow;
    }
}

/**
 * Represents an order in the system.
 */
 class Order {
    private String orderId;
    private MovieShow movieShow;
    private String userId;
    private int numberOfTickets;
    private boolean reminderNeeded;
    private Confirmation confirmation;

    // Getters and Setters
public Order() {
    }
    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public void setMovieShow(MovieShow movieShow) {
        this.movieShow = movieShow;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public void setNumberOfTickets(int numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }

    public boolean isReminderNeeded() {
        return reminderNeeded;
    }

    public void setReminderNeeded(boolean reminderNeeded) {
        this.reminderNeeded = reminderNeeded;
    }

    public Confirmation getConfirmation() {
        return confirmation;
    }

    public void setConfirmation(Confirmation confirmation) {
        this.confirmation = confirmation;
    }
}

/**
 * Represents a confirmation in the system.
 */
 class Confirmation {
    // No fields or methods needed for now
public Confirmation() {
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:35:10
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample10\src\FJC.java:57: 错误: 找不到符号
        movieShow.setMovie(this);
                 ^
  符号:   方法 setMovie(Movie)
  位置: 类型为MovieShow的变量 movieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample10\src\FJC.java:62: 错误: 找不到符号
        movieShow.setMovie(null);
                 ^
  符号:   方法 setMovie(<空值>)
  位置: 类型为MovieShow的变量 movieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample10\src\FJC.java:146: 错误: 找不到符号
        for (MovieShow show : getMovie().getMovieShows()) {
                              ^
  符号:   方法 getMovie()
  位置: 类 MovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample10\src\FJC.java:212: 错误: 找不到符号
        for (MovieShow show : getMovie().getMovieShows()) {
                              ^
  符号:   方法 getMovie()
  位置: 类 MovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample10\src\FJC.java:219: 错误: 找不到符号
        newMovieShow.setMovie(this);
                    ^
  符号:   方法 setMovie(MovieShow)
  位置: 类型为MovieShow的变量 newMovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample10\src\FJC.java:224: 错误: 找不到符号
        addMovieShow(newMovieShow);
        ^
  符号:   方法 addMovieShow(MovieShow)
  位置: 类 MovieShow
6 个错误
=== END COMPILE LOG ===*/
