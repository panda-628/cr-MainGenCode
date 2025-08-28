import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    /**
     * Adds a new movie show to the film's list of shows.
     * @param show The movie show to add.
     * @return true if the show was added successfully, false if there is a date conflict.
     */
    public boolean addMovieShow(MovieShow show) {
        for (MovieShow existingShow : shows) {
            if (existingShow.getDate().equals(show.getDate())) {
                return false; // Date conflict
            }
        }
        shows.add(show);
        show.setFilm(this); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Calculates the attendance rate for the film.
     * @param currentDate The current date and time.
     * @return The attendance rate as a percentage.
     */
    public double calculateAttendanceRate(Date currentDate) {
        int totalTickets = 0, orderedTickets = 0;
        for (MovieShow show : shows) {
            if (show.getDate().before(currentDate) || show.getDate().equals(currentDate)) {
                totalTickets += 30; // Assuming each show has 30 tickets
                orderedTickets += 30 - show.getTicketsLeft();
            }
        }
        return totalTickets == 0 ? 0 : (double) orderedTickets / totalTickets;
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
    private Film film;

    /**
     * Calculates the remaining tickets after an order.
     * @param order The order to process.
     * @return The remaining tickets after the order.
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

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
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
     * Verifies if the order information is valid.
     * @return true if the order information is valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.isEmpty() &&
               email != null && email.contains("@") &&
               numberOfTickets > 0;
    }

    /**
     * Checks if the order is feasible.
     * @param currentDate The current date and time.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date fifteenMinutesBeforeShow = new Date(show.getDate().getTime() - 15 * 60 * 1000);

            return numberOfTickets <= show.getTicketsLeft() &&
                   currentDate.before(fifteenMinutesBeforeShow);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Processes the order.
     * @param currentDate The current date and time.
     * @return true if the order was processed successfully, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false;
        }

        // Reserve tickets
        show.setTicketsLeft(show.getTicketsLeft() - numberOfTickets);

        // Generate confirmation
        List<Ticket> tickets = new ArrayList<>();
        for (int i = 0; i < numberOfTickets; i++) {
            Ticket ticket = new Ticket();
            ticket.setMovieShow(show);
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
    private MovieShow movieShow;

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public void setMovieShow(MovieShow movieShow) {
        this.movieShow = movieShow;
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

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:40:34
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
