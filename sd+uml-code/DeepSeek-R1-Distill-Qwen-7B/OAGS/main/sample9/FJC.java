import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

 enum Gender {
    MALE,
    FEMALE
}

 enum ArtworkCategory {
    PAINTING,
    SCULPTURE,
    ARCHITECTURE
}

 class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private Gender gender;
    private List<Artwork> artworks;
    private Membership membership;

    public Artist(String name, String phoneNumber, String id, String email, String address, Gender gender, Membership membership) {
        setName(name);
        setPhoneNumber(phn);
        setId(id);
        setEmail(email);
        setAddress(address);
        setGender(gender);
        setMembership(membership);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String getPhone() {
        return phoneNumber;
    }

    @Override
    public void setPhone(String phone) {
        this.phon = phone;
    }

    @Override
    public String getAddress() {
        return address;
    }

    @Override
    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public void setId(String id) {
        this.id = id;
    }

    @Override
    public Gender getGender() {
        return gender;
    }

    @Override
    public void setGender(Gender gender) {
        this.gender = gender;
    }

    @Override
    public List<Artwork> getArtworks() {
        return artworks;
    }

    @Override
    public void addArtwork(Artwork artwork) {
        artworks.add((Artwork) artwork);
    }

    @Override
    public double getPrice() {
        double total = 0.0;
        for (Artwork artwork : getArtworks()) {
            total += artwork.getPrice();
        }
        return total;
    }

    @Override
    public int getPaintingCount() {
        int count = 0;
        for (Artwork artwork : getArtworks()) {
            if (artwork.getCategory() == ArtworkCategory.PAINTING) {
                count++;
            }
        }
        return count;
    }

    @Override
    public int getSculptureCount() {
        int count = 0;
        for (Artwork artwork : getArtworks()) {
            if (artwork.getCategory() == ArtworkCategory.SCALPTURE) {
                count++;
            }
        }
        return count;
    }

    @Override
    public int getArchitectureCount() {
        int count = 0;
        for (Artwork artwork : getArtworks()) {
            if (artwork.getCategory() == ArtworkCategory.Architecture) {
                count++;
            }
        }
        return count;
    }

    @Override
    public int calculateTotalPrice() {
        double total = 0.0;
        for (Artwork artwork : getArtworks()) {
            total += artwork.getPrice();
        }
        return (int) total;
    }

    @Override
    public boolean isOwnMembership(MembershipType type) {
        return membership != null && membership.getType() == type;
    }

    @Override
    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    @Override
    public Membership getMembership() {
        return membership;
    }
}

 class Membership {
    private String id;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    public Membership(String id, Date startDate, Date endDate, int rewardPoint, MembershipType type) {
        setId(id);
        setStartDate(startDate);
        setEndDate(endDate);
        setRewardPoint(rewardPoint);
        setType(type);
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public void setId(String id) {
        this.id = id;
    }

    @Override
    public Date getStartDate() {
        return startDate;
    }

    @Override
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    @Override
    public Date getEndDate() {
        return endDate;
    }

    @Override
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    @Override
    public int getRewardPoint() {
        return rewardPoint;
    }

    @Override
    public void setRewardPoint(int rewardPoint) {
        this.rewardPoint = rewardPoint;
    }

    @Override
    public MembershipType getType() {
        return type;
    }

    @Override
    public void setType(MembershipType type) {
        this.type = type;
    }
}

 class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    public Artwork(String title, String description, ArtworkCategory category, double price, Artist artist) {
        setTitle(title);
        setDescription(description);
        setCategory(category);
        setPrice(price);
        setArtist(artist);
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public ArtworkCategory getCategory() {
        return category;
    }

    @Override
    public void setCategory(ArtworkCategory category) {
        this.category = category;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public Artist getArtist() {
        return artist;
    }

    @Override
    public void setArtist(Artist artist) {
        this.artist = artist;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:01:12
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:161: 错误: 找不到符号
    public boolean isOwnMembership(MembershipType type) {
                                   ^
  符号:   类 MembershipType
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:181: 错误: 找不到符号
    private MembershipType type;
            ^
  符号:   类 MembershipType
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:183: 错误: 找不到符号
    public Membership(String id, Date startDate, Date endDate, int rewardPoint, MembershipType type) {
                                                                                ^
  符号:   类 MembershipType
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:232: 错误: 找不到符号
    public MembershipType getType() {
           ^
  符号:   类 MembershipType
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:237: 错误: 找不到符号
    public void setType(MembershipType type) {
                        ^
  符号:   类 MembershipType
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:31: 错误: 找不到符号
        setPhoneNumber(phn);
                       ^
  符号:   变量 phn
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:39: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:44: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:49: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:54: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:56: 错误: 找不到符号
        this.phon = phone;
            ^
  符号: 变量 phon
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:59: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:64: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:69: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:74: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:79: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:84: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:89: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:94: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:99: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:104: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:109: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:118: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:129: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:133: 错误: 找不到符号
            if (artwork.getCategory() == ArtworkCategory.SCALPTURE) {
                                                        ^
  符号:   变量 SCALPTURE
  位置: 类 ArtworkCategory
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:140: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:144: 错误: 找不到符号
            if (artwork.getCategory() == ArtworkCategory.Architecture) {
                                                        ^
  符号:   变量 Architecture
  位置: 类 ArtworkCategory
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:151: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:160: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:165: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:170: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:257: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:262: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:267: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:272: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:277: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:282: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:287: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:292: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:297: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:302: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:191: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:196: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:201: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:206: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:211: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:216: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:221: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:226: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:231: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample9\src\FJC.java:236: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
51 个错误
=== END COMPILE LOG ===*/
