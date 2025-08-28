import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

 class Artist {
    private String name;
    private String phone;
    private String id;
    private String email;
    private String address;
    private String gender;
    private Artwork[] artList;
    private List<Membership> memberships;

public Artist() {
        this.artList = new Artwork[0];
        this.memberships = new Membership[0];
    }
    public Artist(String name, String phone, String id, String email, String address, String gender) {
        this.name = name;
        this.phone = phone;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artList = new Artwork[0];
        this.memberships = new Membership[0];
    }

    public Artist(String name, String phone, String id, String email, String address, String gender, Artwork[] artList, List<Membership> memberships) {
        this.name = name;
        this.phone = phone;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artList = artList;
        this.memberships = memberships;
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getId() { return id; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
    public String getGender() { return gender; }
    public List<Artwork> getArtList() { return artList; }
    public List<Membership> getMemberships() { return memberships; }

    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setId(String id) { this.id = id; }
    public void setEmail(String email) { this.email = email; }
    public void setAddress(String address) { this.address = address; }
    public void setGender(String gender) { this.gender = gender; }
    public void setArtList(Artwork[] artList) { this.artList = artList; }
    public void setMemberships(List<Membership> memberships) { this.memberships = memberships; }

    public int getTotalPrice() {
        int total = 0;
        for (Artwork artwork : artList) {
            total += artwork.getPrice();
        }
        return total;
    }

    public int getRewardPoints(String startDate, String endDate) {
        LocalDate startDateObj = LocalDate.parse(startDate);
        LocalDate endDateObj = LocalDate.parse(endDate);
        int total = 0;
        for (Membership member : getMemberships()) {
            LocalDate memberStartDate = member.getStartDate();
            LocalDate memberEndDate = member.getEndDate();
            if (memberStartDate >= startDateObj && memberEndDate <= endDateObj) {
                total += member.getRewardPoints();
            }
        }
        return total;
    }

    public Map<String, Integer> countArtworkByCategory() {
        Map<String, Integer> count = new HashMap<>();
        for (Artwork artwork : artList) {
            String category = artwork.getCategory();
            count.put(category, count.getOrDefault(category, 0) + 1);
        }
        return count;
    }
}

 class Membership {
    private String id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoints;

public Membership() {
    }
    public Membership(String id, LocalDate startDate, LocalDate endDate, int rewardPoints) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
    }

    public String getId() { return id; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public int getRewardPoints() { return rewardPoints; }

    public void setId(String id) { this.id = id; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public void setRewardPoints(int rewardPoints) { this.rewardPoints = rewardPoints; }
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

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
}
/*=== COMPILE LOG ===
2025-06-29 17:14:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample2\src\FJC.java:25: 错误: 不兼容的类型: Membership[]无法转换为List<Membership>
        this.memberships = new Membership[0];
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample2\src\FJC.java:45: 错误: 不兼容的类型: Artwork[]无法转换为List<Artwork>
    public List<Artwork> getArtList() { return artList; }
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample2\src\FJC.java:72: 错误: 二元运算符 '>=' 的操作数类型错误
            if (memberStartDate >= startDateObj && memberEndDate <= endDateObj) {
                                ^
  第一个类型:  LocalDate
  第二个类型: LocalDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample2\src\FJC.java:72: 错误: 二元运算符 '<=' 的操作数类型错误
            if (memberStartDate >= startDateObj && memberEndDate <= endDateObj) {
                                                                 ^
  第一个类型:  LocalDate
  第二个类型: LocalDate
4 个错误
=== END COMPILE LOG ===*/
