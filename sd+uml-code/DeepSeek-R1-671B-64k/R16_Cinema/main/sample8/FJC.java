import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    /**
     * Adds a new movie show to this film if there is no scheduling conflict
     * @param show MovieShow to be added
     * @return true if show was successfully added, false if date conflict exists
     */
    public boolean addMovieShow(MovieShow show) {
        for (MovieShow existing : shows) {
            if (existing.getDate().equals(show.getDate())) {
                return false;
            }
        }
        shows.add(show);
        show.setFilm(this);
        return true;
    }

    /**
     * Calculates attendance rate for completed shows
     * @param currentDate Reference date for determining completed shows
     * @return Attendance rate between 0.0-1.0, 0.0 if no completed shows
     */
    public double calculateAttendanceRate(Date currentDate) {
        int totalTickets = 0;
        int soldTickets = 0;
        
        for (MovieShow show : shows) {
            if (show.getDate().compareTo(currentDate) <= 0) {
                int capacity = 30;
                soldTickets += (capacity - show.getTicketsLeft());
                totalTickets += capacity;
            }
        }
        return totalTickets == 0 ? 0.0 : (double) soldTickets / totalTickets;
    }

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public List<MovieShow> getMovieShows() { return new ArrayList<>(shows); }
}

 class MovieShow {
    private Date date;
    private int ticketsLeft = 30;
    private Film film;

    public MovieShow(Date date) {
        this.date = date;
    }

    /**
     * Reserves requested number of tickets
     * @param quantity Number of tickets to reserve
     * @return true if successful reservation, false if insufficient tickets
     */
    public boolean reserveTickets(int quantity) {
        if (quantity <= 0 || quantity > ticketsLeft) return false;
        ticketsLeft -= quantity;
        return true;
    }

    // Getters and setters
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    public int getTicketsLeft() { return ticketsLeft; }
    public void setTicketsLeft(int ticketsLeft) { this.ticketsLeft = ticketsLeft; }
    public Film getFilm() { return film; }
    public void setFilm(Film film) { this.film = film; }
}

 class Order {
    private String name;
    private String email;
    private int numberOfTickets;
    private boolean needsReminder;
    private MovieShow show;

    /**
     * Processes the ticket order with validation checks
     * @param currentDate Reference time for availability check
     * @return true if order was successfully processed
     */
    public boolean process(Date currentDate) {
        return verifyOrderInfo() && 
               checkOrderFeasible(currentDate) && 
               show.reserveTickets(numberOfTickets);
    }

    /**
     * Validates order information completeness
     * @return true if all required fields are properly filled
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.trim().isEmpty() &&
               email != null && email.matches("^[\\w.-]+@([\\w-]+\\.)+[\\w-]{2,4}$") &&
               numberOfTickets > 0;
    }

    /**
     * Checks if order is possible given current constraints
     * @param currentDate Reference time for cutoff calculation
     * @return true if order meets all feasibility criteria
     */
    public boolean checkOrderFeasible(Date currentDate) {
        if (numberOfTickets > show.getTicketsLeft()) return false;
        
        Date cutoff = new Date(show.getDate().getTime() - (15 * 60 * 1000));
        return currentDate.compareTo(cutoff) <= 0;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getNumberOfTickets() { return numberOfTickets; }
    public void setNumberOfTickets(int numberOfTickets) { this.numberOfTickets = numberOfTickets; }
    public boolean isNeedsReminder() { return needsReminder; }
    public void setNeedsReminder(boolean needsReminder) { this.needsReminder = needsReminder; }
    public MovieShow getMovieShow() { return show; }
    public void setMovieShow(MovieShow show) { this.show = show; }
}

 class Confirmation {
    private Order order;
    private List<Ticket> tickets = new ArrayList<>();

    /**
     * Creates confirmation document for successful order
     * @param order Processed order to confirm
     * @return Fully populated confirmation object
     */
    public static Confirmation createConfirmation(Order order) {
        Confirmation confirmation = new Confirmation();
        confirmation.order = order;
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            Ticket t = new Ticket();
            t.setShow(order.getMovieShow());
            confirmation.tickets.add(t);
        }
        return confirmation;
    }

    // Getters
    public Order getOrder() { return order; }
    public List<Ticket> getTickets() { return new ArrayList<>(tickets); }
}

 class Ticket {
    private MovieShow show;
    public MovieShow getShow() { return show; }
    public void setShow(MovieShow show) { this.show = show; }
}
/*=== COMPILE LOG ===
2025-06-27 13:54:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
