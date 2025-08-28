import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

 class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    public Film(String title) {
        this.title = title;
    }

    /**
     * Add a new movie show after checking for date conflicts
     * @param newShow MovieShow to add
     * @return true if show added successfully, false if date conflict exists
     */
    public boolean addMovieShow(MovieShow newShow) {
        for (MovieShow show : shows) {
            if (show.getDate().equals(newShow.getDate())) {
                return false;
            }
        }
        shows.add(newShow);
        return true;
    }

    /**
     * Calculate attendance rate for shows that have already started
     * @param currentDateStr Current date in "yyyy-MM-dd HH:mm:ss" format
     * @return Attendance rate between 0.0-1.0, or 0.0 if no shows started
     */
    public double calculateAttendanceRate(String currentDateStr) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        try {
            LocalDateTime currentDate = LocalDateTime.parse(currentDateStr, formatter);
            int orderedSum = 0;
            int totalSum = 0;
            
            for (MovieShow show : shows) {
                if (show.getDate().isAfter(currentDate)) continue;
                
                orderedSum += show.getTotalTickets() - show.getTicketsLeft();
                totalSum += show.getTotalTickets();
            }
            
            return totalSum == 0 ? 0.0 : (double) orderedSum / totalSum;
        } catch (DateTimeParseException e) {
            return 0.0;
        }
    }

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public List<MovieShow> getMovieShows() { return shows; }
}

 class MovieShow {
    private LocalDateTime date;
    private int ticketsLeft;
    private final int totalTickets;

    public MovieShow(String dateStr) throws DateTimeParseException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.date = LocalDateTime.parse(dateStr, formatter);
        this.totalTickets = 30;
        this.ticketsLeft = 30;
    }

    // Getters and setters
    public LocalDateTime getDate() { return date; }
    public int getTicketsLeft() { return ticketsLeft; }
    public void setTicketsLeft(int ticketsLeft) { this.ticketsLeft = ticketsLeft; }
    public int getTotalTickets() { return totalTickets; }
}

 class Order {
    private String name;
    private String email;
    private int numberOfTickets;
    private boolean needsReminder;
    private MovieShow show;

    public Order(String name, String email, int numberOfTickets, boolean needsReminder, MovieShow show) {
        this.name = name;
        this.email = email;
        this.numberOfTickets = numberOfTickets;
        this.needsReminder = needsReminder;
        this.show = show;
    }

    /**
     * Process order by validating information and checking feasibility
     * @param currentDateStr Current date in "yyyy-MM-dd HH:mm:ss" format
     * @return true if reservation successful, false otherwise
     */
    public boolean process(String currentDateStr) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDateStr)) return false;
        
        int remaining = show.getTicketsLeft() - numberOfTickets;
        if (remaining < 0) return false;
        
        show.setTicketsLeft(remaining);
        return true;
    }

    /**
     * Verify order meets availability and timing constraints
     * @param currentDateStr Current date in "yyyy-MM-dd HH:mm:ss" format
     * @return true if order is feasible
     */
    public boolean checkOrderFeasible(String currentDateStr) {
        if (numberOfTickets <= 0 || numberOfTickets > show.getTicketsLeft()) return false;
        
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime currentDate = LocalDateTime.parse(currentDateStr, formatter);
            LocalDateTime latestOrderTime = show.getDate().minusMinutes(15);
            return !currentDate.isAfter(latestOrderTime);
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Validate required order fields
     * @return true if all required fields are present
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() &&
               email != null && !email.isEmpty() &&
               numberOfTickets > 0 &&
               show != null;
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

 class Ticket {
    private MovieShow show;

    public Ticket(MovieShow show) {
        this.show = show;
    }

    // Getters and setters
    public MovieShow getShow() { return show; }
    public void setShow(MovieShow show) { this.show = show; }
}

 class Confirmation {
    private final Order order;
    private final List<Ticket> tickets;

    private Confirmation(Order order, List<Ticket> tickets) {
        this.order = order;
        this.tickets = tickets;
    }

    /**
     * Create confirmation for successful order
     * @param order Processed order
     * @return Confirmation object with order details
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
/*=== COMPILE LOG ===
2025-06-27 13:52:21
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
