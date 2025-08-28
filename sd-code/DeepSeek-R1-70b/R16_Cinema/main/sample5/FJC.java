import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a Movie with its shows.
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

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public List<MovieShow> getShows() { return shows; }
    public void setShows(List<MovieShow> shows) { this.shows = shows; }

    /**
     * Adds a new movie show if there's no time conflict.
     * @param newShow The new show to add.
     * @return True if added successfully, false if conflict exists.
     */
    public boolean addMovieShow(MovieShow newShow) {
        for (MovieShow existingShow : shows) {
            if (existingShow.getStartTime().isAfter(newShow.getStartTime().minusMinutes(15))) {
                // Check if existing show starts within 15 minutes before new show
                if (existingShow.getStartTime().isBefore(newShow.getStartTime().plusMinutes(15))) {
                    return false;
                }
            }
        }
        shows.add(newShow);
        return true;
    }

    /**
     * Calculates the attendance rate for the movie.
     * @return Attendance rate as a double.
     */
    public double calculateAttendanceRate() {
        double totalOrdered = 0;
        double totalTickets = 0;

        List<MovieShow> pastShows = shows.stream()
                .filter(show -> show.getStartTime().isBefore(LocalDateTime.now()))
                .collect(Collectors.toList());

        for (MovieShow show : pastShows) {
            totalOrdered += show.getOrderedTickets();
            totalTickets += show.getTotalTickets();
        }

        if (totalTickets == 0) {
            return 0.0;
        }
        return (totalOrdered / totalTickets) * 100;
    }
}

/**
 * Represents a Movie Show with its details and orders.
 */
class MovieShow {
    private LocalDateTime startTime;
    private String cinemaHall;
    private int totalTickets;
    private int ticketsAvailable;
    private Movie movie;
    private List<Ticket> tickets;
    private List<Order> orders;

public MovieShow() {
        this.tickets = new ArrayList<>();
        this.orders = new ArrayList<>();
    }
    public MovieShow(Movie movie, LocalDateTime startTime, String cinemaHall, int totalTickets) {
        this.movie = movie;
        this.startTime = startTime;
        this.cinemaHall = cinemaHall;
        this.totalTickets = totalTickets;
        this.ticketsAvailable = totalTickets;
        this.tickets = new ArrayList<>();
        this.orders = new ArrayList<>();
    }

    // Getters and Setters
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public String getCinemaHall() { return cinemaHall; }
    public void setCinemaHall(String cinemaHall) { this.cinemaHall = cinemaHall; }
    public int getTotalTickets() { return totalTickets; }
    public void setTotalTickets(int totalTickets) { this.totalTickets = totalTickets; }
    public int getTicketsAvailable() { return ticketsAvailable; }
    public void setTicketsAvailable(int ticketsAvailable) { this.ticketsAvailable = ticketsAvailable; }
    public Movie getMovie() { return movie; }
    public void setMovie(Movie movie) { this.movie = movie; }
    public List<Ticket> getTickets() { return tickets; }
    public void setTickets(List<Ticket> tickets) { this.tickets = tickets; }
    public List<Order> getOrders() { return orders; }
    public void setOrders(List<Order> orders) { this.orders = orders; }

    /**
     * Checks if an order can be processed.
     * @param currentDateTime Current date and time.
     * @param ticketQuantity Number of tickets to order.
     * @return True if order is feasible, false otherwise.
     */
    public boolean checkOrderFeasibility(LocalDateTime currentDateTime, int ticketQuantity) {
        if (ticketQuantity <= 0 || ticketQuantity > ticketsAvailable) {
            return false;
        }
        LocalDateTime cutoffTime = startTime.minusMinutes(15);
        return currentDateTime.isBefore(cutoffTime);
    }

