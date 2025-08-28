import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

 class MovieBookingSystem {

    static class User {
        private String name;
        private String email;
        private boolean reminderNeeded;

public MovieBookingSystem() {
        }
        public User(String name, String email, boolean reminderNeeded) {
            this.name = name;
            this.email = email;
            this.reminderNeeded = reminderNeeded;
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

        public boolean isReminderNeeded() {
            return reminderNeeded;
        }

        public void setReminderNeeded(boolean reminderNeeded) {
            this.reminderNeeded = reminderNeeded;
        }
    }

    static class Movie {
        private String title;
        private List<MovieShow> movieShows;

        public Movie(String title) {
            this.title = title;
            this.movieShows = new ArrayList<>();
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public List<MovieShow> getMovieShows() {
            return movieShows;
        }

        public void setMovieShows(List<MovieShow> movieShows) {
            this.movieShows = movieShows;
        }

        /**
         * Adds a new movie show for this film.
         * @param startTime The start time of the new movie show.
         * @param totalTickets The total number of tickets for the new movie show.
         * @return true if the show was added successfully, false if there is a conflict.
         */
        public boolean addNewMovieShow(LocalDateTime startTime, int totalTickets) {
            for (MovieShow show : movieShows) {
                if (show.getStartTime().equals(startTime)) {
                    return false;
                }
            }
            MovieShow newShow = new MovieShow(startTime, totalTickets);
            movieShows.add(newShow);
            return true;
        }

        /**
         * Calculates the attendance rate for this film.
         * @return The attendance rate as a double.
         */
        public double calculateAttendanceRate() {
            int totalOrderedTickets = 0;
            int totalTickets = 0;
            LocalDateTime now = LocalDateTime.now();
            for (MovieShow show : movieShows) {
                if (show.getStartTime().isBefore(now)) {
                    totalOrderedTickets += show.getTotalTickets() - show.getAvailableTickets();
                    totalTickets += show.getTotalTickets();
                }
            }
            if (totalTickets == 0) {
                return 0.0;
            }
            return (double) totalOrderedTickets / totalTickets;
        }
    }

    static class MovieShow {
        private LocalDateTime startTime;
        private int totalTickets;
        private int availableTickets;
        private List<Order> orders;

        public MovieShow(LocalDateTime startTime, int totalTickets) {
            this.startTime = startTime;
            this.totalTickets = totalTickets;
            this.availableTickets = totalTickets;
            this.orders = new ArrayList<>();
        }

        public LocalDateTime getStartTime() {
            return startTime;
        }

        public void setStartTime(LocalDateTime startTime) {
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

        /**
         * Checks if an order can be fulfilled.
         * @param numberOfTickets The number of tickets to be ordered.
         * @param currentTime The current time.
         * @return true if the order is feasible, false otherwise.
         */
        public boolean checkOrderFeasibility(int numberOfTickets, LocalDateTime currentTime) {
            if (numberOfTickets <= 0 || numberOfTickets > availableTickets) {
                return false;
            }
            return !currentTime.isAfter(startTime.minusMinutes(15));
        }

        /**
         * Processes a movie show order.
         * @param user The user making the order.
         * @param numberOfTickets The number of tickets to be ordered.
         * @param reminderNeeded Whether the user wants a reminder.
         * @return true if the order was processed successfully, false otherwise.
         */
        public boolean processMovieShowOrder(User user, int numberOfTickets, boolean reminderNeeded) {
            if (!checkOrderFeasibility(numberOfTickets, LocalDateTime.now())) {
                return false;
            }
            Order order = new Order(user, this, numberOfTickets, reminderNeeded);
            orders.add(order);
            availableTickets -= numberOfTickets;
            return true;
        }

        /**
         * Creates a confirmation message for the user.
         * @param order The order to create a confirmation for.
         * @return The confirmation message as a string.
         */
        public String createConfirmation(Order order) {
            return "Thank you, " + order.getUser().getName() + "!\n" +
                   "You have successfully booked " + order.getNumberOfTickets() + " tickets for the movie '" +
                   order.getMovieShow().getMovie().getTitle() + "' on " + order.getMovieShow().getStartTime() + ".\n" +
                   "Your email: " + order.getUser().getEmail() + "\n" +
                   "Reminder needed: " + order.getUser().isReminderNeeded();
        }
    }

    static class Order {
        private User user;
        private MovieShow movieShow;
        private int numberOfTickets;
        private boolean reminderNeeded;
        private String confirmationMessage;

        public Order(User user, MovieShow movieShow, int numberOfTickets, boolean reminderNeeded) {
            this.user = user;
            this.movieShow = movieShow;
            this.numberOfTickets = numberOfTickets;
            this.reminderNeeded = reminderNeeded;
            this.confirmationMessage = movieShow.createConfirmation(this);
        }

        public User getUser() {
            return user;
        }

        public void setUser(User user) {
            this.user = user;
        }

        public MovieShow getMovieShow() {
            return movieShow;
        }

        public void setMovieShow(MovieShow movieShow) {
            this.movieShow = movieShow;
        }

        public int getNumberOfTickets() {
            return numberOfTickets;
        }

        public void setNumberOfTickets(int numberOfTickets) {
            this.numberOfTickets = numberOfTickets;
        }

        public boolean isReminderNeeded() {
            return reminderNeeded;
        }

        public void setReminderNeeded(boolean reminderNeeded) {
            this.reminderNeeded = reminderNeeded;
        }

        public String getConfirmationMessage() {
            return confirmationMessage;
        }

        public void setConfirmationMessage(String confirmationMessage) {
            this.confirmationMessage = confirmationMessage;
        }
    }

    public static void main(String[] args) {
        // Example usage
        Movie movie = new Movie("Inception");
        movie.addNewMovieShow(LocalDateTime.of(2023, 10, 1, 18, 0, 0), 30);
        User user = new User("John Doe", "john.doe@example.com", true);

        boolean orderProcessed = movie.getMovieShows().get(0).processMovieShowOrder(user, 2, true);
        if (orderProcessed) {
            System.out.println(movie.getMovieShows().get(0).createConfirmation(movie.getMovieShows().get(0).getOrders().get(0)));
        } else {
            System.out.println("Order could not be processed.");
        }
    }
}rintln(movie.getMovieShows().get(0).createConfirmation(movie.getMovieShows().get(0).getOrders().get(0)));
        } else {
            System.out.println("Order could not be processed.");
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 11:44:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R16_Cinema_sample4\src\FJC.java:189: 错误: 找不到符号
                   order.getMovieShow().getMovie().getTitle() + "' on " + order.getMovieShow().getStartTime() + ".\n" +
                                       ^
  符号:   方法 getMovie()
  位置: 类 MovieShow
1 个错误
=== END COMPILE LOG ===*/
