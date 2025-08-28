import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

 class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    public Film(String title) {
        this.title = title;
    }

    /**
     * Adds a new movie show to this film if there's no date conflict with existing shows.
     * @param newShow The new movie show to add
     * @return true if the show was added successfully, false if a date conflict exists
     */
    public boolean addMovieShow(MovieShow newShow) {
        for (MovieShow existingShow : shows) {
            if (existingShow.getDate().isEqual(newShow.getDate())) {
                return false;
            }
        }
        shows.add(newShow);
        return true;
    }

    /**
     * Calculates attendance rate for this film up to the current date.
     * @param currentDate The current date and time
     * @return Attendance rate between 0.0-1.0, or 0.0 if no shows have started
     */
    public double calculateAttendanceRate(LocalDateTime currentDate) {
        int sumOrdered = 0;
        int sumTotal = 0;
        for (MovieShow show : shows) {
            if (show.getDate().isAfter(currentDate)) continue;
            sumOrdered += 30 - show.getTicketsLeft();
            sumTotal += 30;
        }
        return sumTotal == 0 ? 0.0 : (double) sumOrdered / sumTotal;
    }

    // Getters and setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<MovieShow> getMovieShows() {
        return new ArrayList<>(shows);
    }
}

 class MovieShow {
    private LocalDateTime date;
    private int ticketsLeft;

    public MovieShow(LocalDateTime date) {
        this.date = date;
        this.ticketsLeft = 30;
    }

    /**
     * Calculates remaining tickets after applying an order
     * @param order The order to process
     * @return Remaining tickets after order
     */
    public int calculateRemainingTickets(Order order) {
        return ticketsLeft - order.getNumberOfTickets();
    }

    // Getters and setters
    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public int getTicketsLeft() {
        return ticketsLeft;
    }

    public void setTicketsLeft(int ticketsLeft) {
        this.ticketsLeft = ticketsLeft;
    }
}

 class Order {
    private String name;
    private String email;
    private int numberOfTickets;
    private boolean needsReminder;
    private MovieShow show;

    /**
     * Processes order after verifying info and feasibility
     * @param currentDate Current date/time for validity check
     * @return true if tickets reserved successfully
     */
    public boolean process(LocalDateTime currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) return false;
        show.setTicketsLeft(show.getTicketsLeft() - numberOfTickets);
        return true;
    }

    /**
     * Checks if order meets all feasibility constraints
     * @param currentDate Current date/time
     * @return true if valid ticket count and timing
     */
    public boolean checkOrderFeasible(LocalDateTime currentDate) {
        if (numberOfTickets <= 0 || show == null) return false;
        if (show.getTicketsLeft() < numberOfTickets) return false;
        return !currentDate.isAfter(show.getDate().minusMinutes(15));
    }

    /**
     * Validates order information completeness
     * @return true if all required fields are valid
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.trim().isEmpty() &&
               email != null && email.contains("@") &&
               show != null && numberOfTickets > 0;
    }

    // Getters and setters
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

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public void setNumberOfTickets(int numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }

    public boolean isNeedsReminder() {
        return needsReminder;
    }

    public void setNeedsReminder(boolean needsReminder) {
        this.needsReminder = needsReminder;
    }

    public MovieShow getMovieShow() {
        return show;
    }

    public void setMovieShow(MovieShow show) {
        this.show = show;
    }
}

 class Confirmation {
    private Order order;
    private List<Ticket> tickets;

    private Confirmation(Order order, List<Ticket> tickets) {
        this.order = order;
        this.tickets = tickets;
    }

    /**
     * Creates confirmation with generated tickets
     * @param order Successful order to confirm
     * @return Confirmation object with tickets
     */
    public static Confirmation createConfirmation(Order order) {
        List<Ticket> tickets = new ArrayList<>();
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            tickets.add(new Ticket(order.getMovieShow()));
        }
        return new Confirmation(order, tickets);
    }

    // Getters
    public Order getOrder() {
        return order;
    }

    public List<Ticket> getTickets() {
        return new ArrayList<>(tickets);
    }
}

 class Ticket {
    private MovieShow show;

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
/*=== COMPILE LOG ===
2025-06-27 13:54:02
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
