import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

 class Movie {
    private String title;
    private List<MovieShow> movieShows;

public Movie() {
        this.movieShows = new ArrayList<>();
    }
    public Movie(String title) {
        this.title = title;
        this.movieShows = new ArrayList<>();
    }

    public void addMovieShow(MovieShow show) {
        this.movieShows.add(show);
    }

    public List<MovieShow> getMovieShows() {
        return movieShows;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

 class MovieShow {
    private LocalDateTime startTime;
    private int availableTickets;
    private List<Ticket> tickets;
    private Movie movie;

public MovieShow() {
        this.tickets = new ArrayList<>();
    }
    public MovieShow(LocalDateTime startTime, int availableTickets, Movie movie) {
        this.startTime = startTime;
        this.availableTickets = availableTickets;
        this.tickets = new ArrayList<>();
        this.movie = movie;
    }

    public void addTicket(Ticket ticket) {
        if (ticket.getOrder() != null) {
            ticket.getOrder().removeTicket(this, ticket);
        }
        this.tickets.add(ticket);
        ticket.setOrder(this);
    }

    public void removeTicket(Ticket ticket) {
        this.tickets.remove(ticket);
        ticket.setOrder(null);
    }

    public boolean isOrderFeasible(int numberOfTickets, LocalDateTime currentTime) {
        return numberOfTickets > 0 && numberOfTickets <= availableTickets && currentTime.isBefore(startTime.minusMinutes(15));
    }

    public double getAttendanceRate() {
        int totalTickets = 0;
        int orderedTickets = 0;
        for (MovieShow show : movie.getMovieShows()) {
            totalTickets += show.availableTickets;
            for (Ticket ticket : show.tickets) {
                if (ticket.getOrder() != null) {
                    orderedTickets++;
                }
            }
        }
        return totalTickets == 0 ? 0 : (double) orderedTickets / totalTickets;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public int getAvailableTickets() {
        return availableTickets;
    }

    public void setAvailableTickets(int availableTickets) {
        this.availableTickets = availableTickets;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }
}

 class Ticket {
    private Order order;
    private MovieShow show;

public Ticket() {
    }
    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public MovieShow getShow() {
        return show;
    }

    public void setShow(MovieShow show) {
        this.show = show;
    }
}

 class User {
    private String name;
    private String email;
    private List<Order> orders;

public User() {
        this.orders = new ArrayList<>();
    }
    public User(String name, String email) {
        this.name = name;
        this.email = email;
        this.orders = new ArrayList<>();
    }

    public Order createOrder(MovieShow show, int numberOfTickets, boolean needReminder) {
        Order order = new Order(this, show, numberOfTickets, needReminder);
        this.orders.add(order);
        return order;
    }

    public List<Order> getOrders() {
        return orders;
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
}

 class Order {
    private User user;
    private MovieShow show;
    private int numberOfTickets;
    private boolean needReminder;
    private String confirmation;

public Order() {
        this.confirmation = null;
    }
    public Order(User user, MovieShow show, int numberOfTickets, boolean needReminder) {
        this.user = user;
        this.show = show;
        this.numberOfTickets = numberOfTickets;
        this.needReminder = needReminder;
        this.confirmation = null;
    }

    public boolean reserveTickets() {
        if (!show.isOrderFeasible(numberOfTickets, LocalDateTime.now())) {
            return false;
        }
        for (int i = 0; i < numberOfTickets; i++) {
            Ticket ticket = new Ticket();
            show.addTicket(ticket);
        }
        this.confirmation = "Order confirmed: " + user.getName() + " ordered " + numberOfTickets + " tickets for " + show.getStartTime();
        return true;
    }

    public String getConfirmation() {
        return confirmation;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public MovieShow getShow() {
        return show;
    }

    public void setShow(MovieShow show) {
        this.show = show;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public void setNumberOfTickets(int numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }

    public boolean isNeedReminder() {
        return needReminder;
    }

    public void setNeedReminder(boolean needReminder) {
        this.needReminder = needReminder;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:35:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample9\src\FJC.java:47: 错误: 找不到符号
            ticket.getOrder().removeTicket(this, ticket);
                             ^
  符号:   方法 removeTicket(MovieShow,Ticket)
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R16_Cinema_sample9\src\FJC.java:50: 错误: 不兼容的类型: MovieShow无法转换为Order
        ticket.setOrder(this);
                        ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
2 个错误
=== END COMPILE LOG ===*/
