import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Enum representing the gender of an artist.
 */
enum Gender {
    MALE,
    FEMALE
}

/**
 * Class representing an artist in the art gallery system.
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

    public Artist(String name, String phoneNumber, String id, String email, String address, Gender gender) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artworks = new ArrayList<>();
    }

    // Getter and Setter methods...
    
    // Add artwork and maintain relationship
    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
        artwork.setArtist(this); // Maintain back-reference
    }

    /**
     * Calculate the total price of all artworks owned by the artist.
     * @return The total price of artworks.
     */
    public double calculateTotalPrice() {
        double total = 0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Count the number of artworks by category.
     * @return A map with the counts of artworks in each category.
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        Map<ArtworkCategory, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artworks) {
            categoryCount.put(artwork.getCategory(), categoryCount.getOrDefault(artwork.getCategory(), 0) + 1);
        }
        return categoryCount;
    }

    // Getters and Setters...
}

/**
 * Enum representing the categories of artworks.
 */
enum ArtworkCategory {
    PAINTING,
    SCULPTURE,
    ARCHITECTURE
}

/**
 * Class representing an artwork in the art gallery system.
 */
class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    public Artwork(String title, String description, ArtworkCategory category, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
    }

    // Getter and Setter methods...

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public Artist getArtist() {
        return artist;
    }
}

/**
 * Enum representing the types of memberships.
 */
enum MembershipType {
    INDIVIDUAL,
    AGENCY,
    AGENCY_AFFILIATE
}

/**
 * Class representing a membership for an artist in the art gallery system.
 */
class Membership {
    private String ID;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    // Getter and Setter methods...

    /**
     * Get reward points if the membership is valid during the specified period.
     * @param start The start date of the period.
     * @param end The end date of the period.
     * @return The reward points if the membership is valid, otherwise 0.
     */
    public int getRewardPoints(Date start, Date end) {
        if ((startDate.compareTo(start) <= 0 && endDate.compareTo(end) >= 0)) {
            return rewardPoint;
        }
        return 0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 12:19:50
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\OAGS_sample6\src\FJC.java:53: 错误: 找不到符号
            total += artwork.getPrice();
                            ^
  符号:   方法 getPrice()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\OAGS_sample6\src\FJC.java:65: 错误: 找不到符号
            categoryCount.put(artwork.getCategory(), categoryCount.getOrDefault(artwork.getCategory(), 0) + 1);
                                                                                       ^
  符号:   方法 getCategory()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\OAGS_sample6\src\FJC.java:65: 错误: 找不到符号
            categoryCount.put(artwork.getCategory(), categoryCount.getOrDefault(artwork.getCategory(), 0) + 1);
                                     ^
  符号:   方法 getCategory()
  位置: 类型为Artwork的变量 artwork
3 个错误
=== END COMPILE LOG ===*/
