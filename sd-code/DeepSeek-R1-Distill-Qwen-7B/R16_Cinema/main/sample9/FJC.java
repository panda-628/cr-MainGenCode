package movie show system;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

 class MovieShow {
    private String title;
    private Date showTime;
    private int availableTickets;
    private boolean isStarted;

public MovieShow() {
        this.availableTickets = 0;
        this.isStarted = false;
    }
    public MovieShow(String title, String dateAndTime) {
        this.title = title;
        this.showTime = parseTime(dateAndTime);
        this.availableTickets = 0;
        this.isStarted = false;
    }

    public String getTitle() {
        return title;
    }

    public String getShowTime() {
        return showTime.toString();
    }

    public int getAvailableTickets() {
        return availableTickets;
    }

    public void setIsStarted(boolean started) {
        this.isStarted = started;
    }

    private static Date parseTime(String dateAndTime) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.parse(dateAndTime);
    }

    @Override
    public String toString() {
        return String.format("Movie Show: %s, Date: %s, Tickets Available: %d, Started: %b",
                getTitle(), showTime, availableTickets, isStarted);
    }
}

 class Customer {
    private String name;
    private String email;
    private List<Order> orders;

public Customer() {
        this.orders = new ArrayList<>();
    }
    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
        this.orders = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<Order> getOrders() {
        return orders;
    }

    @Override
    public String toString() {
        return String.format("Customer: %s, Orders: %d", getName(), orders.size());
    }
}

 class Order {
    private Customer customer;
    private MovieShow movieShow;
    private int number;
    private boolean needsReminder;

    public Order(Customer customer, MovieShow movieShow, int number, boolean needsReminder) {
        this.customer = customer;
        this.movieShow = movieShow;
        this.number = number;
        this.needsReminder = needsReminder;
    }

    public void validateOrderInfo() {
        if (number <= 0 || number > this.movieShow.getAvailableTickets()) {
            throw new IllegalArgumentException("Invalid number of tickets");
        }
    }

    public void checkOrderFeasibility() {
        if (number <= 0 || number > getAvailableTickets()) {
            throw new IllegalArgumentException("Invalid number of tickets");
        }

        if (!isTimeValid()) {
            throw new IllegalArgumentException("Invalid time");
        }
    }

    private boolean isTimeValid() {
        Date now = new Date();
        Date showStartTime = this.movieShow.getShowTime();

        if (showStartTime.get(Calendar.HOUR) == now.get(Calendar.HOUR) &&
                showStartTime.get(Calendar.MINUTE) == now.get(Calendar.MINUTE) &&
                showStartTime.get(Calendar.SECOND) == now.get(Calendar.SECOND)) {
            return showStartTime.getTime() - now.getTime() >= 15 * 60 * 60 * 1000;
        }

        return showStartTime.getTime() > now.getTime();
    }

    public void processOrder() {
        try {
            validateOrderInfo();
            checkOrderFeasibility();

            // Deduct tickets
            this.movieShow.setAvailableTickets(getAvailableTickets() - number);

            // Create individual tickets
            for (int i = 0; i < number; i++) {
                String ticketNumber = String.format("%06d", i + 1);
                // Create ticket object and add to confirmation
            }

            // Generate confirmation
            StringBuilder confirmation = new StringBuilder();
            confirmation.append("Order Confirmation: ").append(customer.getName()).append(", ").append(movieShow.getTitle())
                    .append(", Date: ").append(movieShow.getShowTime())
                    .append(", Number of Tickets: ").append(number)
                    .append(", Confirmation Sent at: ").append(new Date())
                    .append("\n");
            for (String ticketNumber : individualTickets) {
                confirmation.append("Ticket #").append(ticketNumber)
                        .append(": ").append(ticketNumber)
                        .append("\n");
            }

            System.out.println(confirmation.toString());
            return true;
        } catch (Exception e) {
            System.out.println("Error processing order: " + e.getMessage());
            rollbackChanges();
            return false;
        }
    }

    private void rollbackChanges() {
        // Undo the ticket deduction and any other changes made during processing
        this.movieShow.setAvailableTickets(getAvailableTickets() + number);
        // Revert individual ticket creation
    }
}

 class Attendance {
    private List<MovieShow> shows;
    private int totalTickets;
    private int orderedTickets;

public Attendance() {
        this.totalTickets = 0;
        this.orderedTickets = 0;
    }
    public Attendance(List<MovieShow> shows) {
        this.shows = shows;
        this.totalTickets = 0;
        this.orderedTickets = 0;
    }

    public void updateAttendance(int currentTime) {
        for (MovieShow show : shows) {
            if (show.isStarted || show.getShowTime().getTime() <= currentTime.getTime()) {
                if (show.getAvailableTickets() > 0) {
                    this.orderedTickets++;
                    show.setAvailableTickets(getAvailableTickets() - 1);
                }
                this.totalTickets++;
            }
        }
    }

    public double calculateAttendanceRate() {
        if (totalTickets == 0) {
            return 0;
        }
        return (double) orderedTickets / totalTickets;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:55:29
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample9\src\FJC.java:1: 错误: 需要';'
package movie show system;
             ^
1 个错误
=== END COMPILE LOG ===*/
