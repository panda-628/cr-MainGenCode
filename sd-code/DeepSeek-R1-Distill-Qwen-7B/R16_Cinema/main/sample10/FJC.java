import java.text.SimpleDateFormat;
import java.util.Date;
import java.util resource:
import java.utilithms;
import java.utilithms;

class MovieShow {
    private String title;
    private Date date;
    private Time startTime;
    private int availableTickets;
    private List<MovieShow> shows;

public MovieShow() {
        this.shows = new ArrayList<>();
    }
    public MovieShow(String title, Date date, Time startTime, int availableTickets) {
        this.title = title;
        this.date = date;
        this.startTime = startTime;
        this.availableTickets = availableTickets;
        this.shows = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Time getTime() {
        return startTime;
    }

    public void setTime(Time startTime) {
        this.startTime = startTime;
    }

    public int getAvailableTickets() {
        return availableTickets;
    }

    public void setAvailableTickets(int availableTickets) {
        this.availableTickets = availableTickets;
    }

    public boolean isTimeValid(Date currentTime) {
        return currentTime.getTime() <= startTime.getTime() - fifteenMinutes();
    }

    public void addShow(MovieShow show) {
        shows.add(show);
    }

    public MovieShow removeShow(MovieShow show) {
        shows.remove(Integer.valueOf(show.getTitle()));
    }

    public boolean isTimeWithin十五Minutes(Date currentTime) {
        return currentTime.getTime() <= startTime.getTime() - fifteenMinutes();
    }

    public static Time subtractFifteenMinutes(Time startTime) {
        return new Time(startTime.getHours(), startTime.getMinutes(), startTime.getSeconds() - 15);
        if (startTime.getSeconds() < 15) {
            return new Time(startTime.getHours() - 1, startTime.getMinutes(), startTime.getSeconds() + 60 - 15);
        }
    }
}

class User {
    private String name;
    private String email;
    private boolean hasReminder;

    public User(String name, String email, boolean hasReminder) {
        this.name = name;
        this.email = email;
        this.hasReminder = hasReminder;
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

    public boolean isValidUser() {
        return name != null && email != null;
    }
}

class Order {
    private MovieShow movieShow;
    private User user;
    private int tickets;
    private boolean needsReminder;

    public Order<
    MovieShow movieShow, User user,
    int tickets,
    boolean needsReminder)
    {
        this.movieShow = movieShow;
        this.user = user;
        this.tickets = tickets;
        this.needsReminder = needsReminder;
    }

    public MovieShow getMovieShow() {
        return movieShow;
    }

    public void setMovieShow<MovieShow>
    setMovieShow<MovieShow> movieShow)
    {
        this.movieShow = movieShow;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public int getTickets() {
        return tickets;
    }

    public void setTickets(int tickets) {
        this.tickets = tickets;
    }

    public boolean needsReminder() {
        return needsReminder;
    }

    public void setNeedsReminder(boolean needsReminder) {
        this.needsReminder = needsReminder;
    }

    public boolean validateUser() {
        return user != null && !user.isValidUser();
    }

    public boolean checkOrderFeasibility() {
        return tickets > 0 && tickets <= getAvailableTickets() && currentTime() <= startTime() - fifteenMinutes();
    }

    public void processOrder() {
        if (!validateUser()) {
            rollback();
            return;
        }

        if (!checkOrderFeasibility()) {
            rollback();
            return;
        }

        // Deduct tickets and generate confirmation
        for (MovieShow show : shows) {
            if (show.isTimeWithin(fifteenMinutes)) {
                show.availableTickets -= tickets;
                if (show.availableTickets <= 0) {
                    show.availableTickets = 0;
                }
            }
        }

        // Create confirmation
        String confirmation = "Booking Confirmation:\n" +
                "User: " + user.getName() + "\n" +
                "Email: " + user.getEmail() + "\n" +
                "Movie Show: " + movieShow.getTitle() + " on " + movieShow.date + "\n" +
                "Number of Tickets: " + tickets + "\n" +
                "Reminder: " + needsReminder ? "Yes" : "No";

        return confirmation;
    }

    public static Time subtractFifteenMinutes(Time startTime) {
        return new Time(startTime.getHours(), startTime.getMinutes(), startTime.getSeconds() - 15);
        if (startTime.getSeconds() < 15) {
            return new Time(startTime.getHours() - 1, startTime.getMinutes(), startTime.getSeconds() + 60 - 15);
        }
    }

    public static Date parse(String dateStr) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.parse(dateStr);
    }

    public static void fifteenMinutes() {
        return new Time(0, 15, 0);
    }

    public static void fifteenMinutes

    Ago(Time currentTime) {
        return currentTime.getTime() - fifteenMinutes();
    }

    public static String formatTime(Time time) {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        return sdf.format(time);
    }

    public String createConfirmation() {
        return "Order Confirmed!\n" +
                "Available Tickets: " + availableTickets +
                "\nCurrent Time: " + currentTime() +
                "\nSelected Movie Show: " + movieShow.getTitle() +
                " on " + movieShow.date;
    }
}

class MovieShowManager {
    private MovieShow[] shows;

public MovieShowManager() {
    }
    public MovieShowManager(MovieShow[] shows) {
        this.shows = shows;
    }

    public void addShow(MovieShow show) {
        shows = add(show);
    }

    public MovieShow removeShow(MovieShow show) {
        shows = remove(show);
    }

    public boolean isTimeValid(Date currentTime) {
        return currentTime.getTime() <= startTime.getTime() - fifteenMinutes();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 17:55:34
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample10\src\FJC.java:3: 错误: 需要';'
 * import java.util resource:
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample10\src\FJC.java:116: 错误: 需要>或','
 * public Order<MovieShow movieShow, User user, int tickets, boolean
 * needsReminder) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample10\src\FJC.java:116: 错误: 需要';'
 * public Order<MovieShow movieShow, User user, int tickets, boolean
 * needsReminder) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample10\src\FJC.java:116: 错误: 需要<标识符>
 * public Order<MovieShow movieShow, User user, int tickets, boolean
 * needsReminder) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample10\src\FJC.java:116: 错误: 需要<标识符>
 * public Order<MovieShow movieShow, User user, int tickets, boolean
 * needsReminder) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample10\src\FJC.java:116: 错误: 需要<标识符>
 * public Order<MovieShow movieShow, User user, int tickets, boolean
 * needsReminder) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample10\src\FJC.java:116: 错误: 需要';'
 * public Order<MovieShow movieShow, User user, int tickets, boolean
 * needsReminder) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample10\src\FJC.java:127: 错误: 需要'('
 * public void setMovieShow<MovieShow> setMovieShow<MovieShow> movieShow) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample10\src\FJC.java:127: 错误: 需要'('
 * public void setMovieShow<MovieShow> setMovieShow<MovieShow> movieShow) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R16_Cinema_sample10\src\FJC.java:211: 错误: 需要'('
 * public static void fifteenMinutes Ago(Time currentTime) {
 * ^
 * 10 个错误
 * === END COMPILE LOG ===
 */
