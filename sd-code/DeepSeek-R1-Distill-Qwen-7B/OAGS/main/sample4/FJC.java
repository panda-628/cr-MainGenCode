import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

 class Artist {
    private String name;
    private String phone;
    private int id;
    private String email;
    private String address;
    private String gender;

public Artist() {
    }
    public Artist(String name, String phone, int id, String email, String address, String gender) {
        this.name = name;
        this.phone = phone;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public List<ArtistMembership> getMemberships() {
        return members;
    }

    public void addMembership(Membership membership) {
        ArtistMembership am = new ArtistMembership(this, membership);
        members.add(am);
    }

    public List<Artwork> getArtworks() {
        return artworks;
    }

    public void addArtwork(Artwork artwork) {
        ArtworkArtwork aa = new ArtworkArtwork(this, artwork);
        artworks.add(aa);
    }

    public int getTotalArtworkPrice() {
        int total = 0;
        for (Artwork artwork : getArtworks()) {
            total += artwork.getPrice();
        }
        return total;
    }

    public int getRewardsInPeriod(Artist artist, String startDate, String endDate) {
        int total = 0;
        for (Membership membership : getMemberships()) {
            if (isMembershipValid(startDate, endDate, membership)) {
                total += membership.getRewardPoints();
            }
        }
        return total;
    }

    private boolean isMembershipValid(String periodStart, String periodEnd, Membership membership) {
        try {
            Date pStartDate = Date.parse(periodStart);
            Date pEndDate = Date.parse(periodEnd);
            Date mStartDate = Date.parse(membership.getStartDate());
            Date mEndDate = Date.parse(membership.getEndDate());
            return mStartDate <= pStartDate && mEndDate >= pEndDate;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public Map<String, Integer> getArtworkCountByCategory() {
        Map<String, Integer> counts = new HashMap<>();
        for (Artwork artwork : getArtworks()) {
            String category = artwork.getCategory();
            counts.put(category, counts.getOrDefault(category, 0) + 1);
        }
        return counts;
    }
}

 class Membership {
    private int id;
    private String startDate;
    private String endDate;
    private int rewardPoints;

public Membership() {
    }
    public Membership(int id, String startDate, String endDate, int rewardPoints) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }
    public int getRewardPoints() { return rewardPoints; }
    public void setRewardPoints(int rewardPoints) { this.rewardPoints = rewardPoints; }
}

 class Artwork {
    private String title;
    private String description;
    private String category;
    private int price;

public Artwork() {
    }
    public Artwork(String title, String description, String category, int price) {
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
    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }
}

 class ArtistMembership {
    private Artist artist;
    private Membership membership;

public ArtistMembership() {
    }
    public ArtistMembership(Artist artist, Membership membership) {
        this.artist = artist;
        this.membership = membership;
    }

    public Artist artist() { return artist; }
    public void artistSet(Artist artist) { this.artist = artist; }

    public Membership membership() { return membership; }
    public void membershipSet(Membership membership) { this.membership = membership; }

    public void remove() {
        artist.getMemberships().remove(this);
        membership.getArtists().remove(this);
    }
}

 class ArtistArtwork {
    private Artist artist;
    private Artwork artwork;

public ArtistArtwork() {
    }
    public ArtistArtwork(Artist artist, Artwork artwork) {
        this.artist = artist;
        this.artwork = artwork;
    }

    public Artist artist() { return artist; }
    public void artistSet(Artist artist) { this.artist = artist; }

    public Artwork artwork() { return artwork; }
    public void artworkSet(Artwork artwork) { this.artwork = artwork; }

    public void remove() {
        artist.getArtworks().remove(this);
        artwork.getArtists().remove(this);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:14:32
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample4\src\FJC.java:37: 错误: 找不到符号
        return members;
               ^
  符号:   变量 members
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample4\src\FJC.java:42: 错误: 找不到符号
        members.add(am);
        ^
  符号:   变量 members
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample4\src\FJC.java:46: 错误: 找不到符号
        return artworks;
               ^
  符号:   变量 artworks
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample4\src\FJC.java:50: 错误: 找不到符号
        ArtworkArtwork aa = new ArtworkArtwork(this, artwork);
        ^
  符号:   类 ArtworkArtwork
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample4\src\FJC.java:50: 错误: 找不到符号
        ArtworkArtwork aa = new ArtworkArtwork(this, artwork);
                                ^
  符号:   类 ArtworkArtwork
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample4\src\FJC.java:51: 错误: 找不到符号
        artworks.add(aa);
        ^
  符号:   变量 artworks
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample4\src\FJC.java:64: 错误: 不兼容的类型: ArtistMembership无法转换为Membership
        for (Membership membership : getMemberships()) {
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample4\src\FJC.java:74: 错误: 不兼容的类型: long无法转换为Date
            Date pStartDate = Date.parse(periodStart);
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample4\src\FJC.java:75: 错误: 不兼容的类型: long无法转换为Date
            Date pEndDate = Date.parse(periodEnd);
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample4\src\FJC.java:76: 错误: 不兼容的类型: long无法转换为Date
            Date mStartDate = Date.parse(membership.getStartDate());
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample4\src\FJC.java:77: 错误: 不兼容的类型: long无法转换为Date
            Date mEndDate = Date.parse(membership.getEndDate());
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample4\src\FJC.java:78: 错误: 二元运算符 '<=' 的操作数类型错误
            return mStartDate <= pStartDate && mEndDate >= pEndDate;
                              ^
  第一个类型:  Date
  第二个类型: Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample4\src\FJC.java:78: 错误: 二元运算符 '>=' 的操作数类型错误
            return mStartDate <= pStartDate && mEndDate >= pEndDate;
                                                        ^
  第一个类型:  Date
  第二个类型: Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample4\src\FJC.java:85: 错误: 找不到符号
        Map<String, Integer> counts = new HashMap<>();
                                          ^
  符号:   类 HashMap
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample4\src\FJC.java:157: 错误: 找不到符号
        membership.getArtists().remove(this);
                  ^
  符号:   方法 getArtists()
  位置: 类型为Membership的变量 membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample4\src\FJC.java:178: 错误: 找不到符号
        artwork.getArtists().remove(this);
               ^
  符号:   方法 getArtists()
  位置: 类型为Artwork的变量 artwork
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample4\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
16 个错误
=== END COMPILE LOG ===*/
