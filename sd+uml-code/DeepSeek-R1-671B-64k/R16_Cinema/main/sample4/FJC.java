import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<MovieShow> getMovieShows() {
        return new ArrayList<>(shows);
    }

    /**
     * Adds a new movie show to this film after checking for date conflicts.
     * @param newShow The movie show to add
     * @return true if added successfully, false if time conflict exists
     */
    public boolean addMovieShow(MovieShow newShow) {
        for (MovieShow existing : shows) {
            if (existing.getDate().equals(newShow.getDate())) {
                return false;
            }
        }
        newShow.setFilm(this);
        shows.add(newShow);
        return true;
    }

    /**
     * Calculates attendance rate for this film based on completed shows
     * @param currentDate Reference date to determine completed shows
     * @return Attendance ratio between 0.0-1.0
     */
    public double calculateAttendanceRate(Date currentDate) {
        int totalTickets = 0;
        int soldTickets = 0;
        
        for (MovieShow show : shows) {
            if (show.getDate().after(currentDate)) continue;
            
            int capacity = MovieShow.TOTAL_TICKETS;
            int sold = capacity - show.getTicketsLeft();
            soldTickets += sold;
            totalTickets += capacity;
        }
        
        return totalTickets == 0 ? 0.0 : (double) soldTickets / totalTickets;
    }
}

 class MovieShow {
    public static final int TOTAL_TICKETS = 30;
    private Date date;
    private int ticketsLeft = TOTAL_TICKETS;
    private Film film;

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public int getTicketsLeft() {
        return ticketsLeft;
    }

    public void setTicketsLeft(int ticketsLeft) {
        this.ticketsLeft = ticketsLeft;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    /**
     * Calculates remaining tickets after processing an order
     * @param order The ticket order to process
     * @return Projected remaining tickets
     */
    public int calculateRemainingTickets(Order order) {
        return ticketsLeft - order.getNumberOfTickets();
    }
}

 class Order {
    private String name;
    private String email;
    private int numberOfTickets;
    private boolean needsReminder;
    private MovieShow show;

    /**
     * Validates order fields and email format
     * @return true if all fields are valid
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() &&
               isValidEmail(email) &&
               numberOfTickets > 0 &&
               show != null;
    }

    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    }

    /**
     * Checks if order is possible considering timing and availability
     * @param currentDate Reference time for validation
     * @return true if order meets all constraints
     */
    public boolean checkOrderFeasible(Date currentDate) {
        if (numberOfTickets <= 0 || show == null) return false;
        if (numberOfTickets > show.getTicketsLeft()) return false;
        
        long cutoffTime = show.getDate().getTime() - (15 * 60 * 1000);
        return currentDate.getTime() <= cutoffTime;
    }

    /**
     * Processes the order and updates inventory
     * @param currentDate Reference time for validation
     * @return true if order was successfully processed
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) return false;
        
        show.setTicketsLeft(show.getTicketsLeft() - numberOfTickets);
        return true;
    }

    // Standard getters and setters
    public MovieShow getMovieShow() { return show; }
    public void setMovieShow(MovieShow show) { this.show = show; }
    public int getNumberOfTickets() { return numberOfTickets; }
    public void setNumberOfTickets(int numberOfTickets) { this.numberOfTickets = numberOfTickets; }
    // ... other getters/setters
}

 class Confirmation {
    private Order order;
    private List<Ticket> tickets;

    private Confirmation(Order order, List<Ticket> tickets) {
        this.order = order;
        this.tickets = tickets;
    }

    /**
     * Generates confirmation with ticket instances
     * @param order Successful order to confirm
     * @return Confirmation object with generated tickets
     */
    public static Confirmation createConfirmation(Order order) {
        List<Ticket> tickets = new ArrayList<>();
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            tickets.add(new Ticket(order.getMovieShow()));
        }
        return new Confirmation(order, tickets);
    }

    public Order getOrder() { return order; }
    public List<Ticket> getTickets() { return new ArrayList<>(tickets); }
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
2025-06-27 13:53:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
