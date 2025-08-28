import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a User.
 */
 class User {
    private String name;
    private String email;

    /**
     * Constructor to initialize a User.
     * @param name User's name
     * @param email User's email
     */
public User() {
    }
    public User(String name, String email) {
        this.name = name;
        this.email = email;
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

    /**
     * Validates the user's email address.
     * @param email Email address to validate
     * @return true if valid, false otherwise
     */
    public boolean isValidEmail(String email) {
        // Simple email validation logic
        return email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}");
    }
}

/**
 * Represents a Movie.
 */
 class Movie {
    private String title;
    private List<MovieShow> movieShows;

    /**
     * Constructor to initialize a Movie.
     * @param title Movie title
     */
public Movie() {
        this.movieShows = new ArrayList<>();
    }
    public Movie(String title) {
        this.title = title;
        this.movieShows = new ArrayList<>();
    }

    // Getters and Setters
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

    /**
     * Adds a MovieShow to the movie's list of shows.
     * @param movieShow MovieShow to add
     */
    public void addMovieShow(MovieShow movieShow) {
        this.movieShows.add(movieShow);
    }
}

/**
 * Represents a MovieShow.
 */
 class MovieShow {
    private String startTime;
    private String endTime;
    private int availableTickets;
    private List<Ticket> tickets;
    private List<Order> orders;

    /**
     * Constructor to initialize a MovieShow.
     * @param startTime Start time of the movie show
     * @param endTime End time of the movie show
     * @param availableTickets Number of available tickets
     */
public MovieShow() {
        this.tickets = new ArrayList<>();
        this.orders = new ArrayList<>();
    }
    public MovieShow(String startTime, String endTime, int availableTickets) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.availableTickets = availableTickets;
        this.tickets = new ArrayList<>();
        this.orders = new ArrayList<>();
    }

    // Getters and Setters
    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public int getAvailableTickets() {
        return availableTickets;
    }

    public void setAvailableTickets(int availableTickets) {
        this.availableTickets = availableTickets;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    /**
     * Checks if the order is feasible based on the ticket quantity and available tickets.
     * @param ticketQuantity Number of tickets to order
     * @return true if feasible, false otherwise
     */
    public boolean isOrderFeasible(int ticketQuantity) {
        if (ticketQuantity <= 0 || ticketQuantity > availableTickets) {
            return false;
        }
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startTimeDateTime = LocalDateTime.parse(this.startTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        if (now.isAfter(startTimeDateTime.minusMinutes(15))) {
            return false;
        }
        return true;
    }

    /**
     * Calculates the attendance rate for a film.
     * @return Attendance rate
     */
    public double calculateAttendanceRate() {
        LocalDateTime now = LocalDateTime.now();
        int orderedTickets = 0;
        int totalTickets = 0;
        for (MovieShow movieShow : this.movieShows) {
            if (LocalDateTime.parse(movieShow.getStartTime(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")).isBefore(now)) {
                orderedTickets += movieShow.getOrders().size();
                totalTickets += movieShow.getAvailableTickets();
            }
        }
        if (totalTickets == 0) {
            return 0;
        }
        return (double) orderedTickets / totalTickets;
    }

    /**
     * Processes the order and reserves tickets if feasible.
     * @param user User placing the order
     * @param ticketQuantity Number of tickets to order
     * @param needReminder Whether a reminder is needed
     * @return true if order is processed successfully, false otherwise
     */
    public boolean processOrder(User user, int ticketQuantity, boolean needReminder) {
        if (!user.isValidEmail(user.getEmail())) {
            return false;
        }
        if (!isOrderFeasible(ticketQuantity)) {
            return false;
        }
        for (int i = 0; i < ticketQuantity; i++) {
            tickets.add(new Ticket());
        }
        availableTickets -= ticketQuantity;
        orders.add(new Order(user, ticketQuantity, needReminder));
        return true;
    }

    /**
     * Adds a new movie show and checks for conflicts.
     * @param startTime Start time of the new movie show
     * @param endTime End time of the new movie show
     * @param availableTickets Number of available tickets
     * @return true if no conflict, false otherwise
     */
    public boolean addMovieShow(String startTime, String endTime, int availableTickets) {
        LocalDateTime newStartTime = LocalDateTime.parse(startTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        for (MovieShow movieShow : this.movieShows) {
            LocalDateTime movieShowStartTime = LocalDateTime.parse(movieShow.getStartTime(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            if (newStartTime.isAfter(movieShowStartTime) && newStartTime.isBefore(movieShowEndTime)) {
                return false;
            }
        }
        this.movieShows.add(new MovieShow(startTime, endTime, availableTickets));
        return true;
    }
}

/**
 * Represents a Ticket.
 */
 class Ticket {
    // Can be extended with more details if needed
public Ticket() {
    }
}

/**
 * Represents an Order.
 */
 class Order {
    private User user;
    private int ticketQuantity;
    private boolean needReminder;

    /**
     * Constructor to initialize an Order.
     * @param user User placing the order
     * @param ticketQuantity Number of tickets ordered
     * @param needReminder Whether a reminder is needed
     */
public Order() {
    }
    public Order(User user, int ticketQuantity, boolean needReminder) {
        this.user = user;
        this.ticketQuantity = ticketQuantity;
        this.needReminder = needReminder;
    }

    // Getters and Setters
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public int getTicketQuantity() {
        return ticketQuantity;
    }

    public void setTicketQuantity(int ticketQuantity) {
        this.ticketQuantity = ticketQuantity;
    }

    public boolean isNeedReminder() {
        return needReminder;
    }

    public void setNeedReminder(boolean needReminder) {
        this.needReminder = needReminder;
    }

    /**
     * Generates a confirmation message for the user.
     * @return Confirmation message
     */
    public String generateConfirmation() {
        return "Order Confirmed!\n" +
               "Name: " + user.getName() + "\n" +
               "Email: " + user.getEmail() + "\n" +
               "Ticket Quantity: " + ticketQuantity + "\n" +
               "Reminder: " + (needReminder ? "Yes" : "No");
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:35:05
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample8\src\FJC.java:183: 错误: 找不到符号
        for (MovieShow movieShow : this.movieShows) {
                                       ^
  符号: 变量 movieShows
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample8\src\FJC.java:226: 错误: 找不到符号
        for (MovieShow movieShow : this.movieShows) {
                                       ^
  符号: 变量 movieShows
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample8\src\FJC.java:228: 错误: 找不到符号
            if (newStartTime.isAfter(movieShowStartTime) && newStartTime.isBefore(movieShowEndTime)) {
                                                                                  ^
  符号:   变量 movieShowEndTime
  位置: 类 MovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample8\src\FJC.java:232: 错误: 找不到符号
        this.movieShows.add(new MovieShow(startTime, endTime, availableTickets));
            ^
  符号: 变量 movieShows
4 个错误
=== END COMPILE LOG ===*/
