import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

 class Customer {
    private List<Rental> rentals;
    private String accountNumber;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String accountNumber) {
        this.accountNumber = accountNumber;
        this.rentals = new ArrayList<>();
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public double getRentalFee() {
        double totalFee = 0;
        for (Rental rental : rentals) {
            totalFee += rental.calculateOverdueFee();
        }
        return totalFee;
    }

    public List<String> getUnreturnedTapes() {
        List<String> unreturnedTapes = new ArrayList<>();
        for (Rental rental : rentals) {
            if (!rental.isReturned()) {
                unreturnedTapes.add(rental.getVideoId());
            }
        }
        return unreturnedTapes;
    }

    public boolean isPastDue(String videoId) {
        for (Rental rental : rentals) {
            if (rental.getVideoId().equals(videoId) && rental.isPastDue()) {
                return true;
            }
        }
        return false;
    }

    public boolean checkAvailability(String videoId, String returnDate) {
        for (Rental rental : rentals) {
            if (rental.getVideoId().equals(videoId) && rental.isReturned()) {
                if (Inventory.isVideoAvailable(videoId, returnDate)) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }
}

 class Rental {
    private String videoId;
    private Customer customer;
    private String dueDate;
    private String returnDate;
    private static final double DAILY_RENTAL_FEE = 1.0;
    private static final double OVERDUE_FEE_PER_DAY = 0.5;

public Rental() {
    }
    public Rental(String videoId, Customer customer, String dueDate) {
        this.videoId = videoId;
        this.customer = customer;
        this.dueDate = dueDate;
    }

    public double calculateOverdueFee() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date dueDateObj = dateFormat.parse(dueDate);
            Date currentDate = new Date();
            if (returnDate != null) {
                Date returnDateObj = dateFormat.parse(returnDate);
                if (returnDateObj.after(dueDateObj)) {
                    long diffInMillies = Math.abs(returnDateObj.getTime() - dueDateObj.getTime());
                    long diffInDays = diffInMillies / (24 * 60 * 60 * 1000);
                    return Math.round(diffInDays * OVERDUE_FEE_PER_DAY * 100.0) / 100.0;
                }
            } else {
                long diffInMillies = Math.abs(currentDate.getTime() - dueDateObj.getTime());
                long diffInDays = diffInMillies / (24 * 60 * 60 * 1000);
                return Math.round(diffInDays * OVERDUE_FEE_PER_DAY * 100.0) / 100.0;
            }
        } catch (ParseException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public String getVideoId() {
        return videoId;
    }

    public void setVideoId(String videoId) {
        this.videoId = videoId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public boolean isPastDue() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date dueDateObj = dateFormat.parse(dueDate);
            Date currentDate = new Date();
            return currentDate.after(dueDateObj);
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
    }
}

 class Video {
    private String videoId;
    private boolean isAvailable;

public Video() {
        this.isAvailable = true;
    }
    public Video(String videoId) {
        this.videoId = videoId;
        this.isAvailable = true;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public String getVideoId() {
        return videoId;
    }

    public void setVideoId(String videoId) {
        this.videoId = videoId;
    }
}

 class Inventory {
    private static List<Video> videos = new ArrayList<>();

public Inventory() {
    }
    public static void addVideo(Video video) {
        videos.add(video);
    }

    public static void removeVideo(String videoId) {
        videos.removeIf(video -> video.getVideoId().equals(videoId));
    }

    public static boolean isVideoAvailable(String videoId, String returnDate) {
        for (Video video : videos) {
            if (video.getVideoId().equals(videoId) && (video.isAvailable() || Inventory.isVideoRented(videoId, returnDate))) {
                return true;
            }
        }
        return false;
    }

    public static boolean isVideoRented(String videoId, String returnDate) {
        for (Video video : videos) {
            if (video.getVideoId().equals(videoId) && Inventory.isVideoRented(videoId)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isVideoRented(String videoId) {
        return true; // Placeholder implementation
    }

    public static List<Video> getVideos() {
        return videos;
    }
}

 class BarCodeId {
    private String barcodeId;

public BarCodeId() {
    }
    public BarCodeId(String barcodeId) {
        this.barcodeId = barcodeId;
    }

    public boolean isBarcodeValid(String barcodeId) {
        return barcodeId != null && !barcodeId.isEmpty();
    }

    public String getBarcodeId() {
        return barcodeId;
    }

    public void setBarcodeId(String barcodeId) {
        this.barcodeId = barcodeId;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:34:07
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R15_VideoRental_sample2\src\FJC.java:108: 错误: 缺少返回语句
    }
    ^
1 个错误
=== END COMPILE LOG ===*/
