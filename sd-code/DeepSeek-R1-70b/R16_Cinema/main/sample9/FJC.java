import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/**
 * Represents a movie show with its details and related orders.
 */
class MovieShow {
    private int id;
    private String filmTitle;
    private Date startTime;
    private int totalTickets;
    private int availableTickets;
    private List<Order> orders;

public MovieShow() {
    }
    public MovieShow(int id, String filmTitle, String startTimeStr) throws Exception {
        this.id = id;
        this.filmTitle = filmTitle;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.startTime = sdf.parse(startTimeStr);
        this.totalTickets = 30; // Default total tickets per show
        this.availableTickets = totalTickets;
        this.orders = new ArrayList<>();
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public String getFilmTitle() {
        return filmTitle;
    }

    public Date getStartTime() {
        return startTime;
    }

    public int getAvailableTickets() {
        return availableTickets;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setAvailableTickets(int availableTickets) {
        this.availableTickets = availableTickets;
    }

    /**
     * Adds an order to the movie show if feasible.
     * 
     * @param order The order to be added.
     * @return True if the order was successfully added, false otherwise.
     */
    public boolean addOrder(Order order) {
        if (order.processOrder()) {
            this.orders.add(order);
            this.availableTickets -= order.getNumberOfTickets();
            return true;
        }
        return false;
    }

    /**
     * Calculates the attendance rate for the movie show.
     * 
     * @param currentTime The current time to compare against the start time.
     * @return The attendance rate as a double.
     */
    public double calculateAttendanceRate(Date currentTime) {
        double totalOrdered = 0;
        double totalShowTickets = 0;

        for (Order order : orders) {
            if (order.getMovieShow().getStartTime().before(currentTime) ||
                    order.getMovieShow().getStartTime().equals(currentTime)) {
                totalOrdered += order.getNumberOfTickets();
            }
            totalShowTickets += order.getMovieShow().totalTickets;
        }

        if (totalShowTickets == 0) {
            return 0.0;
        }
        return (totalOrdered / totalShowTickets) * 100;
    }
}

/**
 * Represents an order for movie tickets.
 */
class Order {
    private int id;
    private String name;
    private String email;
    private int numberOfTickets;
    private boolean reminderNeeded;
    private MovieShow movieShow;
    private List<Ticket> tickets;
    private Confirmation confirmation;

    public Order(int id, String name, String email, int numberOfTickets, boolean reminderNeeded) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.numberOfTickets = numberOfTickets;
        this.reminderNeeded = reminderNeeded;
        this.tickets = new ArrayList<>();
    }

    // Getters and Setters
    public int getId() {
        return id;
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

    public void setMovieShow(MovieShow movieShow) {
        this.movieShow = movieShow;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public Confirmation getConfirmation() {
        return confirmation;
    }

    public void setConfirmation(Confirmation confirmation) {
        this.confirmation = confirmation;
    }

    /**
     * Processes the order by validating and reserving tickets.
     * 
     * @return True if the order was successfully processed, false otherwise.
     */
    public boolean processOrder() {
        if (!isValidOrder()) {
            return false;
        }

        if (!isOrderFeasible()) {
            return false;
        }

        try {
            // Generate tickets
            generateTickets();
            // Create confirmation
            createConfirmation();
            return true;
        } catch (Exception e) {
            // Rollback changes if any step fails
            return false;
        }
    }

    private boolean isValidOrder() {
        return name != null && !name.isEmpty() &&
                email != null && !email.isEmpty() &&
                numberOfTickets > 0;
    }

    private boolean isOrderFeasible() {
        return numberOfTickets <= movieShow.getAvailableTickets() &&
                !isStartTimeTooClose();
    }

    private boolean isStartTimeTooClose() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.MINUTE, -15);
        Date fifteenMinutesAgo = calendar.getTime();
        return movieShow.getStartTime().before(fifteenMinutesAgo);
    }

    private void generateTickets() {
        for (int i = 0; i < numberOfTickets; i++) {
            Ticket ticket = new Ticket();
            ticket.setOrder(this);
            ticket.setMovieShow(movieShow);
            this.tickets.add(ticket);
        }
    }

    private void createConfirmation() {
        confirmation = new Confirmation();
        confirmation.setOrder(this);
        confirmation.setMovieShow(movieShow);
    }
}

/**
 * Represents a ticket for a movie show order.
 */
class Ticket {
    private int id;
    private Order order;
    private MovieShow movieShow;
    private String seatNumber;

    // Getters and Setters
public Ticket() {
    }
    public int getId() {
        return id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public void setMovieShow(MovieShow movieShow) {
        this.movieShow = movieShow;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }
}

/**
 * Represents a confirmation of an order.
 */
class Confirmation {
    private int id;
    private Order order;
    private MovieShow movieShow;

    public Confirmation() {
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public void setMovieShow(MovieShow movieShow) {
        this.movieShow = movieShow;
    }
}

/**
 * Manages the movie shows and their scheduling.
 */
class Cinema {
    private List<MovieShow> movieShows;

    public Cinema() {
        this.movieShows = new ArrayList<>();
    }

    /**
     * Adds a new movie show if there's no time conflict.
     * 
     * @param movieShow The new movie show to add.
     * @return True if successfully added, false otherwise.
     */
    public boolean addMovieShow(MovieShow movieShow) {
        for (MovieShow existingShow : movieShows) {
            if (isTimeConflicting(existingShow, movieShow)) {
                return false;
            }
        }
        movieShows.add(movieShow);
        return true;
    }

    private boolean isTimeConflicting(MovieShow existing, MovieShow newShow) {
        return existing.getStartTime().equals(newShow.getStartTime());
    }
}

// Example usage:
class Main {
public Main() {
    }
    public static void main(String[] args) throws Exception {
        Cinema cinema = new Cinema();

        // Create movie shows
        MovieShow show1 = new MovieShow(1, "Movie A", "2023-10-01 18:00:00");
        MovieShow show2 = new MovieShow(2, "Movie B", "2023-10-01 20:00:00");

        // Add shows to cinema
        cinema.addMovieShow(show1);
        cinema.addMovieShow(show2);

        // Create an order
        Order order = new Order(1, "John Doe", "john@example.com", 2, true);
        order.setMovieShow(show1);
        if (order.processOrder()) {
            System.out.println("Order confirmed!");
        } else {
            System.out.println("Order failed.");
        }
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 21:53:57
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
