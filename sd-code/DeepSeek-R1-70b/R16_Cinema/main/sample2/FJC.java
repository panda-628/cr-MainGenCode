/**
 * Represents a Movie with its shows and attendance rate calculation.
 */
 class Movie {
    private String title;
    private List<MovieShow> shows;

public Movie() {
        this.shows = new ArrayList<>();
    }
    public Movie(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    /**
     * Adds a new show to the movie if there is no time conflict with existing shows.
     * 
     * @param show The MovieShow to add.
     * @return True if the show was added successfully, false otherwise.
     */
    public boolean addShow(MovieShow show) {
        for (MovieShow existing : shows) {
            if (existing.getStartTime().equals(show.getStartTime())) {
                return false;
            }
        }
        shows.add(show);
        return true;
    }

    /**
     * Calculates the attendance rate for the movie based on the current time.
     * 
     * @param currentTime The current date and time.
     * @return The attendance rate as a percentage.
     */
    public double calculateAttendanceRate(LocalDateTime currentTime) {
        int sumOrdered = 0;
        int sumTotal = 0;
        for (MovieShow show : shows) {
            if (show.getStartTime().isBefore(currentTime) || show.getStartTime().equals(currentTime)) {
                sumOrdered += show.getTickets().size();
                sumTotal += show.getAvailableTickets() + show.getTickets().size(); // Assuming initial tickets are 30
            }
        }
        if (sumTotal == 0) {
            return 0;
        }
        return ((double) sumOrdered / sumTotal) * 100;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public List<MovieShow> getShows() { return shows; }
    public void setShows(List<MovieShow> shows) { this.shows = shows; }
}

/**
 * Represents a Movie Show with its available tickets and order processing.
 */
 class MovieShow {
    private Movie movie;
    private LocalDateTime startTime;
    private int availableTickets;
    private List<Ticket> tickets;

public MovieShow() {
        this.availableTickets = 30;
        this.tickets = new ArrayList<>();
    }
    public MovieShow(Movie movie, LocalDateTime startTime) {
        this.movie = movie;
        this.startTime = startTime;
        this.availableTickets = 30;
        this.tickets = new ArrayList<>();
    }

    /**
     * Checks if an order is feasible based on ticket availability and time constraints.
     * 
     * @param tickets Number of tickets requested.
     * @param currentTime Current date and time.
     * @return True if the order is feasible, false otherwise.
     */
    public boolean checkOrderFeasibility(int tickets, LocalDateTime currentTime) {
        if (tickets <= 0 || tickets > availableTickets) {
            return false;
        }
        LocalDateTime cutoffTime = startTime.minusMinutes(15);
        return currentTime.isBefore(cutoffTime) || currentTime.equals(cutoffTime);
    }

    /**
     * Processes the order by reserving tickets and creating a confirmation.
     * 
     * @param order The order to process.
     * @return True if the order was successfully processed, false otherwise.
     */
    public boolean processOrder(Order order) {
        if (!order.isValid()) {
            return false;
        }
        int requested = order.getNumTickets();
        LocalDateTime currentTime = LocalDateTime.now();
        if (!checkOrderFeasibility(requested, currentTime)) {
            return false;
        }
        try {
            this.availableTickets -= requested;
            for (int i = 0; i < requested; i++) {
                Ticket ticket = new Ticket();
                ticket.setShow(this);
                ticket.setOrder(order);
                this.tickets.add(ticket);
            }
            Confirmation confirmation = createConfirmation(order);
            order.setConfirmation(confirmation);
            return true;
        } catch (Exception e) {
            // Rollback changes
            this.availableTickets += requested;
            this.tickets.removeIf(ticket -> ticket.getOrder().equals(order));
            return false;
        }
    }

    /**
     * Creates a confirmation for a successful order.
     * 
     * @param order The order to create confirmation for.
     * @return The confirmation object.
     */
    public Confirmation createConfirmation(Order order) {
        Confirmation confirmation = new Confirmation();
        confirmation.setOrder(order);
        confirmation.setShow(this);
        List<Ticket> ticketList = new ArrayList<>();
        for (Ticket ticket : tickets) {
            if (ticket.getOrder().equals(order)) {
                ticketList.add(ticket);
            }
        }
        confirmation.setTickets(ticketList);
        return confirmation;
    }

    // Getters and Setters
    public Movie getMovie() { return movie; }
    public void setMovie(Movie movie) { this.movie = movie; }
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public int getAvailableTickets() { return availableTickets; }
    public void setAvailableTickets(int availableTickets) { this.availableTickets = availableTickets; }
    public List<Ticket> getTickets() { return tickets; }
    public void setTickets(List<Ticket> tickets) { this.tickets = tickets; }
}

/**
 * Represents a Ticket for a movie show.
 */
 class Ticket {
    private int id;
    private MovieShow show;
    private Order order;

    public Ticket() {
        this.id = (int) (Math.random() * 10000); // Simple ID generation
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public MovieShow getShow() { return show; }
    public void setShow(MovieShow show) { this.show = show; }
    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
}

/**
 * Represents an Order for movie tickets.
 */
 class Order {
    private String name;
    private String email;
    private int numTickets;
    private boolean reminder;
    private MovieShow show;
    private Confirmation confirmation;

public Order() {
    }
    public Order(String name, String email, int numTickets, boolean reminder, MovieShow show) {
        this.name = name;
        this.email = email;
        this.numTickets = numTickets;
        this.reminder = reminder;
        this.show = show;
    }

    /**
     * Validates the order information.
     * 
     * @return True if the order is valid, false otherwise.
     */
    public boolean isValid() {
        if (name == null || name.isEmpty()) {
            return false;
        }
        if (email == null || email.isEmpty() || !email.contains("@")) {
            return false;
        }
        if (numTickets <= 0) {
            return false;
        }
        return true;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getNumTickets() { return numTickets; }
    public void setNumTickets(int numTickets) { this.numTickets = numTickets; }
    public boolean isReminder() { return reminder; }
    public void setReminder(boolean reminder) { this.reminder = reminder; }
    public MovieShow getShow() { return show; }
    public void setShow(MovieShow show) { this.show = show; }
    public Confirmation getConfirmation() { return confirmation; }
    public void setConfirmation(Confirmation confirmation) { this.confirmation = confirmation; }
}

/**
 * Represents a Confirmation of an order.
 */
 class Confirmation {
    private Order order;
    private MovieShow show;
    private List<Ticket> tickets;

    /**
     * Creates a string representation of the confirmation.
     * 
     * @return A formatted string with order details.
     */
    @Override
public Confirmation() {
    }
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Confirmation for ").append(order.getName()).append("\n");
        sb.append("Movie: ").append(show.getMovie().getTitle()).append("\n");
        sb.append("Show Time: ").append(show.getStartTime()).append("\n");
        sb.append("Number of Tickets: ").append(order.getNumTickets()).append("\n");
        sb.append("Tickets: ").append(tickets.stream().map(Ticket::getId).collect(Collectors.toList())).append("\n");
        return sb.toString();
    }

    // Getters and Setters
    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
    public MovieShow getShow() { return show; }
    public void setShow(MovieShow show) { this.show = show; }
    public List<Ticket> getTickets() { return tickets; }
    public void setTickets(List<Ticket> tickets) { this.tickets = tickets; }
}
/*=== COMPILE LOG ===
2025-06-29 21:12:44
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:6: 错误: 找不到符号
    private List<MovieShow> shows;
            ^
  符号:   类 List
  位置: 类 Movie
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:35: 错误: 找不到符号
    public double calculateAttendanceRate(LocalDateTime currentTime) {
                                          ^
  符号:   类 LocalDateTime
  位置: 类 Movie
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:53: 错误: 找不到符号
    public List<MovieShow> getShows() { return shows; }
           ^
  符号:   类 List
  位置: 类 Movie
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:54: 错误: 找不到符号
    public void setShows(List<MovieShow> shows) { this.shows = shows; }
                         ^
  符号:   类 List
  位置: 类 Movie
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:62: 错误: 找不到符号
    private LocalDateTime startTime;
            ^
  符号:   类 LocalDateTime
  位置: 类 MovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:64: 错误: 找不到符号
    private List<Ticket> tickets;
            ^
  符号:   类 List
  位置: 类 MovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:66: 错误: 找不到符号
    public MovieShow(Movie movie, LocalDateTime startTime) {
                                  ^
  符号:   类 LocalDateTime
  位置: 类 MovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:80: 错误: 找不到符号
    public boolean checkOrderFeasibility(int tickets, LocalDateTime currentTime) {
                                                      ^
  符号:   类 LocalDateTime
  位置: 类 MovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:145: 错误: 找不到符号
    public LocalDateTime getStartTime() { return startTime; }
           ^
  符号:   类 LocalDateTime
  位置: 类 MovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:146: 错误: 找不到符号
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
                             ^
  符号:   类 LocalDateTime
  位置: 类 MovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:149: 错误: 找不到符号
    public List<Ticket> getTickets() { return tickets; }
           ^
  符号:   类 List
  位置: 类 MovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:150: 错误: 找不到符号
    public void setTickets(List<Ticket> tickets) { this.tickets = tickets; }
                           ^
  符号:   类 List
  位置: 类 MovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:232: 错误: 找不到符号
    private List<Ticket> tickets;
            ^
  符号:   类 List
  位置: 类 Confirmation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:255: 错误: 找不到符号
    public List<Ticket> getTickets() { return tickets; }
           ^
  符号:   类 List
  位置: 类 Confirmation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:256: 错误: 找不到符号
    public void setTickets(List<Ticket> tickets) { this.tickets = tickets; }
                           ^
  符号:   类 List
  位置: 类 Confirmation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:10: 错误: 找不到符号
        this.shows = new ArrayList<>();
                         ^
  符号:   类 ArrayList
  位置: 类 Movie
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:70: 错误: 找不到符号
        this.tickets = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 MovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:84: 错误: 找不到符号
        LocalDateTime cutoffTime = startTime.minusMinutes(15);
        ^
  符号:   类 LocalDateTime
  位置: 类 MovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:99: 错误: 找不到符号
        LocalDateTime currentTime = LocalDateTime.now();
        ^
  符号:   类 LocalDateTime
  位置: 类 MovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:99: 错误: 找不到符号
        LocalDateTime currentTime = LocalDateTime.now();
                                    ^
  符号:   变量 LocalDateTime
  位置: 类 MovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:132: 错误: 找不到符号
        List<Ticket> ticketList = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 MovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:132: 错误: 找不到符号
        List<Ticket> ticketList = new ArrayList<>();
                                      ^
  符号:   类 ArrayList
  位置: 类 MovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R16_Cinema_sample2\src\FJC.java:246: 错误: 找不到符号
        sb.append("Tickets: ").append(tickets.stream().map(Ticket::getId).collect(Collectors.toList())).append("\n");
                                                                                  ^
  符号:   变量 Collectors
  位置: 类 Confirmation
23 个错误
=== END COMPILE LOG ===*/
