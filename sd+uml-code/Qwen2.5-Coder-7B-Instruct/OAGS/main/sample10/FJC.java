import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents an artist with their details and artworks.
 */
 class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private Gender gender;
    private List<Artwork> artworks;
    private Membership membership;

    /**
     * Creates a new artist.
     */
    public Artist() {
        this.artworks = new ArrayList<>();
    }

    /**
     * Gets the artist's name.
     * @return the artist's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the artist's name.
     * @param name the artist's name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the artist's phone number.
     * @return the artist's phone number
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Sets the artist's phone number.
     * @param phoneNumber the artist's phone number
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Gets the artist's ID.
     * @return the artist's ID
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the artist's ID.
     * @param id the artist's ID
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the artist's email.
     * @return the artist's email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the artist's email.
     * @param email the artist's email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the artist's address.
     * @return the artist's address
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the artist's address.
     * @param address the artist's address
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the artist's gender.
     * @return the artist's gender
     */
    public Gender getGender() {
        return gender;
    }

    /**
     * Sets the artist's gender.
     * @param gender the artist's gender
     */
    public void setGender(Gender gender) {
        this.gender = gender;
    }

    /**
     * Gets the artist's artworks.
     * @return the artist's artworks
     */
    public List<Artwork> getArtworks() {
        return artworks;
    }

    /**
     * Adds an artwork to the artist's collection.
     * @param artwork the artwork to add
     */
    public void addArtwork(Artwork artwork) {
        this.artworks.add(artwork);
        artwork.setArtist(this);
    }

    /**
     * Calculates the total price of the artist's artworks.
     * @return the total price of the artist's artworks
     */
    public double calculateTotalPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Counts the artist's artworks by category.
     * @return a map of category counts
     */
    public Map<ArtworkCategory, Long> countArtworksByCategory() {
        return artworks.stream()
                .collect(Collectors.groupingBy(Artwork::getCategory, Collectors.counting()));
    }
}

/**
 * Represents an artwork with its details.
 */
 class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    /**
     * Creates a new artwork.
     */
    public Artwork() {
    }

    /**
     * Gets the artwork's title.
     * @return the artwork's title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the artwork's title.
     * @param title the artwork's title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the artwork's description.
     * @return the artwork's description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the artwork's description.
     * @param description the artwork's description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the artwork's category.
     * @return the artwork's category
     */
    public ArtworkCategory getCategory() {
        return category;
    }

    /**
     * Sets the artwork's category.
     * @param category the artwork's category
     */
    public void setCategory(ArtworkCategory category) {
        this.category = category;
    }

    /**
     * Gets the artwork's price.
     * @return the artwork's price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the artwork's price.
     * @param price the artwork's price
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Gets the artist who created this artwork.
     * @return the artist who created this artwork
     */
    public Artist getArtist() {
        return artist;
    }

    /**
     * Sets the artist who created this artwork.
     * @param artist the artist who created this artwork
     */
    public void setArtist(Artist artist) {
        this.artist = artist;
    }
}

/**
 * Represents a membership with its details.
 */
 class Membership {
    private String ID;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    /**
     * Creates a new membership.
     */
    public Membership() {
    }

    /**
     * Gets the membership's ID.
     * @return the membership's ID
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the membership's ID.
     * @param ID the membership's ID
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Gets the membership's start date.
     * @return the membership's start date
     */
    public Date getStartDate() {
        return startDate;
    }

    /**
     * Sets the membership's start date.
     * @param startDate the membership's start date
     */
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    /**
     * Gets the membership's end date.
     * @return the membership's end date
     */
    public Date getEndDate() {
        return endDate;
    }

    /**
     * Sets the membership's end date.
     * @param endDate the membership's end date
     */
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    /**
     * Gets the membership's reward points.
     * @return the membership's reward points
     */
    public int getRewardPoint() {
        return rewardPoint;
    }

    /**
     * Sets the membership's reward points.
     * @param rewardPoint the membership's reward points
     */
    public void setRewardPoint(int rewardPoint) {
        this.rewardPoint = rewardPoint;
    }

    /**
     * Gets the membership's type.
     * @return the membership's type
     */
    public MembershipType getType() {
        return type;
    }

    /**
     * Sets the membership's type.
     * @param type the membership's type
     */
    public void setType(MembershipType type) {
        this.type = type;
    }

    /**
     * Calculates the reward points within a specific period.
     * @param startDate the start date of the period
     * @param endDate the end date of the period
     * @return the reward points within the period
     */
    public int calculateRewardPoints(Date startDate, Date endDate) {
        if (this.startDate.before(startDate) && this.endDate.after(endDate)) {
            return rewardPoint;
        }
        return 0;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:00:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample10\src\FJC.java:13: 错误: 找不到符号
    private Gender gender;
            ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample10\src\FJC.java:108: 错误: 找不到符号
    public Gender getGender() {
           ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample10\src\FJC.java:116: 错误: 找不到符号
    public void setGender(Gender gender) {
                          ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample10\src\FJC.java:149: 错误: 找不到符号
    public Map<ArtworkCategory, Long> countArtworksByCategory() {
               ^
  符号:   类 ArtworkCategory
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample10\src\FJC.java:260: 错误: 找不到符号
    private MembershipType type;
            ^
  符号:   类 MembershipType
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample10\src\FJC.java:336: 错误: 找不到符号
    public MembershipType getType() {
           ^
  符号:   类 MembershipType
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample10\src\FJC.java:344: 错误: 找不到符号
    public void setType(MembershipType type) {
                        ^
  符号:   类 MembershipType
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample10\src\FJC.java:161: 错误: 找不到符号
    private ArtworkCategory category;
            ^
  符号:   类 ArtworkCategory
  位置: 类 Artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample10\src\FJC.java:207: 错误: 找不到符号
    public ArtworkCategory getCategory() {
           ^
  符号:   类 ArtworkCategory
  位置: 类 Artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample10\src\FJC.java:215: 错误: 找不到符号
    public void setCategory(ArtworkCategory category) {
                            ^
  符号:   类 ArtworkCategory
  位置: 类 Artwork
10 个错误
=== END COMPILE LOG ===*/