    /**
     * Processes the movie show order.
     * @param order The order to process.
     * @return True if successful, false otherwise.
     */
    public boolean processOrder(Order order) {
        if (!order.isValid()) {
            return false;
        }

        if (!checkOrderFeasibility(LocalDateTime.now(), order.getNumberOfTickets())) {
            return false;
        }

        try {
            // Deduct tickets
            this.ticketsAvailable -= order.getNumberOfTickets();

            // Generate individual tickets
            for (int i = 0; i < order.getNumberOfTickets(); i++) {
                Ticket ticket = new Ticket(this, order);
                this.tickets.add(ticket);
            }

            // Create confirmation
            Confirmation confirmation = new Confirmation(order, this);
            order.setConfirmation(confirmation);
            this.orders.add(order);

            return true;

        } catch (Exception e) {
            // Rollback changes
            this.ticketsAvailable += order.getNumberOfTickets();
            return false;
        }
    }
}

/**
 * Represents a Ticket for a movie show.
 */
class Ticket {
    private MovieShow show;
    private Order order;
    private String seatNumber;

public Ticket() {
        this.seatNumber = generateSeatNumber();
    }
    public Ticket(MovieShow show, Order order) {
        this.show = show;
        this.order = order;
        this.seatNumber = generateSeatNumber();
    }

    // Getters and Setters
    public MovieShow getShow() { return show; }
    public void setShow(MovieShow show) { this.show = show; }
    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }

    private String generateSeatNumber() {
        // Implement seat number generation logic
        return "S" + Math.random() * 1000;
    }
}

/**
 * Represents an Order placed by a user.
 */
class Order {
    private String userName;
    private String userEmail;
    private int numberOfTickets;
    private boolean reminderNeeded;
    private Confirmation confirmation;

public Order() {
    }
    public Order(String userName, String userEmail, int numberOfTickets, boolean reminderNeeded) {
        this.userName = userName;
        this.userEmail = userEmail;
        this.numberOfTickets = numberOfTickets;
        this.reminderNeeded = reminderNeeded;
    }

    // Getters and Setters
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    public int getNumberOfTickets() { return numberOfTickets; }
    public void setNumberOfTickets(int numberOfTickets) { this.numberOfTickets = numberOfTickets; }
    public boolean isReminderNeeded() { return reminderNeeded; }
    public void setReminderNeeded(boolean reminderNeeded) { this.reminderNeeded = reminderNeeded; }
    public Confirmation getConfirmation() { return confirmation; }
    public void setConfirmation(Confirmation confirmation) { this.confirmation = confirmation; }

    /**
     * Validates the order information.
     * @return True if order is valid, false otherwise.
     */
    public boolean isValid() {
        return userName != null && !userName.isEmpty() &&
               userEmail != null && !userEmail.isEmpty() &&
               numberOfTickets > 0;
    }
}

/**
 * Represents a Confirmation of a booking.
 */
class Confirmation {
    private Order order;
    private MovieShow show;

public Confirmation() {
    }
    public Confirmation(Order order, MovieShow show) {
        this.order = order;
        this.show = show;
    }

    // Getters and Setters
    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
    public MovieShow getShow() { return show; }
    public void setShow(MovieShow show) { this.show = show; }

    /**
     * Creates a confirmation message.
     * @return Formatted confirmation string.
     */
    public String getConfirmationMessage() {
        return String.format("Booking confirmed for %s at %s%n" +
                            "Name: %s%nEmail: %s%n" +
                            "Tickets: %d%nReminder: %b",
                            show.getMovie().getTitle(),
                            show.getStartTime(),
                            order.getUserName(),
                            order.getUserEmail(),
                            order.getNumberOfTickets(),
                            order.isReminderNeeded());
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:09:27
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample5\src\FJC.java:56: 错误: 找不到符号
            totalOrdered += show.getOrderedTickets();
                                ^
  符号:   方法 getOrderedTickets()
  位置: 类型为MovieShow的变量 show
1 个错误
=== END COMPILE LOG ===*/
