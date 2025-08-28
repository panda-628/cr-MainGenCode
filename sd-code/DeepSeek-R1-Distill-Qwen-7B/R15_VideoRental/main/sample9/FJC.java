import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

 class Video {
    private String id;
    private String barCode;
    private LocalDate dueDate;
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

public Video() {
    }
    public Video(String id, String barCode, LocalDate dueDate) {
        this.id = id;
        this.barCode = barCode;
        this.dueDate = dueDate;
    }

    public String getId() {
        return id;
    }

    public String getBarCode() {
        return barCode;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isAvailable() {
        for (Rental rental : getActiveRentals()) {
            if (rental.videoId == getId() && rental.returnDate == null) {
                return false;
            }
        }
        return true;
    }

    public List<Videos> getActiveRentals() {
        List<Videos> activeRentals = new ArrayList<>();
        for (Video video : activeVideos) {
            activeRentals.add(video);
        }
        return activeRentals;
    }

    public List<Video> activeVideos {
        private activeVideos();
    }

    private void activeVideos() {
        activeVideos = new ArrayList<>();
        for (Customer customer : customers) {
            activeVideos.addAll(customer.activeRentals());
        }
    }

    private static LocalDate parseDate(String dateStr) {
        return LocalDate.parse(dateStr);
    }

    private static int calculateDaysBetween(LocalDate start, LocalDate end) {
        int days = (end - start).days;
        return days >= 0 ? days : 0;
    }
}

 class Rental {
    private String videoId;
    private String customerId;
    private LocalDate returnDate;
    private LocalDate dueDate;

public Rental() {
    }
    public Rental(String videoId, String customerId, LocalDate returnDate, LocalDate dueDate) {
        this.videoId = videoId;
        this.customerId = customerId;
        this.returnDate = returnDate;
        this.dueDate = dueDate;
    }

    public String getVideoId() {
        return videoId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setVideoId(String videoId) {
        this.videoId = videoId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public double getOverdueFee() {
        if (returnDate == null) {
            LocalDate today = LocalDate.now();
            int days = calculateDaysBetween(dueDate, today);
            return days * 0.5;
        } else if (returnDate.isAfter(dueDate)) {
            int days = calculateDaysBetween(dueDate, returnDate);
            return days * 0.5;
        } else {
            return 0.0;
        }
    }
}

 class Customer {
    private String id;
    private String name;
    private List<Rental> activeRentals;

public Customer() {
    }
    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
        activeRentals = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Rental> getActiveRentals() {
        return activeRentals;
    }

    public void setActiveRentals(List<Rental> activeRentals) {
        this.activeRentals = activeRentals;
    }

    public boolean addVideoRental(String barCode, String customerId, LocalDate returnDate) {
        if (activeRentals.size() >= 20) {
            return false;
        }

        for (Rental rental : activeRentals) {
            if (rental.returnDate == null) {
                return false;
            }
        }

        Video video = getVideoByBarCode(barCode);
        if (video == null) {
            return false;
        }

        Rental rental = new Rental(video.getId(), customerId, returnDate, dueDate);
        activeRentals.add(rental);

        return true;
    }

    public double getTotalPrice() {
        int days = calculateDaysBetween(dueDate, LocalDate.now());
        double basePrice = days * 1.0;

        double totalOverdue = 0.0;
        for (Rental rental : activeRentals) {
            totalOverdue += rental.getOverdueFee();
        }

        double totalPrice = basePrice + totalOverdue;
        return Math.round(totalPrice * 100.0) / 100.0;
    }

    public List<Rental> getUnreturnedTapes() {
        List<Rental> unreturned = new ArrayList<>();
        for (Rental rental : activeRentals) {
            if (rental.returnDate == null) {
                unreturned.add(rental);
            }
        }
        return unreturned;
    }

    private void addVideoToCustomer(String barCode, String customerId) {
        for (Video video : activeVideos) {
            if (video.getBarCode().equals(barCode)) {
                activeVideos.add(video);
                break;
            }
        }
    }

    private Video getVideoByBarCode(String barCode) {
        for (Video video : activeVideos) {
            if (video.getBarCode().equals(barCode)) {
                return video;
            }
        }
        return null;
    }

    private static LocalDate parseDate(String dateStr) {
        return LocalDate.parse(dateStr);
    }

    private static int calculateDaysBetween(LocalDate start, LocalDate end) {
        int days = (end - start).days;
        return days >= 0 ? days : 0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:54:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample9\src\FJC.java:51: 错误: 需要';'
    public List<Video> activeVideos {
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample9\src\FJC.java:52: 错误: 非法的表达式开始
        private activeVideos();
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample9\src\FJC.java:52: 错误: 方法声明无效; 需要返回类型
        private activeVideos();
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample9\src\FJC.java:55: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
    private void activeVideos() {
            ^
  （请使用 --enable-preview 以启用 隐式声明的类）
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample9\src\FJC.java:70: 错误: 需要 class、interface、enum 或 record
}
^
5 个错误
=== END COMPILE LOG ===*/
