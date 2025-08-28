import java.util.Date;
import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String accountNumber;
    private String idCard;
    private List<VideoRental> activeRentalList;

public Customer() {
        this.activeRentalList = new ArrayList<>();
    }
    public Customer(String accountNumber, String idCard) {
        this.accountNumber = accountNumber;
        this.idCard = idCard;
        this.activeRentalList = new ArrayList<>();
    }

    public void setActiveRentalList(List<VideoRental> list) {
        this.activeRentalList = list;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getIdCard() {
        return idCard;
    }

    public List<VideoRental> getActiveRentalList() {
        return activeRentalList;
    }
}

 class Video {
    private String videoId;
    private String inventoryDate;
    private String barCodeId;

public Video() {
    }
    public Video(String videoId, String inventoryDate, String barCodeId) {
        this.videoId = videoId;
        this.inventoryDate = inventoryDate;
        this.barCodeId = barCodeId;
    }

    public String getVideoId() {
        return videoId;
    }

    public String getInventoryDate() {
        return inventoryDate;
    }

    public String getBarcodeId() {
        return barCodeId;
    }
}

 class VideoRental {
    private Customer customer;
    private Video video;
    private Date returnDate;
    private Date dueDate;

public VideoRental() {
    }
    public VideoRental(Customer customer, Video video, Date returnDate, Date dueDate) {
        this.customer = customer;
        this.video = video;
        this.returnDate = returnDate;
        this.dueDate = dueDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Video getVideo() {
        return video;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public boolean isAvailable() {
        for (VideoRental vr : customer.getActiveRentalList()) {
            if (vr.returnDate == null) {
                return false;
            }
        }
        return true;
    }

    public double calculateOverdueFee() {
        if (returnDate == null) {
            Date now = new java.util.Date();
            int days = now.getTime() - dueDate.getTime();
            if (days < 0) {
                days = 0;
            }
            return days * 0.5;
        } else if (returnDate.getTime() > dueDate.getTime()) {
            int days = returnDate.getTime() - dueDate.getTime();
            return days * 0.5;
        } else {
            return 0.0;
        }
    }

    public void addRental(Video video) {
        if (customer.getActiveRentalList().size() >= 20) {
            throw new java.lang.IllegalArgumentException("Customer has too many active rentals");
        }

        for (VideoRental vr : customer.getActiveRentalList()) {
            if (vr.returnDate == null) {
                throw new java.lang.IllegalArgumentException("Customer has past due amounts");
            }
        }

        Date dueDate = new java.util.Date();
        VideoRental newRental = new VideoRental(customer, video, null, dueDate);
        customer.getActiveRentalList().add(newRental);
    }

    public double totalPrice() {
        double baseFee = 0.0;
        if (returnDate != null && dueDate != null) {
            if (returnDate.getTime() > dueDate.getTime()) {
                baseFee = (returnDate.getTime() - dueDate.getTime()) * 1.0;
            }
        }

        double overdueFee = 0.0;
        for (VideoRental vr : customer.getActiveRentalList()) {
            if (vr.returnDate == null) {
                Date now = new java.util.Date();
                int daysLate = now.getTime() - vr.dueDate.getTime();
                if (daysLate > 0) {
                    overdueFee += daysLate * 0.5;
                }
            }
        }

        BigDecimal total = new BigDecimal(baseFee + overdueFee).setScale(2, java.math.RoundingMode.HALF_UP);
        return total.doubleValue();
    }
}

private static Date parseDate(String dateStr) {
    try {
        return new java.util.Date(dateStr);
    } catch (java.util.NumberFormatException e) {
        throw new IllegalArgumentException("Invalid date format", e);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:54:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample7\src\FJC.java:151: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
private static Date parseDate(String dateStr) {
               ^
  （请使用 --enable-preview 以启用 隐式声明的类）
1 个错误
=== END COMPILE LOG ===*/
