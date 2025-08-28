import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

 class Film {
    private String title;
    private List<MovieShow> shows = new ArrayList<>();

    /**
     * Adds a new movie show to the film after checking for date conflicts.
     * @param newShow The new movie show to add.
     * @return true if the show was added successfully, false if a date conflict exists.
     */
    public boolean addMovieShow(MovieShow newShow) {
        for (MovieShow show : shows) {
            if (show.getDate().isEqual(newShow.getDate())) {
                return false;
            }
        }
        shows.add(newShow);
        newShow.setFilm(this);
        return true;
    }

    public List<MovieShow> getMovieShows() {
        return new ArrayList<>(shows);
    }

    /**
     * Calculate the attendance rate for this film based on shows that have already started.
     * @param currentDate The current date and time to compare against show start times.
     * @return The attendance rate as a double between 0.0 and 1.0. Returns 0.0 if no shows have started.
     */
    public double calculateAttendanceRate(LocalDateTime currentDate) {
        int orderedTicketsSum = 0;
        int totalTicketsSum = 0;

        for (MovieShow show : shows) {
            if (show.getDate().isAfter(currentDate)) {
                continue;
            }
            int orderedTickets = 30 - show.getTicketsLeft();
            orderedTicketsSum += orderedTickets;
            totalTicketsSum += 30;
        }

        return totalTicketsSum == 0 ? 0.0 : (double) orderedTicketsSum / totalTicketsSum;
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
    private int ticketsLeft = 30;
    private Film film;

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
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
}

 class Order {
    private String name;
    private String email;
    private int numberOfTickets;
    private boolean needsReminder;
    private MovieShow show;
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

    /**
     * Processes the order by verifying the information and checking feasibility.
     * @param currentDate The current date and time.
     * @return true if the order was successfully processed, false otherwise.
     */
    public boolean process(LocalDateTime currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false;
        }
        show.setTicketsLeft(show.getTicketsLeft() - numberOfTickets);
        return true;
    }

    /**
     * Checks if the order is feasible based on ticket availability and time constraints.
     * @param currentDate The current date and time.
     * @return true if feasible, false otherwise.
     */
    public boolean checkOrderFeasible(LocalDateTime currentDate) {
        if (numberOfTickets <= 0 || numberOfTickets > show.getTicketsLeft()) {
            return false;
        }
        LocalDateTime latestOrderTime = show.getDate().minusMinutes(15);
        return !currentDate.isAfter(latestOrderTime);
    }

    /**
     * Verifies the order information validity.
     * @return true if name, email, and tickets are valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return name != null && !name.trim().isEmpty()
                && email != null && EMAIL_PATTERN.matcher(email).matches()
                && numberOfTickets > 0;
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
}

 class Confirmation {
    private Order order;
    private List<Ticket> tickets = new ArrayList<>();

    /**
     * Creates a confirmation for the given order with generated tickets.
     * @param order The successfully processed order.
     * @return Confirmation object containing order details and tickets.
     */
    public static Confirmation createConfirmation(Order order) {
        Confirmation confirmation = new Confirmation();
        confirmation.order = order;
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            confirmation.tickets.add(new Ticket(order.getMovieShow()));
        }
        return confirmation;
    }

    public Order getOrder() {
        return order;
    }

    public List<Ticket> getTickets() {
        return new ArrayList<>(tickets);
    }
}

 class Ticket {
    private MovieShow show;

    public Ticket(MovieShow show) {
        this.show = show;
    }

    public MovieShow getShow() {
        return show;
    }

    public void setShow(MovieShow show) {
        this.show = show;
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:01:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
