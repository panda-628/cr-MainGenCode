import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user with name and email.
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

    /**
     * Validates user input for order information.
     * @param name The user's name.
     * @param email The user's email.
     * @param numberOfTickets The number of tickets to be ordered.
     * @return true if the information is valid, false otherwise.
     */
    public boolean validateOrderInformation(String name, String email, int numberOfTickets) {
        return name != null && !name.isEmpty() &&
               email != null && !email.isEmpty() &&
               numberOfTickets > 0;
    }
}

/**
 * Represents a movie with a title and a list of movie shows.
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
    }

    /**
     * Calculates the attendance rate for the movie.
     * @return The attendance rate.
     */
    public double calculateAttendanceRate() {
        LocalDateTime now = LocalDateTime.now();
        int totalTickets = 0;
        int orderedTickets = 0;

        for (MovieShow movieShow : movieShows) {
            totalTickets += movieShow.getAvailableTickets();
            if (movieShow.getStartTime().isBefore(now)) {
                orderedTickets += movieShow.getBookedTickets();
            }
        }

        if (totalTickets == 0) {
            return 0;
        }

        return (double) orderedTickets / totalTickets;
    }
}

/**
 * Represents a movie show with a start time, available tickets, and a list of tickets.
 */
 class MovieShow {
    private LocalDateTime startTime;
    private int availableTickets;
    private int bookedTickets;
    private List<Ticket> tickets;

    // Getters and Setters
public MovieShow() {
    }
    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public int getAvailableTickets() {
        return availableTickets;
    }

    public void setAvailableTickets(int availableTickets) {
        this.availableTickets = availableTickets;
    }

    public int getBookedTickets() {
        return bookedTickets;
    }

    public void setBookedTickets(int bookedTickets) {
        this.bookedTickets = bookedTickets;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }

    public void addTicket(Ticket ticket) {
        if (tickets == null) {
            tickets = new ArrayList<>();
        }
        tickets.add(ticket);
    }

    /**
     * Checks if the order can be fulfilled.
     * @param numberOfTickets The number of tickets to be ordered.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean validateOrderFeasibility(int numberOfTickets) {
        return numberOfTickets > 0 && 
               numberOfTickets <= availableTickets && 
               LocalDateTime.now().isBefore(startTime.minusMinutes(15));
    }

    /**
     * Reserves the specified number of tickets and generates an order.
     * @param user The user placing the order.
     * @param numberOfTickets The number of tickets to be ordered.
     * @param reminderNeeded Whether a reminder is needed.
     * @return true if the reservation is successful, false otherwise.
     */
    public boolean reserveTickets(User user, int numberOfTickets, boolean reminderNeeded) {
        if (!validateOrderFeasibility(numberOfTickets)) {
            return false;
        }

        bookedTickets += numberOfTickets;
        availableTickets -= numberOfTickets;

        for (int i = 0; i < numberOfTickets; i++) {
            addTicket(new Ticket(this, user.getEmail()));
        }

        return true;
    }
}

/**
 * Represents a ticket with a ticket ID, movie show, user email, and booked time.
 */
 class Ticket {
    private String ticketId;
    private MovieShow movieShow;
    private String userEmail;
    private LocalDateTime bookedTime;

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

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public LocalDateTime getBookedTime() {
        return bookedTime;
    }

    public void setBookedTime(LocalDateTime bookedTime) {
        this.bookedTime = bookedTime;
    }

    /**
     * Generates a unique ticket ID.
     * @return The generated ticket ID.
     */
    public String generateTicketId() {
        return "TICKET-" + System.currentTimeMillis();
    }
}

/**
 * Represents an order with a user, movie show, number of tickets, and reminder needed.
 */
 class Order {
    private User user;
    private MovieShow movieShow;
    private int numberOfTickets;
    private boolean reminderNeeded;

    // Getters and Setters
public Order() {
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

    /**
     * Generates a confirmation message with booking details.
     * @return The confirmation message.
     */
    public String generateConfirmation() {
        return "Order Confirmation:\n" +
               "User: " + user.getName() + "\n" +
               "Email: " + user.getEmail() + "\n" +
               "Movie Show: " + movieShow.getStartTime() + "\n" +
               "Number of Tickets: " + numberOfTickets + "\n" +
               "Reminder Needed: " + reminderNeeded;
    }
}

/**
 * Utility class for date operations.
 */
 class DateUtils {
    /**
     * Checks if the current time is before the movie show start time by 15 minutes.
     * @param startTime The start time of the movie show.
     * @return true if the current time is before the movie show start time by 15 minutes, false otherwise.
     */
public DateUtils() {
    }
    public static boolean isBeforeBy15Minutes(LocalDateTime startTime) {
        return LocalDateTime.now().isBefore(startTime.minusMinutes(15));
    }

    /**
     * Checks if the current time is before the movie show start time.
     * @param startTime The start time of the movie show.
     * @return true if the current time is before the movie show start time, false otherwise.
     */
    public static boolean isBeforeCurrentTime(LocalDateTime startTime) {
        return LocalDateTime.now().isBefore(startTime);
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:35:07
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample3\src\FJC.java:174: 错误: 无法将类 Ticket中的构造器 Ticket应用到给定类型;
            addTicket(new Ticket(this, user.getEmail()));
                      ^
  需要: 没有参数
  找到:    MovieShow,String
  原因: 实际参数列表和形式参数列表长度不同
1 个错误
=== END COMPILE LOG ===*/
