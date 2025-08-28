import java.util.ArrayList;
import java.util.List;
import java.util.Date;

 enum GENDER_TYPE {
    MALE("male"), 
    FEMALE("female"), 
    OTHER("other");

    private String value;

    GENDER_TYPE(String value) {
        this.value = value;
    }

    public static String getValue(String gender) {
        if (GENDER_TYPE.contains(gender)) {
            return GENDER_TYPE.find(gender);
        }
        return null;
    }

    public String getValue() {
        return value;
    }

    public static String toString() {
        return value;
    }
}

 class Artist {
    private final String name;
    private final String phone;
    private final String artistId;
    private final String email;
    private final String address;
    private final String gender;
    private List<Artwork> artworks;
    private List<Membership> memberships;

public Artist() {
        this.artists = new ArrayList<>();
        this.memberships = new ArrayList<>();
    }
    public Artist(String name, String phone, String artistId, String email, String address, String gender) {
        this.name = name;
        this.phone = phone;
        this.artistId = artistId;
        this.email = email;
        this.address = address;
        this.gender = GENDER_TYPE.getValue(gender);
        this.artists = new ArrayList<>();
        this.memberships = new ArrayList<>();
    }

    public Artist(String name, String phone, String artistId, String email, String address, String gender, List<Artwork> artists, List<Membership> memberships) {
        this.name = name;
        this.phone = phone;
        this.artistId = artistId;
        this.email = email;
        this.address = address;
        this.gender = GENDER_TYPE.getValue(gender);
        this.artists = artists;
        this.memberships = memberships;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getId() {
        return artistId;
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

    public List<Artwork> getArtists() {
        return artists;
    }

    public List<Membership> getMemberships() {
        return memberships;
    }

    public void setArtists(List<Artwork> artists) {
        this.artists = artists;
    }

    public void setMemberships(List<Membership> memberships) {
        this.memberships = memberships;
    }

    /**
     * Calculate the total price of an artist's artworks.
     * @param artist the artist whose artworks are being queried
     * @return the total price of all the artist's artworks
     */
    public double getTotalPrice() {
        double total = 0;
        for (Artwork artwork : getArtists()) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Get the reward points within a specific period.
     * @param artist the artist whose membership is being queried
     * @param startDate the start date of the period
     * @param endDate the end date of the period
     * @return the total reward points within the period
     */
    public double getRewardPoints(Day<?> startDate, Day<?> endDate) {
        double totalPoints = 0;
        for (Membership membership : getMemberships()) {
            if (isValidDate(startDate, endDate, membership)) {
                totalPoints += membership.getRewardPoints();
            }
        }
        return totalPoints;
    }

    /**
     * Count the number of artworks in each category.
     * @param artist the artist whose artworks are being queried
     * @return a dictionary with category counts
     */
    public Map<String, Integer> getCategoryCounts() {
        Map<String, Integer> counts = new HashMap<>();
        for (Artwork artwork : getArtists()) {
            String category = artwork.getCategory();
            counts.put(category, counts.getOrDefault(category, 0) + 1);
        }
        return counts;
    }

    private boolean isValidDate(Day<?> startDate, Day<?> endDate, Membership membership) {
        return startDate.isGreaterThanOrEqualTo(membership.getStartDate()) &&
               endDate.isLessThanOrEqualTo(membership.getEndDate());
    }
}

 class Membership {
    private final String memberId;
    private final Date startDate;
    private final Date endDate;
    private final double rewardPoints;
    private final Artist artist;

public Membership() {
    }
    public Membership(String memberId, Date startDate, Date endDate, double rewardPoints, Artist artist) {
        this.monthId = memberId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
        this.artist = artist;
    }

    public Membership(String memberId, Date startDate, Date endDate, double rewardPoints, Artist artist) {
        this.monthId = memberId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
        this.artist = artist;
    }

    public String getMonthId() {
        return memberId;
    }

    public Date getStartDate() {
        return startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public double getRewardPoints() {
        return rewardPoints;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }
}

 class Artwork {
    private final String title;
    private final String description;
    private final String category;
    private final double price;
    private final Artist artist;

public Artwork() {
    }
    public Artwork(String title, String description, String category, double price, Artist artist) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
        this.artist = artist;
    }

    public Artwork(String title, String description, String category, double price, Artist artist) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
        this.artist = artist;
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

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:13:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:124: 错误: 找不到符号
    public double getRewardPoints(Day<?> startDate, Day<?> endDate) {
                                  ^
  符号:   类 Day
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:124: 错误: 找不到符号
    public double getRewardPoints(Day<?> startDate, Day<?> endDate) {
                                                    ^
  符号:   类 Day
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:139: 错误: 找不到符号
    public Map<String, Integer> getCategoryCounts() {
           ^
  符号:   类 Map
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:148: 错误: 找不到符号
    private boolean isValidDate(Day<?> startDate, Day<?> endDate, Membership membership) {
                                ^
  符号:   类 Day
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:148: 错误: 找不到符号
    private boolean isValidDate(Day<?> startDate, Day<?> endDate, Membership membership) {
                                                  ^
  符号:   类 Day
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:169: 错误: 已在类 Membership中定义了构造器 Membership(String,Date,Date,double,Artist)
    public Membership(String memberId, Date startDate, Date endDate, double rewardPoints, Artist artist) {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:217: 错误: 已在类 Artwork中定义了构造器 Artwork(String,String,String,double,Artist)
    public Artwork(String title, String description, String category, double price, Artist artist) {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:17: 错误: 找不到符号
        if (GENDER_TYPE.contains(gender)) {
                       ^
  符号:   方法 contains(String)
  位置: 类 GENDER_TYPE
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:18: 错误: 找不到符号
            return GENDER_TYPE.find(gender);
                              ^
  符号:   方法 find(String)
  位置: 类 GENDER_TYPE
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:27: 错误: GENDER_TYPE中的toString()无法覆盖Enum中的toString()
    public static String toString() {
                         ^
  覆盖的方法为 static
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:28: 错误: 无法从静态上下文中引用非静态 变量 value
        return value;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:49: 错误: 找不到符号
        this.artists = new ArrayList<>();
            ^
  符号: 变量 artists
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:60: 错误: 找不到符号
        this.artists = artists;
            ^
  符号: 变量 artists
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:89: 错误: 找不到符号
        return artists;
               ^
  符号:   变量 artists
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:97: 错误: 找不到符号
        this.artists = artists;
            ^
  符号: 变量 artists
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:140: 错误: 找不到符号
        Map<String, Integer> counts = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:140: 错误: 找不到符号
        Map<String, Integer> counts = new HashMap<>();
                                          ^
  符号:   类 HashMap
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:246: 错误: 无法为 final 变量 artist 分配值
        this.artist = artist;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:162: 错误: 找不到符号
        this.monthId = memberId;
            ^
  符号: 变量 monthId
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:170: 错误: 找不到符号
        this.monthId = memberId;
            ^
  符号: 变量 monthId
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:198: 错误: 无法为 final 变量 artist 分配值
        this.artist = artist;
            ^
21 个错误
=== END COMPILE LOG ===*/
