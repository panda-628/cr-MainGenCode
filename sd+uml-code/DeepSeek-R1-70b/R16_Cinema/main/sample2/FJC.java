import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class Film {
    private String title;
    private List<MovieShow> shows;

    public Film(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    public boolean addMovieShow(MovieShow movieShow) {
        // Check for date conflicts
        for (MovieShow existingShow : shows) {
            if (existingShow.getDate().equals(movieShow.getDate())) {
                return false;
            }
        }
        shows.add(movieShow);
        return true;
    }

    public List<MovieShow> getMovieShows() {
        return shows;
    }

    /**
     * Calculate the attendance rate for the film.
     * @param currentDate The current date to compare with show dates.
     * @return The attendance rate as a double.
     */
    public double calculateAttendanceRate(Date currentDate) {
        int totalOrdered = 0;
        int totalTickets = 0;
        for (MovieShow show : shows) {
            if (show.getDate().before(currentDate)) {
                totalOrdered += show.getTicketsLeft();
                totalTickets += show.getInitialTickets();
            }
        }
        if (totalTickets == 0) {
            return 0.0;
        }
        return (double) totalOrdered / totalTickets;
    }
}

class MovieShow {
    private Date date;
    private int ticketsLeft;
    private int initialTickets;

    public MovieShow(Date date, int totalTickets) {
        this.date = date;
        this.ticketsLeft = totalTickets;
        this.initialTickets = totalTickets;
    }

    public Date getDate() {
        return date;
    }

    public int getTicketsLeft() {
        return ticketsLeft;
    }

    public int getInitialTickets() {
        return initialTickets;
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

    public Order(String name, String email, int numberOfTickets, boolean needsReminder, MovieShow show) {
        this.name = name;
        this.email = email;
        this.numberOfTickets = numberOfTickets;
        this.needsReminder = needsReminder;
        this.show = show;
    }

    public MovieShow getMovieShow() {
        return show;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public boolean isNeedsReminder() {
        return needsReminder;
    }

    public Confirmation getConfirmation() {
        return confirmation;
    }

    public void setConfirmation(Confirmation confirmation) {
        this.confirmation = confirmation;
    }

    /**
     * Verify if the order information is valid.
     * @return True if valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        if (name == null || name.isEmpty() || email == null || email.isEmpty()) {
            return false;
        }
        if (numberOfTickets <= 0) {
            return false;
        }
        return true;
    }

    /**
     * Check if the order can be fulfilled.
     * @param currentDate The current date.
     * @return True if feasible, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        if (show.getTicketsLeft() < numberOfTickets) {
            return false;
        }
        // Check if current date is within 15 minutes before show time
        long fifteenMinutes = 15 * 60 * 1000;
        if (currentDate.getTime() > show.getDate().getTime() - fifteenMinutes) {
            return false;
        }
        return true;
    }

    /**
     * Process the order and reserve tickets if possible.
     * @param currentDate The current date.
     * @return True if successful, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false;
        }

        try {
            int ticketsToReserve = numberOfTickets;
            show.setTicketsLeft(show.getTicketsLeft() - ticketsToReserve);

            // Create tickets
            List<Ticket> tickets = new ArrayList<>();
            for (int i = 0; i < ticketsToReserve; i++) {
                Ticket ticket = new Ticket();
                ticket.setShow(show);
                tickets.add(ticket);
            }

            // Create confirmation
            Confirmation confirmation = new Confirmation();
            confirmation.setTickets(tickets);
            this.confirmation = confirmation.createConfirmation();
            return true;
        } catch (Exception e) {
            // Rollback changes
            show.setTicketsLeft(show.getTicketsLeft() + numberOfTickets);
            return false;
        }
    }
}

class Ticket {
    private MovieShow show;

    public MovieShow getShow() {
        return show;
    }

    public void setShow(MovieShow show) {
        this.show = show;
    }
}

class Confirmation {
    private List<Ticket> tickets;
    private String message;

    public Confirmation() {
        this.tickets = new ArrayList<>();
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Create a confirmation with order details.
     * @return The confirmation instance.
     */
    public Confirmation createConfirmation() {
        message = "Reservation confirmed. Tickets booked successfully.";
        return this;
    }
}
/*=== COMPILE LOG ===
2025-06-28 17:43:44
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
