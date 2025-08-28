import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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
    private List<Membership> memberships;

public Artist() {
        this.memberships = new ArrayList<>();
    }
    public Artist(String name, String phone, String id, String email, String address, String gender) {
        this.name = name;
        this.phone = phone;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.memberships = new ArrayList<>();
    }

    public void setArtist(String artistName, String artistPhone, String artistId, String artistEmail, String artistAddress, String artistGender) {
        this.name = artistName;
        this.phone = artistPhone;
        this.id = artistId;
        this.email = artistEmail;
        this.address = artistAddress;
        this.gender = artistGender;
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getId() { return id; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
    public String getGender() { return gender; }
    public List<Membership> getMemberships() { return memberships; }
}

 class Membership {
    private String id;
    private String artistId;
    private String startDate;
    private String endDate;
    private int rewardPoints;
    private String type;

public Membership() {
    }
    public Membership(String id, String artistId, String startDate, String endDate, int rewardPoints, String type) {
        this.id = id;
        this.artistId = artistId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
        this.type = type;
    }

    public void setArtistId(String artistId) { this.artistId = artistId; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }
    public void setRewardPoints(int rewardPoints) { this.rewardPoints = rewardPoints; }
    public void setType(String type) { this.type = type; }

    public String getId() { return id; }
    public String getArtistId() { return artistId; }
    public String getStartDate() { return startDate; }
    public String getEndDate() { return endDate; }
    public int getRewardPoints() { return rewardPoints; }
    public String getType() { return type; }
}

 class Artwork {
    private String title;
    private String description;
    private String category;
    private double price;
    private Artist artist;
    private Membership membership;

public Artwork() {
        this.artist = null;
        this.membership = null;
    }
    public Artwork(String title, String description, String category, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
        this.artist = null;
        this.membership = null;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public Artist getArtist() { return artist; }
    public Membership getMembership() { return membership; }
}

 class ComputationalRequirements {
public ComputationalRequirements() {
    }
    public static double getArtworkPrice(Artist artist) {
        List<Artwork> artworks = artist.getArtworks();
        List<Double> prices = new ArrayList<>();
        for (Artwork artwork : artworks) {
            prices.add(artwork.getPrice());
        }
        return prices.stream().mapToDouble(Double::doubleValue).sum();
    }

    public static int getRewardPointsForArtist(Artist artist, String startDate, String endDate) {
        Date intervalStart = parseDate(startDate);
        Date intervalEnd = parseDate(endate);
        int totalPoints = 0;
        for (Membership membership : artist.getMemberships()) {
            if (membership != null) {
                Date membershipStart = parseDate(membership.getStartDate());
                Date membershipEnd = parseDate(membership.getEndDate());
                if (membershipStart <= intervalStart && membershipEnd >= intervalEnd) {
                    totalPoints += membership.getRewardPoints();
                }
            }
        }
        return totalPoints;
    }

    public static Map<String, Integer> countArtworkByCategory(Artist artist) {
        Map<String, Integer> counts = new HashMap<>();
        List<Artwork> artworks = artist.getArtworks();
        for (Artwork artwork : artworks) {
            String category = artwork.getCategory();
            counts.put(category, counts.getOrDefault(category, 0) + 1);
        }
        return counts;
    }

    private static Date parseDate(String dateStr) {
        return LocalDate.parse(dateStr);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:15:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample1\src\FJC.java:145: 错误: 找不到符号
    private static Date parseDate(String dateStr) {
                   ^
  符号:   类 Date
  位置: 类 ComputationalRequirements
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample1\src\FJC.java:111: 错误: 找不到符号
        List<Artwork> artworks = artist.getArtworks();
                                       ^
  符号:   方法 getArtworks()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample1\src\FJC.java:120: 错误: 找不到符号
        Date intervalStart = parseDate(startDate);
        ^
  符号:   类 Date
  位置: 类 ComputationalRequirements
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample1\src\FJC.java:121: 错误: 找不到符号
        Date intervalEnd = parseDate(endate);
        ^
  符号:   类 Date
  位置: 类 ComputationalRequirements
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample1\src\FJC.java:121: 错误: 找不到符号
        Date intervalEnd = parseDate(endate);
                                     ^
  符号:   变量 endate
  位置: 类 ComputationalRequirements
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample1\src\FJC.java:125: 错误: 找不到符号
                Date membershipStart = parseDate(membership.getStartDate());
                ^
  符号:   类 Date
  位置: 类 ComputationalRequirements
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample1\src\FJC.java:126: 错误: 找不到符号
                Date membershipEnd = parseDate(membership.getEndDate());
                ^
  符号:   类 Date
  位置: 类 ComputationalRequirements
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample1\src\FJC.java:137: 错误: 找不到符号
        List<Artwork> artworks = artist.getArtworks();
                                       ^
  符号:   方法 getArtworks()
  位置: 类型为Artist的变量 artist
8 个错误
=== END COMPILE LOG ===*/
