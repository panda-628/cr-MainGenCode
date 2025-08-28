import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    /**
     * Adds a new movie show to the film if there is no date conflict.
     * @param show The new movie show to add.
     * @return true if the show was added successfully, false otherwise.
     */
    public boolean addMovieShow(MovieShow show) {
        for (MovieShow existingShow : shows) {
            if (existingShow.checkDateConflict(show)) {
                return false; // Conflict detected
            }
        }
        shows.add(show);
        return true;
    }

    /**
     * Calculates the attendance rate for the film.
     * @param currentDate The current date and time.
     * @return The attendance rate as a percentage (0-100).
     */
    public double calculateAttendanceRate(Date currentDate) {
        int totalTickets = 0, orderedTickets = 0;
        for (MovieShow show : shows) {
            if (show.getDate().compareTo(currentDate) <= 0) { // Past or ongoing shows
                totalTickets += 30; // Assuming total tickets per show is 30
                orderedTickets += (30 - show.getTicketsLeft());
            }
        }
        return totalTickets == 0 ? 0 : (double) orderedTickets / totalTickets * 100;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<MovieShow> getShows() {
        return shows;
    }

    public void setShows(List<MovieShow> shows) {
        this.shows = shows;
    }
}

class MovieShow {
    private Date date;
    private int ticketsLeft = 30;

    /**
     * Checks for date conflicts with another movie show.
     * @param newShow The new movie show to check against.
     * @return true if there is a conflict, false otherwise.
     */
    public boolean checkDateConflict(MovieShow newShow) {
        return this.date.compareTo(newShow.getDate()) == 0;
    }

    /**
     * Calculates the remaining tickets after considering an order.
     * @param order The order to consider.
     * @return The number of remaining tickets.
     */
    public int calculateRemainingTickets(Order order) {
        return ticketsLeft - order.getNumberOfTickets();
    }

    // Getters and Setters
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
}

class Order {
    private String name;
    private String email;
    private int numberOfTickets;
    private boolean needsReminder;
    private MovieShow show;
    private Confirmation confirmation;

    /**
     * Checks if the order is feasible.
     * @param currentDate The current date and time.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        if (numberOfTickets <= 0 || numberOfTickets > show.getTicketsLeft()) {
            return false; // Invalid ticket quantity
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(show.getDate());
        cal.add(Calendar.MINUTE, -15); // Subtract 15 minutes
        return currentDate.compareTo(cal.getTime()) <= 0;
    }

    /**
     * Verifies if all required information in the order is valid.
     * @return true if the order info is valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() &&
               email != null && email.contains("@") &&
               numberOfTickets > 0;
    }

    /**
     * Processes the order by verifying info, checking feasibility, and reserving tickets.
     * @param currentDate The current date and time.
     * @return true if the order was processed successfully, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false; // Validation failed
        }
        // Reserve tickets
        int remainingTickets = show.calculateRemainingTickets(this);
        if (remainingTickets < 0) {
            return false; // Insufficient tickets
        }
        show.setTicketsLeft(remainingTickets);

        // Generate confirmation
        List<Ticket> tickets = new ArrayList<>();
        for (int i = 0; i < numberOfTickets; i++) {
            Ticket ticket = new Ticket();
            ticket.setShow(show);
            tickets.add(ticket);
        }
        confirmation = new Confirmation();
        confirmation.createConfirmation(tickets);

        return true;
    }

    // Getters and Setters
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

    public MovieShow getShow() {
        return show;
    }

    public void setShow(MovieShow show) {
        this.show = show;
    }

    public Confirmation getConfirmation() {
        return confirmation;
    }

    public void setConfirmation(Confirmation confirmation) {
        this.confirmation = confirmation;
    }
}

class Ticket {
    private MovieShow show;

    // Getters and Setters
    public MovieShow getShow() {
        return show;
    }

    public void setShow(MovieShow show) {
        this.show = show;
    }
}

class Confirmation {
    private List<Ticket> tickets = new ArrayList<>();

    /**
     * Creates a confirmation with the reserved tickets.
     * @param tickets The list of reserved tickets.
     * @return The confirmation object.
     */
    public Confirmation createConfirmation(List<Ticket> tickets) {
        this.tickets = tickets;
        return this;
    }

    // Getters and Setters
    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:40:07
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
