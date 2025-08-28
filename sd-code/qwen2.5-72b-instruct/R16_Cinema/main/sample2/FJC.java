import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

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
     * Adds a new movie show for a film.
     * @param startTime The start time of the new movie show.
     * @param totalTickets The total number of tickets for the new movie show.
     * @return True if the new show was added successfully, false if there is a conflict.
     */
    public boolean addNewMovieShow(LocalDateTime startTime, int totalTickets) {
        for (MovieShow show : shows) {
            if (show.getStartTime().isEqual(startTime) || (show.getStartTime().isBefore(startTime) && startTime.isBefore(show.getStartTime().plusMinutes(15)))) {
                return false;
            }
        }
        MovieShow newShow = new MovieShow(this, startTime, totalTickets);
        shows.add(newShow);
        return true;
    }

    /**
     * Calculates the attendance rate for the film.
     * @return The attendance rate as a double.
     */
    public double calculateAttendanceRate() {
        int totalOrderedTickets = 0;
        int totalTickets = 0;
        LocalDateTime now = LocalDateTime.now();
        for (MovieShow show : shows) {
            if (show.getStartTime().isBefore(now)) {
                totalOrderedTickets += show.getOrderedTickets();
                totalTickets += show.getTotalTickets();
            }
        }
        return totalTickets == 0 ? 0 : (double) totalOrderedTickets / totalTickets;
    }
}

 class MovieShow {
    private Movie movie;
    private LocalDateTime startTime;
    private int totalTickets;
    private int orderedTickets;

public MovieShow() {
        this.orderedTickets = 0;
    }
    public MovieShow(Movie movie, LocalDateTime startTime, int totalTickets) {
        this.movie = movie;
        this.startTime = startTime;
        this.totalTickets = totalTickets;
        this.orderedTickets = 0;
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
     * Checks if an order can be fulfilled.
     * @param ticketQuantity The number of tickets to be ordered.
     * @param currentTime The current time.
     * @return True if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasibility(int ticketQuantity, LocalDateTime currentTime) {
        return ticketQuantity > 0 && ticketQuantity <= (totalTickets - orderedTickets) && !currentTime.isAfter(startTime.minusMinutes(15));
    }

    /**
     * Reserves the specified number of tickets.
     * @param ticketQuantity The number of tickets to reserve.
     */
    public void reserveTickets(int ticketQuantity) {
        this.orderedTickets += ticketQuantity;
    }
}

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

 class Order {
    private User user;
    private MovieShow movieShow;
    private int ticketQuantity;
    private boolean needsReminder;

public Order() {
    }
    public Order(User user, MovieShow movieShow, int ticketQuantity, boolean needsReminder) {
        this.user = user;
        this.movieShow = movieShow;
        this.ticketQuantity = ticketQuantity;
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
}

 class Confirmation {
    private Order order;
    private String message;

public Confirmation() {
    }
    public Confirmation(Order order) {
        this.order = order;
        this.message = createConfirmationMessage(order);
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Creates a confirmation message with order details.
     * @param order The order to create a confirmation for.
     * @return The confirmation message.
     */
    private String createConfirmationMessage(Order order) {
        return "Thank you, " + order.getUser().getName() + "! Your order for " + order.getTicketQuantity() +
               " ticket(s) for the movie '" + order.getMovieShow().getMovie().getTitle() + "' at " +
               order.getMovieShow().getStartTime() + " has been confirmed. " +
               (order.isNeedsReminder() ? "You will receive a reminder email." : "");
    }
}

 class Ticket {
    private int id;
    private Order order;

public Ticket() {
    }
    public Ticket(int id, Order order) {
        this.id = id;
        this.order = order;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}

 class MovieBookingSystem {
    /**
     * Processes a movie show order for a user.
     * @param user The user placing the order.
     * @param movieShow The movie show to order tickets for.
     * @param ticketQuantity The number of tickets to order.
     * @param needsReminder Whether the user wants a reminder email.
     * @param currentTime The current time.
     * @return True if the order was processed successfully, false otherwise.
     */
public MovieBookingSystem() {
    }
    public boolean processMovieShowOrder(User user, MovieShow movieShow, int ticketQuantity, boolean needsReminder, LocalDateTime currentTime) {
        if (user == null || movieShow == null || ticketQuantity <= 0) {
            return false;
        }

        if (!movieShow.checkOrderFeasibility(ticketQuantity, currentTime)) {
            return false;
        }

        try {
            movieShow.reserveTickets(ticketQuantity);
            Order order = new Order(user, movieShow, ticketQuantity, needsReminder);
            Confirmation confirmation = new Confirmation(order);
            System.out.println(confirmation.getMessage());
            return true;
        } catch (Exception e) {
            // Rollback changes
            movieShow.setOrderedTickets(movieShow.getOrderedTickets() - ticketQuantity);
            return false;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:16:34
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
