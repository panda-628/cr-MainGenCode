import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.regex.Pattern;

/**
 * Represents a Film with its title and list of movie shows.
 */
class Film {
    private String title;
    private List<MovieShow> shows;

    public Film(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    /**
     * Adds a new movie show to the film's schedule if there is no date conflict.
     * @param movieShow The MovieShow to add.
     * @return True if added successfully, false otherwise.
     */
    public boolean addMovieShow(MovieShow movieShow) {
        for (MovieShow show : shows) {
            if (show.getDate().equals(movieShow.getDate())) {
                return false;
            }
        }
        shows.add(movieShow);
        return true;
    }

    /**
     * Gets all movie shows for this film.
     * @return List of MovieShow objects.
     */
    public List<MovieShow> getMovieShows() {
        return shows;
    }

    /**
     * Calculates the attendance rate for the film based on the current date.
     * @param currentDate The current date to consider.
     * @return Attendance rate as a double between 0 and 1.
     */
    public double calculateAttendanceRate(Date currentDate) {
        double totalOrdered = 0;
        double totalTickets = 0;

        for (MovieShow show : shows) {
            if (show.getDate().before(currentDate)) {
                totalOrdered += show.getTicketsLeft();
                totalTickets += show.getTotalTickets();
            }
        }

        if (totalTickets == 0) {
            return 0;
        }
        return (totalOrdered / totalTickets) * 100;
    }
}

/**
 * Represents a MovieShow with its date and ticket information.
 */
class MovieShow {
    private Date date;
    private int totalTickets;
    private int ticketsLeft;

    public MovieShow(Date date, int totalTickets) {
        this.date = date;
        this.totalTickets = totalTickets;
        this.ticketsLeft = totalTickets;
    }

    /**
     * Gets the date of the movie show.
     * @return Date object representing the show's date.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Gets the number of tickets left for this show.
     * @return Number of remaining tickets.
     */
    public int getTicketsLeft() {
        return ticketsLeft;
    }

    /**
     * Gets the total number of tickets for this show.
     * @return Total tickets available initially.
     */
    public int getTotalTickets() {
        return totalTickets;
    }

    /**
     * Deducts the specified number of tickets from the remaining tickets.
     * @param numberToDeduct Number of tickets to deduct.
     */
    public void deductTickets(int numberToDeduct) {
        this.ticketsLeft -= numberToDeduct;
    }
}

/**
 * Represents an Order for movie tickets.
 */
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
        this.confirmation = null;
    }

    /**
     * Verifies if the order information is valid.
     * @return True if valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        if (name == null || name.isEmpty() || email == null || email.isEmpty()) {
            return false;
        }
        if (!isValidEmail(email)) {
            return false;
        }
        return numberOfTickets > 0;
    }

    private boolean isValidEmail(String email) {
        return Pattern.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", email);
    }

    /**
     * Checks if the order can be fulfilled based on current date and ticket availability.
     * @param currentDate The current date to check against.
     * @return True if feasible, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        if (numberOfTickets <= 0 || numberOfTickets > show.getTicketsLeft()) {
            return false;
        }

        LocalDateTime showTime = show.getDate().toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime();
        LocalDateTime fifteenMinutesBefore = showTime.minusMinutes(15);

        LocalDateTime currentDateTime = currentDate.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime();
        return currentDateTime.isBefore(fifteenMinutesBefore) || currentDateTime.equals(fifteenMinutesBefore);
    }

    /**
     * Processes the order and attempts to reserve tickets.
     * @param currentDate The current date.
     * @return True if successful, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false;
        }

        try {
            show.deductTickets(numberOfTickets);
            confirmation = createConfirmation();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private Confirmation createConfirmation() {
        Confirmation confirmation = new Confirmation();
        for (int i = 0; i < numberOfTickets; i++) {
            Ticket ticket = new Ticket(show);
            confirmation.addTicket(ticket);
        }
        this.confirmation = confirmation;
        return confirmation;
    }

    public MovieShow getShow() {
        return show;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public Confirmation getConfirmation() {
        return confirmation;
    }
}

/**
 * Represents a Ticket for a movie show.
 */
class Ticket {
    private MovieShow show;

    public Ticket(MovieShow show) {
        this.show = show;
    }

    public MovieShow getShow() {
        return show;
    }
}

/**
 * Represents a Confirmation of an order with associated tickets.
 */
class Confirmation {
    private List<Ticket> tickets;

    public Confirmation() {
        this.tickets = new ArrayList<>();
    }

    /**
     * Adds a ticket to this confirmation.
     * @param ticket The ticket to add.
     */
    public void addTicket(Ticket ticket) {
        tickets.add(ticket);
    }

    /**
     * Gets all tickets in this confirmation.
     * @return List of Ticket objects.
     */
    public List<Ticket> getTickets() {
        return tickets;
    }
}
/*=== COMPILE LOG ===
2025-06-28 17:47:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
