import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a film with multiple movies.
 */
 class Film {
    private List<Movie> movies;

    public Film() {
        this.movies = new ArrayList<>();
    }

    public List<Movie> getMovies() {
        return movies;
    }

    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    public void removeMovie(Movie movie) {
        movies.remove(movie);
    }
}

/**
 * Represents a movie with multiple movie shows.
 */
 class Movie {
    private List<MovieShow> shows;

    public Movie() {
        this.shows = new ArrayList<>();
    }

    public List<MovieShow> getShows() {
        return shows;
    }

    public void addShow(MovieShow show) {
        shows.add(show);
    }

    public void removeShow(MovieShow show) {
        shows.remove(show);
    }

    public double getAttendanceRate() {
        LocalDateTime now = LocalDateTime.now();
        int totalTickets = 0;
        int orderedTickets = 0;

        for (MovieShow show : shows) {
            if (show.getStartTime().isAfter(now)) {
                totalTickets += show.getTickets().size();
                orderedTickets += show.getTickets().stream().filter(Ticket::isOrdered).mapToInt(t -> 1).sum();
            }
        }

        if (totalTickets == 0) {
            return 0;
        }

        return (double) orderedTickets / totalTickets;
    }
}

/**
 * Represents a movie show with multiple tickets.
 */
 class MovieShow {
    private List<Ticket> tickets;
    private LocalDateTime startTime;
    private int availableTickets;

public MovieShow() {
        this.tickets = new ArrayList<>();
    }
    public MovieShow(LocalDateTime startTime, int availableTickets) {
        this.tickets = new ArrayList<>();
        this.startTime = startTime;
        this.availableTickets = availableTickets;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void addTicket(Ticket ticket) {
        tickets.add(ticket);
    }

    public void removeTicket(Ticket ticket) {
        tickets.remove(ticket);
    }

    public boolean isOrderFeasible(int numberOfTickets) {
        LocalDateTime now = LocalDateTime.now();
        if (numberOfTickets <= 0 || numberOfTickets > availableTickets || now.isAfter(startTime.minusMinutes(15))) {
            return false;
        }
        return true;
    }

    public boolean processOrder(User user, int numberOfTickets, boolean reminder) {
        if (!isOrderFeasible(numberOfTickets)) {
            return false;
        }

        for (int i = 0; i < numberOfTickets; i++) {
            Ticket ticket = new Ticket(this);
            ticket.setOrdered(true);
            ticket.setReminder(reminder);
            tickets.add(ticket);
            user.addTicket(ticket);
        }

        availableTickets -= numberOfTickets;
        return true;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }
}

/**
 * Represents a user with multiple tickets.
 */
 class User {
    private String name;
    private String email;
    private List<Ticket> tickets;

public User() {
        this.tickets = new ArrayList<>();
    }
    public User(String name, String email) {
        this.name = name;
        this.email = email;
        this.tickets = new ArrayList<>();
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

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void addTicket(Ticket ticket) {
        tickets.add(ticket);
    }

    public void removeTicket(Ticket ticket) {
        tickets.remove(ticket);
    }
}

/**
 * Represents a ticket with a movie show.
 */
 class Ticket {
    private MovieShow movieShow;
    private LocalDateTime orderDate;
    private boolean ordered;
    private boolean reminder;

public Ticket() {
        this.orderDate = LocalDateTime.now();
        this.ordered = false;
        this.reminder = false;
    }
    public Ticket(MovieShow movieShow) {
        this.movieShow = movieShow;
        this.orderDate = LocalDateTime.now();
        this.ordered = false;
        this.reminder = false;
    }

    public String getId() {
        return orderDate.toString();
    }

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public boolean isOrdered() {
        return ordered;
    }

    public void setOrdered(boolean ordered) {
        this.ordered = ordered;
    }

    public boolean isReminderNeeded() {
        return reminder;
    }

    public void setReminder(boolean reminder) {
        this.reminder = reminder;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:01:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
