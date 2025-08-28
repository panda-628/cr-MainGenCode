import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a Movie with a title and associated shows.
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

    public void addShow(MovieShow show) {
        this.shows.add(show);
    }
}

/**
 * Represents a show of a movie.
 */
class MovieShow {
    private String startTime;
    private int totalTickets;
    private int orderedTickets;

public MovieShow() {
        this.orderedTickets = 0;
    }
    public MovieShow(String startTime, int totalTickets) {
        this.startTime = startTime;
        this.totalTickets = totalTickets;
        this.orderedTickets = 0;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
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

    /**
     * Check if the order is feasible based on ticket availability and timing.
     * @param numberOfTickets The number of tickets requested.
     * @param currentTime The current date and time.
     * @return true if the order can be fulfilled, false otherwise.
     */
    public boolean checkOrderFeasibility(int numberOfTickets, String currentTime) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date currentDate = sdf.parse(currentTime);
            Date showDate = sdf.parse(startTime);
            long timeDifference = showDate.getTime() - currentDate.getTime();
            return numberOfTickets > 0 && numberOfTickets <= (totalTickets - orderedTickets) &&
                   timeDifference > 15 * 60 * 1000; // 15 minutes in milliseconds
        } catch (ParseException e) {
            return false; // Invalid date format
        }
    }

    /**
     * Calculate the attendance rate for the show.
     * @return The attendance rate as a float.
     */
    public float calculateAttendanceRate() {
        if (totalTickets == 0) {
            return 0;
        }
        return (float) orderedTickets / totalTickets;
    }

    /**
     * Reserve the requested number of tickets if feasible.
     * @param numberOfTickets The number of tickets to reserve.
     * @return true if tickets are reserved successfully, false otherwise.
     */
    public boolean reserveTickets(int numberOfTickets) {
        if (checkOrderFeasibility(numberOfTickets, startTime)) {
            orderedTickets += numberOfTickets;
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
    private int numberOfTickets;
    private boolean reminderNeeded;

    public Order(String name, String email, int numberOfTickets, boolean reminderNeeded) {
        this.name = name;
        this.email = email;
        this.numberOfTickets = numberOfTickets;
        this.reminderNeeded = reminderNeeded;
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
     * Validate the order information.
     * @return true if the order information is valid, false otherwise.
     */
    public boolean validateOrder() {
        return name != null && !name.isEmpty() &&
               email != null && email.contains("@") &&
               numberOfTickets > 0;
    }
}

/**
 * Manages movie shows and user orders.
 */
class Cinema {
    private List<Movie> movies;

    public Cinema() {
        this.movies = new ArrayList<>();
    }

    public List<Movie> getMovies() {
        return movies;
    }

    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    /**
     * Add a new movie show for a film.
     * @param movie The movie to which the show will be added.
     * @param newShow The new show to be added.
     * @return true if the show was added successfully, false if there is a conflict.
     */
    public boolean addMovieShow(Movie movie, MovieShow newShow) {
        for (MovieShow show : movie.getShows()) {
            if (show.getStartTime().equals(newShow.getStartTime())) {
                return false; // Conflict with existing show
            }
        }
        movie.addShow(newShow);
        return true;
    }

    /**
     * Process a movie show order for a user.
     * @param movieShow The movie show for which tickets are being ordered.
     * @param order The order containing user details and ticket request.
     * @return true if the order was processed successfully, false otherwise.
     */
    public boolean processOrder(MovieShow movieShow, Order order) {
        if (!order.validateOrder()) {
            return false; // Invalid order information
        }
        return movieShow.reserveTickets(order.getNumberOfTickets());
    }

    /**
     * Create a confirmation message for a successful order.
     * @param order The order that was processed.
     * @param movieShow The movie show for which tickets were ordered.
     * @return A confirmation message summarizing the order details.
     */
    public String createConfirmation(Order order, MovieShow movieShow) {
        return "Order Confirmation: \n" +
               "Name: " + order.getName() + "\n" +
               "Email: " + order.getEmail() + "\n" +
               "Tickets Ordered: " + order.getNumberOfTickets() + "\n" +
               "Show Time: " + movieShow.getStartTime() + "\n" +
               (order.isReminderNeeded() ? "Reminder: Yes" : "Reminder: No");
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:56:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
