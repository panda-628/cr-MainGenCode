import java.util.Date;
import java.util.List;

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
    private List<Artwork> artworks;
    private Membership membership;

    // Getters and Setters for all private fields

    /**
     * Add an artwork to the artist's collection.
     * @param artwork The artwork to be added
     */
    public void addArtwork(Artwork artwork) {
        // Method implementation
    }

    /**
     * Calculate the total price of the artist's artworks.
     * @return The total price of the artist's artworks
     */
    public double calculateTotalArtworkPrice() {
        // Method implementation
    }

    /**
     * Count the number of artworks in each category for the artist.
     * @return A map containing the count of artworks in each category
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        // Method implementation
    }

    /**
     * Get the reward points within a specific period for the artist's membership.
     * @param startDate The start date of the period
     * @param endDate The end date of the period
     * @return The reward points within the specified period
     * @throws InvalidDateException if the specified dates are invalid
     */
    public int getRewardPointsWithinPeriod(Date startDate, Date endDate) throws InvalidDateException {
        // Method implementation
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

    // Getters and Setters for all private fields

}

/**
 * Represents the type of artwork categories.
 */
enum ArtworkCategory {
    PAINTING, SCULPTURE, ARCHITECTURE
}

/**
 * Represents the gender of an artist.
 */
enum Gender {
    MALE, FEMALE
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

    // Getters and Setters for all private fields
}

/**
 * Represents the type of membership.
 */
enum MembershipType {
    INDIVIDUAL, AGENCY, AGENCY_AFFILIATE
}
/*=== COMPILE LOG ===
2025-06-29 03:22:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample10\src\FJC.java:39: 错误: 找不到符号
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
           ^
  符号:   类 Map
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample10\src\FJC.java:50: 错误: 找不到符号
    public int getRewardPointsWithinPeriod(Date startDate, Date endDate) throws InvalidDateException {
                                                                                ^
  符号:   类 InvalidDateException
  位置: 类 Artist
2 个错误
=== END COMPILE LOG ===*/
