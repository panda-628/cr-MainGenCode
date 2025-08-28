import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a movie with its details.
 */
 class Movie {
    private String title;
    private List<MovieShow> movieShows = new ArrayList<>();

    /**
     * Constructor to initialize the movie title.
     * @param title The title of the movie.
     */
public Movie() {
    }
    public Movie(String title) {
        this.title = title;
    }

    /**
     * Getter for the movie title.
     * @return The title of the movie.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Setter for the movie title.
     * @param title The title of the movie.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Getter for the list of movie shows.
     * @return The list of movie shows.
     */
    public List<MovieShow> getMovieShows() {
        return movieShows;
    }

    /**
     * Adds a movie show to the list.
     * @param movieShow The movie show to add.
     */
    public void addMovieShow(MovieShow movieShow) {
        movieShows.add(movieShow);
        movieShow.setMovie(this);
    }

    /**
     * Checks if there is a conflict with the existing movie shows.
     * @param showTime The time of the new movie show.
     * @return true if there is a conflict, false otherwise.
     */
    public boolean hasConflict(LocalDateTime showTime) {
        for (MovieShow movieShow : movieShows) {
            if (movieShow.getStartTime().equals(showTime)) {
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a movie show with its details.
 */
 class MovieShow {
    private LocalDateTime startTime;
    private int availableTickets;
    private Movie movie;
    private List<Ticket> tickets = new ArrayList<>();

    /**
     * Constructor to initialize the movie show details.
     * @param startTime The start time of the movie show.
     * @param availableTickets The number of available tickets.
     */
public MovieShow() {
    }
    public MovieShow(LocalDateTime startTime, int availableTickets) {
        this.startTime = startTime;
        this.availableTickets = availableTickets;
    }

    /**
     * Getter for the start time of the movie show.
     * @return The start time of the movie show.
     */
    public LocalDateTime getStartTime() {
        return startTime;
    }

    /**
     * Getter for the available tickets.
     * @return The available tickets.
     */
    public int getAvailableTickets() {
        return availableTickets;
    }

    /**
     * Getter for the movie.
     * @return The movie associated with this movie show.
     */
    public Movie getMovie() {
        return movie;
    }

    /**
     * Setter for the movie.
     * @param movie The movie associated with this movie show.
     */
    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    /**
     * Getter for the list of tickets.
     * @return The list of tickets.
     */
    public List<Ticket> getTickets() {
        return tickets;
    }

    /**
     * Adds a ticket to the list.
     * @param ticket The ticket to add.
     */
    public void addTicket(Ticket ticket) {
        tickets.add(ticket);
    }

    /**
     * Checks if the order can be fulfilled.
     * @param numberOfTickets The number of tickets to order.
     * @return true if the order can be fulfilled, false otherwise.
     */
    public boolean canFulfillOrder(int numberOfTickets) {
        return numberOfTickets > 0 && numberOfTickets <= availableTickets && LocalDateTime.now().isBefore(startTime.minusMinutes(15));
    }

    /**
     * Processes an order for this movie show.
     * @param user The user placing the order.
     * @param numberOfTickets The number of tickets to order.
     * @param needReminder Whether the user needs a reminder.
     * @return true if the order is processed successfully, false otherwise.
     */
    public boolean processOrder(User user, int numberOfTickets, boolean needReminder) {
        if (!canFulfillOrder(numberOfTickets)) {
            return false;
        }

        availableTickets -= numberOfTickets;
        for (int i = 0; i < numberOfTickets; i++) {
            tickets.add(new Ticket(user, this));
        }

        return true;
    }
}

/**
 * Represents a user with their details.
 */
 class User {
    private String name;
    private String email;

    /**
     * Constructor to initialize the user details.
     * @param name The name of the user.
     * @param email The email of the user.
     */
public User() {
    }
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    /**
     * Getter for the name of the user.
     * @return The name of the user.
     */
    public String getName() {
        return name;
    }

    /**
     * Getter for the email of the user.
     * @return The email of the user.
     */
    public String getEmail() {
        return email;
    }
}

/**
 * Represents a ticket with its details.
 */
 class Ticket {
    private User user;
    private MovieShow movieShow;

    /**
     * Constructor to initialize the ticket details.
     * @param user The user who bought the ticket.
     * @param movieShow The movie show associated with the ticket.
     */
public Ticket() {
    }
    public Ticket(User user, MovieShow movieShow) {
        this.user = user;
        this.movieShow = movieShow;
    }

    /**
     * Getter for the user who bought the ticket.
     * @return The user who bought the ticket.
     */
    public User getUser() {
        return user;
    }

    /**
     * Getter for the movie show associated with the ticket.
     * @return The movie show associated with the ticket.
     */
    public MovieShow getMovieShow() {
        return movieShow;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:01:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
