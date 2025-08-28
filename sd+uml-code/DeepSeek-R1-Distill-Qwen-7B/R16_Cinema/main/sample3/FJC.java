package ticketReservationSystem;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util Resources;

 class Film {
    private String title;
    private List<MovieShow> movieShows;
    private static final String DEFAULT_TITLE = "Movie Title";

    public Film(String title) {
        this.title = title;
        this.movieShows = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public List<MovieShow> getMovieShows() {
        return movieShows;
    }

    public void addMoviShow(MovieShow show) {
        String formattedDate = show.getDate().format("yyyy-MM-dd HH:mm:ss");
        for (MovieShow existingShow : movieShows) {
            if (existingShow.getDate().equals(show.getDate()) 
                    && existingShow.getShowTime().equals(show.getShowTime())) {
                return;
            }
        }
        show.setShowTime(show.getShowTime().add(Calendar.MINUTES, 15));
        show.setDate(show.getDate());
        movieShows.add(show);
    }

    public void setMovieShows(List<MovieShow> movieShows) {
        this.movieShows = movieShows;
    }
}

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

    public void setDate(Date date) {
        this.date = date;
    }

    public void setTicketsLeft(int ticketsLeft) {
        this.ticketsLeft = ticketsLeft;
    }

    public int calculateRemainingTickets(Order order) {
        Date currentTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(order.getCurrentDate());
        if (order.getShow().getDate() <= currentTime 
                && order.getShow().getTime().subtract(Calendar.MINUTES, 15) <= currentTime) {
            return 0;
        }
        return order.getShow().getTicketsLeft();
    }
}

 class Order {
    private String name;
    private String email;
    private int numberOfTickets;
    private boolean needsReminder;
    private MovieShow show;
    private Confirmation confirmation;

    public Order(String name, String email, int numberOfTickets, boolean needsReminder, MovieShow show, Confirmation confirmation) {
        this.name = name;
        this.email = email;
        this.numberOfTickets = numberOfTickets;
        this.needsReminder = needsReminder;
        this.show = show;
        this.confirmation = confirmation;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public boolean needsReminder() {
        return needsReminder;
    }

    public MovieShow getShow() {
        return show;
    }

    public Confirmation getConfirmation() {
        return confirmation;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setNumberOfTickets(int numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }

    public void setNeedsReminder(boolean needsReminder) {
        this.needsReminder = needsReminder;
    }

    public void setShow(MovieShow show) {
        this.show = show;
    }

    public void setConfirmation(Confirmation confirmation) {
        this.confirmation = confirmation;
    }

    public boolean checkOrderFeasible(Date current) {
        if (numberOfTickets <= 0 || numberOfTickets > getRemainingTickets(current)) {
            return false;
        }
        if (!isValidOrderInfo()) {
            return false;
        }
        return true;
    }

    public boolean isValidOrderInfo() {
        if (name == null || name.isEmpty()) {
            return false;
        }
        if (email == null || email.isEmpty()) {
            return false;
        }
        if (show == null || show.getShow() == null) {
            return false;
        }
        return true;
    }

    public int getRemainingTickets(current Date) {
        return calculateRemainingTickets(new Order<>(name, email, numberOfTickets, needsReminder, show, null));
    }

    public boolean process(Date current) {
        try {
            if (!checkOrderFeasible(current)) {
                rollback();
                return false;
            }
            if (!verifyOrderInfo()) {
                rollback();
                return false;
            }
            // Additional processing steps
            return true;
        } catch (Exception e) {
            rollback();
            return false;
        }
    }

    public void verifyOrderInfo() {
        if (name == null) {
            throw new IllegalArgumentException("Name cannot be null");
        }
        if (email == null) {
            throw new IllegalArgumentException("Email cannot be null");
        }
        if (show == null) {
            throw new IllegalArgumentException("Show cannot be null");
        }
    }

    public Confirmation createConfirmation() {
        String confirmation = String.format("Order Confirmation\n\nName: %s\nEmail: %s\nNumber of Tickets: %d\nShow Details:\n%s", 
                name, email, numberOfTickets, show);
        return new Confirmation(new ArrayList<>(), confirmation);
    }

    public static Confirmation createConfirmation(Order order) {
        return new Confirmation(order.getConfirmation().getTickets(), order.getConfirmation().createString());
    }

    public static Confirmation createConfirmation(String tickets, String string) {
        return new Confirmation(tickets, string);
    }
}

 class Confirmation {
    private List<Ticket> tickets;

    private Confirmation() {
        this(tickets, "");
    }

    private Confirmation(List<Ticket> tickets, String string) {
        this.tickets = tickets;
        this.string = string;
    }

    public String getTicketString() {
        return string;
    }

    public Confirmation createConfirmation() {
        return new Confirmation(new ArrayList<>(), "");
    }

    public Confirmation createConfirmation(String... strings) {
        return new Confirmation(new ArrayList<>(), String.join("\n", strings));
    }

    public static Confirmation fromString(String string) {
        String[] lines = string.split("\n");
        List<Ticket> tickets = new ArrayList<>();
        for (String line : lines) {
            if (!line.isEmpty()) {
                tickets.add(new Ticket());
                tickets.get(tickets.size() - 1).setToLine(line);
            }
        }
        return new Confirmation(tickets, string);
    }

    public static Confirmation fromList(List<Ticket> tickets, String string) {
        return new Confirmation(tickets, string);
    }

    public static Confirmation createConfirmationFromOrder(Order order) {
        return new Confirmation(new ArrayList<>(), order.getConfirmation().getString());
    }

    public static Confirmation createConfirmationFromOrder(Order order, String... strings) {
        return new Confirmation(new ArrayList<>(), order.getConfirmation().getString() + "\n" + 
                String.join("\n", strings));
    }

    public String getString() {
        return string;
    }

    public void setToLine(String ticketString) {
        ticketString = ticketString;
    }

    public void setString(String newString) {
        string = newString;
    }

    public static Confirmation fromString(String string) {
        // Already implemented above
    }

    public static Confirmation createConfirmationFromOrder(Order order) {
        // Already implemented above
    }
}

 class HelperMethods {
    public static Date parse(String dateString) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateString);
    }

    public static void setTimeToNow(Date date) {
        date.setTime(date.getTime());
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:15:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample3\src\FJC.java:7: 错误: 需要';'
import java.util Resources;
                ^
1 个错误
=== END COMPILE LOG ===*/
