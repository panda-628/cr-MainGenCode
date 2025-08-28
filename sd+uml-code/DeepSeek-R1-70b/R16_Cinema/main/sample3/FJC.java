import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

class Film {
    private String title;
    private List<MovieShow> shows;

    public Film(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    /**
     * Adds a new movie show to the film's schedule if no date conflict exists.
     * @param show The MovieShow to add.
     * @return True if added successfully, false if date conflict.
     */
    public boolean addMovieShow(MovieShow show) {
        for (MovieShow existing : shows) {
            if (existing.getDate().equals(show.getDate())) {
                return false;
            }
        }
        shows.add(show);
        return true;
    }

    public List<MovieShow> getMovieShows() {
        return shows;
    }

    /**
     * Calculates the attendance rate for the film based on current date.
     * @param currentDate The current date and time.
     * @return The attendance rate as a double between 0 and 1.
     */
    public double calculateAttendanceRate(LocalDateTime currentDate) {
        int totalOrdered = 0;
        int totalTickets = 0;
        for (MovieShow show : shows) {
            if (show.getDate().isBefore(currentDate) || show.getDate().equals(currentDate)) {
                totalOrdered += (30 - show.getTicketsLeft());
                totalTickets += 30;
            }
        }
        if (totalTickets == 0) {
            return 0.0;
        }
        return (double) totalOrdered / totalTickets;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

class MovieShow {
    private LocalDateTime date;
    private int ticketsLeft;

    public MovieShow(LocalDateTime date) {
        this.date = date;
        this.ticketsLeft = 30; // Assuming 30 tickets per show
    }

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

    /**
     * Calculates remaining tickets after an order is placed.
     * @param order The order to process.
     * @return The remaining tickets after the order.
     */
    public int calculateRemainingTickets(Order order) {
        return this.ticketsLeft - order.getNumberOfTickets();
    }
}

class Order {
    private String name;
    private String email;
    private int numberOfTickets;
    private boolean needsReminder;
    private MovieShow show;
    private Confirmation confirmation;

    public Order(String name, String email, int numberOfTickets, boolean needsReminder) {
        this.name = name;
        this.email = email;
        this.numberOfTickets = numberOfTickets;
        this.needsReminder = needsReminder;
    }

    /**
     * Verifies if the order information is valid.
     * @return True if valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        if (name == null || name.isEmpty()) {
            return false;
        }
        if (email == null || email.isEmpty() || !email.contains("@")) {
            return false;
        }
        if (numberOfTickets <= 0) {
            return false;
        }
        return true;
    }

    /**
     * Checks if the order is feasible based on current date and ticket availability.
     * @param currentDate The current date and time.
     * @return True if feasible, false otherwise.
     */
    public boolean checkOrderFeasible(LocalDateTime currentDate) {
        if (show == null) {
            return false;
        }
        LocalDateTime showTime = show.getDate();
        LocalDateTime cutoff = showTime.minusMinutes(15);
        if (currentDate.isAfter(cutoff)) {
            return false;
        }
        if (numberOfTickets > show.getTicketsLeft()) {
            return false;
        }
        return true;
    }

    /**
     * Processes the order, reserving tickets if possible.
     * @param currentDate The current date and time.
     * @return True if successful, false otherwise.
     */
    public boolean process(LocalDateTime currentDate) {
        if (!verifyOrderInfo()) {
            return false;
        }
        if (!checkOrderFeasible(currentDate)) {
            return false;
        }

        try {
            int ticketsToReserve = this.numberOfTickets;
            MovieShow movieShow = this.show;
            if (movieShow.getTicketsLeft() < ticketsToReserve) {
                return false;
            }

            // Deduct tickets from the show
            movieShow.setTicketsLeft(movieShow.getTicketsLeft() - ticketsToReserve);

            // Create confirmation and tickets
            Confirmation confirmation = new Confirmation();
            for (int i = 0; i < ticketsToReserve; i++) {
                Ticket ticket = new Ticket();
                ticket.setShow(movieShow);
                confirmation.addTicket(ticket);
            }
            this.confirmation = confirmation;
            return true;
        } catch (Exception e) {
            // Rollback ticket reservation
            if (show.getTicketsLeft() >= numberOfTickets) {
                show.setTicketsLeft(show.getTicketsLeft() + numberOfTickets);
            }
            return false;
        }
    }

    public MovieShow getMovieShow() {
        return show;
    }

    public void setMovieShow(MovieShow show) {
        this.show = show;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public void setNumberOfTickets(int numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }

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

    public boolean isNeedsReminder() {
        return needsReminder;
    }

    public void setNeedsReminder(boolean needsReminder) {
        this.needsReminder = needsReminder;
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

    public Ticket() {}

    public MovieShow getShow() {
        return show;
    }

    public void setShow(MovieShow show) {
        this.show = show;
    }
}

class Confirmation {
    private List<Ticket> tickets;

    public Confirmation() {
        this.tickets = new ArrayList<>();
    }

    public void addTicket(Ticket ticket) {
        this.tickets.add(ticket);
    }

    public List<Ticket> getTickets() {
        return tickets;
    }
}
/*=== COMPILE LOG ===
2025-06-28 17:41:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
