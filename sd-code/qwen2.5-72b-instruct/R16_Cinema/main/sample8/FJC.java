import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

 class MovieTicketBookingSystem {

public MovieTicketBookingSystem() {
    }
    public static void main(String[] args) {
        // Example usage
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

class Movie {
    private String title;
    private List<Show> shows;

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

    public List<Show> getShows() {
        return shows;
    }

    public void setShows(List<Show> shows) {
        this.shows = shows;
    }

    public boolean addShow(Show show) {
        for (Show existingShow : shows) {
            if (existingShow.getStartTime().equals(show.getStartTime())) {
                return false;
            }
        }
        shows.add(show);
        show.setMovie(this);
        return true;
    }

    /**
     * Calculate the attendance rate for a film.
     * @param currentTime The current time.
     * @return The attendance rate for the film.
     */
    public double calculateAttendanceRate(LocalDateTime currentTime) {
        int totalTickets = 0;
        int orderedTickets = 0;

        for (Show show : shows) {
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

class Show {
    private LocalDateTime startTime;
    private int totalTickets;
    private int orderedTickets;
    private Movie movie;
    private List<Order> orders;

public Show() {
        this.orderedTickets = 0;
        this.orders = new ArrayList<>();
    }
    public Show(LocalDateTime startTime, int totalTickets) {
        this.startTime = startTime;
        this.totalTickets = totalTickets;
        this.orderedTickets = 0;
        this.orders = new ArrayList<>();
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

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    /**
     * Check if an order can be fulfilled.
     * @param ticketQuantity The number of tickets requested.
     * @param currentTime The current time.
     * @return True if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasibility(int ticketQuantity, LocalDateTime currentTime) {
        if (ticketQuantity <= 0 || ticketQuantity > (totalTickets - orderedTickets)) {
            return false;
        }
        return !currentTime.isAfter(startTime.minusMinutes(15));
    }

    /**
     * Process a movie show order for a user.
     * @param user The user placing the order.
     * @param ticketQuantity The number of tickets requested.
     * @param reminderNeeded Whether the user wants a reminder.
     * @param currentTime The current time.
     * @return True if the order is processed successfully, false otherwise.
     */
    public boolean processOrder(User user, int ticketQuantity, boolean reminderNeeded, LocalDateTime currentTime) {
        if (!checkOrderFeasibility(ticketQuantity, currentTime)) {
            return false;
        }

        Order order = new Order(user, this, ticketQuantity, reminderNeeded);
        orders.add(order);
        orderedTickets += ticketQuantity;

        return true;
    }
}

class Order {
    private User user;
    private Show show;
    private int ticketQuantity;
    private boolean reminderNeeded;

public Order() {
    }
    public Order(User user, Show show, int ticketQuantity, boolean reminderNeeded) {
        this.user = user;
        this.show = show;
        this.ticketQuantity = ticketQuantity;
        this.reminderNeeded = reminderNeeded;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Show getShow() {
        return show;
    }

    public void setShow(Show show) {
        this.show = show;
    }

    public int getTicketQuantity() {
        return ticketQuantity;
    }

    public void setTicketQuantity(int ticketQuantity) {
        this.ticketQuantity = ticketQuantity;
    }

    public boolean isReminderNeeded() {
        return reminderNeeded;
    }

    public void setReminderNeeded(boolean reminderNeeded) {
        this.reminderNeeded = reminderNeeded;
    }

    /**
     * Create a confirmation message for the order.
     * @return The confirmation message.
     */
    public String createConfirmation() {
        StringBuilder confirmation = new StringBuilder();
        confirmation.append("Order Confirmation:\n");
        confirmation.append("Name: ").append(user.getName()).append("\n");
        confirmation.append("Email: ").append(user.getEmail()).append("\n");
        confirmation.append("Movie: ").append(show.getMovie().getTitle()).append("\n");
        confirmation.append("Show Time: ").append(show.getStartTime()).append("\n");
        confirmation.append("Number of Tickets: ").append(ticketQuantity).append("\n");
        confirmation.append("Reminder Needed: ").append(reminderNeeded ? "Yes" : "No").append("\n");

        return confirmation.toString();
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:00:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
