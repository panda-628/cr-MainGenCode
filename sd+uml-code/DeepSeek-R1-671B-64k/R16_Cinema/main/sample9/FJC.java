import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    /**
     * Adds a new movie show to the film after checking for scheduling conflicts.
     * @param newShow The movie show to be added
     * @return true if the show was added successfully, false if a scheduling conflict exists
     */
    public boolean addMovieShow(MovieShow newShow) {
        for (MovieShow show : shows) {
            if (show.getDate().equals(newShow.getDate())) {
                return false;
            }
        }
        shows.add(newShow);
        newShow.setFilm(this);
        return true;
    }

    /**
     * Calculates attendance rate for completed shows relative to current time.
     * @param currentDate Reference time for determining eligible shows
     * @return Attendance rate between 0.0-1.0. Returns 0 if no eligible shows.
     */
    public double calculateAttendanceRate(LocalDateTime currentDate) {
        int totalOrdered = 0;
        int totalCapacity = 0;

        for (MovieShow show : shows) {
            if (show.getDate().isAfter(currentDate)) continue;
            
            totalOrdered += (30 - show.getTicketsLeft());
            totalCapacity += 30;
        }

        return totalCapacity == 0 ? 0 : (double) totalOrdered / totalCapacity;
    }

    // Getters/Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public List<MovieShow> getMovieShows() { return new ArrayList<>(shows); }
}

class MovieShow {
    private LocalDateTime date;
    private int ticketsLeft = 30;
    private Film film;

    /**
     * Checks if there's enough capacity to accommodate ticket request.
     * @param requestedTickets Number of tickets to check
     * @return Remaining tickets after allocation, negative value if insufficient
     */
    public int calculateRemainingTickets(int requestedTickets) {
        return ticketsLeft - requestedTickets;
    }

    // Getters/Setters
    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }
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
     * Processes ticket reservation after validating order constraints.
     * @param currentDate Reference time for validity checks
     * @return true if tickets were successfully reserved
     */
    public boolean process(LocalDateTime currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) return false;
        
        show.setTicketsLeft(show.getTicketsLeft() - numberOfTickets);
        return true;
    }

    /**
     * Validates order feasibility based on ticket availability and timing constraints.
     * @param currentDate Reference time for cutoff calculation
     * @return true if order meets all feasibility requirements
     */
    public boolean checkOrderFeasible(LocalDateTime currentDate) {
        LocalDateTime cutoff = show.getDate().minusMinutes(15);
        return numberOfTickets > 0 && 
               numberOfTickets <= show.getTicketsLeft() &&
               !currentDate.isAfter(cutoff);
    }

    /**
     * Verifies completeness and basic validity of order information.
     * @return true if all required fields contain valid values
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isBlank() &&
               email != null && email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$") &&
               numberOfTickets > 0;
    }

    // Getters/Setters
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

class Ticket {
    private MovieShow show;

    public Ticket(MovieShow show) {
        this.show = show;
    }

    // Getters/Setters
    public MovieShow getShow() { return show; }
    public void setShow(MovieShow show) { this.show = show; }
}

class Confirmation {
    private Order order;
    private List<Ticket> tickets;

    /**
     * Creates a confirmation record for a successful ticket reservation.
     * @param order Processed order containing reservation details
     */
    public Confirmation(Order order) {
        this.order = order;
        this.tickets = new ArrayList<>();
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            tickets.add(new Ticket(order.getShow()));
        }
    }

    // Getters
    public Order getOrder() { return order; }
    public List<Ticket> getTickets() { return tickets; }
}
/*=== COMPILE LOG ===
2025-06-27 13:51:27
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
