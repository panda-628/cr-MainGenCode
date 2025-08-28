<Your Java code here>

```java
import java.util.ArrayList;
import java.util.List;
import java.util.Date;

 class Video {
    private String id;
    private String title;
    private int rentalPeriod;
    private Date dueDate;

    public Video(String id, String title, int rentalPeriod, Date dueDate) {
        this.id = id;
        this.title = title;
        this.rentalPeriod = rentalPeriod;
        this.dueDate = dueDate;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getRentalPeriod() {
        return String.valueOf(rentalPeriod);
    }

    public void setRentalPeriod(int rentalPeriod) {
        this.rentalPeriod = rentalPeriod;
    }

    public String getDueDate() {
        return dueDate.toString();
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public double calculateOverdueFee(Date currentDate) {
        if (dueDate == null) {
            return 0.0;
        }
        if (currentDate < dueDate) {
            return 0.0;
        }
        Date difference = currentDate - dueDate;
        return 0.5 * difference.days();
    }

    @Override
    public String toString() {
        return String.format("Video ID: %s, Title: %s, Rental Period: %s days", id, title, rentalPeriod);
    }
}

 class Tape extends Video {
    private String barcode;

    public Tape(String barcode, Video video, Date returnDate) {
        super(video.getId(), video.getTitle(), video.getRentalPeriod(), video.getDueDate());
        this.barcode = barcode;
        this.returnDate = returnDate;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public boolean isAvailable() {
        for (Customer customer : this.getCustomers()) {
            if (customer.hasPastDue()) {
                return false;
            }
        }
        return true;
    }

    public boolean addToRental(String barcode, Date currentDate) {
        try {
            if (this.hasPastDue()) {
                throw new Exception("Tape has past-due fees, cannot rent.");
            }
            if (this.getBarcode().equals(barcode)) {
                throw new Exception("Tape already rented.");
            }
            Video newVideo = new Tape(barcode, this);
            this.returnDate = currentDate;
            this.addVideo(newVideo);
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public double getOverdueFee() {
        return calculateOverdueFee(new Date(System.currentTimeMillis()));
    }

    public static double getCustomerTotalDueAmount(Customer customer) {
        double total = 0;
        for (Video video : customer.getActiveRental()) {
            total += video.getOverdueFee();
        }
        return total;
    }

    public static List<Video> getAllActiveRentalForCustomer(Customer customer) {
        List<Video> activeRental = new ArrayList<>();
        for (Customer customer2 : customer.getCustomers()) {
            if (!customer2.isActive()) {
                for (Video video : customer2.getActiveRental()) {
                    activeRental.add(video);
                }
            }
        }
        return activeRental;
    }

    public static boolean istapeAvailable(String barcode, Date currentDate) {
        for (Video video : getAllActiveRentalForCustomer(this)) {
            if (video.getBarcode().equals(barcode) && video.isAvailable()) {
                return false;
            }
        }
        return true;
    }

    public static void addVideo(Customer customer, String tapeId, Date currentDate) {
        try {
            if (customer.getActiveRentalCount() >= 20) {
                throw new Exception("Customer has too many active rentals");
            }
            if (customer.checkPastDue()) {
                throw new Exception("Customer has past-due amounts");
            }
            if (!tapeId.startsWith("0")) {
                throw new Exception("Invalid tape ID format");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            video.addVideo(customer);
            customer.addActiveRental(video);
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public static void removeVideo(Customer customer, String tapeId) {
        try {
            Customer customer2 = new Customer(customer.getName(), customer.getEmail(), customer.getPhone(), new Date());
            for (Video video : customer.getActiveRental()) {
                if (video.getBarcode().equals(tapeId)) {
                    customer.removeActiveRental(video);
                    break;
                }
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public static void printCustomerRental(Customer customer) {
        for (Video video : customer.getActiveRental()) {
            System.out.println("Rented Tape: " + video.getBarcode() + " - " + video.getTitle());
        }
    }

    public static void updateCustomerRental(String tapeId, String dueDate, Date currentDate) {
        for (Video video : customer.getActiveRental()) {
            if (video.getBarcode().equals(tapeId)) {
                video.setReturnDate(returnDate);
                video.setDueDate(dueDate);
                video.addVideo(customer);
                printCustomerRental(customer);
                return;
            }
        }
    }

    public static void calculateCustomerTotalDueAmount(Customer customer) {
        double total = 0;
        for (Video video : customer.getActiveRental()) {
            total += video.getOverdueFee();
        }
        total = Math.round(total * 100.0) / 100.0;
        return total;
    }
}

 class Customer {
    private String name;
    private String email;
    private String phone;
    private List<Video> activeRental;
    private boolean hasPastDue;

    public Customer(String name, String email, String phone, Date dueDate) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.activeRental = new ArrayList<>();
        this.hasPastDue = false;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<Video> getActiveRental() {
        return new ArrayList<>(activeRental);
    }

    public void setActiveRental(List<Video> activeRental) {
        this.activeRental = activeRental;
    }

    public boolean isActive() {
        return true;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }

    public void addActiveRental(Video video) {
        activeRental.add(video);
    }

    public void removeActiveRental(Video video) {
        activeRental.remove(video);
    }

    public void setActiveRentalCount(int count) {
        activeRental.clear();
        for (int i = 0; i < count; i++) {
            activeRental.add(new Video("0" + i, null, 0, null));
        }
    }

    public boolean hasPastDue() {
        return hasPastDue;
    }

    public void setHasPastDue(boolean hasPastDue) {
        this.hasPastDue = hasPastDue;
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addVideo(String tapeId, Date currentDate) {
        try {
            if (!istapeAvailable(tapeId, currentDate)) {
                throw new Exception("Tape is already rented");
            }
            Video video = new Video(tapeId, null, 0, null);
            if (!video.addVideo(this)) {
                throw new Exception("Customer cannot add new video");
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }
/*=== COMPILE LOG ===
2025-06-29 17:53:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample1\src\FJC.java:1: 错误: 需要 class、interface、enum 或 record
<Your Java code here>
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample1\src\FJC.java:3: 错误: 非法字符: '`'
```java
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample1\src\FJC.java:3: 错误: 非法字符: '`'
```java
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample1\src\FJC.java:3: 错误: 非法字符: '`'
```java
  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample1\src\FJC.java:5: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample1\src\FJC.java:6: 错误: 需要 class、interface、enum 或 record
import java.util.Date;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample1\src\FJC.java:627: 错误: 进行语法分析时已到达文件结尾
    }
     ^
7 个错误
=== END COMPILE LOG ===*/
