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
    private List<Artwork> artworks;

public Artist() {
        this.artworks = new ArrayList<>();
    }
    public Artist(String name, String phone, String id, String email, String address, String gender) {
        this.name = name;
        this.phone = phone;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artworks = new ArrayList<>();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public List<Artwork> getArtists() {
        return this.artworks;
    }

    public double calculateTotalArtworkPrice(Artist artist) {
        double total = 0;
        for (Artwork artwork : artist.getArtists()) {
            total += artwork.getPrice();
        }
        return total;
    }

    public double getRewards(Artist artist, String startDate, String endDate) {
        double totalRewards = 0;
        for (Membership membership : artist.getMemberships()) {
            if (isMembershipValid(membership, startDate, endDate)) {
                totalRewards += membership.getRewardPoints();
            }
        }
        return totalRewards;
    }

    public Map<String, Integer> countArtworkByCategory(Artist artist) {
        Map<String, Integer> counts = new HashMap<>();
        for (Artwork artwork : artist.getArtists()) {
            String category = artwork.getCategory();
            counts.put(category, counts.getOrDefault(category, 0) + 1);
        }
        return counts;
    }

    private boolean isMembershipValid(Membership membership, String startDate, String endDate) {
        return (membership.getStartDate() <= startDate && 
                membership.getEndDate() >= endDate);
    }
}

 class Membership {
    private String id;
    private String startDate;
    private String endDate;
    private double rewardPoints;

public Membership() {
    }
    public Membership(String id, String startDate, String endDate, double rewardPoints) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }
    public double getRewardPoints() { return rewardPoints; }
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
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
/*=== COMPILE LOG ===
2025-06-29 17:13:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample10\src\FJC.java:52: 错误: 找不到符号
        for (Membership membership : artist.getMemberships()) {
                                           ^
  符号:   方法 getMemberships()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample10\src\FJC.java:70: 错误: 二元运算符 '<=' 的操作数类型错误
        return (membership.getStartDate() <= startDate && 
                                          ^
  第一个类型:  String
  第二个类型: String
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample10\src\FJC.java:71: 错误: 二元运算符 '>=' 的操作数类型错误
                membership.getEndDate() >= endDate);
                                        ^
  第一个类型:  String
  第二个类型: String
3 个错误
=== END COMPILE LOG ===*/
