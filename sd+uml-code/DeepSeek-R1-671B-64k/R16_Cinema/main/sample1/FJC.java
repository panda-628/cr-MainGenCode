import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

 class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    /**
     * Adds a new movie show to this film after checking for scheduling conflicts.
     * A conflict exists if any existing show has the same date and time as the new show.
     * @param newShow The new movie show to add
     * @return true if the show was added successfully, false if a conflict exists
     */
    public boolean addMovieShow(MovieShow newShow) {
        for (MovieShow show : shows) {
            if (show.getDate().equals(newShow.getDate())) {
                return false;
            }
        }
        newShow.setFilm(this);
        shows.add(newShow);
        return true;
    }

    /**
     * Calculates the attendance rate for this film.
     * The attendance rate is computed as the sum of ordered tickets divided by total possible tickets
     * for shows that have already started (start time ≤ currentDate).
     * @param currentDate The current date to compare against show dates
     * @return Attendance rate between 0.0-1.0, or 0.0 if no shows have started
     */
    public double calculateAttendanceRate(Date currentDate) {
        int numerator = 0;
        int denominator = 0;
        
        for (MovieShow show : shows) {
            if (show.getDate().compareTo(currentDate) <= 0) {
                numerator += show.getTotalTickets() - show.getTicketsLeft();
                denominator += show.getTotalTickets();
            }
        }
        return denominator == 0 ? 0.0 : (double) numerator / denominator;
    }

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public List<MovieShow> getMovieShows() { return new ArrayList<>(shows); }
}

 class MovieShow {
    private Date date;
    private int totalTickets = 30;
    private int ticketsLeft = 30;
    private Film film;

    public MovieShow(Date date) {
        this.date = date;
    }

    /**
     * Reserves tickets for this movie show
     * @param numTickets Number of tickets to reserve
     * @return true if reservation succeeded, false if insufficient tickets
     */
    public boolean reserveTickets(int numTickets) {
        if (numTickets <= 0 || numTickets > ticketsLeft) return false;
        ticketsLeft -= numTickets;
        return true;
    }

    // Getters and setters
    public Date getDate() { return date; }
    public int getTotalTickets() { return totalTickets; }
    public int getTicketsLeft() { return ticketsLeft; }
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
     * Processes the order by validating information and checking feasibility
     * @param currentDate Current system date/time
     * @return true if order was successfully processed
     */
    public boolean process(Date currentDate) {
        return verifyOrderInfo() && 
               checkOrderFeasible(currentDate) && 
               show.reserveTickets(numberOfTickets);
    }

    /**
     * Checks order feasibility based on ticket availability and timing constraints
     * @param currentDate Current date/time
     * @return true if order meets all feasibility criteria
     */
    public boolean checkOrderFeasible(Date currentDate) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(show.getDate());
        cal.add(Calendar.MINUTE, -15);
        Date cutoff = cal.getTime();
        
        return numberOfTickets > 0 &&
               numberOfTickets <= show.getTicketsLeft() &&
               currentDate.compareTo(cutoff) <= 0;
    }

    /**
     * Validates order information completeness and format
     * @return true if all required fields are properly formatted
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.trim().isEmpty() &&
               email != null && email.matches("^[\\w-+.]+@([\\w-]+\\.)+[\\w-]{2,4}$") &&
               numberOfTickets > 0;
    }

    // Getters and setters
    public MovieShow getShow() { return show; }
    public void setShow(MovieShow show) { this.show = show; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getNumberOfTickets() { return numberOfTickets; }
    public void setNumberOfTickets(int numberOfTickets) { this.numberOfTickets = numberOfTickets; }
    public boolean isNeedsReminder() { return needsReminder; }
    public void setNeedsReminder(boolean needsReminder) { this.needsReminder = needsReminder; }
}

 class Confirmation {
    private Order order;
    private List<Ticket> tickets;

    private Confirmation(Order order) {
        this.order = order;
        this.tickets = new ArrayList<>();
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            tickets.add(new Ticket(order.getShow()));
        }
    }

    /**
     * Creates a confirmation for a successful order
     * @param order Processed order to confirm
     * @return Generated confirmation object
     */
    public static Confirmation createConfirmation(Order order) {
        return new Confirmation(order);
    }

    // Getters
    public Order getOrder() { return order; }
    public List<Ticket> getTickets() { return new ArrayList<>(tickets); }
}

 class Ticket {
    private MovieShow show;
    
    public Ticket(MovieShow show) {
        this.show = show;
    }
    
    public MovieShow getShow() { return show; }
}
/*=== COMPILE LOG ===
2025-06-27 13:52:34
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
