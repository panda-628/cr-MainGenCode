import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

 class Film {
    private String title;
    private List<MovieShow> shows;
    
    public String getTitle() {
        return title;
    }

    public List<MovieShow> getShows() {
        return shows;
    }

    public void addMovieShow<MovieShow> (MovieShow show) {
        shows.add(show);
    }

    public void calculateAttendanceRate(Date currentDate) {
        double numerator = 0;
        double denominator = 0;
        for (MovieShow show : getShows()) {
            if (show.date.getTime() >= currentDate.getTime()) {
                numerator += show.getTicketsLeft();
            }
            denominator += show.getTicketsLeft();
        }
        if (denominator == 0) {
            return 0;
        }
        return numerator / denominator;
    }
}

 class MovieShow {
    private Date date;
    private int ticketsLeft;

    public Date getDate() {
        return date;
    }

    public int getTicketsLeft() {
        return ticketsLeft;
    }

    public int calculateRemainingTickets(Order order) {
        return Math.max(0, getTicketsLeft() - order.getNumberOfTickets());
    }
}

 class Order {
    private String name;
    private String email;
    private int numberOfTickets;
    private boolean needsReminder;
    private MovieShow show;
    private Confirmation confirmation;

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

    public void process(Date currentDate) {
        if (!verifyOrderInfo()) {
            return;
        }
        if (!checkOrderFeasible(currentDate)) {
            return;
        }
        try {
            show.calculateRemainingTickets(this);
            if (show.getRemaining() <= 0) {
                rollbackChanges();
                return;
            }
            // Deduct tickets and create individual tickets
            for (int i = 0; i < numberOfTickets; i++) {
                Ticket ticket = new Ticket();
                ticket.setMovieShow(show);
                ticket.setDate(dateStringToTimestamp(currentDate));
                ticket.setTimestamp(dateStringToTimestamp(currentDate));
                ticket.setUser(name);
                ticket.setEmail(email);
                ticket.setQuantity(i + 1);
                addTicket(ticket);
            }
            confirmation = createConfirmation();
            confirmation.addAll(tickets);
            show.setTicketsLeft(show.getTicketsLeft() - numberOfTickets);
            show.setRemaining(ticketsLeft - numberOfTickets);
            notifySuccess();
        } catch (Exception e) {
            rollbackChanges();
            return;
        }
        return false;
    }

    public boolean checkOrderFeasible(Date currentDate) {
        if (numberOfTickets <= 0 || numberOfTickets > show.getTicketsLeft()) {
            return false;
        }
        Date showTime = show.getDate();
        if (showTime.getTime() < currentDate.getTime() - 15 * 60 * 60 * 1000) {
            return false;
        }
        return true;
    }

    public boolean verifyOrderInfo() {
        if (name == null || name.isEmpty()) {
            return false;
        }
        if (email == null || email.isEmpty()) {
            return false;
        }
        if (numberOfTickets <= 0) {
            return false;
        }
        if (needsReminder == null || needsReminder != Boolean.TRUE && needsReminder != Boolean.FALSE) {
            return false;
        }
        return true;
    }

    private void rollbackChanges() {
        show.setRemaining(ticketsLeft);
        show.setTicketsLeft(getTicketsLeft());
        confirmation = null;
    }

    @SuppressWarnings("unchecked")
    public Confirmation createConfirmation() {
        return new Confirmation();
    }
}

 class Ticket {
    private MovieShow movieShow;
    private Date showTime;
    private String user;
    private String email;
    private int quantity;

    public void setMovieShow(MovieShow show) {
        movieShow = show;
    }

    public void setShowTime(Date showTime) {
        showTime = showTime;
    }

    public void setUser(String user) {
        user = user;
    }

    public void setEmail(String email) {
        email = email;
    }

    public void setQuantity(int quantity) {
        quantity = quantity;
    }

    public void toString() {
        return String.format("Ticket for %s on %s for %d quantity from %s via %s",
                user, showTime, quantity, email, movieShow);
    }
}

 class Confirmation {
    private List<Ticket> tickets;

    public Confirmation() {
        tickets = new ArrayList<>();
    }

    public void add(Ticket ticket) {
        tickets.add(ticket);
    }

    public Confirmation createConfirmation() {
        return this;
    }

    @Override
    public String toString() {
        return String.format("Confirmation for order: %s", tickets.stream()
                .map(ticket -> String.format("Ticket for %s on %s", ticket.getUser(), ticket.showTime))
                .collect(Collectors.joining(", ")));
    }
}

 class DateUtils {
    private static SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static Date parse(String dateString) {
        return sdf.parse(dateString);
    }

    public static String toString(Date date) {
        return sdf.format(date);
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:15:30
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample8\src\FJC.java:19: 错误: 需要'('
    public void addMovieShow<MovieShow> (MovieShow show) {
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample8\src\FJC.java:19: 错误: 非法的类型开始
    public void addMovieShow<MovieShow> (MovieShow show) {
                                        ^
2 个错误
=== END COMPILE LOG ===*/
