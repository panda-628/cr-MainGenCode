import java.util.*;

 class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private Gender gender;
    private List<Artwork> artworks;
    private Membership membership;

    public Artist(String name, String phoneNumber, String id, String email, String address, Gender gender, List<Artwork> artworks, Membership membership) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artworks = artworks;
        this.membership = membership;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phoneNumber; }
    public void setPhone(String phone) { this.phoneNumber = phone; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }
    public List<Artwork> getArtworks() { return artworks; }
    public void addArtwork(Artwork artwork) { this.artworks.add(artwork); }
    public void setMembership(Membership membership) { this.membership = membership; }
    public Membership getMembership() { return membership; }
}

 class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    public Artwork(String title, String description, ArtworkCategory category, double price, Artist artist) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
        this.artist = artist;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public ArtworkCategory getCategory() { return category; }
    public void setCategory(ArtworkCategory category) { this.category = category; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public Artist getArtist() { return artist; }
}

 class Membership {
    private String id;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    public Membership(String id, Date startDate, Date endDate, int rewardPoint, MembershipType type) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoint = rewardPoint;
        this.type = type;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }
    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }
    public int getRewardPoint() { return rewardPoint; }
    public void setRewardPoint(int rewardPoint) { this.rewardPoint = rewardPoint; }
    public MembershipType getType() { return type; }
    public void setType(MembershipType type) { this.type = type; }
}

 class MembershipType {
    public static final int INDIVIDUAL = 1;
    public static final int AGENCY = 2;
    public static final int AFFILIATE = 3;
}

 class ArtworkCategory {
    public static final String PAINTING = "PAINTING";
    public static final String SCULPTURE = "SCULPTURE";
    public static final String ARCHITECTURE = "ARCHITECTURE";
}

 class RewardPoints {
    public static Map<ArtworkCategory, Integer> getArtworkCategoryCounts(Artist artist) {
        Map<ArtworkCategory, Integer> counts = new HashMap<>();
        for (Artwork artwork : artist.getArtworks()) {
            ArtworkCategory category = artwork.getCategory();
            if (counts.containsKey(category)) {
                counts.put(category, counts.get(category) + 1);
            } else {
                counts.put(category, 1);
            }
        }
        return counts;
    }

    public static double getArtworkPriceSum(Artist artist) {
        double sum = 0.0;
        for (Artwork artwork : artist.getArtworks()) {
            sum += artwork.getPrice();
        }
        return sum;
    }

    public static int getRewardPoints(Artist artist, Date startDate, Date endDate) {
        Membership membership = artist.getMembership();
        if (membership == null) {
            return 0;
        }
        if (!isValidPeriod(membership, startDate, endDate)) {
            return 0;
        }
        return membership.getRewardPoint();
    }

    private static boolean isValidPeriod(Membership membership, Date startDate, Date endDate) {
        return (membership.getStartDate() <= endDate) && (membership.getEndDate() >= startDate);
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:01:05
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample1\src\FJC.java:9: 错误: 找不到符号
    private Gender gender;
            ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample1\src\FJC.java:13: 错误: 找不到符号
    public Artist(String name, String phoneNumber, String id, String email, String address, Gender gender, List<Artwork> artworks, Membership membership) {
                                                                                            ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample1\src\FJC.java:33: 错误: 找不到符号
    public void setGender(Gender gender) { this.gender = gender; }
                          ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample1\src\FJC.java:139: 错误: 二元运算符 '<=' 的操作数类型错误
        return (membership.getStartDate() <= endDate) && (membership.getEndDate() >= startDate);
                                          ^
  第一个类型:  Date
  第二个类型: Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample1\src\FJC.java:139: 错误: 二元运算符 '>=' 的操作数类型错误
        return (membership.getStartDate() <= endDate) && (membership.getEndDate() >= startDate);
                                                                                  ^
  第一个类型:  Date
  第二个类型: Date
5 个错误
=== END COMPILE LOG ===*/
