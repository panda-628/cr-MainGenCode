import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

 class CinemaSystem {

public CinemaSystem() {
    }
    public static void main(String[] args) {
        // Example usage
    }
}

class User {
    private String name;
    private String email;

public User() {
    }
    public User(String name, String email) {
        this.name = name;
        this.email = email;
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

class Movie {
    private String title;
    private List<MovieShow> shows;

public Movie() {
        this.shows = new ArrayList<>();
    }
    public Movie(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<MovieShow> getShows() {
        return shows;
    }

    public void setShows(List<MovieShow> shows) {
        this.shows = shows;
    }

    /**
     * Adds a new movie show to the list of shows for this movie.
     * @param newShow The new movie show to be added.
     * @return true if the show was added successfully, false if there is a date conflict.
     */
    public boolean addNewMovieShow(MovieShow newShow) {
        for (MovieShow show : shows) {
            if (show.getStartTime().isEqual(newShow.getStartTime()) || show.getStartTime().isAfter(newShow.getStartTime())) {
                return false;
            }
        }
        shows.add(newShow);
        return true;
    }

    /**
     * Calculates the attendance rate for this movie.
     * @param currentTime The current time.
     * @return The attendance rate as a double.
     */
    public double calculateAttendanceRate(LocalDateTime currentTime) {
        int totalTickets = 0;
        int orderedTickets = 0;

        for (MovieShow show : shows) {
            if (!show.getStartTime().isAfter(currentTime)) {
                totalTickets += show.getTotalTickets();
                orderedTickets += show.getOrderedTickets();
            }
        }

        if (totalTickets == 0) {
            return 0.0;
        }

        return (double) orderedTickets / totalTickets;
    }
}

class MovieShow {
    private LocalDateTime startTime;
    private int totalTickets;
    private int orderedTickets;
    private List<Order> orders;

public MovieShow() {
        this.orderedTickets = 0;
        this.orders = new ArrayList<>();
    }
    public MovieShow(LocalDateTime startTime, int totalTickets) {
        this.startTime = startTime;
        this.totalTickets = totalTickets;
        this.orderedTickets = 0;
        this.orders = new ArrayList<>();
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public void setTotalTickets(int totalTickets) {
        this.totalTickets = totalTickets;
    }

    public int getOrderedTickets() {
        return orderedTickets;
    }

    public void setOrderedTickets(int orderedTickets) {
        this.orderedTickets = orderedTickets;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    /**
     * Checks if an order can be fulfilled.
     * @param quantity The number of tickets requested.
     * @param currentTime The current time.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasibility(int quantity, LocalDateTime currentTime) {
        if (quantity <= 0 || quantity > (totalTickets - orderedTickets)) {
            return false;
        }
        return !startTime.isBefore(currentTime.minusMinutes(15));
    }

    /**
     * Processes a movie show order for a user.
     * @param user The user placing the order.
     * @param quantity The number of tickets requested.
     * @param reminderNeeded Whether the user wants a reminder.
     * @param currentTime The current time.
     * @return true if the order is processed successfully, false otherwise.
     */
    public boolean processMovieShowOrder(User user, int quantity, boolean reminderNeeded, LocalDateTime currentTime) {
        if (checkOrderFeasibility(quantity, currentTime)) {
            Order order = new Order(user, this, quantity, reminderNeeded);
            orders.add(order);
            orderedTickets += quantity;
            return true;
        }
        return false;
    }
}

class Order {
    private User user;
    private MovieShow movieShow;
    private int quantity;
    private boolean reminderNeeded;

public Order() {
    }
    public Order(User user, MovieShow movieShow, int quantity, boolean reminderNeeded) {
        this.user = user;
        this.movieShow = movieShow;
        this.quantity = quantity;
        this.reminderNeeded = reminderNeeded;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public void setMovieShow(MovieShow movieShow) {
        this.movieShow = movieShow;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isReminderNeeded() {
        return reminderNeeded;
    }

    public void setReminderNeeded(boolean reminderNeeded) {
        this.reminderNeeded = reminderNeeded;
    }

    /**
     * Creates a confirmation message for the order.
     * @return A string containing the order confirmation details.
     */
    public String createConfirmation() {
        StringBuilder confirmation = new StringBuilder();
        confirmation.append("Order Confirmation:\n");
        confirmation.append("Name: ").append(user.getName()).append("\n");
        confirmation.append("Email: ").append(user.getEmail()).append("\n");
        confirmation.append("Movie: ").append(movieShow.getMovie().getTitle()).append("\n");
        confirmation.append("Show Time: ").append(movieShow.getStartTime()).append("\n");
        confirmation.append("Number of Tickets: ").append(quantity).append("\n");
        confirmation.append("Reminder Needed: ").append(reminderNeeded ? "Yes" : "No").append("\n");
        return confirmation.toString();
    }
}
/*=== COMPILE LOG ===
2025-06-29 11:44:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R16_Cinema_sample10\src\FJC.java:233: 错误: 找不到符号
        confirmation.append("Movie: ").append(movieShow.getMovie().getTitle()).append("\n");
                                                       ^
  符号:   方法 getMovie()
  位置: 类型为MovieShow的变量 movieShow
1 个错误
=== END COMPILE LOG ===*/
