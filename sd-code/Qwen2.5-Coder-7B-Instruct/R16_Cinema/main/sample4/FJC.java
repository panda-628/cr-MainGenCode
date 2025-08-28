import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a movie.
 */
 class Movie {
    private String title;
    private String description;
    private List<MovieShow> movieShows;

public Movie() {
        this.movieShows = new ArrayList<>();
    }
    public Movie(String title, String description) {
        this.title = title;
        this.description = description;
        this.movieShows = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<MovieShow> getMovieShows() {
        return movieShows;
    }

    public void setMovieShows(List<MovieShow> movieShows) {
        this.movieShows = movieShows;
    }

    /**
     * Adds a new movie show to the movie.
     * @param startTime The start time of the movie show.
     * @param availableTickets The number of available tickets.
     * @return true if the movie show is added successfully, false otherwise.
     */
    public boolean addMovieShow(LocalDateTime startTime, int availableTickets) {
        for (MovieShow show : movieShows) {
            if (show.getStartTime().equals(startTime)) {
                return false;
            }
        }
        movieShows.add(new MovieShow(this, startTime, availableTickets));
        return true;
    }
}

/**
 * Represents a movie show.
 */
 class MovieShow {
    private Movie movie;
    private LocalDateTime startTime;
    private int availableTickets;
    private List<TicketOrder> orders;

public MovieShow() {
        this.orders = new ArrayList<>();
    }
    public MovieShow(Movie movie, LocalDateTime startTime, int availableTickets) {
        this.movie = movie;
        this.startTime = startTime;
        this.availableTickets = availableTickets;
        this.orders = new ArrayList<>();
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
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

    public List<TicketOrder> getOrders() {
        return orders;
    }

    public void setOrders(List<TicketOrder> orders) {
        this.orders = orders;
    }

    /**
     * Checks if the order is feasible.
     * @param numberOfTickets The number of tickets to order.
     * @param currentTime The current time.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasibility(int numberOfTickets, LocalDateTime currentTime) {
        return numberOfTickets > 0 && numberOfTickets <= availableTickets && currentTime.isBefore(startTime.minusMinutes(15));
    }

    /**
     * Processes a ticket order.
     * @param order The ticket order to process.
     * @return true if the order is processed successfully, false otherwise.
     */
    public boolean processOrder(TicketOrder order) {
        if (!checkOrderFeasibility(order.getNumberOfTickets(), LocalDateTime.now())) {
            return false;
        }
        availableTickets -= order.getNumberOfTickets();
        orders.add(order);
        return true;
    }

    /**
     * Creates a confirmation message for the order.
     * @return The confirmation message.
     */
    public String createConfirmation() {
        StringBuilder confirmation = new StringBuilder();
        confirmation.append("Order Confirmed:\n");
        confirmation.append("Movie Title: ").append(movie.getTitle()).append("\n");
        confirmation.append("Show Time: ").append(startTime).append("\n");
        confirmation.append("Number of Tickets: ").append(orders.size()).append("\n");
        confirmation.append("User Name: ").append(orders.get(0).getUserName()).append("\n");
        confirmation.append("Email: ").append(orders.get(0).getEmail()).append("\n");
        confirmation.append("Reminder: ").append(orders.get(0).isReminderNeeded() ? "Yes" : "No").append("\n");
        return confirmation.toString();
    }
}

/**
 * Represents a ticket order.
 */
 class TicketOrder {
    private String userName;
    private String email;
    private int numberOfTickets;
    private boolean reminderNeeded;

public TicketOrder() {
    }
    public TicketOrder(String userName, String email, int numberOfTickets, boolean reminderNeeded) {
        this.userName = userName;
        this.email = email;
        this.numberOfTickets = numberOfTickets;
        this.reminderNeeded = reminderNeeded;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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
}

/**
 * Represents the movie store system.
 */
 class MovieStore {
    private List<Movie> movies;

    public MovieStore() {
        this.movies = new ArrayList<>();
    }

    public List<Movie> getMovies() {
        return movies;
    }

    public void setMovies(List<Movie> movies) {
        this.movies = movies;
    }

    /**
     * Calculates the attendance rate for a movie.
     * @param movie The movie to calculate the attendance rate for.
     * @return The attendance rate.
     */
    public double calculateAttendanceRate(Movie movie) {
        int totalTickets = 0;
        int orderedTickets = 0;
        LocalDateTime now = LocalDateTime.now();
        for (MovieShow show : movie.getMovieShows()) {
            totalTickets += show.getAvailableTickets() + show.getOrders().size();
            if (show.getStartTime().isBefore(now) || show.getStartTime().isEqual(now)) {
                orderedTickets += show.getOrders().size();
            }
        }
        return totalTickets == 0 ? 0 : (double) orderedTickets / totalTickets;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:02:47
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
