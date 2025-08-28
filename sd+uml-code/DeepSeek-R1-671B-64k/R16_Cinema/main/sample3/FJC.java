import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    public boolean addMovieShow(MovieShow newShow) {
        for (MovieShow existing : shows) {
            if (existing.getDate().equals(newShow.getDate())) {
                return false;
            }
        }
        shows.add(newShow);
        newShow.setFilm(this);
        return true;
    }

    public List<MovieShow> getMovieShows() {
        return new ArrayList<>(shows);
    }

    /**
     * Calculates the attendance rate for this film based on shows that have already started.
     * The rate is computed as (sum of ordered tickets / sum of total tickets) for started shows.
     * @param currentDate The cutoff date for considering shows as started
     * @return Attendance rate between 0.0-1.0, or 0 if no started shows
     */
    public double calculateAttendanceRate(Date currentDate) {
        int orderedSum = 0;
        int totalSum = 0;
        for (MovieShow show : shows) {
            if (show.getDate().compareTo(currentDate) <= 0) {
                orderedSum += 30 - show.getTicketsLeft();
                totalSum += 30;
            }
        }
        return totalSum > 0 ? (double) orderedSum / totalSum : 0.0;
    }

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public void setShows(List<MovieShow> shows) { this.shows = shows; }
}

 class MovieShow {
    private Date date;
    private int ticketsLeft = 30;
    private Film film;

    public int calculateRemainingTickets(Order order) {
        return ticketsLeft - order.getNumberOfTickets();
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
     * Processes the order after verifying information and feasibility
     * @param currentDate Reference time for validation checks
     * @return true if tickets were successfully reserved
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo()) return false;
        if (!checkOrderFeasible(currentDate)) return false;
        if (show.getTicketsLeft() < numberOfTickets) return false;
        
        show.setTicketsLeft(show.getTicketsLeft() - numberOfTickets);
        return true;
    }

    /**
     * Validates order feasibility based on ticket availability and timing
     * @param currentDate Reference time for cutoff calculation
     */
    public boolean checkOrderFeasible(Date currentDate) {
        if (numberOfTickets <= 0 || numberOfTickets > show.getTicketsLeft()) return false;
        
        long cutoffTime = show.getDate().getTime() - (15 * 60 * 1000);
        return currentDate.getTime() <= cutoffTime;
    }

    /**
     * Validates required order fields and email format
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.trim().isEmpty() &&
               email != null && email.matches("^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$") &&
               numberOfTickets > 0;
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
    public MovieShow getShow() { return show; }
    public void setShow(MovieShow show) { this.show = show; }
}

 class Confirmation {
    private Order order;
    private List<Ticket> tickets;

    private Confirmation(Order order, List<Ticket> tickets) {
        this.order = order;
        this.tickets = tickets;
    }

    /**
     * Creates a confirmation with generated tickets for a successful order
     * @param order Validated order to confirm
     */
    public static Confirmation createConfirmation(Order order) {
        List<Ticket> tickets = new ArrayList<>();
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            tickets.add(new Ticket(order.getShow()));
        }
        return new Confirmation(order, tickets);
    }

    // Getters
    public Order getOrder() { return order; }
    public List<Ticket> getTickets() { return tickets; }
}

 class Ticket {
    private MovieShow show;

    public Ticket(MovieShow show) {
        this.show = show;
    }

    public MovieShow getShow() { return show; }
    public void setShow(MovieShow show) { this.show = show; }
}
/*=== COMPILE LOG ===
2025-06-27 13:54:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
