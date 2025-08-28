import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.util.Calendar;

 class Film {
    private String title;
    private List<MovieShow> shows;

    public String getTitle() {
        return title;
    }

    public List<MovieShow> getMovieShows() {
        return shows;
    }

    public void addMoviShow(MovieShow show) {
        for (MovieShow existing : shows) {
            if (existing.date.getYear() == show.date.getYear() &&
                existing.getMonth() == show.getMonth() &&
                existing.get(Calendar.DAY_OF_MONTH) == show.get(Calendar.DAY_OF_MONTH)) {
                return false;
            }
        }
        shows.add(show);
        return true;
    }

    public int calculateAttendanceRate(Date currentDate) {
        int total = 0;
        double attended = 0;
        for (MovieShow show : shows) {
            Date showDate = show.date;
            if (showDate.getTime() > currentDate.getTime() + 15 * 60 * 1000) {
                continue;
            }
            int tickets = show.ticketsLeft;
            total += tickets;
            if (tickets > 0) {
                attended += tickets;
            }
        }
        if (total == 0) {
            return 0;
        }
        return attended / total;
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

    public void setDate(Date date) {
        this.date = date;
    }

    public void addMoviShow(Film film) {
        for (MovieShow existing : shows) {
            if (existing.date.getYear() == film.date.getYear() &&
                existing.getMonth() == film.getMonth() &&
                existing.get(Calendar.DAY_OF_MONTH) == film.get(Calendar.DAY_OF_MONTH)) {
                return false;
            }
        }
        shows.add(film);
        return true;
    }

    public int calculateRemainingTickets(Order order) {
        return order.getNumberOfTickets();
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

    public MovieShow getMovieShow() {
        return show;
    }

    public Confirmation getConfirmation() {
        return confirmation;
    }

    public boolean verifyOrderInfo() {
        if (name == null || email == null) {
            return false;
        }
        if (show == null) {
            return false;
        }
        return true;
    }

    public boolean checkOrderFeasible(Date currentDate) {
        if (name == null || email == null || numberOfTickets <= 0) {
            return false;
        }
        if (show == null) {
            return false;
        }
        Date showDate = show.date;
        Date threshold = showDate.getTime() - 15 * 60 * 1000;
        if (currentDate.getTime() > threshold) {
            return false;
        }
        if (ticketsLeft < numberOfTickets) {
            return false;
        }
        return true;
    }

    public boolean process(Date currentDate) {
        int originalShowTickets = show != null ? show.ticketsLeft : 0;

        if (!verifyOrderInfo()) {
            if (show != null) {
                show.ticketsLeft = originalShowTickets;
            }
            return false;
        }

        if (!checkOrderFeasible(currentDate)) {
            if (show != null) {
                show.ticketsLeft = originalShowTickets;
            }
            return false;
        }

        if (show != null) {
            show.ticketsLeft -= numberOfTickets;
            if (show.ticketsLeft < 0) {
                show.ticketsLeft = originalShowTickets;
                return false;
            }
        }

        Confirmation confirmation = new Confirmation();
        for (int i = 0; i < numberOfTickets; i++) {
            confirmation.add(new Ticket(order));
        }
        confirmation.setTickets(new ArrayList<>());
        for (int i = 0; i < numberOfTickets; i++) {
            confirmation.add(new Ticket(order));
        }
        order.confirmation = confirmation;

        return true;
    }
}

 class Ticket {
    private MovieShow show;

    public Ticket(Order order) {
        show = order.show;
    }

    public void setShow(MovieShow show) {
        this.show = show;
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

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:16:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:20: 错误: date 在 MovieShow 中是 private 访问控制
            if (existing.date.getYear() == show.date.getYear() &&
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:20: 错误: date 在 MovieShow 中是 private 访问控制
            if (existing.date.getYear() == show.date.getYear() &&
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:21: 错误: 找不到符号
                existing.getMonth() == show.getMonth() &&
                        ^
  符号:   方法 getMonth()
  位置: 类型为MovieShow的变量 existing
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:21: 错误: 找不到符号
                existing.getMonth() == show.getMonth() &&
                                           ^
  符号:   方法 getMonth()
  位置: 类型为MovieShow的变量 show
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:22: 错误: 找不到符号
                existing.get(Calendar.DAY_OF_MONTH) == show.get(Calendar.DAY_OF_MONTH)) {
                        ^
  符号:   方法 get(int)
  位置: 类型为MovieShow的变量 existing
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:22: 错误: 找不到符号
                existing.get(Calendar.DAY_OF_MONTH) == show.get(Calendar.DAY_OF_MONTH)) {
                                                           ^
  符号:   方法 get(int)
  位置: 类型为MovieShow的变量 show
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:23: 错误: 不兼容的类型: 意外的返回值
                return false;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:27: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:34: 错误: date 在 MovieShow 中是 private 访问控制
            Date showDate = show.date;
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:38: 错误: ticketsLeft 在 MovieShow 中是 private 访问控制
            int tickets = show.ticketsLeft;
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:47: 错误: 不兼容的类型: 从double转换到int可能会有损失
        return attended / total;
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:68: 错误: 找不到符号
        for (MovieShow existing : shows) {
                                  ^
  符号:   变量 shows
  位置: 类 MovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:69: 错误: 找不到符号
            if (existing.date.getYear() == film.date.getYear() &&
                                               ^
  符号:   变量 date
  位置: 类型为Film的变量 film
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:70: 错误: 找不到符号
                existing.getMonth() == film.getMonth() &&
                        ^
  符号:   方法 getMonth()
  位置: 类型为MovieShow的变量 existing
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:70: 错误: 找不到符号
                existing.getMonth() == film.getMonth() &&
                                           ^
  符号:   方法 getMonth()
  位置: 类型为Film的变量 film
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:71: 错误: 找不到符号
                existing.get(Calendar.DAY_OF_MONTH) == film.get(Calendar.DAY_OF_MONTH)) {
                        ^
  符号:   方法 get(int)
  位置: 类型为MovieShow的变量 existing
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:71: 错误: 找不到符号
                existing.get(Calendar.DAY_OF_MONTH) == film.get(Calendar.DAY_OF_MONTH)) {
                                                           ^
  符号:   方法 get(int)
  位置: 类型为Film的变量 film
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:72: 错误: 不兼容的类型: 意外的返回值
                return false;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:75: 错误: 找不到符号
        shows.add(film);
        ^
  符号:   变量 shows
  位置: 类 MovieShow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:76: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:133: 错误: date 在 MovieShow 中是 private 访问控制
        Date showDate = show.date;
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:134: 错误: 不兼容的类型: long无法转换为Date
        Date threshold = showDate.getTime() - 15 * 60 * 1000;
                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:135: 错误: 二元运算符 '>' 的操作数类型错误
        if (currentDate.getTime() > threshold) {
                                  ^
  第一个类型:  long
  第二个类型: Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:138: 错误: 找不到符号
        if (ticketsLeft < numberOfTickets) {
            ^
  符号:   变量 ticketsLeft
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:145: 错误: ticketsLeft 在 MovieShow 中是 private 访问控制
        int originalShowTickets = show != null ? show.ticketsLeft : 0;
                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:149: 错误: ticketsLeft 在 MovieShow 中是 private 访问控制
                show.ticketsLeft = originalShowTickets;
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:156: 错误: ticketsLeft 在 MovieShow 中是 private 访问控制
                show.ticketsLeft = originalShowTickets;
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:162: 错误: ticketsLeft 在 MovieShow 中是 private 访问控制
            show.ticketsLeft -= numberOfTickets;
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:163: 错误: ticketsLeft 在 MovieShow 中是 private 访问控制
            if (show.ticketsLeft < 0) {
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:164: 错误: ticketsLeft 在 MovieShow 中是 private 访问控制
                show.ticketsLeft = originalShowTickets;
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:171: 错误: 找不到符号
            confirmation.add(new Ticket(order));
                                        ^
  符号:   变量 order
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:175: 错误: 找不到符号
            confirmation.add(new Ticket(order));
                                        ^
  符号:   变量 order
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:177: 错误: 找不到符号
        order.confirmation = confirmation;
        ^
  符号:   变量 order
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java:187: 错误: show 在 Order 中是 private 访问控制
        show = order.show;
                    ^
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R16_Cinema_sample7\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
34 个错误
=== END COMPILE LOG ===*/
