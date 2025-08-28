import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

enum Gender {
    MALE, FEMALE
}

enum ArtworkCategory {
    PAINTING, SCULPTURE, ARCHITECTURE
}

enum MembershipType {
    INDIVIDUAL, AGENCY, AGENCY_AFFILIATE
}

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
     * Get the name of the artist.
     * @return The name of the artist.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the artist.
     * @param name The name of the artist.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the phone number of the artist.
     * @return The phone number of the artist.
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Set the phone number of the artist.
     * @param phoneNumber The phone number of the artist.
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Get the ID of the artist.
     * @return The ID of the artist.
     */
    public String getId() {
        return id;
    }

    /**
     * Set the ID of the artist.
     * @param id The ID of the artist.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Get the email of the artist.
     * @return The email of the artist.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the email of the artist.
     * @param email The email of the artist.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Get the address of the artist.
     * @return The address of the artist.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Set the address of the artist.
     * @param address The address of the artist.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Get the gender of the artist.
     * @return The gender of the artist.
     */
    public Gender getGender() {
        return gender;
    }

    /**
     * Set the gender of the artist.
     * @param gender The gender of the artist.
     */
    public void setGender(Gender gender) {
        this.gender = gender;
    }

    /**
     * Get the list of artworks of the artist.
     * @return The list of artworks of the artist.
     */
    public List<Artwork> getArtworks() {
        return artworks;
    }

    /**
     * Add an artwork to the artist's list of artworks.
     * @param artwork The artwork to be added.
     */
    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
        artwork.setArtist(this);
    }

    /**
     * Calculate the total price of the artist's artworks.
     * @return The total price of the artist's artworks.
     */
    public double calculateTotalPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }
}

class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    /**
     * Get the title of the artwork.
     * @return The title of the artwork.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Set the title of the artwork.
     * @param title The title of the artwork.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Get the description of the artwork.
     * @return The description of the artwork.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Set the description of the artwork.
     * @param description The description of the artwork.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Get the category of the artwork.
     * @return The category of the artwork.
     */
    public ArtworkCategory getCategory() {
        return category;
    }

    /**
     * Set the category of the artwork.
     * @param category The category of the artwork.
     */
    public void setCategory(ArtworkCategory category) {
        this.category = category;
    }

    /**
     * Get the price of the artwork.
     * @return The price of the artwork.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Set the price of the artwork.
     * @param price The price of the artwork.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Get the artist who created the artwork.
     * @return The artist who created the artwork.
     */
    public Artist getArtist() {
        return artist;
    }

    /**
     * Set the artist who created the artwork.
     * @param artist The artist who created the artwork.
     */
    public void setArtist(Artist artist) {
        this.artist = artist;
    }
}

class Membership {
    private String ID;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    /**
     * Get the ID of the membership.
     * @return The ID of the membership.
     */
    public String getID() {
        return ID;
    }

    /**
     * Set the ID of the membership.
     * @param ID The ID of the membership.
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Get the start date of the membership.
     * @return The start date of the membership.
     */
    public Date getStartDate() {
        return startDate;
    }

    /**
     * Set the start date of the membership.
     * @param startDate The start date of the membership.
     */
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    /**
     * Get the end date of the membership.
     * @return The end date of the membership.
     */
    public Date getEndDate() {
        return endDate;
    }

    /**
     * Set the end date of the membership.
     * @param endDate The end date of the membership.
     */
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    /**
     * Get the reward points of the membership.
     * @return The reward points of the membership.
     */
    public int getRewardPoint() {
        return rewardPoint;
    }

    /**
     * Set the reward points of the membership.
     * @param rewardPoint The reward points of the membership.
     */
    public void setRewardPoint(int rewardPoint) {
        this.rewardPoint = rewardPoint;
    }

    /**
     * Get the type of the membership.
     * @return The type of the membership.
     */
    public MembershipType getType() {
        return type;
    }

    /**
     * Set the type of the membership.
     * @param type The type of the membership.
     */
    public void setType(MembershipType type) {
        this.type = type;
    }
}

class ArtGallerySystem {
    public static int getRewardPointsWithinPeriod(Artist artist, Date startDate, Date endDate) {
        if (artist.getMembership() == null || artist.getMembership().getStartDate().after(endDate) || artist.getMembership().getEndDate().before(startDate)) {
            return 0;
        }
        return artist.getMembership().getRewardPoint();
    }

    public static Map<ArtworkCategory, Integer> countArtworksByCategory(Artist artist) {
        Map<ArtworkCategory, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artist.getArtworks()) {
            categoryCount.put(artwork.getCategory(), categoryCount.getOrDefault(artwork.getCategory(), 0) + 1);
        }
        return categoryCount;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:00:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample7\src\FJC.java:329: 错误: 找不到符号
        if (artist.getMembership() == null || artist.getMembership().getStartDate().after(endDate) || artist.getMembership().getEndDate().before(startDate)) {
                  ^
  符号:   方法 getMembership()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample7\src\FJC.java:329: 错误: 找不到符号
        if (artist.getMembership() == null || artist.getMembership().getStartDate().after(endDate) || artist.getMembership().getEndDate().before(startDate)) {
                                                    ^
  符号:   方法 getMembership()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample7\src\FJC.java:329: 错误: 找不到符号
        if (artist.getMembership() == null || artist.getMembership().getStartDate().after(endDate) || artist.getMembership().getEndDate().before(startDate)) {
                                                                                                            ^
  符号:   方法 getMembership()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample7\src\FJC.java:332: 错误: 找不到符号
        return artist.getMembership().getRewardPoint();
                     ^
  符号:   方法 getMembership()
  位置: 类型为Artist的变量 artist
4 个错误
=== END COMPILE LOG ===*/
