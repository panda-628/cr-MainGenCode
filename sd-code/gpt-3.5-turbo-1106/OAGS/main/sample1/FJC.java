import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an individual artist.
 */
 class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private String gender;
    private List<Artwork> artworks;

    // Getter and setter methods for all properties

    /**
     * Calculate the total price of the artist's artworks.
     * @return The total price of the artist's artworks.
     */
public Artist() {
    }
    public double calculateTotalArtworksPrice() {
        double totalPrice = 0.0;
        for (Artwork artwork : artworks) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    /**
     * Count the number of the artist's artworks in each category.
     * @return A map containing the count of artworks in each category.
     */
    public Map<String, Integer> countArtworksByCategory() {
        Map<String, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artworks) {
            String category = artwork.getCategory();
            categoryCount.put(category, categoryCount.getOrDefault(category, 0) + 1);
        }
        return categoryCount;
    }

    /**
     * Get reward points within a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The reward points earned within the specific period.
     */
    public int getRewardPointsWithinPeriod(Date startDate, Date endDate) {
        // Logic to verify membership validity and calculate reward points
        return 0; // Placeholder, actual implementation depends on membership logic
    }
}

/**
 * Represents an artwork in the gallery.
 */
 class Artwork {
    private String title;
    private String description;
    private String category;
    private double price;

    // Getter and setter methods for all properties
public Artwork() {
    }
}

/**
 * Represents a membership for an artist.
 */
 class Membership {
    private String id;
    private Date startDate;
    private Date endDate;
    private int rewardPoints;
    private String type;

    // Getter and setter methods for all properties
public Membership() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:26:51
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample1\src\FJC.java:28: 错误: 找不到符号
            totalPrice += artwork.getPrice();
                                 ^
  符号:   方法 getPrice()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample1\src\FJC.java:40: 错误: 找不到符号
            String category = artwork.getCategory();
                                     ^
  符号:   方法 getCategory()
  位置: 类型为Artwork的变量 artwork
2 个错误
=== END COMPILE LOG ===*/
