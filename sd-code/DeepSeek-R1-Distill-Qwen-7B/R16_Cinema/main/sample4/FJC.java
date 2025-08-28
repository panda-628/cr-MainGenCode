package com.example;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;

class MovieShow {
    private String title;
    private String date;
    private String time;
    private int availableTickets;
    private int totalTickets;

public MovieShow() {
    }
    public MovieShow(String title, String date, String time, int availableTickets, int totalTickets) {
        this.title = title;
        this.date = date;
        this.time = time;
        this.availableTickets = availableTickets;
        this.totalTickets = totalTickets;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String showTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(new Date(date, time));
    }
}

class User {
    private String name;
    private String email;
    private List<MovieShow> orders;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
        this.orders = new ArrayList<>();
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

    public boolean addOrder(String name, String email, int tickets, boolean needsReminder) {
        // Validate user
        if (!isValidUser()) {
            return false;
        }

        // Validate order details
        if (!isValidOrderDetails(name, email, tickets, needsReminder)) {
            return false;
        }

        // Check order feasibility
        if (!checkOrderFeasibility(getCurrentDateTime(), this, name, email, tickets, needsReminder)) {
            return false;
        }

        // Process the order
        try {
            return processOrder(name, email, tickets, needsReminder);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean isValidUser() {
        return !name.isEmpty() && !email.isEmpty();
    }

    private boolean isValidOrderDetails(String name, String email, int tickets, boolean needsReminder) {
        if (name == null || name.isEmpty()) {
            return false;
        }
        if (email == null || email.isEmpty()) {
            return false;
        }
        if (tickets <= 0) {
            return false;
        }
        return true;
    }

    private boolean checkOrderFeasibility(DateTime currentTime, User user, String name, String email, int tickets,
            boolean needsReminder) {
        // Check if tickets is positive integer ≤ available
        if (tickets > user.ordersByFilmMap.get(name).get(email).getAvailable()) {
            return false;
        }
        if (tickets < 1) {
            return false;
        }

        // Check if current time is within 15 minutes before show time
        DateTime showDateTime = new DateTime(user.showTime(), currentTime.getTimeZone());
        if (currentTime.getTime() >= showDateTime.getTime() - new DateTime(0, 15, 0, 0, 0)) {
            return false;
        }

        return true;
    }

    private int processOrder(String name, String email, int tickets, boolean needsReminder) {
        try {
            // Deduct the booked tickets
            MovieShow show = user.ordersByFilmMap.get(name).get(email);
            show.deductAvailable(tickets);

            // Generate individual ticket strings
            String confirmation = "Order processed successfully for " + name + " at " + show.showTime() + ": "
                    + show.generateTicketString(tickets, name, email, needsReminder);

            // Store the confirmation
            user.confirmations.add(new Confirmation(confirmedAt, show.showTime(), name, email, tickets, needsReminder));

            return true;
        } catch (Exception e) {
            user.confirmations.clear();
            return false;
        }
    }

    private static List<MovieShow> getMoviesByDate(String date) {
        // Implementation to find conflicting shows
        List<MovieShow> conflictingShows = new ArrayList<>();
        for (MovieShow show : user.movies) {
            if (show.date.equals(date)) {
                conflictingShows.add(show);
            }
        }
        return conflictingShows;
    }

    public static boolean addMovieShow(String date, String time, MovieShow[] movies) {
        // Check if new show conflicts with existing shows
        for (MovieShow show : movies) {
            if (show.showTime().equals(date + " " + time)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        // Example usage
        MovieShow show = new MovieShow("Inception", "2024-03-20 12:00:00", "2024-03-20 12:00:00", 30, 100);
        User user = new User("John Doe", "john@example.com");
        user.addOrder("John Doe", "john@example.com", 5, false);
        System.out.println(user.getConfirmations());
    }
}

interface Confirmation {
    String date;
    String showTime;
    String name;
    String email;
    int tickets;
    boolean needsReminder;
}

interface MovieShowDetail {
    String title;
    String date;
    String time;
    int available;
    int total;
}

interface OrdersByFilm extends java.util.Map<String, MovieShowDetailDetail> {
    public MovieShowDetailDetail getName() { ... }

    public MovieShowDetailDetail getEmail() { ... }

    public MovieShowDetailDetail[] getAvailable() { ... }

    public MovieShowDetailDetail[] getTotal() { ... }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 17:55:35
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample4\src\FJC.java:190: 错误: 需要=
 * String date;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample4\src\FJC.java:191: 错误: 需要=
 * String showTime;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample4\src\FJC.java:192: 错误: 需要=
 * String name;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample4\src\FJC.java:193: 错误: 需要=
 * String email;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample4\src\FJC.java:194: 错误: 需要=
 * int tickets;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample4\src\FJC.java:195: 错误: 需要=
 * boolean needsReminder;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample4\src\FJC.java:199: 错误: 需要=
 * String title;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample4\src\FJC.java:200: 错误: 需要=
 * String date;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample4\src\FJC.java:201: 错误: 需要=
 * String time;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample4\src\FJC.java:202: 错误: 需要=
 * int available;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample4\src\FJC.java:203: 错误: 需要=
 * int total;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample4\src\FJC.java:207: 错误: 非法的表达式开始
 * public MovieShowDetailDetail getName() { ... }
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample4\src\FJC.java:208: 错误: 非法的表达式开始
 * public MovieShowDetailDetail getEmail() { ... }
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample4\src\FJC.java:209: 错误: 非法的表达式开始
 * public MovieShowDetailDetail[] getAvailable() { ... }
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample4\src\FJC.java:210: 错误: 非法的表达式开始
 * public MovieShowDetailDetail[] getTotal() { ... }
 * ^
 * 15 个错误
 * === END COMPILE LOG ===
 */
