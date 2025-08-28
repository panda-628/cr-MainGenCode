import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

 class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    /**
     * Adds a new movie show to this film after checking for date conflicts.
     * @param newShow The movie show to add.
     * @return true if the show was added successfully, false if a date conflict exists.
     */
    public boolean addMovieShow(MovieShow newShow) {
        if (newShow == null || newShow.getDate() == null) return false;
        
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
     * Calculate the attendance rate for this film based on shows that have already started.
     * @param currentDate The current date and time to determine which shows have started.
     * @return The attendance rate as a ratio of ordered tickets to total possible tickets for started shows. Returns 0 if no shows have started.
     */
    public double calculateAttendanceRate(LocalDateTime currentDate) {
        int orderedTicketsSum = 0;
        int totalTicketsSum = 0;
        
        for (MovieShow show : shows) {
            if (show.getDate().isBefore(currentDate) || show.getDate().isEqual(currentDate)) {
                orderedTicketsSum += (30 - show.getTicketsLeft());
                totalTicketsSum += 30;
            }
        }
        
        return totalTicketsSum == 0 ? 0.0 : (double) orderedTicketsSum / totalTicketsSum;
    }

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public List<MovieShow> getShows() { return new ArrayList<>(shows); }
    public void setShows(List<MovieShow> shows) { this.shows = shows; }
}

 class MovieShow {
    private LocalDateTime date;
    private int ticketsLeft = 30;
    private Film film;

    /**
     * Reserves the specified number of tickets if possible.
     * @param num The number of tickets to reserve.
     * @return true if reservation is successful, false otherwise.
     */
    public boolean reserveTickets(int num) {
        if (num > 0 && num <= ticketsLeft) {
            ticketsLeft -= num;
            return true;
        }
        return false;
    }

    // Getters and setters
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
     * Processes the order by verifying the order information and checking feasibility. If successful, reserves the tickets.
     * @param currentDate The current date and time used to check order feasibility.
     * @return true if the order is processed successfully, false otherwise.
     */
    public boolean process(LocalDateTime currentDate) {
        if (currentDate == null || show == null || show.getDate() == null) return false;
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) return false;
        return show.reserveTickets(numberOfTickets);
    }

    /**
     * Checks if the order is feasible by verifying ticket availability and timing constraints.
     * @param currentDate The current date and time.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasible(LocalDateTime currentDate) {
        if (show == null || show.getDate() == null) return false;
        return numberOfTickets > 0 && 
               numberOfTickets <= show.getTicketsLeft() &&
               !currentDate.isAfter(show.getDate().minusMinutes(15));
    }

    /**
     * Verifies that all required order information is valid.
     * @return true if the information is valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.trim().isEmpty() &&
               isValidEmail(email) &&
               numberOfTickets > 0;
    }

    private boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.indexOf('@') < email.lastIndexOf('.');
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

    /**
     * Creates a confirmation for the given order, generating the required tickets.
     * @param order The successfully processed order.
     * @return A Confirmation object containing the order and tickets, or null if the order is invalid.
     */
    public static Confirmation createConfirmation(Order order) {
        if (order == null || order.getShow() == null || order.getNumberOfTickets() <= 0) return null;
        
        Confirmation confirmation = new Confirmation();
        confirmation.order = order;
        confirmation.tickets = new ArrayList<>();
        
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            Ticket ticket = new Ticket();
            ticket.setShow(order.getShow());
            confirmation.tickets.add(ticket);
        }
        return confirmation;
    }

    // Getters and setters
    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
    public List<Ticket> getTickets() { return tickets; }
    public void setTickets(List<Ticket> tickets) { this.tickets = tickets; }
}

 class Ticket {
    private MovieShow show;

    public MovieShow getShow() { return show; }
    public void setShow(MovieShow show) { this.show = show; }
}
/*=== COMPILE LOG ===
2025-06-27 13:52:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
