import java.util.*;
import java.text.*;

 class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private Gender gender;
    private List<Artwork> artworks = new ArrayList<>();
    private Membership membership;

    /**
     * Calculates the total price of an artist's artworks.
     * @return The total price of the artist's artworks.
     */
    public double calculateTotalPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Gets the reward points within a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The reward points within the specified period.
     */
    public int getRewardPointsWithinPeriod(Date startDate, Date endDate) {
        if (membership == null || !isMembershipValid(startDate, endDate)) {
            return 0;
        }
        return membership.getRewardPoint();
    }

    /**
     * Counts the number of artworks by category.
     * @return A map with the count of artworks by category.
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        Map<ArtworkCategory, Integer> countMap = new EnumMap<>(ArtworkCategory.class);
        for (Artwork artwork : artworks) {
            countMap.put(artwork.getCategory(), countMap.getOrDefault(artwork.getCategory(), 0) + 1);
        }
        return countMap;
    }

    /** Additional getters and setters */
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public Gender getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }
    public List<Artwork> getArtworks() { return new ArrayList<>(artworks); }
    public void addArtwork(Artwork artwork) {
        this.artworks.add(artwork);
        artwork.setArtist(this); // Set back-reference
    }
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    private boolean isMembershipValid(Date startDate, Date endDate) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date memberStartDate = dateFormat.parse(dateFormat.format(membership.getStartDate()));
            Date memberEndDate = dateFormat.parse(dateFormat.format(membership.getEndDate()));
            return !memberEndDate.before(startDate) && !memberStartDate.after(endDate);
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
    }
}

 class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    /** Additional getters and setters */
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public ArtworkCategory getCategory() { return category; }
    public void setCategory(ArtworkCategory category) { this.category = category; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public Artist getArtist() { return artist; }
    public void setArtist(Artist artist) { this.artist = artist; } // Set back-reference
}

 enum MembershipType {
    INDIVIDUAL,
    AGENCY,
    AGENCY_AFFILIATE
}

 class Membership {
    private String ID;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    /** Additional getters and setters */
    public String getID() { return ID; }
    public void setID(String ID) { this.ID = ID; }
    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }
    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }
    public int getRewardPoint() { return rewardPoint; }
    public void setRewardPoint(int rewardPoint) { this.rewardPoint = rewardPoint; }
    public MembershipType getType() { return type; }
    public void setType(MembershipType type) { this.type = type; }
}
/*=== COMPILE LOG ===
2025-06-28 21:00:28
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample4\src\FJC.java:10: 错误: 找不到符号
    private Gender gender;
            ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample4\src\FJC.java:39: 错误: 找不到符号
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
               ^
  符号:   类 ArtworkCategory
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample4\src\FJC.java:58: 错误: 找不到符号
    public Gender getGender() { return gender; }
           ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample4\src\FJC.java:59: 错误: 找不到符号
    public void setGender(Gender gender) { this.gender = gender; }
                          ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample4\src\FJC.java:86: 错误: 找不到符号
    private ArtworkCategory category;
            ^
  符号:   类 ArtworkCategory
  位置: 类 Artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample4\src\FJC.java:95: 错误: 找不到符号
    public ArtworkCategory getCategory() { return category; }
           ^
  符号:   类 ArtworkCategory
  位置: 类 Artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample4\src\FJC.java:96: 错误: 找不到符号
    public void setCategory(ArtworkCategory category) { this.category = category; }
                            ^
  符号:   类 ArtworkCategory
  位置: 类 Artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample4\src\FJC.java:40: 错误: 找不到符号
        Map<ArtworkCategory, Integer> countMap = new EnumMap<>(ArtworkCategory.class);
            ^
  符号:   类 ArtworkCategory
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample4\src\FJC.java:40: 错误: 找不到符号
        Map<ArtworkCategory, Integer> countMap = new EnumMap<>(ArtworkCategory.class);
                                                               ^
  符号:   类 ArtworkCategory
  位置: 类 Artist
9 个错误
=== END COMPILE LOG ===*/
