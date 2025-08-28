import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Represents a Film with its movie shows.
 */
class Film {
    private String title;
    private List<MovieShow> shows;

    public Film(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    /**
     * Adds a new movie show to this film.
     * @param show The movie show to add.
     * @return True if the show was added successfully, false otherwise.
     */
    public boolean addMovieShow(MovieShow show) {
        return this.shows.add(show);
    }

    /**
     * Retrieves all movie shows for this film.
     * @return List of MovieShow objects.
     */
    public List<MovieShow> getMovieShows() {
        return this.shows;
    }

    /**
     * Calculates the attendance rate for this film.
     * @param currentDate The current date to consider shows up to.
     * @return The attendance rate as a double between 0 and 1.
     */
    public double calculateAttendanceRate(LocalDate currentDate) {
        double totalTickets = 0;
        double soldTickets = 0;

        for (MovieShow show : shows) {
            if (show.getDate().isBefore(currentDate.plusMinutes(15)) || show.getDate().equals(currentDate)) {
                soldTickets += show.getTicketsLeft();
            }
            totalTickets += MovieShow.TOTAL_TICKETS;
        }

        if (totalTickets == 0) {
            return 0.0;
        }
        return soldTickets / totalTickets;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}

/**
 * Represents a MovieShow with associated tickets and date.
 */
class MovieShow {
    public static final int TOTAL_TICKETS = 30;
    private LocalDate date;
    private int ticketsLeft;

    public MovieShow(LocalDate date) {
        this.date = date;
        this.ticketsLeft = TOTAL_TICKETS;
    }

    /**
     * Calculates remaining tickets after an order.
     * @param order The order to process.
     * @return The remaining tickets after processing the order.
     */
    public int calculateRemainingTickets(Order order) {
        return this.ticketsLeft - order.getNumberOfTickets();
    }

    // Getters and Setters
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public int getTicketsLeft() { return ticketsLeft; }
    public void setTicketsLeft(int ticketsLeft) { this.ticketsLeft = ticketsLeft; }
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
     * Processes the order and attempts to reserve tickets.
     * @param currentDate The current date to check against show times.
     * @return True if the order was successfully processed, false otherwise.
     */
    public boolean process(LocalDate currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false;
        }

        try {
            // Attempt to reserve tickets
            int remaining = show.calculateRemainingTickets(this);
            if (remaining < 0) {
                return false;
            }
            show.setTicketsLeft(remaining);

            // Create confirmation and tickets
            this.confirmation = new Confirmation();
            for (int i = 0; i < numberOfTickets; i++) {
                Ticket ticket = new Ticket(this.show);
                confirmation.addTicket(ticket);
            }
            confirmation.createConfirmation();

            return true;
        } catch (Exception e) {
            // Rollback changes if any error occurs
            show.setTicketsLeft(show.getTicketsLeft() + numberOfTickets);
            this.confirmation = null;
            return false;
        }
    }

    /**
     * Checks if the order information is valid.
     * @return True if all required information is present and valid.
     */
    public boolean verifyOrderInfo() {
        if (name == null || name.isEmpty() || email == null || email.isEmpty()) {
            return false;
        }
        if (numberOfTickets <= 0 || numberOfTickets > MovieShow.TOTAL_TICKETS) {
            return false;
        }
        return true;
    }

    /**
     * Checks if the order is feasible based on current date and ticket availability.
     * @param currentDate The current date to check against.
     * @return True if the order can be fulfilled.
     */
    public boolean checkOrderFeasible(LocalDate currentDate) {
        if (show == null) {
            return false;
        }
        LocalDate showTime = show.getDate();
        if (currentDate.isAfter(showTime.minusMinutes(15))) {
            return false;
        }
        return show.getTicketsLeft() >= numberOfTickets;
    }

    // Getters and Setters
    public MovieShow getMovieShow() { return show; }
    public int getNumberOfTickets() { return numberOfTickets; }
    public Confirmation getConfirmation() { return confirmation; }
}

/**
 * Represents a ticket for a MovieShow.
 */
class Ticket {
    private MovieShow show;

    public Ticket(MovieShow show) {
        this.show = show;
    }

    // Getters and Setters
    public MovieShow getShow() { return show; }
}

/**
 * Represents a Confirmation of an Order with associated tickets.
 */
class Confirmation {
    private List<Ticket> tickets;

    public Confirmation() {
        this.tickets = new ArrayList<>();
    }

    /**
     * Creates the confirmation with associated tickets.
     * @return This Confirmation instance.
     */
    public Confirmation createConfirmation() {
        return this;
    }

    /**
     * Adds a ticket to this confirmation.
     * @param ticket The ticket to add.
     */
    public void addTicket(Ticket ticket) {
        this.tickets.add(ticket);
    }

    // Getters and Setters
    public List<Ticket> getTickets() { return tickets; }
}
/*=== COMPILE LOG ===
2025-06-28 17:24:14
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample8\src\FJC.java:45: 错误: 找不到符号
            if (show.getDate().isBefore(currentDate.plusMinutes(15)) || show.getDate().equals(currentDate)) {
                                                   ^
  符号:   方法 plusMinutes(int)
  位置: 类型为LocalDate的变量 currentDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample8\src\FJC.java:170: 错误: 找不到符号
        if (currentDate.isAfter(showTime.minusMinutes(15))) {
                                        ^
  符号:   方法 minusMinutes(int)
  位置: 类型为LocalDate的变量 showTime
2 个错误
=== END COMPILE LOG ===*/
