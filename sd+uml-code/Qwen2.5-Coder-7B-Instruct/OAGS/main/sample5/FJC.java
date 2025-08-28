import java.util.*;

/**
 * Represents an artist in the online art gallery system.
 */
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
     * Gets the name of the artist.
     * @return The name of the artist.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the artist.
     * @param name The name of the artist.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the phone number of the artist.
     * @return The phone number of the artist.
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Sets the phone number of the artist.
     * @param phoneNumber The phone number of the artist.
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Gets the ID of the artist.
     * @return The ID of the artist.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the artist.
     * @param id The ID of the artist.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the email of the artist.
     * @return The email of the artist.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email of the artist.
     * @param email The email of the artist.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the address of the artist.
     * @return The address of the artist.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the artist.
     * @param address The address of the artist.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the gender of the artist.
     * @return The gender of the artist.
     */
    public Gender getGender() {
        return gender;
    }

    /**
     * Sets the gender of the artist.
     * @param gender The gender of the artist.
     */
    public void setGender(Gender gender) {
        this.gender = gender;
    }

    /**
     * Gets the list of artworks by the artist.
     * @return The list of artworks by the artist.
     */
    public List<Artwork> getArtworks() {
        return artworks;
    }

    /**
     * Adds an artwork to the artist's list of artworks.
     * @param artwork The artwork to add.
     */
    public void addArtwork(Artwork artwork) {
        this.artworks.add(artwork);
        artwork.setArtist(this); // Maintain bidirectional relationship
    }

    /**
     * Calculates the total price of all artworks by the artist.
     * @return The total price of all artworks by the artist.
     */
    public double calculateTotalPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Counts the number of artworks by the artist in each category.
     * @return A map where keys are artwork categories and values are counts.
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        Map<ArtworkCategory, Integer> countMap = new EnumMap<>(ArtworkCategory.class);
        for (ArtworkCategory category : ArtworkCategory.values()) {
            countMap.put(category, 0);
        }
        for (Artwork artwork : artworks) {
            countMap.put(artwork.getCategory(), countMap.get(artwork.getCategory()) + 1);
        }
        return countMap;
    }

    /**
     * Gets the membership of the artist.
     * @return The membership of the artist.
     */
    public Membership getMembership() {
        return membership;
    }

    /**
     * Sets the membership of the artist.
     * @param membership The membership of the artist.
     */
    public void setMembership(Membership membership) {
        this.membership = membership;
    }
}

/**
 * Represents an artwork in the online art gallery system.
 */
 class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    /**
     * Gets the title of the artwork.
     * @return The title of the artwork.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the artwork.
     * @param title The title of the artwork.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the description of the artwork.
     * @return The description of the artwork.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the artwork.
     * @param description The description of the artwork.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the category of the artwork.
     * @return The category of the artwork.
     */
    public ArtworkCategory getCategory() {
        return category;
    }

    /**
     * Sets the category of the artwork.
     * @param category The category of the artwork.
     */
    public void setCategory(ArtworkCategory category) {
        this.category = category;
    }

    /**
     * Gets the price of the artwork.
     * @return The price of the artwork.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the price of the artwork.
     * @param price The price of the artwork.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Gets the artist who created the artwork.
     * @return The artist who created the artwork.
     */
    public Artist getArtist() {
        return artist;
    }

    /**
     * Sets the artist who created the artwork.
     * @param artist The artist who created the artwork.
     */
    public void setArtist(Artist artist) {
        this.artist = artist;
    }
}

/**
 * Represents a membership in the online art gallery system.
 */
 class Membership {
    private String ID;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    /**
     * Gets the ID of the membership.
     * @return The ID of the membership.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the ID of the membership.
     * @param ID The ID of the membership.
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Gets the start date of the membership.
     * @return The start date of the membership.
     */
    public Date getStartDate() {
        return startDate;
    }

    /**
     * Sets the start date of the membership.
     * @param startDate The start date of the membership.
     */
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    /**
     * Gets the end date of the membership.
     * @return The end date of the membership.
     */
    public Date getEndDate() {
        return endDate;
    }

    /**
     * Sets the end date of the membership.
     * @param endDate The end date of the membership.
     */
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    /**
     * Gets the reward points of the membership.
     * @return The reward points of the membership.
     */
    public int getRewardPoint() {
        return rewardPoint;
    }

    /**
     * Sets the reward points of the membership.
     * @param rewardPoint The reward points of the membership.
     */
    public void setRewardPoint(int rewardPoint) {
        this.rewardPoint = rewardPoint;
    }

    /**
     * Gets the type of the membership.
     * @return The type of the membership.
     */
    public MembershipType getType() {
        return type;
    }

    /**
     * Sets the type of the membership.
     * @param type The type of the membership.
     */
    public void setType(MembershipType type) {
        this.type = type;
    }

    /**
     * Checks if the membership is valid within the specified period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return true if the membership is valid within the period, false otherwise.
     */
    public boolean isValidWithinPeriod(Date startDate, Date endDate) {
        return this.startDate.before(endDate) && this.endDate.after(startDate);
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:00:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:12: 错误: 找不到符号
    private Gender gender;
            ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:100: 错误: 找不到符号
    public Gender getGender() {
           ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:108: 错误: 找不到符号
    public void setGender(Gender gender) {
                          ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:141: 错误: 找不到符号
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
               ^
  符号:   类 ArtworkCategory
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:268: 错误: 找不到符号
    private MembershipType type;
            ^
  符号:   类 MembershipType
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:338: 错误: 找不到符号
    public MembershipType getType() {
           ^
  符号:   类 MembershipType
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:346: 错误: 找不到符号
    public void setType(MembershipType type) {
                        ^
  符号:   类 MembershipType
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:175: 错误: 找不到符号
    private ArtworkCategory category;
            ^
  符号:   类 ArtworkCategory
  位置: 类 Artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:215: 错误: 找不到符号
    public ArtworkCategory getCategory() {
           ^
  符号:   类 ArtworkCategory
  位置: 类 Artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:223: 错误: 找不到符号
    public void setCategory(ArtworkCategory category) {
                            ^
  符号:   类 ArtworkCategory
  位置: 类 Artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:142: 错误: 找不到符号
        Map<ArtworkCategory, Integer> countMap = new EnumMap<>(ArtworkCategory.class);
            ^
  符号:   类 ArtworkCategory
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:142: 错误: 找不到符号
        Map<ArtworkCategory, Integer> countMap = new EnumMap<>(ArtworkCategory.class);
                                                               ^
  符号:   类 ArtworkCategory
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:143: 错误: 找不到符号
        for (ArtworkCategory category : ArtworkCategory.values()) {
                                        ^
  符号:   变量 ArtworkCategory
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:143: 错误: 找不到符号
        for (ArtworkCategory category : ArtworkCategory.values()) {
             ^
  符号:   类 ArtworkCategory
  位置: 类 Artist
14 个错误
=== END COMPILE LOG ===*/
