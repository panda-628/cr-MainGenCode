import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

 class Artist {
    private String name;
    private String phone;
    private String id;
    private String email;
    private String address;
    private String gender;
    private List<Artwork> artworks = new ArrayList<>();
    private List<Membership> memberships = new ArrayList<>();
    private Map<String, Integer> categoryCounts = new HashMap<>();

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

    public Artist(String name, String phone, String id, String email, String address, String gender, List<Membership> memberships) {
        this.name = name;
        this.phone = phone;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.memberships = memberships;
    }

    public void addMembership(Membership membership) {
        memberships.add(membership);
    }

    public void removeMembership(Membership membership) {
        memberships.remove(membership);
    }

    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
        String category = artwork.getCategory();
        categoryCounts.put(category, categoryCounts.getOrDefault(category, 0) + 1);
    }

    public void removeArtwork(Artwork artwork) {
        artworks.remove(artwork);
        String category = artwork.getCategory();
        categoryCounts.put(category, categoryCounts.getOrDefault(category, 0) - 1);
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

    public List<Membership> getMemberships() {
        return memberships;
    }

    public List<Artwork> getArtworks() {
        return artworks;
    }

    public Map<String, Integer> getCategoryCounts() {
        return new HashMap<>(categoryCounts);
    }

    public int getTotalArtworkPrice() {
        int total = 0;
        for (Artwork artwork : getArtworks()) {
            total += artwork.getPrice();
        }
        return total;
    }

    public int getRewardPointsForPeriod(Artist artist, String startDate, String endDate) {
        int totalPoints = 0;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date periodStart = sdf.parse(startDate);
        Date periodEnd = sdf.parse(endDate);

        for (Membership mem : artist.getMemberships()) {
            Date memStartDate = mem.getStartDate();
            Date memEndDate = mem.getEndDate();
            if (memStartDate <= periodEnd && memEndDate >= periodStart) {
                totalPoints += mem.getRewardPoints();
            }
        }
        return totalPoints;
    }

    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
        String category = artwork.getCategory();
        categoryCounts.put(category, categoryCounts.getOrDefault(category, 0) + 1);
    }

    public void removeArtwork(Artwork artwork) {
        artworks.remove(artwork);
        String category = artwork.getCategory();
        categoryCounts.put(category, categoryCounts.getOrDefault(category, 0) - 1);
    }
}

 class Membership {
    private final String id;
    private final Date startDate;
    private final Date endDate;
    private final int rewardPoints;
    private Artist artist;

public Membership() {
    }
    public Membership(String id, Date startDate, Date endDate, int rewardPoints, Artist artist) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
        this.artist = artist;
    }

    public String getId() {
        return id;
    }

    public Date getStartDate() {
        return startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public int getRewardPoints() {
        return rewardPoints;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setStartDate(String startDate) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        this.startDate = sdf.parse(startDate);
    }

    public void setEndDate(String endDate) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        this.endDate = sdf.parse(endDate);
    }

    public void setRewardPoints(int rewardPoints) {
        this.rewardPoints = rewardPoints;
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

    public void addToArtist(Artist artist) {
        artist.addArtwork(this);
    }

    public void removeFromArtist(Artist artist) {
        artist.removeArtwork(this);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:13:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample5\src\FJC.java:118: 错误: 已在类 Artist中定义了方法 addArtwork(Artwork)
    public void addArtwork(Artwork artwork) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample5\src\FJC.java:124: 错误: 已在类 Artist中定义了方法 removeArtwork(Artwork)
    public void removeArtwork(Artwork artwork) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample5\src\FJC.java:111: 错误: 二元运算符 '<=' 的操作数类型错误
            if (memStartDate <= periodEnd && memEndDate >= periodStart) {
                             ^
  第一个类型:  Date
  第二个类型: Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample5\src\FJC.java:111: 错误: 二元运算符 '>=' 的操作数类型错误
            if (memStartDate <= periodEnd && memEndDate >= periodStart) {
                                                        ^
  第一个类型:  Date
  第二个类型: Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample5\src\FJC.java:168: 错误: 无法为 final 变量 startDate 分配值
        this.startDate = sdf.parse(startDate);
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample5\src\FJC.java:173: 错误: 无法为 final 变量 endDate 分配值
        this.endDate = sdf.parse(endDate);
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample5\src\FJC.java:177: 错误: 无法为 final 变量 rewardPoints 分配值
        this.rewardPoints = rewardPoints;
            ^
7 个错误
=== END COMPILE LOG ===*/
