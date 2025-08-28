import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user who can book tickets.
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
 * Represents a movie with its title and other details.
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
     * Adds a new movie show for this film.
     * @param show The new movie show to add.
     * @return true if the show was added successfully, false if there is a conflict.
     */
    public boolean addShow(MovieShow show) {
        for (MovieShow existingShow : shows) {
            if (existingShow.getStartTime().isEqual(show.getStartTime()) || existingShow.getStartTime().isAfter(show.getStartTime())) {
                return false;
            }
        }
        shows.add(show);
        return true;
    }

    /**
     * Calculate the attendance rate for this film.
     * @param currentTime The current time.
     * @return The attendance rate.
     */
    public double calculateAttendanceRate(LocalDateTime currentTime) {
        int totalTickets = 0;
        int orderedTickets = 0;

        for (MovieShow show : shows) {
            if (show.getStartTime().isBefore(currentTime)) {
                totalTickets += show.getTotalTickets();
                orderedTickets += show.getOrderedTickets();
            }
        }

        if (totalTickets == 0) {
            return 0;
        }

        return (double) orderedTickets / totalTickets;
    }
}

/**
 * Represents a specific showing of a movie at a particular date and time.
 */
class MovieShow {
    private LocalDateTime startTime;
    private int totalTickets;
    private int orderedTickets;
    private List<Ticket> tickets;
    private Movie movie;

public MovieShow() {
        this.orderedTickets = 0;
        this.tickets = new ArrayList<>();
    }
    public MovieShow(LocalDateTime startTime, int totalTickets, Movie movie) {
        this.startTime = startTime;
        this.totalTickets = totalTickets;
        this.orderedTickets = 0;
        this.tickets = new ArrayList<>();
        this.movie = movie;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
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

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    /**
     * Check if an order can be fulfilled.
     * @param ticketQuantity The number of tickets requested.
     * @param currentTime The current time.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasibility(int ticketQuantity, LocalDateTime currentTime) {
        if (ticketQuantity <= 0 || ticketQuantity > (totalTickets - orderedTickets)) {
            return false;
        }
        if (currentTime.plusMinutes(15).isAfter(startTime)) {
            return false;
        }
        return true;
    }

    /**
     * Reserve tickets for this movie show.
     * @param ticketQuantity The number of tickets to reserve.
     * @return true if the tickets were reserved successfully, false otherwise.
     */
    public boolean reserveTickets(int ticketQuantity) {
        if (ticketQuantity + orderedTickets > totalTickets) {
            return false;
        }
        orderedTickets += ticketQuantity;
        for (int i = 0; i < ticketQuantity; i++) {
            tickets.add(new Ticket(this));
        }
        return true;
    }
}

/**
 * Represents a single ticket for a movie show.
 */
class Ticket {
    private MovieShow show;

public Ticket() {
    }
    public Ticket(MovieShow show) {
        this.show = show;
    }

    public MovieShow getShow() {
        return show;
    }

    public void setShow(MovieShow show) {
        this.show = show;
    }
}

/**
 * Represents an order placed by a user for a specific movie show.
 */
class Order {
    private User user;
    private MovieShow show;
    private int ticketQuantity;
    private boolean needsReminder;

public Order() {
    }
    public Order(User user, MovieShow show, int ticketQuantity, boolean needsReminder) {
        this.user = user;
        this.show = show;
        this.ticketQuantity = ticketQuantity;
        this.needsReminder = needsReminder;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public MovieShow getShow() {
        return show;
    }

    public void setShow(MovieShow show) {
        this.show = show;
    }

    public int getTicketQuantity() {
        return ticketQuantity;
    }

    public void setTicketQuantity(int ticketQuantity) {
        this.ticketQuantity = ticketQuantity;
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
        if (user == null || show == null || ticketQuantity <= 0) {
            return false;
        }
        if (!show.checkOrderFeasibility(ticketQuantity, currentTime)) {
            return false;
        }
        if (!show.reserveTickets(ticketQuantity)) {
            return false;
        }
        return true;
    }

    /**
     * Create a confirmation message with the user's order information and movie show details.
     * @return The confirmation message.
     */
    public String createConfirmation() {
        StringBuilder confirmation = new StringBuilder();
        confirmation.append("Order Confirmation:\n");
        confirmation.append("Name: ").append(user.getName()).append("\n");
        confirmation.append("Email: ").append(user.getEmail()).append("\n");
        confirmation.append("Movie: ").append(show.getMovie().getTitle()).append("\n");
        confirmation.append("Show Time: ").append(show.getStartTime().toString()).append("\n");
        confirmation.append("Number of Tickets: ").append(ticketQuantity).append("\n");
        confirmation.append("Reminder Needed: ").append(needsReminder ? "Yes" : "No").append("\n");
        return confirmation.toString();
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:13:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
