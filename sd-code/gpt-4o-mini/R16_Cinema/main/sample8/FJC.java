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

    public List<MovieShow> getShows() {
        return shows;
    }

    public void addShow(MovieShow show) {
        this.shows.add(show);
    }
}

/**
 * Represents a showtime for a movie, including available tickets.
 */
class MovieShow {
    private Date startTime;
    private int totalTickets;
    private int orderedTickets;

public MovieShow() {
    }
    public MovieShow(String startTime, int totalTickets) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.startTime = sdf.parse(startTime);
        this.totalTickets = totalTickets;
        this.orderedTickets = 0;
    }

    public Date getStartTime() {
        return startTime;
    }

    public int getAvailableTickets() {
        return totalTickets - orderedTickets;
    }

    public boolean orderTickets(int quantity) {
        if (quantity <= getAvailableTickets()) {
            orderedTickets += quantity;
            return true;
        }
        return false;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public int getOrderedTickets() {
        return orderedTickets;
    }
}

/**
 * Represents a Ticket for a movie show.
 */
class Ticket {
    private MovieShow show;
    private String holderName;
    private String holderEmail;

public Ticket() {
    }
    public Ticket(MovieShow show, String holderName, String holderEmail) {
        this.show = show;
        this.holderName = holderName;
        this.holderEmail = holderEmail;
    }

    // Getters
    public MovieShow getShow() {
        return show;
    }

    public String getHolderName() {
        return holderName;
    }

    public String getHolderEmail() {
        return holderEmail;
    }
}

/**
 * Represents an order made by a user for movie tickets.
 */
class Order {
    private String userName;
    private String userEmail;
    private int ticketQuantity;
    private boolean reminderNeeded;
    private MovieShow movieShow;

    public Order(String userName, String userEmail, int ticketQuantity, boolean reminderNeeded, MovieShow movieShow) {
        this.userName = userName;
        this.userEmail = userEmail;
        this.ticketQuantity = ticketQuantity;
        this.reminderNeeded = reminderNeeded;
        this.movieShow = movieShow;
    }

    /**
     * Check if the order can be fulfilled.
     * @return true if the order can be fulfilled, false otherwise.
     */
    public boolean checkOrderFeasibility() {
        Date currentDate = new Date();
        long timeDifference = movieShow.getStartTime().getTime() - currentDate.getTime();
        boolean isQuantityValid = ticketQuantity > 0 && ticketQuantity <= movieShow.getAvailableTickets();
        boolean isTimeValid = timeDifference >= 15 * 60 * 1000; // 15 minutes in milliseconds

        return isQuantityValid && isTimeValid;
    }

    /**
     * Process the order for movie tickets.
     * @return true if the order is successfully processed, false otherwise.
     */
    public boolean processOrder() {
        if (checkOrderFeasibility()) {
            if (movieShow.orderTickets(ticketQuantity)) {
                createConfirmation();
                return true;
            }
        }
        return false;
    }

    /**
     * Create a confirmation for the order.
     */
    private void createConfirmation() {
        List<Ticket> tickets = new ArrayList<>();
        for (int i = 0; i < ticketQuantity; i++) {
            tickets.add(new Ticket(movieShow, userName, userEmail));
        }
        // Here, we would typically return the confirmation details to the user.
    }

    /**
     * Calculate the attendance rate for the movie show.
     * @return attendance rate as a double.
     */
    public double calculateAttendanceRate() {
        // Assuming we have access to all shows for the film
        if (movieShow.getTotalTickets() == 0) return 0.0;
        return (double) movieShow.getOrderedTickets() / movieShow.getTotalTickets();
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:17:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
