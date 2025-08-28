import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a movie with its title and associated movie shows.
 */
class Movie {
    private String title;
    private List<MovieShow> movieShows;

public Movie() {
        this.movieShows = new ArrayList<>();
    }
    public Movie(String title) {
        this.title = title;
        this.movieShows = new ArrayList<>();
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

    /**
     * Adds a movie show to the movie if there is no conflict.
     * @param newShow The new movie show to add.
     * @return true if added successfully, false if there is a conflict.
     */
    public boolean addMovieShow(MovieShow newShow) {
        for (MovieShow show : movieShows) {
            if (show.getDateTime().equals(newShow.getDateTime())) {
                return false; // Conflict detected
            }
        }
        movieShows.add(newShow);
        return true;
    }
}

/**
 * Represents a specific showing of a movie.
 */
class MovieShow {
    private LocalDateTime dateTime;
    private int totalTickets;
    private int orderedTickets;

public MovieShow() {
        this.orderedTickets = 0;
    }
    public MovieShow(LocalDateTime dateTime, int totalTickets) {
        this.dateTime = dateTime;
        this.totalTickets = totalTickets;
        this.orderedTickets = 0;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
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

    /**
     * Reserves tickets for this movie show.
     * @param tickets The number of tickets to reserve.
     * @return true if successful, false if insufficient tickets.
     */
    public boolean reserveTickets(int tickets) {
        if (tickets <= totalTickets - orderedTickets) {
            orderedTickets += tickets;
            return true;
        }
        return false;
    }
}

/**
 * Represents a user's order for movie tickets.
 */
class Order {
    private String name;
    private String email;
    private int tickets;
    private boolean reminder;
    private MovieShow movieShow;

public Order() {
    }
    public Order(String name, String email, int tickets, boolean reminder, MovieShow movieShow) {
        this.name = name;
        this.email = email;
        this.tickets = tickets;
        this.reminder = reminder;
        this.movieShow = movieShow;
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

    public int getTickets() {
        return tickets;
    }

    public void setTickets(int tickets) {
        this.tickets = tickets;
    }

    public boolean isReminder() {
        return reminder;
    }

    public void setReminder(boolean reminder) {
        this.reminder = reminder;
    }

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public void setMovieShow(MovieShow movieShow) {
        this.movieShow = movieShow;
    }
}

/**
 * Manages operations related to movies, movie shows, and orders.
 */
class SystemManager {
    private List<Movie> movies;

    public SystemManager() {
        this.movies = new ArrayList<>();
    }

    public List<Movie> getMovies() {
        return movies;
    }

    public void setMovies(List<Movie> movies) {
        this.movies = movies;
    }

    /**
     * Checks if an order is feasible.
     * @param movieShow The movie show for which tickets are being ordered.
     * @param tickets The number of tickets requested.
     * @param currentDateTime The current date and time.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasibility(MovieShow movieShow, int tickets, LocalDateTime currentDateTime) {
        if (tickets <= 0 || tickets > movieShow.getTotalTickets() - movieShow.getOrderedTickets()) {
            return false; // Invalid ticket quantity
        }
        LocalDateTime showTime = movieShow.getDateTime();
        LocalDateTime cutoffTime = showTime.minusMinutes(15);
        return !currentDateTime.isAfter(cutoffTime); // Must be before 15 minutes prior to show time
    }

    /**
     * Calculates the attendance rate for a movie.
     * @param movie The movie for which the attendance rate is calculated.
     * @param currentDateTime The current date and time.
     * @return The attendance rate as a percentage.
     */
    public double calculateAttendanceRate(Movie movie, LocalDateTime currentDateTime) {
        int totalTickets = 0;
        int orderedTickets = 0;
        for (MovieShow show : movie.getMovieShows()) {
            if (show.getDateTime().isBefore(currentDateTime)) {
                totalTickets += show.getTotalTickets();
                orderedTickets += show.getOrderedTickets();
            }
        }
        return totalTickets == 0 ? 0 : (double) orderedTickets / totalTickets * 100;
    }

    /**
     * Processes a movie show order.
     * @param name The user's name.
     * @param email The user's email.
     * @param tickets The number of tickets requested.
     * @param reminder Whether a reminder is needed.
     * @param movieShow The movie show for which tickets are being ordered.
     * @param currentDateTime The current date and time.
     * @return A confirmation message if successful, or an error message if failed.
     */
    public String processOrder(String name, String email, int tickets, boolean reminder, MovieShow movieShow, LocalDateTime currentDateTime) {
        if (name == null || name.isEmpty() || email == null || email.isEmpty() || tickets <= 0) {
            return "Invalid order information.";
        }
        if (!checkOrderFeasibility(movieShow, tickets, currentDateTime)) {
            return "Order not feasible due to timing or ticket availability.";
        }
        if (!movieShow.reserveTickets(tickets)) {
            return "Insufficient tickets available.";
        }
        Order order = new Order(name, email, tickets, reminder, movieShow);
        return createConfirmation(order);
    }

    /**
     * Creates a confirmation message for a successful order.
     * @param order The order for which the confirmation is created.
     * @return A confirmation message with order details.
     */
    public String createConfirmation(Order order) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String showTime = order.getMovieShow().getDateTime().format(formatter);
        return "Order Confirmation:\n" +
               "Name: " + order.getName() + "\n" +
               "Email: " + order.getEmail() + "\n" +
               "Tickets: " + order.getTickets() + "\n" +
               "Reminder: " + (order.isReminder() ? "Yes" : "No") + "\n" +
               "Movie Show Time: " + showTime;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:00:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
