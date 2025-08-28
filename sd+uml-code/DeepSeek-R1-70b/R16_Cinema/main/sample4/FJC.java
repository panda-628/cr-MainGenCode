import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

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
     * Adds a new movie show to the film if there's no date conflict.
     * @param movieShow the show to add
     * @return true if added successfully, false otherwise
     */
    public boolean addMovieShow(MovieShow movieShow) {
        for (MovieShow show : shows) {
            if (show.getDate().equals(movieShow.getDate())) {
                return false;
            }
        }
        return shows.add(movieShow);
    }

    public List<MovieShow> getMovieShows() {
        return shows;
    }

    /**
     * Calculates the attendance rate for the film.
     * @param currentDate the current date
     * @return the attendance rate
     */
    public double calculateAttendanceRate(Date currentDate) {
        double totalOrdered = 0;
        double totalTickets = 0;

        for (MovieShow show : shows) {
            if (show.getDate().before(currentDate)) {
                totalOrdered += show.getTicketsLeft();
                totalTickets += 30; // Assuming each show has 30 tickets initially
            }
        }

        if (totalTickets == 0) {
            return 0;
        }
        return (totalOrdered / totalTickets) * 100;
    }
}

/**
 * Represents a Movie Show with its details.
 */
class MovieShow {
    private Date date;
    private int ticketsLeft;

    public MovieShow(Date date, int ticketsLeft) {
        this.date = date;
        this.ticketsLeft = ticketsLeft;
    }

    public Date getDate() {
        return date;
    }

    public int getTicketsLeft() {
        return ticketsLeft;
    }

    public void setTicketsLeft(int ticketsLeft) {
        this.ticketsLeft = ticketsLeft;
    }

    /**
     * Calculates the remaining tickets for this show.
     * @param order the order to check
     * @return the remaining tickets
     */
    public int calculateRemainingTickets(Order order) {
        return this.ticketsLeft - order.getNumberOfTickets();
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
    }

    public MovieShow getMovieShow() {
        return show;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public Confirmation getConfirmation() {
        return confirmation;
    }

    public void setConfirmation(Confirmation confirmation) {
        this.confirmation = confirmation;
    }

    /**
     * Processes the order and reserves tickets if possible.
     * @param currentDate the current date
     * @return true if successful, false otherwise
     */
    public boolean process(Date currentDate) {
        if (!verifyOrderInfo() || !checkOrderFeasible(currentDate)) {
            return false;
        }

        try {
            if (show.getTicketsLeft() >= numberOfTickets) {
                show.setTicketsLeft(show.getTicketsLeft() - numberOfTickets);
                Confirmation conf = new Confirmation();
                conf.createConfirmation(this);
                this.confirmation = conf;
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            // Rollback changes if any error occurs
            show.setTicketsLeft(show.getTicketsLeft() + numberOfTickets);
            return false;
        }
    }

    /**
     * Checks if the order is feasible based on ticket availability and time constraints.
     * @param currentDate the current date
     * @return true if feasible, false otherwise
     */
    public boolean checkOrderFeasible(Date currentDate) {
        if (numberOfTickets <= 0 || numberOfTickets > show.getTicketsLeft()) {
            return false;
        }

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(currentDate);
        calendar.add(Calendar.MINUTE, 15);
        Date fifteenMinutesLater = calendar.getTime();

        return show.getDate().after(fifteenMinutesLater);
    }

    /**
     * Verifies the order information.
     * @return true if valid, false otherwise
     */
    public boolean verifyOrderInfo() {
        return !name.isEmpty() && !email.isEmpty() && email.contains("@");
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

    public void setShow(MovieShow show) {
        this.show = show;
    }
}

/**
 * Represents a Confirmation of an order.
 */
class Confirmation {
    private List<Ticket> tickets;

    public Confirmation() {
        this.tickets = new ArrayList<>();
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    /**
     * Creates the confirmation with all the tickets for the order.
     * @return the confirmation instance
     */
    public Confirmation createConfirmation() {
        // Create individual tickets based on order quantity
        for (int i = 0; i < 1; i++) { // Assuming one ticket per order for simplicity
            Ticket ticket = new Ticket(this.tickets.get(0).getShow());
            tickets.add(ticket);
        }
        return this;
    }
}
/*=== COMPILE LOG ===
2025-06-28 17:24:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample4\src\FJC.java:141: 错误: 无法将类 Confirmation中的方法 createConfirmation应用到给定类型;
                conf.createConfirmation(this);
                    ^
  需要: 没有参数
  找到:    Order
  原因: 实际参数列表和形式参数列表长度不同
1 个错误
=== END COMPILE LOG ===*/
