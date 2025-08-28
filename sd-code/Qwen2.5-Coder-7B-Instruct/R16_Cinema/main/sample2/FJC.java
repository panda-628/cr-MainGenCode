import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a movie with its title and other details.
 */
 class Film {
    private String title;
    private List<MovieShow> movieShows;

    /**
     * Constructs a Film object.
     * @param title The title of the film.
     */
public Film() {
        this.movieShows = new ArrayList<>();
    }
    public Film(String title) {
        this.title = title;
        this.movieShows = new ArrayList<>();
    }

    /**
     * Adds a new movie show to the film.
     * @param movieShow The movie show to add.
     */
    public void addMovieShow(MovieShow movieShow) {
        this.movieShows.add(movieShow);
    }

    /**
     * Returns a list of all movie shows for the film.
     * @return A list of MovieShow objects.
     */
    public List<MovieShow> getMovieShows() {
        return movieShows;
    }

    /**
     * Calculates the attendance rate for the film.
     * @return The attendance rate as a double.
     */
    public double getAttendanceRate() {
        double totalTickets = 0;
        double orderedTickets = 0;
        LocalDateTime now = LocalDateTime.now();

        for (MovieShow movieShow : movieShows) {
            totalTickets += movieShow.getTotalTickets();
            if (movieShow.getStartTime().isBefore(now)) {
                orderedTickets += movieShow.getBookedTickets();
            }
        }

        return totalTickets == 0 ? 0 : orderedTickets / totalTickets;
    }
}

/**
 * Represents a screening of a film with its start time, available tickets, and booked tickets.
 */
 class MovieShow {
    private LocalDateTime startTime;
    private int totalTickets;
    private int bookedTickets;

    /**
     * Constructs a MovieShow object.
     * @param startTime The start time of the movie show.
     * @param totalTickets The total number of tickets available for the movie show.
     */
public MovieShow() {
        this.bookedTickets = 0;
    }
    public MovieShow(LocalDateTime startTime, int totalTickets) {
        this.startTime = startTime;
        this.totalTickets = totalTickets;
        this.bookedTickets = 0;
    }

    /**
     * Checks if an order can be fulfilled.
     * @param numberOfTickets The number of tickets to order.
     * @param currentTime The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean isOrderFeasible(int numberOfTickets, String currentTime) {
        LocalDateTime now = LocalDateTime.parse(currentTime);
        return numberOfTickets > 0 && numberOfTickets <= getRemainingTickets() && now.isBefore(startTime.minusMinutes(15));
    }

    /**
     * Adds a ticket to the booked tickets.
     */
    public void addTicket() {
        bookedTickets++;
    }

    /**
     * Removes a ticket from the booked tickets.
     */
    public void removeTicket() {
        if (bookedTickets > 0) {
            bookedTickets--;
        }
    }

    /**
     * Returns the number of remaining tickets.
     * @return The number of remaining tickets.
     */
    public int getRemainingTickets() {
        return totalTickets - bookedTickets;
    }

    /**
     * Returns the start time of the movie show.
     * @return The start time as a LocalDateTime object.
     */
    public LocalDateTime getStartTime() {
        return startTime;
    }
}

/**
 * Represents a user's order for tickets, including the user's name, email, number of tickets, and whether a reminder is needed.
 */
 class Order {
    private String name;
    private String email;
    private int numberOfTickets;
    private boolean needReminder;

    /**
     * Constructs an Order object.
     * @param name The user's name.
     * @param email The user's email.
     * @param numberOfTickets The number of tickets to order.
     * @param needReminder Whether a reminder is needed.
     */
public Order() {
    }
    public Order(String name, String email, int numberOfTickets, boolean needReminder) {
        this.name = name;
        this.email = email;
        this.numberOfTickets = numberOfTickets;
        this.needReminder = needReminder;
    }

    /**
     * Processes the order and reserves the tickets.
     * @param film The film associated with the movie show.
     * @param movieShow The movie show to order tickets for.
     * @param currentTime The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return true if the order is processed successfully, false otherwise.
     */
    public boolean processOrder(Film film, MovieShow movieShow, String currentTime) {
        if (name == null || email == null || numberOfTickets <= 0 || !movieShow.isOrderFeasible(numberOfTickets, currentTime)) {
            return false;
        }

        for (int i = 0; i < numberOfTickets; i++) {
            movieShow.addTicket();
        }

        return true;
    }

    /**
     * Generates a confirmation message with details of the order and movie show.
     * @return The confirmation message as a String.
     */
    public String generateConfirmation() {
        return "Order Confirmed:\nName: " + name + "\nEmail: " + email + "\nNumber of Tickets: " + numberOfTickets + "\nReminder: " + needReminder;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:35:00
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample2\src\FJC.java:47: 错误: 找不到符号
            totalTickets += movieShow.getTotalTickets();
                                     ^
  符号:   方法 getTotalTickets()
  位置: 类型为MovieShow的变量 movieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample2\src\FJC.java:49: 错误: 找不到符号
                orderedTickets += movieShow.getBookedTickets();
                                           ^
  符号:   方法 getBookedTickets()
  位置: 类型为MovieShow的变量 movieShow
2 个错误
=== END COMPILE LOG ===*/
