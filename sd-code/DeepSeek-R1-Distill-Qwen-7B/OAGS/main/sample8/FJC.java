import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.time.LocalDate;
import java.time.DateTimeFormat;
import java.time.DateTimeImmutable;
import java.time.Period;

 class Artist {
    private String name;
    private String phone;
    private String id;
    private String email;
    private String address;
    private String gender;
    
public Artist() {
    }
    public Artist(String name, String phone, String id, String email, String address, String gender) {
        this.name = name;
        this.phone = phone;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
    }

    public String getName() throws java.langReflectionException {
        return name;
    }

    public String getPhone() throws java.langReflectionException {
        return phone;
    }

    public String getId() throws java.langReflectionException {
        return id;
    }

    public String getEmail() throws java.langReflectionException {
        return email;
    }

    public String getAddress() throws java.langReflectionException {
        return address;
    }

    public String getGender() throws java.langReflectionException {
        return gender;
    }

    public List<Membership> getMemberships() {
        return memberships;
    }

    public void setMemberships(List<Membership> memberships) {
        this.memberships = memberships;
    }

    public double getTotalArtworkPrice() {
        double total = 0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    public int getRewardPointsInRange(Artist artist, String startDate, String endDate) {
        int points = 0;
        LocalDate startDateObj = parseDate(startDate);
        LocalDate endDateObj = parseDate(endDate);
        for (Membership membership : artist.getMemberships()) {
            LocalDate start = parseDate(membership.getStart());
            LocalDate end = parseDate(membership.getEnd());
            if (start.isBetween(startDateObj, endDateObj) && end.isBetween(startDateObj, endDateObj)) {
                points += membership.getRewardPoints();
            }
        }
        return points;
    }

    public int[] getCountByCategory() {
        int[] count = {0, 0, 0}; // Painting, Sculpture, Architecture
        for (Artwork artwork : getArtworks()) {
            String category = artwork.getCategory();
            switch (category) {
                case Painting:
                    count[0]++;
                    break;
                case Sculpture:
                    count[1]++;
                    break;
                case Architecture:
                    count[2]++;
                    break;
                default:
                    // Handle unknown categories
            }
        }
        return count;
    }

    private LocalDate parseDate(String dateStr) {
        try {
            return LocalDate.parse(dateStr, DateTimeFormat.ISO_8601);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid date format: " + dateStr);
        }
    }
}

 class Membership {
    private String id;
    private String startDate;
    private String endDate;
    private int rewardPoints;

public Membership() {
    }
    public Membership(String id, String startDate, String endDate, int rewardPoints) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
    }

    public String getId() throws java.langReflectionException {
        return id;
    }

    public String getStartDate() throws java.langReflectionException {
        return startDate;
    }

    public String getEndDate() throws java.langReflectionException {
        return endDate;
    }

    public int getRewardPoints() {
        return rewardPoints;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public void setRewardPoints(int rewardPoints) {
        this.rewardPoints = rewardPoints;
    }

    public boolean isBetweenDates(LocalDate date, LocalDate endDate) {
        return date.isBetween(startDate, endDate);
    }
}

 class Artwork {
    private String title;
    private String description;
    private String category;
    private double price;

public Artwork() {
    }
    public Artwork(String title, String description, String category, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:13:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:5: 错误: 找不到符号
import java.time.DateTimeFormat;
                ^
  符号:   类 DateTimeFormat
  位置: 程序包 java.time
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:6: 错误: 找不到符号
import java.time.DateTimeImmutable;
                ^
  符号:   类 DateTimeImmutable
  位置: 程序包 java.time
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:26: 错误: 找不到符号
    public String getName() throws java.langReflectionException {
                                       ^
  符号:   类 langReflectionException
  位置: 程序包 java
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:30: 错误: 找不到符号
    public String getPhone() throws java.langReflectionException {
                                        ^
  符号:   类 langReflectionException
  位置: 程序包 java
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:34: 错误: 找不到符号
    public String getId() throws java.langReflectionException {
                                     ^
  符号:   类 langReflectionException
  位置: 程序包 java
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:38: 错误: 找不到符号
    public String getEmail() throws java.langReflectionException {
                                        ^
  符号:   类 langReflectionException
  位置: 程序包 java
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:42: 错误: 找不到符号
    public String getAddress() throws java.langReflectionException {
                                          ^
  符号:   类 langReflectionException
  位置: 程序包 java
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:46: 错误: 找不到符号
    public String getGender() throws java.langReflectionException {
                                         ^
  符号:   类 langReflectionException
  位置: 程序包 java
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:123: 错误: 找不到符号
    public String getId() throws java.langReflectionException {
                                     ^
  符号:   类 langReflectionException
  位置: 程序包 java
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:127: 错误: 找不到符号
    public String getStartDate() throws java.langReflectionException {
                                            ^
  符号:   类 langReflectionException
  位置: 程序包 java
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:131: 错误: 找不到符号
    public String getEndDate() throws java.langReflectionException {
                                          ^
  符号:   类 langReflectionException
  位置: 程序包 java
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:51: 错误: 找不到符号
        return memberships;
               ^
  符号:   变量 memberships
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:55: 错误: 找不到符号
        this.memberships = memberships;
            ^
  符号: 变量 memberships
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:60: 错误: 找不到符号
        for (Artwork artwork : artworks) {
                               ^
  符号:   变量 artworks
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:71: 错误: 找不到符号
            LocalDate start = parseDate(membership.getStart());
                                                  ^
  符号:   方法 getStart()
  位置: 类型为Membership的变量 membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:72: 错误: 找不到符号
            LocalDate end = parseDate(membership.getEnd());
                                                ^
  符号:   方法 getEnd()
  位置: 类型为Membership的变量 membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:73: 错误: 找不到符号
            if (start.isBetween(startDateObj, endDateObj) && end.isBetween(startDateObj, endDateObj)) {
                     ^
  符号:   方法 isBetween(LocalDate,LocalDate)
  位置: 类型为LocalDate的变量 start
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:73: 错误: 找不到符号
            if (start.isBetween(startDateObj, endDateObj) && end.isBetween(startDateObj, endDateObj)) {
                                                                ^
  符号:   方法 isBetween(LocalDate,LocalDate)
  位置: 类型为LocalDate的变量 end
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:82: 错误: 找不到符号
        for (Artwork artwork : getArtworks()) {
                               ^
  符号:   方法 getArtworks()
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:85: 错误: 找不到符号
                case Painting:
                     ^
  符号:   变量 Painting
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:88: 错误: 找不到符号
                case Sculpture:
                     ^
  符号:   变量 Sculpture
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:91: 错误: 找不到符号
                case Architecture:
                     ^
  符号:   变量 Architecture
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:103: 错误: 找不到符号
            return LocalDate.parse(dateStr, DateTimeFormat.ISO_8601);
                                            ^
  符号:   变量 DateTimeFormat
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:152: 错误: 找不到符号
        return date.isBetween(startDate, endDate);
                   ^
  符号:   方法 isBetween(String,LocalDate)
  位置: 类型为LocalDate的变量 date
24 个错误
=== END COMPILE LOG ===*/
