class Film {
    private String title;
    private List<MovieShow> shows;

public Film() {
        this.shows = new ArrayList<>();
    }
    public Film(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    /**
     * Adds a new movie show to the film's schedule if there's no time conflict.
     * 
     * @param show The movie show to add.
     * @return True if the show was added successfully, false otherwise.
     */
    public boolean addMovieShow(MovieShow show) {
        for (MovieShow existing : shows) {
            if (existing.getStartTime().equals(show.getStartTime())) {
                return false;
            }
        }
        shows.add(show);
        return true;
    }

    /**
     * Calculates the attendance rate for the film based on the given current date
     * and time.
     * 
     * @param currentDateTime The current date and time in "yyyy-MM-dd HH:mm:ss"
     *                        format.
     * @return The attendance rate as a double between 0 and 1.
     */
    public double calculateAttendanceRate(String currentDateTime) {
        double totalOrdered = 0;
        double totalTickets = 0;

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date currentTime = parseDate(currentDateTime);

        for (MovieShow show : shows) {
            Date showTime = parseDate(show.getStartTime());
            if (showTime != null && currentTime != null) {
                if (showTime.before(currentTime) || showTime.equals(currentTime)) {
                    for (Order order : show.getOrders()) {
                        totalOrdered += order.getNumberOfTickets();
                    }
                }
            }
            totalTickets += show.getTotalTickets();
        }

        if (totalTickets == 0) {
            return 0;
        }
        return totalOrdered / totalTickets;
    }

    private Date parseDate(String dateStr) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            return sdf.parse(dateStr);
        } catch (ParseException e) {
            return null;
        }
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

    public void setShows(List<MovieShow> shows) {
        this.shows = shows;
    }
}

class MovieShow {
    private String title;
    private String startTime;
    private int totalTickets;
    private int availableTickets;
    private List<Order> orders;

public MovieShow() {
        this.orders = new ArrayList<>();
    }
    public MovieShow(String title, String startTime, int totalTickets) {
        this.title = title;
        this.startTime = startTime;
        this.totalTickets = totalTickets;
        this.availableTickets = totalTickets;
        this.orders = new ArrayList<>();
    }

    /**
     * Checks if an order is feasible based on ticket availability and time constraints.
     * @param tickets The number of tickets to order.
     * @param currentDateTime The current date and time in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the order is feasible, false otherwise.
     */
    public boolean isOrderFeasible(int tickets, String currentDateTime) {
        if (tickets <= 0 || tickets > availableTickets) {
            return false;
        }

        Date cutoffTime = getDateBefore FifteenMinutes();
        Date current = parseDate(currentDateTime);

        if (current == null || cutoffTime == null) {
            return false;
        }

        return current.before(cutoffTime) || current.equals(cutoffTime);
    }

    private Date getDateBeforeFifteenMinutes() {
        try {
            Date showTime = parseDate(startTime);
            return new Date(showTime.getTime() - 15 * 60 * 1000);
        } catch (ParseException e) {
            return null;
        }
    }

    private Date parseDate(String dateStr) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            return sdf.parse(dateStr);
        } catch (ParseException e) {
            return null;
        }
    }

    /**
     * Processes a movie show order, validates input, checks feasibility, and
     * creates a confirmation.
     * 
     * @param name            User's name.
     * @param email           User's email.
     * @param tickets         Number of tickets to order.
     * @param reminder        Whether to send a reminder.
     * @param currentDateTime Current date and time in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the order was processed successfully, false otherwise.
     */
    public boolean processOrder(String name, String email, int tickets, boolean reminder, String currentDateTime) {
        if (name == null || name.isEmpty()) {
            return false;
        }
        if (email == null || email.isEmpty() || !isValidEmail(email)) {
            return false;
        }
        if (tickets <= 0 || tickets > availableTickets) {
            return false;
        }

        if (!isOrderFeasible(tickets, currentDateTime)) {
            return false;
        }

        Order order = new Order();
        order.setMovieShow(this);
        order.setUserName(name);
        order.setUserEmail(email);
        order.setNumberOfTickets(tickets);
        order.setReminder(reminder);
        order.setStatus("confirmed");

        availableTickets -= tickets;
        orders.add(order);

        Confirmation confirmation = new Confirmation();
        confirmation.setOrder(order);
        confirmation.setDetails(generateConfirmationDetails(order));

        return true;
    }

    private boolean isValidEmail(String email) {
        return email.contains("@");
    }

    private String generateConfirmationDetails(Order order) {
        return "Order Confirmation:\n" +
                "Movie: " + order.getMovieShow().getTitle() + "\n" +
                "Date & Time: " + order.getMovieShow().getStartTime() + "\n" +
                "Name: " + order.getUserName() + "\n" +
                "Email: " + order.getUserEmail() + "\n" +
                "Tickets: " + order.getNumberOfTickets() + "\n" +
                "Reminder: " + (order.isReminder() ? "Yes" : "No");
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public void setTotalTickets(int totalTickets) {
        this.totalTickets = totalTickets;
    }

    public int getAvailableTickets() {
        return availableTickets;
    }

    public void setAvailableTickets(int availableTickets) {
        this.availableTickets = availableTickets;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}

class Order {
    private MovieShow movieShow;
    private String userName;
    private String userEmail;
    private int numberOfTickets;
    private boolean reminder;
    private String status;

public Order() {
    }
    public MovieShow getMovieShow() {
        return movieShow;
    }

    public void setMovieShow(MovieShow movieShow) {
        this.movieShow = movieShow;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public void setNumberOfTickets(int numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }

    public boolean isReminder() {
        return reminder;
    }

    public void setReminder(boolean reminder) {
        this.reminder = reminder;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

class Confirmation {
    private Order order;
    private String details;

public Confirmation() {
    }
    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 21:12:20
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-
 * DeepSeek-R1-70b\R16_Cinema_sample6\src\FJC.java:107: 错误: 需要';'
 * Date cutoffTime = getDateBefore FifteenMinutes();
 * ^
 * 1 个错误
 * === END COMPILE LOG ===
 */
