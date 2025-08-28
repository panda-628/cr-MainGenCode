import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class Ticket {
    private int id;
    private Order order;
    private MovieShow movieShow;

    public Ticket() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public void setMovieShow(MovieShow movieShow) {
        this.movieShow = movieShow;
    }
}

class MovieShow {
    private int id;
    private String filmTitle;
    private Date startTime;
    private int totalTickets;
    private int availableTickets;
    private int orderedTickets;
    private List<Order> orders;

    public MovieShow() {
        this.orders = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFilmTitle() {
        return filmTitle;
    }

    public void setFilmTitle(String filmTitle) {
        this.filmTitle = filmTitle;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public void setTotalTickets(int totalTickets) {
        this.totalTickets = totalTickets;
        this.availableTickets = totalTickets;
    }

    public int getAvailableTickets() {
        return availableTickets;
    }

    public void setAvailableTickets(int availableTickets) {
        this.availableTickets = availableTickets;
    }

    public int getOrderedTickets() {
        return orderedTickets;
    }

    public void setOrderedTickets(int orderedTickets) {
        this.orderedTickets = orderedTickets;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void addOrder(Order order) {
        this.orders.add(order);
    }

    public boolean reserveTickets(int numTickets) {
        if (numTickets > this.availableTickets) {
            return false;
        }
        this.availableTickets -= numTickets;
        this.orderedTickets += numTickets;
        return true;
    }

    public static boolean checkConflict(Date time1, Date time2) {
        long diff = Math.abs(time1.getTime() - time2.getTime());
        return diff <= (15 * 60 * 1000);
    }
}

class Order {
    private int id;
    private String name;
    private String email;
    private MovieShow movieShow;
    private int tickets;
    private boolean reminder;
    private String confirmation;
    private List<Ticket> ticketsList;

    public Order() {
        this.ticketsList = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public void setMovieShow(MovieShow movieShow) {
        this.movieShow = movieShow;
    }

    public int getTickets() {
        return tickets;
    }

    public void setTickets(int tickets) {
        this.tickets = tickets;
    }

    public boolean isReminder() {
        return reminder;
    }

    public void setReminder(boolean reminder) {
        this.reminder = reminder;
    }

    public String getConfirmation() {
        return confirmation;
    }

    public void setConfirmation(String confirmation) {
        this.confirmation = confirmation;
    }

    public List<Ticket> getTicketsList() {
        return ticketsList;
    }

    public void addTicket(Ticket ticket) {
        this.ticketsList.add(ticket);
    }

    public boolean isValid() {
        if (this.name == null || this.name.isEmpty()) {
            return false;
        }
        if (this.email == null || this.email.isEmpty() || !this.email.contains("@")) {
            return false;
        }
        if (this.tickets <= 0) {
            return false;
        }
        return true;
    }

    public boolean process(Cinema cinema) {
        return cinema.processOrder(this);
    }
}

class Cinema {
    private List<MovieShow> movieShows;
    private List<Order> orders;
    private SimpleDateFormat dateFormat;

    public Cinema() {
        this.movieShows = new ArrayList<>();
        this.orders = new ArrayList<>();
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    }

    public boolean addMovieShow(MovieShow newShow) {
        for (MovieShow existing : movieShows) {
            if (MovieShow.checkConflict(existing.getStartTime(), newShow.getStartTime())) {
                return false;
            }
        }
        movieShows.add(newShow);
        return true;
    }

    public double calculateAttendanceRate(String filmTitle) {
        double totalOrdered = 0;
        double totalTickets = 0;
        Date currentTime = new Date();

        for (MovieShow show : movieShows) {
            if (show.getFilmTitle().equals(filmTitle)) {
                Date showTime = show.getStartTime();
                if (showTime.before(currentTime)) {
                    totalOrdered += show.getOrderedTickets();
                    totalTickets += show.getTotalTickets();
                }
            }
        }

        if (totalTickets == 0) {
            return 0.0;
        }
        return (totalOrdered / totalTickets) * 100;
    }

    public boolean processOrder(Order order) {
        if (!order.isValid()) {
            return false;
        }

        MovieShow show = order.getMovieShow();
        Date currentTime = new Date();
        Date showTime = show.getStartTime();

        if (currentTime.after(new Date(showTime.getTime() - (15 * 60 * 1000)))) {
            return false;
        }

        if (order.getTickets() > show.getAvailableTickets()) {
            return false;
        }

        if (!show.reserveTickets(order.getTickets())) {
            return false;
        }

        for (int i = 0; i < order.getTickets(); i++) {
            Ticket ticket = new Ticket();
            ticket.setOrder(order);
            ticket.setMovieShow(show);
            order.addTicket(ticket);
        }

        String confirmation = createConfirmation(order);
        order.setConfirmation(confirmation);
        orders.add(order);
        return true;
    }

    public String createConfirmation(Order order) {
        StringBuilder sb = new StringBuilder();
        sb.append("Confirmation for order ID: ").append(order.getId()).append("\n");
        sb.append("Name: ").append(order.getName()).append("\n");
        sb.append("Email: ").append(order.getEmail()).append("\n");
        sb.append("Movie Show: ").append(order.getMovieShow().getFilmTitle()).append(" at ")
                .append(dateFormat.format(order.getMovieShow().getStartTime())).append("\n");
        sb.append("Number of Tickets: ").append(order.getTickets()).append("\n");
        sb.append("Reminder: ").append(order.isReminder() ? "Yes" : "No").append("\n");
        return sb.toString();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 21:38:53
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
