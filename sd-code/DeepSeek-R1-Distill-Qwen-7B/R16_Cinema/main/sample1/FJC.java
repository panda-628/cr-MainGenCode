package com.example/moviebooking;

import java.util.*;

/**
 * Represents a movie show with its title, date, time, and available tickets.
 */
 class Show {
    private String title;
    private Date date;
    private Time time;
    private int availableTickets;
    private List<Ticket> tickets;

public Show() {
        this.availableTickets = 0;
        this.tickets = new ArrayList<>();
    }
    public Show(String title, String dateStr, String timeStr) {
        this.title = title;
        this.date = parseDate(dateStr);
        this.time = parseTime(timeStr);
        this.availableTickets = 0;
        this.tickets = new ArrayList<>();
    }

    public Show addShow(String dateStr, String timeStr, int quantity) {
        Show newShow = new Show(title, dateStr, timeStr);
        if (hasConflict(newShow)) {
            return false;
        }
        newShow.availableTickets = quantity;
        newShow.addTicket(quantity);
        return true;
    }

    public boolean hasConflict(Show show) {
        for (Show existing : getShows()) {
            if (existing.date.equals(date) && existing.time.equals(time)) {
                return true;
            }
        }
        return false;
    }

    public void addTicket(int quantity) {
        tickets.add(new Ticket(quantity));
    }

    public int getAvailableTickets() {
        return availableTickets;
    }

    public void setAvailableTickets(int available) {
        this.availableTickets = available;
    }

    public List<Time> getTimeings() {
        return getTimes();
    }

    public void setTimeings(List<Time> times) {
        this.time = times.get(0);
    }

    private static Date parseDate(String dateStr) {
        return new Date(dateStr);
    }

    private static Time parseTime(String timeStr) {
        return new Time(timeStr);
    }
}

/**
 * Represents a movie show's ticket.
 */
 class Ticket {
    private int quantity;

public Ticket() {
    }
    public Ticket(int quantity) {
        this.quantity = quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }
}

/**
 * Represents a movie showing available shows for a particular movie.
 */
 class Movie {
    private List<Show> shows;

public Movie() {
    }
    public Movie(String showsString) {
        this.shows = showsString.split(" ");
        for (String show : shows) {
            Show showObj = new Show("untitled", show.substring(0, show.indexOf(' ')), show.substring(show.indexOf(' ')));
            addShow(showObj);
        }
    }

    public boolean addShow(Show show) {
        if (hasConflict(show)) {
            return false;
        }
        shows.add(show);
        return true;
    }

    public List<Show> getShows() {
        return shows;
    }

    public void removeShow(Show show) {
        shows.remove(show);
    }

    public void clearShows() {
        shows.clear();
    }
}

/**
 * Represents a user with their orders.
 */
 class User {
    private String email;
    private List<Order> orders;

public User() {
        this.orders = new ArrayList<>();
    }
    public User(String email) {
        this.email = email;
        this.orders = new ArrayList<>();
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public void removeOrder(Order order) {
        orders.remove(order);
    }

    public void clearOrders() {
        orders.clear();
    }

    public String getEmail() {
        return email;
    }
}

/**
 * Represents a user's booking order.
 */
 class Order {
    private String name;
    private String email;
    private int ticketQuantity;
    private boolean needsReminder;

public Order() {
    }
    public Order(String name, String email, int ticketQuantity, boolean needsReminder) {
        this.name = name;
        this.email = email;
        this.ticketQuantity = ticketQuantity;
        this.needsReminder = needsReminder;
    }

    public void setTicketQuantity(int quantity) {
        this.ticketQuantity = quantity;
    }

    public void setNeedsReminder(boolean needs) {
        this.needsReminder = needs;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getTicketQuantity() {
        return ticketQuantity;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

/**
 * Calculates the attendance rate for a film.
 */
 class AttendanceRate {
    private List<Show> shows;

    public AttendanceRate(List<Show> shows) {
        this.shows = shows;
    }

    public double calculateAttendanceRate() {
        int ordered = 0;
        int total = 0;
        for (Show show : shows) {
            if (show.getAvailableTickets() > 0) {
                total += show.getAvailableTickets();
            }
            if (show.getTicketQuantity() > 0) {
                ordered += show.getTicketQuantity();
            }
        }
        if (total == 0) {
            return 0.0;
        }
        return (double) ordered / total;
    }
}

/**
 * Processes a movie show order for a user.
 */
 class OrderProcessing {
    private User user;
    private Movie movie;
    private Date currentTime;

public OrderProcessing() {
    }
    public OrderProcessing(User user, Movie movie, Date currentTime) {
        this.user = user;
        this.movie = movie;
        this.currentTime = currentTime;
    }

    public boolean processOrder(int ticketQuantity, boolean needsReminder) {
        // Validate user information
        if (!isValidUser()) {
            return false;
        }

        // Validate order information
        if (!isValidOrder(ticketQuantity, needsReminder)) {
            return false;
        }

        // Check order feasibility
        if (!checkOrderFeasibility(ticketQuantity)) {
            return false;
        }

        // Deduct tickets and generate confirmation
        List<Show> showList = new ArrayList<>();
        for (Show show : movie.getShows()) {
            if (show.hasAvailable()) {
                show.addTicket(-ticketQuantity);
                showList.add(show);
            }
        }

        if (showList.isEmpty()) {
            return false;
        }

        createConfirmation(ticketQuantity, needsReminder);
        return true;
    }

    private boolean isValidUser() {
        // Implement user-specific validation
        return true;
    }

    private boolean isValidOrder(int ticketQuantity, boolean needsReminder) {
        if (ticketQuantity <= 0) {
            return false;
        }
        if (!needsReminder) {
            return true;
        }
        return true;
    }

    private boolean checkOrderFeasibility(int ticketQuantity) {
        // Check if current time is at least 15 minutes before show time
        if (currentTime.getTime() > show.getTime() - 15 minutes) {
            return false;
        }
        return ticketQuantity > 0 && ticketQuantity <= show.getAvailableTickets();
    }

    private void createConfirmation(int ticketQuantity, boolean needsReminder) {
        // Create confirmation message with details
        System.out.println("Order confirmed for " + currentTime.getTime() + " with " + ticketQuantity + " tickets for " + show.getTitle() + " on " + show.getDate() + " at " + show.getTime());
        if (needsReminder) {
            System.out.println("Reminder: Movie show reminder scheduled.");
        }
    }
}

/**
 * Represents a confirmation message for a movie show order.
 */
 class Confirmation {
    private String message;

public Confirmation() {
    }
    public Confirmation(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:55:36
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample1\src\FJC.java:1: 错误: 需要';'
package com.example/moviebooking;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample1\src\FJC.java:287: 错误: 需要')'
        if (currentTime.getTime() > show.getTime() - 15 minutes) {
                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample1\src\FJC.java:287: 错误: 不是语句
        if (currentTime.getTime() > show.getTime() - 15 minutes) {
                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample1\src\FJC.java:287: 错误: 需要';'
        if (currentTime.getTime() > show.getTime() - 15 minutes) {
                                                               ^
4 个错误
=== END COMPILE LOG ===*/
