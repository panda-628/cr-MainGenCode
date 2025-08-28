import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents an artist with their personal information and artworks.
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
     * Gets the artist's name.
     * @return The artist's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the artist's name.
     * @param name The artist's name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the artist's phone number.
     * @return The artist's phone number.
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Sets the artist's phone number.
     * @param phoneNumber The artist's phone number.
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Gets the artist's ID.
     * @return The artist's ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the artist's ID.
     * @param id The artist's ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the artist's email.
     * @return The artist's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the artist's email.
     * @param email The artist's email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the artist's address.
     * @return The artist's address.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the artist's address.
     * @param address The artist's address.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the artist's gender.
     * @return The artist's gender.
     */
    public Gender getGender() {
        return gender;
    }

    /**
     * Sets the artist's gender.
     * @param gender The artist's gender.
     */
    public void setGender(Gender gender) {
        this.gender = gender;
    }

    /**
     * Gets the artist's artworks.
     * @return The artist's artworks.
     */
    public List<Artwork> getArtworks() {
        return artworks;
    }

    /**
     * Adds an artwork to the artist's collection.
     * @param artwork The artwork to add.
     */
    public void addArtwork(Artwork artwork) {
        artwork.setArtist(this);
        artworks.add(artwork);
    }

    /**
     * Calculates the total price of the artist's artworks.
     * @return The total price of the artist's artworks.
     */
    public double calculateTotalPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }
}

/**
 * Represents an artwork with its title, description, category, and price.
 */
 class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    /**
     * Gets the artwork's title.
     * @return The artwork's title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the artwork's title.
     * @param title The artwork's title.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the artwork's description.
     * @return The artwork's description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the artwork's description.
     * @param description The artwork's description.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the artwork's category.
     * @return The artwork's category.
     */
    public ArtworkCategory getCategory() {
        return category;
    }

    /**
     * Sets the artwork's category.
     * @param category The artwork's category.
     */
    public void setCategory(ArtworkCategory category) {
        this.category = category;
    }

    /**
     * Gets the artwork's price.
     * @return The artwork's price.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the artwork's price.
     * @param price The artwork's price.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Gets the artwork's artist.
     * @return The artwork's artist.
     */
    public Artist getArtist() {
        return artist;
    }

    /**
     * Sets the artwork's artist.
     * @param artist The artwork's artist.
     */
    public void setArtist(Artist artist) {
        this.artist = artist;
    }
}

/**
 * Represents a membership with a type, start date, end date, and reward points.
 */
 class Membership {
    private String ID;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    /**
     * Gets the membership's ID.
     * @return The membership's ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the membership's ID.
     * @param ID The membership's ID.
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Gets the membership's start date.
     * @return The membership's start date.
     */
    public Date getStartDate() {
        return startDate;
    }

    /**
     * Sets the membership's start date.
     * @param startDate The membership's start date.
     */
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    /**
     * Gets the membership's end date.
     * @return The membership's end date.
     */
    public Date getEndDate() {
        return endDate;
    }

    /**
     * Sets the membership's end date.
     * @param endDate The membership's end date.
     */
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    /**
     * Gets the membership's reward points.
     * @return The membership's reward points.
     */
    public int getRewardPoint() {
        return rewardPoint;
    }

    /**
     * Sets the membership's reward points.
     * @param rewardPoint The membership's reward points.
     */
    public void setRewardPoint(int rewardPoint) {
        this.rewardPoint = rewardPoint;
    }

    /**
     * Gets the membership's type.
     * @return The membership's type.
     */
    public MembershipType getType() {
        return type;
    }

    /**
     * Sets the membership's type.
     * @param type The membership's type.
     */
    public void setType(MembershipType type) {
        this.type = type;
    }

    /**
     * Checks if the membership is valid within a given period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return True if the membership is valid within the period, false otherwise.
     */
    public boolean isValidWithinPeriod(Date startDate, Date endDate) {
        return this.startDate.before(endDate) && this.endDate.after(startDate);
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:00:30
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample2\src\FJC.java:16: 错误: 找不到符号
    private Gender gender;
            ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample2\src\FJC.java:104: 错误: 找不到符号
    public Gender getGender() {
           ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample2\src\FJC.java:112: 错误: 找不到符号
    public void setGender(Gender gender) {
                          ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample2\src\FJC.java:241: 错误: 找不到符号
    private MembershipType type;
            ^
  符号:   类 MembershipType
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample2\src\FJC.java:311: 错误: 找不到符号
    public MembershipType getType() {
           ^
  符号:   类 MembershipType
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample2\src\FJC.java:319: 错误: 找不到符号
    public void setType(MembershipType type) {
                        ^
  符号:   类 MembershipType
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample2\src\FJC.java:148: 错误: 找不到符号
    private ArtworkCategory category;
            ^
  符号:   类 ArtworkCategory
  位置: 类 Artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample2\src\FJC.java:188: 错误: 找不到符号
    public ArtworkCategory getCategory() {
           ^
  符号:   类 ArtworkCategory
  位置: 类 Artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample2\src\FJC.java:196: 错误: 找不到符号
    public void setCategory(ArtworkCategory category) {
                            ^
  符号:   类 ArtworkCategory
  位置: 类 Artwork
9 个错误
=== END COMPILE LOG ===*/
