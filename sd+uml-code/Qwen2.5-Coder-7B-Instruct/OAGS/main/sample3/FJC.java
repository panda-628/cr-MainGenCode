import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Represents an artist with their personal and professional information.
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
     * Adds an artwork to the artist's list of artworks.
     * @param artwork The artwork to add.
     */
    public void addArtwork(Artwork artwork) {
        artwork.setArtist(this);
        artworks.add(artwork);
    }

    /**
     * Calculates the total price of all the artist's artworks.
     * @return The total price of the artworks.
     */
    public double getTotalArtworkPrice() {
        double total = 0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Gets the reward points within a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The reward points within the period.
     * @throws IllegalArgumentException If the period is invalid or the artist has no valid membership.
     */
    public int getRewardPointsWithinPeriod(String startDate, String endDate) {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date startDateObj = formatter.parse(startDate);
            Date endDateObj = formatter.parse(endDate);
            if (membership != null && !membership.getStartDate().after(endDateObj) && !membership.getEndDate().before(startDateObj)) {
                return membership.getRewardPoint();
            } else {
                throw new IllegalArgumentException("Invalid period or no valid membership");
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid date format", e);
        }
    }

    /**
     * Counts the artist's artworks by category.
     * @return A map with categories as keys and counts as values.
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        Map<ArtworkCategory, Integer> countMap = new EnumMap<>(ArtworkCategory.class);
        for (Artwork artwork : artworks) {
            countMap.put(artwork.getCategory(), countMap.getOrDefault(artwork.getCategory(), 0) + 1);
        }
        return countMap;
    }
}

/**
 * Represents an artwork with details such as title, description, category, and price.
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
     * Gets the artist who created the artwork.
     * @return The artist.
     */
    public Artist getArtist() {
        return artist;
    }

    /**
     * Sets the artist who created the artwork.
     * @param artist The artist.
     */
    public void setArtist(Artist artist) {
        this.artist = artist;
    }
}

/**
 * Represents a membership with details such as type, start date, end date, and reward points.
 */
class Membership {
    private String ID;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    /**
     * Gets the membership ID.
     * @return The membership ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the membership ID.
     * @param ID The membership ID.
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
}

/**
 * Represents an enumeration of artwork categories.
 */
enum ArtworkCategory {
    PAINTING,
    SCULPTURE,
    ARCHITECTURE
}

/**
 * Represents an enumeration of membership types.
 */
enum MembershipType {
    INDIVIDUAL,
    AGENCY,
    AGENCY_AFFILIATE
}
/*=== COMPILE LOG ===
2025-06-28 21:00:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample3\src\FJC.java:14: 错误: 找不到符号
    private Gender gender;
            ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample3\src\FJC.java:102: 错误: 找不到符号
    public Gender getGender() {
           ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample3\src\FJC.java:110: 错误: 找不到符号
    public void setGender(Gender gender) {
                          ^
  符号:   类 Gender
  位置: 类 Artist
3 个错误
=== END COMPILE LOG ===*/
