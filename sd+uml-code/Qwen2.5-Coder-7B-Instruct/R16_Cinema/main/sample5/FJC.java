import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

 class Film {
    private String title;
    private List<MovieShow> shows;

    public Film(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    /**
     * Adds a new movie show to the film.
     * @param movieShow The movie show to be added.
     * @return true if the movie show is added successfully, false otherwise.
     */
    public boolean addMovieShow(MovieShow movieShow) {
        for (MovieShow show : shows) {
            if (show.getDate().equals(movieShow.getDate())) {
                return false; // Conflict in dates
            }
        }
        shows.add(movieShow);
        movieShow.setFilm(this);
        return true;
    }

    /**
     * Returns the list of movie shows.
     * @return The list of movie shows.
     */
    public List<MovieShow> getMovieShows() {
        return shows;
    }

    /**
     * Calculates the attendance rate for a film.
     * @param currentDate The current date.
     * @return The attendance rate.
     */
    public double calculateAttendanceRate(Date currentDate) {
        double totalTickets = 0;
        double orderedTickets = 0;
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        for (MovieShow show : shows) {
            if (dateFormat.parse(show.getDate()).before(currentDate)) {
                totalTickets += 30; // Assuming 30 tickets per show
                orderedTickets += show.getTicketsLeft(); // Tickets left indicate ordered tickets
            }
        }
        if (totalTickets == 0) {
            return 0;
        }
        return orderedTickets / totalTickets;
    }
}

 class MovieShow {
    private String date;
    private int ticketsLeft;
    private Film film;

    public MovieShow(String date) {
        this.date = date;
        this.ticketsLeft = 30; // Assuming 30 tickets per show
    }

    /**
     * Returns the date of the movie show.
     * @return The date of the movie show.
     */
    public String getDate() {
        return date;
    }

    /**
     * Sets the date of the movie show.
     * @param date The date of the movie show.
     */
    public void setDate(String date) {
        this.date = date;
    }

    /**
     * Returns the number of tickets left.
     * @return The number of tickets left.
     */
    public int getTicketsLeft() {
        return ticketsLeft;
    }

    /**
     * Sets the number of tickets left.
     * @param ticketsLeft The number of tickets left.
     */
    public void setTicketsLeft(int ticketsLeft) {
        this.ticketsLeft = ticketsLeft;
    }

    /**
     * Calculates the remaining tickets after an order.
     * @param order The order.
     * @return The remaining tickets.
     */
    public int calculateRemainingTickets(Order order) {
        return ticketsLeft - order.getNumberOfTickets();
    }

    /**
     * Returns the film associated with the movie show.
     * @return The film associated with the movie show.
     */
    public Film getFilm() {
        return film;
    }

    /**
     * Sets the film associated with the movie show.
     * @param film The film associated with the movie show.
     */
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

    public Order(String name, String email, int numberOfTickets, boolean needsReminder, MovieShow show) {
        this.name = name;
        this.email = email;
        this.numberOfTickets = numberOfTickets;
        this.needsReminder = needsReminder;
        this.show = show;
    }

    /**
     * Returns the movie show associated with the order.
     * @return The movie show associated with the order.
     */
    public MovieShow getMovieShow() {
        return show;
    }

    /**
     * Returns the number of tickets in the order.
     * @return The number of tickets in the order.
     */
    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    /**
     * Returns the confirmation record.
     * @return The confirmation record.
     */
    public Confirmation getConfirmation() {
        return confirmation;
    }

    /**
     * Processes the order.
     * @param currentDate The current date.
     * @return true if the order is processed successfully, false otherwise.
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false;
        }

        int remainingTickets = show.calculateRemainingTickets(this);
        if (remainingTickets < 0) {
            return false; // Insufficient tickets
        }

        show.setTicketsLeft(remainingTickets);
        confirmation = new Confirmation(this);
        return true;
    }

    /**
     * Checks if the order is feasible.
     * @param currentDate The current date.
     * @return true if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasible(Date currentDate) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date showDate = dateFormat.parse(show.getDate());
            Date now = dateFormat.parse(dateFormat.format(currentDate));
            if (now.after(showDate) || now.equals(showDate)) {
                return false; // Order time is after or equal to movie show time
            }
            if (new Date(now.getTime() - 15 * 60 * 1000).after(showDate)) {
                return false; // Order time is 15 minutes before movie show time
            }
            return true;
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Verifies if the order information is valid.
     * @return true if the order information is valid, false otherwise.
     */
    public boolean verifyOrderInfo() {
        return !name.isEmpty() && !email.isEmpty() && numberOfTickets > 0;
    }
}

 class Confirmation {
    private List<Ticket> tickets;

    public Confirmation(Order order) {
        tickets = new ArrayList<>();
        for (int i = 0; i < order.getNumberOfTickets(); i++) {
            tickets.add(new Ticket(order.getMovieShow()));
        }
    }

    /**
     * Creates a confirmation record with the booked tickets.
     * @return The confirmation record.
     */
    public Confirmation createConfirmation() {
        return this;
    }
}

 class Ticket {
    private MovieShow show;

    public Ticket(MovieShow show) {
        this.show = show;
    }

    /**
     * Returns the movie show associated with the ticket.
     * @return The movie show associated with the ticket.
     */
    public MovieShow getShow() {
        return show;
    }

    /**
     * Sets the movie show associated with the ticket.
     * @param show The movie show associated with the ticket.
     */
    public void setShow(MovieShow show) {
        this.show = show;
    }
}
/*=== COMPILE LOG ===
2025-06-29 13:36:20
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_133556_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample5\src\FJC.java:49: 错误: 未报告的异常错误ParseException; 必须对其进行捕获或声明以便抛出
            if (dateFormat.parse(show.getDate()).before(currentDate)) {
                                ^
1 个错误
=== END COMPILE LOG ===*/
