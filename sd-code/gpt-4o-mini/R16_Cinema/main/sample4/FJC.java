import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a movie with associated movie shows.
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

    public void addMovieShow(MovieShow movieShow) {
        this.movieShows.add(movieShow);
        movieShow.setMovie(this); // Set back-reference
    }

    /**
     * Calculate the attendance rate for this movie.
     * @param currentTime The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return The attendance rate as a double.
     */
    public double calculateAttendanceRate(String currentTime) {
        double totalTickets = 0;
        double orderedTickets = 0;

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date now = dateFormat.parse(currentTime);
            for (MovieShow show : movieShows) {
                if (show.getStartTime().before(now)) {
                    totalTickets += show.getTotalTickets();
                    orderedTickets += show.getOrderedTickets();
                }
            }
        } catch (ParseException e) {
            e.printStackTrace(); // Handle parse exception
        }

        return totalTickets == 0 ? 0 : orderedTickets / totalTickets;
    }
}

/**
 * Represents a specific showing of a movie.
 */
class MovieShow {
    private Date startTime;
    private int totalTickets;
    private int orderedTickets;
    private Movie movie;

public MovieShow() {
        this.orderedTickets = 0;
    }
    public MovieShow(Date startTime, int totalTickets) {
        this.startTime = startTime;
        this.totalTickets = totalTickets;
        this.orderedTickets = 0;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public int getOrderedTickets() {
        return orderedTickets;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    /**
     * Check if the order can be fulfilled.
     * @param numberOfTickets The number of tickets requested.
     * @param currentTime The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return true if the order can be fulfilled; false otherwise.
     */
    public boolean checkOrderFeasibility(int numberOfTickets, String currentTime) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date now = dateFormat.parse(currentTime);
            Date orderDeadline = new Date(startTime.getTime() - 15 * 60 * 1000); // 15 minutes before showtime

            return numberOfTickets > 0 &&
                   numberOfTickets <= (totalTickets - orderedTickets) &&
                   now.before(orderDeadline;
        } catch (ParseException e) {
            e.printStackTrace(); // Handle parse exception
        }
        return false;
    }

    /**
     * Reserve tickets for this showing.
     * @param numberOfTickets The number of tickets to reserve.
     * @return true if tickets were reserved successfully; false otherwise.
     */
    public boolean reserveTickets(int numberOfTickets) {
        if (checkOrderFeasibility(numberOfTickets, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()))) {
            orderedTickets += numberOfTickets;
            return true;
        }
        return false;
    }
}

/**
 * Represents a user making a ticket order.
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

    /**
     * Process a movie ticket order for the user.
     * @param movieShow The movie show the user wants to order tickets for.
     * @param numberOfTickets The number of tickets requested.
     * @param reminder True if the user wants a reminder email; false otherwise.
     * @return A confirmation message or an error message.
     */
    public String processOrder(MovieShow movieShow, int numberOfTickets, boolean reminder) {
        if (movieShow.reserveTickets(numberOfTickets)) {
            return createConfirmation(movieShow, numberOfTickets, reminder);
        }
        return "Error: Unable to reserve tickets. Please reduce the number of tickets or select a different show.";
    }

    /**
     * Create a confirmation for the order.
     * @param movieShow The movie show for which tickets were reserved.
     * @param numberOfTickets The number of tickets reserved.
     * @param reminder True if a reminder email is requested.
     * @return A confirmation message with the details.
     */
    private String createConfirmation(MovieShow movieShow, int numberOfTickets, boolean reminder) {
        String confirmation = "Order Confirmation:\n" +
                              "Name: " + name + "\n" +
                              "Email: " + email + "\n" +
                              "Movie: " + movieShow.getMovie().getTitle() + "\n" +
                              "Show Time: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(movieShow.getStartTime()) + "\n" +
                              "Tickets: " + numberOfTickets + "\n" +
                              (reminder ? "Reminder: Yes" : "Reminder: No") + "\n";
        return confirmation;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:30:49
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R16_Cinema_sample4\src\FJC.java:115: 错误: 需要')'或','
                   now.before(orderDeadline;
                                           ^
1 个错误
=== END COMPILE LOG ===*/
