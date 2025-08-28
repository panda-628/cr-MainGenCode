import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class Artist {
    private String name;
    private String phone;
    private String id;
    private String email;
    private String address;
    private String gender;
    private List<Membership> members;

public Artist() {
        this.members = new ArrayList<>();
    }
    public Artist(String name, String phone, String id, String email, String address, String gender) {
        this.name = name;
        this.phone = phone;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.members = new ArrayList<>();
    }

    public void addMembership(Membership membership) {
        members.add(membership);
    }

    public void removeMembership(Membership membership) {
        members.remove(membership);
    }

    public void updateMemberships() {
        for (Membership membership : members) {
            membership.setArtist(this);
        }
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public String getGender() {
        return gender;
    }

    public List<Membership> getMembers() {
        return members;
    }

    public void setArtist(Artist artist) {
        this.name = artist.getName();
        this.phone = artist.getPhone();
        this.id = artist.getId();
        this.email = artist.getEmail();
        this.address = artist.getAddress();
        this.gender = artist.getGender();
        this.members = artist.getMembers();
    }

    public int getTotalArtworkPrice() {
        int total = 0;
        for (Artwork artwork : getArtworks()) {
            total += artwork.getPrice();
        }
        return total;
    }

    public int getRewardPoints(Artist artist, Date startDate, Date endDate) {
        int total = 0;
        for (Membership membership : artist.getMembers()) {
            if (membership.getStart() <= endDate && membership.getEnd() >= startDate) {
                total += membership.getPoints();
            }
        }
        return total;
    }

    public Map<String, Integer> getArtworkCategories() {
        Map<String, Integer> categories = new HashMap<>();
        for (Artwork artwork : getArtworks()) {
            String category = artwork.getCategory();
            categories.put(category, categories.getOrDefault(category, 0) + 1);
        }
        return categories;
    }

    public Date getStartArtworkPeriod() {
        return null;
    }

    public Date getEndArtworkPeriod() {
        return null;
    }
}

 class Membership {
    private int id;
    private Date startDate;
    private Date endDate;
    private int points;

public Membership() {
    }
    public Membership(int id, Date startDate, Date endDate, int points) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.points = points;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public void setStart(Date startDate) {
        this.startDate = startDate;
    }

    public void setEnd(Date endDate) {
        this.endDate = endDate;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public int getPoints() {
        return points;
    }

    public Artist getArtist() {
        return artist;
    }

    public Date getStart() {
        return startDate;
    }

    public Date getEnd() {
        return endDate;
    }

    public void addPoints(int points) {
        this.points += points;
    }

    public void removePoints(int points) {
        this.points -= points;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(double price) {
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

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }
}

/**
 * Example usage of the system.
 */
 class ExampleSystem {
public ExampleSystem() {
    }
    public static void main(String[] args) {
        // Create an artist
        Artist artist = new Artist("John Doe", "1234-5678", "1234567890", "john@example.com", "123 Main St, City", "M");
        // Add memberships
        Membership individual = new Membership(1, new Date("2024-01-01"), new Date("2024-12-31"), 100);
        artist.addMembership(individual);
        // Add another membership
        Membership agency = new Membership(2, new Date("2024-04-01"), new Date("2025-03-31"), 200);
        artist.addMembership(agency);
        // Add another membership
        Membership affiliate = new Membership(3, new Date("2024-07-01"), new Date("2025-06-30"), 50);
        artist.addMembership(affiliate);
        // Add artwork
        Artwork a1 = new Artwork("Artwork 1", "Description 1", "Painting", 100.0);
        a1.setPrice(200.0);
        artist.addArtwork(a1);
        // Add another artwork
        Artwork a2 = new Artwork("Artwork 2", "Description 2", "Painting", 150.0);
        a2.setPrice(300.0);
        artist.addArtwork(a2);
        // Add another artwork
        Artwork a3 = new Artwork("Artwork 3", "Description 3", " Sculpture", 200.0);
        a3.setPrice(400.0);
        artist.addArtwork(a3);
        // Calculate total artwork price
        int total = artist.getTotalArtworkPrice();
        System.out.println("Total artwork price: " + total);
        // Get reward points for a period
        Date startDate = new Date("2024-01-15");
        Date endDate = new Date("2024-01-30");
        int points = artist.getRewardPoints(artist, startDate, endDate);
        System.out.println("Reward points: " + points);
        // Count categories
        Map<String, Integer> categories = artist.getArtworkCategories();
        System.out.println("Artwork categories: " + categories);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:14:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:85: 错误: 找不到符号
    public int getRewardPoints(Artist artist, Date startDate, Date endDate) {
                                              ^
  符号:   类 Date
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:85: 错误: 找不到符号
    public int getRewardPoints(Artist artist, Date startDate, Date endDate) {
                                                              ^
  符号:   类 Date
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:104: 错误: 找不到符号
    public Date getStartArtworkPeriod() {
           ^
  符号:   类 Date
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:108: 错误: 找不到符号
    public Date getEndArtworkPeriod() {
           ^
  符号:   类 Date
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:115: 错误: 找不到符号
    private Date startDate;
            ^
  符号:   类 Date
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:116: 错误: 找不到符号
    private Date endDate;
            ^
  符号:   类 Date
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:119: 错误: 找不到符号
    public Membership(int id, Date startDate, Date endDate, int points) {
                              ^
  符号:   类 Date
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:119: 错误: 找不到符号
    public Membership(int id, Date startDate, Date endDate, int points) {
                                              ^
  符号:   类 Date
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:130: 错误: 找不到符号
    public void setStart(Date startDate) {
                         ^
  符号:   类 Date
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:134: 错误: 找不到符号
    public void setEnd(Date endDate) {
                       ^
  符号:   类 Date
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:150: 错误: 找不到符号
    public Date getStart() {
           ^
  符号:   类 Date
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:154: 错误: 找不到符号
    public Date getEnd() {
           ^
  符号:   类 Date
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:212: 错误: 已在类 Artwork中定义了方法 setPrice(double)
    public void setPrice(double price) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:216: 错误: 已在类 Artwork中定义了方法 getCategory()
    public String getCategory() {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:79: 错误: 找不到符号
        for (Artwork artwork : getArtworks()) {
                               ^
  符号:   方法 getArtworks()
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:97: 错误: 找不到符号
        for (Artwork artwork : getArtworks()) {
                               ^
  符号:   方法 getArtworks()
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:127: 错误: 找不到符号
        this.artist = artist;
            ^
  符号: 变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:147: 错误: 找不到符号
        return artist;
               ^
  符号:   变量 artist
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:229: 错误: 找不到符号
        Membership individual = new Membership(1, new Date("2024-01-01"), new Date("2024-12-31"), 100);
                                                      ^
  符号:   类 Date
  位置: 类 ExampleSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:229: 错误: 找不到符号
        Membership individual = new Membership(1, new Date("2024-01-01"), new Date("2024-12-31"), 100);
                                                                              ^
  符号:   类 Date
  位置: 类 ExampleSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:232: 错误: 找不到符号
        Membership agency = new Membership(2, new Date("2024-04-01"), new Date("2025-03-31"), 200);
                                                  ^
  符号:   类 Date
  位置: 类 ExampleSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:232: 错误: 找不到符号
        Membership agency = new Membership(2, new Date("2024-04-01"), new Date("2025-03-31"), 200);
                                                                          ^
  符号:   类 Date
  位置: 类 ExampleSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:235: 错误: 找不到符号
        Membership affiliate = new Membership(3, new Date("2024-07-01"), new Date("2025-06-30"), 50);
                                                     ^
  符号:   类 Date
  位置: 类 ExampleSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:235: 错误: 找不到符号
        Membership affiliate = new Membership(3, new Date("2024-07-01"), new Date("2025-06-30"), 50);
                                                                             ^
  符号:   类 Date
  位置: 类 ExampleSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:240: 错误: 找不到符号
        artist.addArtwork(a1);
              ^
  符号:   方法 addArtwork(Artwork)
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:244: 错误: 找不到符号
        artist.addArtwork(a2);
              ^
  符号:   方法 addArtwork(Artwork)
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:248: 错误: 找不到符号
        artist.addArtwork(a3);
              ^
  符号:   方法 addArtwork(Artwork)
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:253: 错误: 找不到符号
        Date startDate = new Date("2024-01-15");
        ^
  符号:   类 Date
  位置: 类 ExampleSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:253: 错误: 找不到符号
        Date startDate = new Date("2024-01-15");
                             ^
  符号:   类 Date
  位置: 类 ExampleSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:254: 错误: 找不到符号
        Date endDate = new Date("2024-01-30");
        ^
  符号:   类 Date
  位置: 类 ExampleSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:254: 错误: 找不到符号
        Date endDate = new Date("2024-01-30");
                           ^
  符号:   类 Date
  位置: 类 ExampleSystem
31 个错误
=== END COMPILE LOG ===*/
