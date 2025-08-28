import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;

class Film {
    private String title;
    private List<MovieShow> shows;

    public Film(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<MovieShow> getShows() {
        return shows;
    }

    public boolean addMovieShow(MovieShow show) {
        // Check for date conflicts
        for (MovieShow existingShow : shows) {
            if (existingShow.conflictsWith(show)) {
                return false;
            }
        }
        shows.add(show);
        return true;
    }

    public double calculateAttendanceRate(Date currentDate) {
        double totalTickets = 0;
        double orderedTickets = 0;
        for (MovieShow show : shows) {
            if (show.getShowDate().getTime() <= currentDate.getTime()) {
                orderedTickets += show.getTicketsLeft();
                totalTickets += show.getInitialTicketCount();
            }
        }
        if (totalTickets == 0) {
            return 0.0;
        }
        return (orderedTickets / totalTickets) * 100;
    }
}

class MovieShow {
    private Date date;
    private int ticketsLeft;
    private int initialTicketCount;

    public MovieShow(Date date, int initialTicketCount) {
        this.date = date;
        this.ticketsLeft = initialTicketCount;
        this.initialTicketCount = initialTicketCount;
    }

    public Date getShowDate() {
        return date;
    }

    public void setShowDate(Date date) {
        this.date = date;
    }

    public int getTicketsLeft() {
        return ticketsLeft;
    }

    public void setTicketsLeft(int ticketsLeft) {
        this.ticketsLeft = ticketsLeft;
    }

    public int getInitialTicketCount() {
        return initialTicketCount;
    }

    public boolean conflictsWith(MovieShow otherShow) {
        // Check if the date ranges overlap
        // Assuming shows can't overlap at all
        return date.compareTo(otherShow.date) < 0 ? 
            date.getTime() + (2 * 60 * 60 * 1000) > otherShow.date.getTime() : 
            otherShow.date.getTime() + (2 * 60 * 60 * 1000) > date.getTime();
    }

    public void deductTickets(int numTickets) {
        this.ticketsLeft -= numTickets;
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
        this.confirmation = null;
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

    public boolean needsReminder() {
        return needsReminder;
    }

    public Confirmation getConfirmation() {
        return confirmation;
    }

    public boolean verifyOrderInfo() {
        // Check if all required fields are valid
        if (name == null || name.isEmpty() || email == null || email.isEmpty()) {
            return false;
        }
        if (numberOfTickets <= 0) {
            return false;
        }
        return true;
    }

    public boolean checkOrderFeasible(Date currentDate) {
        if (show.getTicketsLeft() < numberOfTickets) {
            return false;
        }
        // Check if current date is at least 15 minutes before show time
        long fifteenMinutes = 15 * 60 * 1000;
        Date cutoffDate = new Date(show.getShowDate().getTime() - fifteenMinutes);
        return currentDate.before(cutoffDate);
    }

    public boolean processOrder(Date currentDate) {
        if (!verifyOrderInfo()) {
            return false;
        }
        if (!checkOrderFeasible(currentDate)) {
            return false;
        }
        try {
            // Reserve tickets
            show.deductTickets(numberOfTickets);
            // Create tickets
            Confirmation conf = new Confirmation();
            for (int i = 0; i < numberOfTickets; i++) {
                Ticket ticket = new Ticket(show);
                conf.addTicket(ticket);
            }
            conf.createConfirmation();
            this.confirmation = conf;
            return true;
        } catch (Exception e) {
            // Rollback changes
            show.deductTickets(-numberOfTickets);
            return false;
        }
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
}

class Confirmation {
    private List<Ticket> tickets;

    public Confirmation() {
        this.tickets = new ArrayList<>();
    }

    public void addTicket(Ticket ticket) {
        tickets.add(ticket);
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public String createConfirmationMessage() {
        StringBuilder msg = new StringBuilder();
        msg.append("Confirmation:\n");
        msg.append("Name: ").append(getOrder().getName()).append("\n");
        msg.append("Email: ").append(getOrder().getEmail()).append("\n");
        msg.append("Number of Tickets: ").append(getOrder().getNumberOfTickets()).append("\n");
        msg.append("Show Date: ").append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")).format(getOrder().getMovieShow().getShowDate()));
        return msg.toString();
    }

    // Helper method to get the order (assuming it's accessible)
    private Order getOrder() {
        // Implementation to retrieve the order
        return null;
    }
}

class Main {
    public static void main(String[] args) {
        // Example usage
        Film film = new Film("Example Movie");
        Date showDate = new Date();
        MovieShow show = new MovieShow(showDate, 100);
        film.addMovieShow(show);

        Order order = new Order("John Doe", "john@example.com", 5, true, show);
        Date currentDate = new Date();
        boolean success = order.processOrder(currentDate);
        if (success) {
            System.out.println("Order processed successfully: " + order.getConfirmation().createConfirmationMessage());
        } else {
            System.out.println("Order failed.");
        }
    }
}
/*=== COMPILE LOG ===
2025-06-28 17:24:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample9\src\FJC.java:220: 错误: 需要';'
        msg.append("Show Date: ").append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")).format(getOrder().getMovieShow().getShowDate()));
                                                                                                                                     ^
1 个错误
=== END COMPILE LOG ===*/
