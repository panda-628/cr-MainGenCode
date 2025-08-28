package com.example视频租赁系统;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.getValueType;
import java.util.TimeZone;

 class Video {
    private String barcodeId;
    private String title;
    private String videoId;

public Video() {
    }
    public String getBarcodeId() {
        return barcodeId;
    }

    public void setBarcodeId(String barcodeId) {
        this.barcodeId = barcodeId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getVideoId() {
        return videoId;
    }

    public void setVideoId(String videoId) {
        this.videoId = videoId;
    }
}

 class Customer {
    private String id;
    private String accountNumber;
    private int activeRentalCount;
    private List<RentalTransaction> activeRentals;

public Customer() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPassword() {
        return accountNumber;
    }

    public void setPassword(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public int getActiveRentalCount() {
        return activeRentalCount;
    }

    public void setActiveRentalCount(int activeRentalCount) {
        this.activeRentalCount = activeRentalCount;
    }

    public List<RentalTransaction> getActiveRentals() {
        return activeRentals;
    }

    public void setActiveRentals(List<RentalTransaction> activeRentals) {
        this.activeRentals = activeRentals;
    }

    public boolean isLimitReached() {
        return activeRentalCount >= 20;
    }
}

 class RentalTransaction {
    private String customerId;
    private String videoId;
    private Date startDate;
    private Date dueDate;
    private Date returnDate;
    private String description;

public RentalTransaction() {
    }
    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getVideoId() {
        return videoId;
    }

    public void setVideoId(String videoId) {
        this.videoId = videoId;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isPastDue() {
        return returnDate > dueDate;
    }

    public void processRental() {
        // Validate customer limit
        if (customerCount >= 20) {
            throw new IllegalStateException("Customer has reached maximum rental limit");
        }

        // Validate tape availability
        Video video = new Video();
        video.setVideoId(getVideoId());
        if (!videoIsAvailable(video.videoId)) {
            throw new IllegalStateException("Video is currently rented");
        }

        // Add new rental
        RentalTransaction newTransaction = new RentalTransaction();
        newTransaction.customerId = customer.getId();
        newTransaction.videoId = video.videoId;
        newTransaction.startDate = startDate;
        newTransaction.dueDate = dueDate;
        newTransaction.returnDate = null; // To be set later
        newTransaction.description = description;

        // Update active count
        activeRentalCount++;
        activeRentals.add(newTransaction);

        // Update VideoInventory
        VideoInventory videoInventory = new VideoInventory();
        videoInventory.addVideo(video);

        return newTransaction;
    }
}

 class VideoInventory {
    private List<Video> videos;
    private int totalVideos;

    public VideoInventory() {
        videos = new ArrayList<>();
        totalVideos = 0;
    }

    public VideoInventory(int total) {
        videos = new ArrayList<>();
        totalVideos = total;
    }

    public void addVideo(Video video) {
        if (containsVideo(video.videoId)) {
            throw new IllegalStateException("Video already in inventory");
        }
        videos.add(video);
    }

    public boolean containsVideo(String barcodeId) {
        for (Video video : videos) {
            if (video.getBarcodeId().equals(barcodeId)) {
                return true;
            }
        }
        return false;
    }

    public List<Video> getAvailableVideos() {
        List<Video> available = new ArrayList<>();
        for (Video video : videos) {
            if (videoIsNotRented(video.videoId)) {
                available.add(video);
            }
        }
        Collections.sort(available, new Comparator<Video>() {
            public int compare(Video v1, Video v2) {
                return v1.getTitle().compareTo(v2.getTitle());
            }
        });
        return available;
    }

    public boolean isVideoRented(Video video) {
        return containsVideo(video.videoId);
    }
}

 class VideoInventoryHelper {
    private VideoInventory videoInventory;

public VideoInventoryHelper() {
    }
    public VideoInventory getVideoInventory() {
        return videoInventory;
    }

    public void addVideoToInventory(Video video) {
        videoInventory.addVideo(video);
    }
}

 class TransactionHelper {
    private VideoInventory videoInventory;

public TransactionHelper() {
    }
    public VideoInventory getVideoInventory() {
        return videoInventory;
    }

    public void processRental(String description) {
        Video video = new Video();
        video.setVideoId(getVideoId());
        RentalTransaction newTransaction = new RentalTransaction();
        newTransaction.customerId = customer.getId();
        newTransaction.videoId = video.videoId;
        newTransaction.startDate = startDate;
        newTransaction.dueDate = dueDate;
        newTransaction.returnDate = null;
        newTransaction.description = description;

        // Add to customer's active count
        customer.activeRentalCount++;
        customer.activeRentals.add(newTransaction);

        // Add to VideoInventory
        videoInventory.addVideo(video);

        // Process the transaction
        newTransaction.processRental();

        return newTransaction;
    }
}

 class System {
    private VideoInventory videoInventory;

public System() {
    }
    public System(VideoInventory videoInventory) {
        this.videoInventory = videoInventory;
    }

    public void main(String[] args) {
        // Example usage
        VideoInventory videoInventory = new VideoInventory(100);
        Customer customer = new Customer("123", "1234567890", 0, new ArrayList<>());
        Video video = new Video();
        video.setVideoId("123");
        video.setBarcodeId("VIDEO123");
        videoInventory.addVideo(video);

        // Add a tape
        String description = "Rental for Video123";
        TransactionHelper helper = new TransactionHelper(videoInventory);
        helper.processRental(description);

        // Process another rental
        helper.processRental("Another Rental");

        // Retrieve unreturned tapes
        List<Video> unreturnedTapes = videoInventory.getAvailableVideos();
        for (Video tape : unreturnedTapes) {
            System.out.println("Unreturned tape: " + tape.getBarcodeId());
        }

        // Process return
        returnTape("VIDEO123", new Date("2023-12-31"));
    }

    public static void returnTape(String barcodeId, Date returnDate) {
        Video video = new Video();
        video.setBarcodeId(barcodeId);
        VideoInventory videoInventory = new VideoInventory();
        videoInventory.addVideo(video);
        // Process return
        // Implementation details would be here
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:53:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:9: 错误: 找不到符号
import java.util.getValueType;
                ^
  符号:   类 getValueType
  位置: 程序包 java.util
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:142: 错误: 二元运算符 '>' 的操作数类型错误
        return returnDate > dueDate;
                          ^
  第一个类型:  Date
  第二个类型: Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:147: 错误: 找不到符号
        if (customerCount >= 20) {
            ^
  符号:   变量 customerCount
  位置: 类 RentalTransaction
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:154: 错误: videoId 在 Video 中是 private 访问控制
        if (!videoIsAvailable(video.videoId)) {
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:154: 错误: 找不到符号
        if (!videoIsAvailable(video.videoId)) {
             ^
  符号:   方法 videoIsAvailable(String)
  位置: 类 RentalTransaction
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:160: 错误: 找不到符号
        newTransaction.customerId = customer.getId();
                                    ^
  符号:   变量 customer
  位置: 类 RentalTransaction
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:161: 错误: videoId 在 Video 中是 private 访问控制
        newTransaction.videoId = video.videoId;
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:168: 错误: 找不到符号
        activeRentalCount++;
        ^
  符号:   变量 activeRentalCount
  位置: 类 RentalTransaction
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:169: 错误: 找不到符号
        activeRentals.add(newTransaction);
        ^
  符号:   变量 activeRentals
  位置: 类 RentalTransaction
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:175: 错误: 不兼容的类型: 意外的返回值
        return newTransaction;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:194: 错误: videoId 在 Video 中是 private 访问控制
        if (containsVideo(video.videoId)) {
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:212: 错误: videoId 在 Video 中是 private 访问控制
            if (videoIsNotRented(video.videoId)) {
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:212: 错误: 找不到符号
            if (videoIsNotRented(video.videoId)) {
                ^
  符号:   方法 videoIsNotRented(String)
  位置: 类 VideoInventory
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:225: 错误: videoId 在 Video 中是 private 访问控制
        return containsVideo(video.videoId);
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:250: 错误: 找不到符号
        video.setVideoId(getVideoId());
                         ^
  符号:   方法 getVideoId()
  位置: 类 TransactionHelper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:252: 错误: customerId 在 RentalTransaction 中是 private 访问控制
        newTransaction.customerId = customer.getId();
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:252: 错误: 找不到符号
        newTransaction.customerId = customer.getId();
                                    ^
  符号:   变量 customer
  位置: 类 TransactionHelper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:253: 错误: videoId 在 RentalTransaction 中是 private 访问控制
        newTransaction.videoId = video.videoId;
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:253: 错误: videoId 在 Video 中是 private 访问控制
        newTransaction.videoId = video.videoId;
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:254: 错误: startDate 在 RentalTransaction 中是 private 访问控制
        newTransaction.startDate = startDate;
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:254: 错误: 找不到符号
        newTransaction.startDate = startDate;
                                   ^
  符号:   变量 startDate
  位置: 类 TransactionHelper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:255: 错误: dueDate 在 RentalTransaction 中是 private 访问控制
        newTransaction.dueDate = dueDate;
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:255: 错误: 找不到符号
        newTransaction.dueDate = dueDate;
                                 ^
  符号:   变量 dueDate
  位置: 类 TransactionHelper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:256: 错误: returnDate 在 RentalTransaction 中是 private 访问控制
        newTransaction.returnDate = null;
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:257: 错误: description 在 RentalTransaction 中是 private 访问控制
        newTransaction.description = description;
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:260: 错误: 找不到符号
        customer.activeRentalCount++;
        ^
  符号:   变量 customer
  位置: 类 TransactionHelper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:261: 错误: 程序包customer不存在
        customer.activeRentals.add(newTransaction);
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:269: 错误: 不兼容的类型: 意外的返回值
        return newTransaction;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:283: 错误: 无法将类 Customer中的构造器 Customer应用到给定类型;
        Customer customer = new Customer("123", "1234567890", 0, new ArrayList<>());
                            ^
  需要: 没有参数
  找到:    String,String,int,ArrayList<Object>
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:291: 错误: 无法将类 TransactionHelper中的构造器 TransactionHelper应用到给定类型;
        TransactionHelper helper = new TransactionHelper(videoInventory);
                                   ^
  需要: 没有参数
  找到:    VideoInventory
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java:300: 错误: 找不到符号
            System.out.println("Unreturned tape: " + tape.getBarcodeId());
                  ^
  符号:   变量 out
  位置: 类 System
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample6\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
31 个错误
=== END COMPILE LOG ===*/
