import java.time.Timestamp;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

import org.joda time.SimpleDateFormat;

 class MovieShow {
    private String title;
    private String date;
    private String time;
    private String dateAndTime;
    private int available;
    private int total;

public MovieShow() {
    }
    public MovieShow(String title, String dateAndTime, int available, int total) {
        this.title = title;
        this.date = dateAndTime.substring(0, 8);
        this.time = dateAndTime.substring(8, 16);
        this.dateAndTime = dateAndTime;
        this.available = available;
        this.total = total;
    }

    public String getTitle() {
        return title;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getDateAndTime() {
        return dateAndTime;
    }

    public int getAvailable() {
        return available;
    }

    public void setAvailable(int available) {
        this.available = available;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }
}

 class User {
    private String name;
    private String email;

public User() {
    }
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}

 class System {
    private final Map<Date, MovieShow> shows = new HashMap<>();
    private final Set<Date> existingShowDates = new HashSet<>();

public System() {
    }
    public void addShow(String dateAndTime) {
        Date parsedDate = parseDate(dateAndTime);
        if (existingShowDates.contains(parsedDate)) {
            return;
        }
        existingShowDates.add(parsedDate);
        MovieShow show = new MovieShow(null, parsedDate.toString(), 30, 30);
        shows.put(parsedDate, show);
    }

    private Date parseDate(String dateAndTime) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.parse(dateAndTime);
    }

    public boolean checkOrderFeasibility<MovieShow show, int quantity, boolean needsReminder) {
        Date scheduledTime = show.getDateAndTime().substring(8, 16);
        Timestamp now = Timestamp.now();
        Timestamp fiveMinutesAgo = now.add(Calendar.MINUTES, -5);

        try {
            Date scheduledDate = parseDate(scheduledTime);
            Timestamp showStart = scheduledDate.getTime();
            Timestamp fiveMinutesAgoTimestamp = fiveMinutesAgo.getTime();

            if (showStart > now) {
                return false;
            }

            return (quantity > 0) && (quantity <= show.getAvailable());
        } catch (Exception e) {
            return false;
        }
    }

    public boolean processOrder(User user, MovieShow show, int quantity, boolean needsReminder) {
        if (!isValidUser(user)) {
            return false;
        }

        if (!isValidOrder(quantity, needsReminder)) {
            return false;
        }

        if (!checkOrderFeasibility(show, quantity, needsReminder)) {
            return false;
        }

        show.setAvailable(show.getAvailable() - quantity);

        Confirmation confirmation = new Confirmation();
        confirmation.setUser(user);
        confirmation.setShow(show);
        confirmation.setQuantity(quantity);
        confirmation.setReminder(needsReminder);

        return true;
    }

    private boolean isValidUser(User user) {
        return user != null && !user.getName().isEmpty() && !user.getEmail().isEmpty();
    }

    private boolean isValidOrder(int quantity, boolean needsReminder) {
        return quantity > 0 && quantity <= 30;
    }

    public double calculateAttendanceRate() {
        AtomicInteger totalOrdered = new AtomicInteger(0);
        AtomicInteger totalAvailable = new AtomicInteger(0);
        Date now = Timestamp.now().toDate();

        for (MovieShow show : shows.values()) {
            Date start = parseDate(show.getDateAndTime()).toDate();
            long ordered = show.getTotal() - show.getAvailable();
            long available = show.getAvailable();

            if (start <= now) {
                totalOrdered.add(ordered);
                totalAvailable.add(available);
            }
        }

        if (totalAvailable == 0) {
            return 0.0;
        }

        return (double) totalOrdered.get() / totalAvailable.get();
    }

    public static void main(String[] args) {
        // Example usage
        System system = new System();
        system.addShow("2023-10-05 10:00:00");
        MovieShow show = new MovieShow("Test Title", "2023-10-05 10:00:00", 30, 30);
        User user = new User("John Doe", "john@example.com");
        if (system.processOrder(user, show, 5, true)) {
            System.out.println("Order processed successfully.");
        } else {
            System.out.println("Order processing failed.");
        }
    }
}

interface Confirmation {
    String name;
    String email;
    int quantity;
    boolean needsReminder;
}

 class Confirmation {
    private final String name;
    private final String email;
    private final int quantity;
    private final boolean needsReminder;

public Confirmation() {
    }
    public Confirmation(String name, String email, int quantity, boolean needsReminder) {
        this.name = name;
        this.email = email;
        this.quantity = quantity;
        this.needsReminder = needsReminder;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean getReminder() {
        return needsReminder;
    }

    @Override
    public String toString() {
        return String.format("Order: %s, Quantity: %d, Reminder: %s", getName(), getQuantity(), getReminder());
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:56:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample6\src\FJC.java:13: 错误: 需要';'
import org.joda time.SimpleDateFormat;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample6\src\FJC.java:102: 错误: 需要';'
    public boolean checkOrderFeasibility<MovieShow show, int quantity, boolean needsReminder) {
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample6\src\FJC.java:102: 错误: 需要>
    public boolean checkOrderFeasibility<MovieShow show, int quantity, boolean needsReminder) {
                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample6\src\FJC.java:102: 错误: 需要<标识符>
    public boolean checkOrderFeasibility<MovieShow show, int quantity, boolean needsReminder) {
                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample6\src\FJC.java:102: 错误: 需要<标识符>
    public boolean checkOrderFeasibility<MovieShow show, int quantity, boolean needsReminder) {
                                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample6\src\FJC.java:102: 错误: 需要';'
    public boolean checkOrderFeasibility<MovieShow show, int quantity, boolean needsReminder) {
                                                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample6\src\FJC.java:192: 错误: 需要=
    String name;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample6\src\FJC.java:193: 错误: 需要=
    String email;
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample6\src\FJC.java:194: 错误: 需要=
    int quantity;
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample6\src\FJC.java:195: 错误: 需要=
    boolean needsReminder;
                         ^
10 个错误
=== END COMPILE LOG ===*/
