import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user who can book movie tickets.
 */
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

/**
 * Represents a movie that can have multiple shows.
 */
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
     * Add a new movie show for the film.
     * @param showTime The time of the new show.
     * @return true if the show was added successfully, false if there is a conflict.
     */
    public boolean addNewMovieShow(LocalDateTime showTime) {
        for (MovieShow show : shows) {
            if (show.getShowTime().equals(showTime)) {
                return false; // Conflict detected
            }
        }
        shows.add(new MovieShow(this, showTime));
        return true;
    }

    /**
     * Calculate the attendance rate for the film.
     * @param currentTime The current time.
     * @return The attendance rate as a double.
     */
    public double calculateAttendanceRate(LocalDateTime currentTime) {
        int totalTickets = 0;
        int orderedTickets = 0;

        for (MovieShow show : shows) {
            if (show.getShowTime().isBefore(currentTime)) {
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

/**
 * Represents a specific showing of a movie at a particular time.
 */
class MovieShow {
    private Movie movie;
    private LocalDateTime showTime;
    private int totalTickets;
    private int orderedTickets;

public MovieShow() {
        this.orderedTickets = 0;
    }
    public MovieShow(Movie movie, LocalDateTime showTime) {
        this.movie = movie;
        this.showTime = showTime;
        this.totalTickets = 30; // Default total tickets
        this.orderedTickets = 0;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public LocalDateTime getShowTime() {
        return showTime;
    }

    public void setShowTime(LocalDateTime showTime) {
        this.showTime = showTime;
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
     * Check if an order can be fulfilled.
     * @param quantity The number of tickets to order.
     * @param currentTime The current time.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasibility(int quantity, LocalDateTime currentTime) {
        if (quantity <= 0 || quantity > (totalTickets - orderedTickets)) {
            return false;
        }
        if (currentTime.plusMinutes(15).isAfter(showTime)) {
            return false;
        }
        return true;
    }

    /**
     * Reserve tickets for the movie show.
     * @param quantity The number of tickets to reserve.
     * @return true if the tickets were reserved successfully, false otherwise.
     */
    public boolean reserveTickets(int quantity) {
        if (quantity + orderedTickets > totalTickets) {
            return false;
        }
        orderedTickets += quantity;
        return true;
    }
}

/**
 * Represents an order placed by a user for a specific movie show.
 */
class Order {
    private User user;
    private MovieShow movieShow;
    private int numberOfTickets;
    private boolean needsReminder;

public Order() {
    }
    public Order(User user, MovieShow movieShow, int numberOfTickets, boolean needsReminder) {
        this.user = user;
        this.movieShow = movieShow;
        this.numberOfTickets = numberOfTickets;
        this.needsReminder = needsReminder;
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

    public boolean isNeedsReminder() {
        return needsReminder;
    }

    public void setNeedsReminder(boolean needsReminder) {
        this.needsReminder = needsReminder;
    }

    /**
     * Process a movie show order for a user.
     * @param currentTime The current time.
     * @return true if the order was processed successfully, false otherwise.
     */
    public boolean processOrder(LocalDateTime currentTime) {
        if (user == null || movieShow == null || numberOfTickets <= 0) {
            return false;
        }

        if (!movieShow.checkOrderFeasibility(numberOfTickets, currentTime)) {
            return false;
        }

        if (!movieShow.reserveTickets(numberOfTickets)) {
            return false;
        }

        return true;
    }

    /**
     * Create a confirmation message for the order.
     * @return A confirmation message as a string.
     */
    public String createConfirmation() {
        StringBuilder confirmation = new StringBuilder();
        confirmation.append("Order Confirmation:\n");
        confirmation.append("Name: ").append(user.getName()).append("\n");
        confirmation.append("Email: ").append(user.getEmail()).append("\n");
        confirmation.append("Movie: ").append(movieShow.getMovie().getTitle()).append("\n");
        confirmation.append("Show Time: ").append(movieShow.getShowTime()).append("\n");
        confirmation.append("Number of Tickets: ").append(numberOfTickets).append("\n");
        confirmation.append("Needs Reminder: ").append(needsReminder ? "Yes" : "No").append("\n");
        return confirmation.toString();
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:07:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
