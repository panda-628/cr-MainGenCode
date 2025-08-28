import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a movie with multiple shows.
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

    public List<MovieShow> getShows() {
        return shows;
    }

    public void addShow(MovieShow show) {
        shows.add(show);
    }

    public MovieShow getShowByDateTime(LocalDateTime dateTime) {
        return shows.stream()
                .filter(show -> show.getDateTime().equals(dateTime))
                .findFirst()
                .orElse(null);
    }
}

/**
 * Represents a movie show with a specific date and time.
 */
 class MovieShow {
    private LocalDateTime dateTime;
    private int totalTickets;
    private List<Ticket> tickets;
    private Movie movie;

public MovieShow() {
        this.tickets = new ArrayList<>();
    }
    public MovieShow(LocalDateTime dateTime, int totalTickets, Movie movie) {
        this.dateTime = dateTime;
        this.totalTickets = totalTickets;
        this.tickets = new ArrayList<>();
        this.movie = movie;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public Movie getMovie() {
        return movie;
    }

    public boolean checkOrderFeasibility(int numberOfTickets) {
        return numberOfTickets > 0 && numberOfTickets <= totalTickets
                && LocalDateTime.now().isBefore(dateTime.minusMinutes(15));
    }

    public boolean reserveTickets(int numberOfTickets) {
        if (checkOrderFeasibility(numberOfTickets)) {
            for (int i = 0; i < numberOfTickets; i++) {
                tickets.add(new Ticket(this));
            }
            return true;
        }
        return false;
    }
}

/**
 * Represents a single ticket for a movie show.
 */
 class Ticket {
    private MovieShow movieShow;
    private String ticketId;

public Ticket() {
        this.ticketId = UUID.randomUUID().toString();
    }
    public Ticket(MovieShow movieShow) {
        this.movieShow = movieShow;
        this.ticketId = UUID.randomUUID().toString();
    }

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public String getTicketId() {
        return ticketId;
    }
}

/**
 * Represents an order for a movie show.
 */
 class Order {
    private String name;
    private String email;
    private int numberOfTickets;
    private boolean reminderNeeded;
    private MovieShow movieShow;
    private List<Ticket> reservedTickets;
    private LocalDateTime orderTime;

    public Order(String name, String email, int numberOfTickets, boolean reminderNeeded, MovieShow movieShow) {
        this.name = name;
        this.email = email;
        this.numberOfTickets = numberOfTickets;
        this.reminderNeeded = reminderNeeded;
        this.movieShow = movieShow;
        this.reservedTickets = new ArrayList<>();
        this.orderTime = LocalDateTime.now();
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public boolean isReminderNeeded() {
        return reminderNeeded;
    }

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public List<Ticket> getReservedTickets() {
        return reservedTickets;
    }

    public LocalDateTime getOrderTime() {
        return orderTime;
    }

    public boolean processOrder() {
        if (movieShow.reserveTickets(numberOfTickets)) {
            for (int i = 0; i < numberOfTickets; i++) {
                reservedTickets.add(new Ticket(movieShow));
            }
            return true;
        }
        return false;
    }

    public String getConfirmation() {
        return "Order Confirmation\n" +
                "Name: " + name + "\n" +
                "Email: " + email + "\n" +
                "Number of Tickets: " + numberOfTickets + "\n" +
                "Reminder Needed: " + reminderNeeded + "\n" +
                "Movie Show: " + movieShow.getDateTime() + "\n" +
                "Tickets: " + reservedTickets.stream().map(Ticket::getTicketId).collect(Collectors.joining(", ")) + "\n" +
                "Order Time: " + orderTime;
    }
}

/**
 * Represents a user with the ability to place orders.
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

    public String getEmail() {
        return email;
    }

    public Order placeOrder(String name, String email, int numberOfTickets, boolean reminderNeeded, MovieShow movieShow) {
        return new Order(name, email, numberOfTickets, reminderNeeded, movieShow);
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:02:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
