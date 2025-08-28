import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an artist in the online art gallery.
 */
class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private String gender;
    private Membership membership;
    private List<Artwork> artworks;

public Artist() {
        this.artworks = new ArrayList<>();
    }
    public Artist(String name, String phoneNumber, String id, String email, String address, String gender) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artworks = new ArrayList<>();
    }

    // Getters and setters omitted for brevity

    /**
     * Calculate the total price of the artist's artworks.
     * @return Total price of all artworks.
     */
    public double calculateTotalArtworkPrice() {
        double total = 0.0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Get reward points within a specific period.
     * @param startDate Start date of the period (inclusive).
     * @param endDate End date of the period (inclusive).
     * @return Reward points if the membership is valid during this period; otherwise, 0.
     */
    public int getRewardPoints(Date startDate, Date endDate) {
        if (membership.isValid(startDate, endDate)) {
            return membership.getRewardPoints();
        }
        return 0;
    }

    /**
     * Count the number of artworks by category.
     * @return A map where keys are categories and values are counts of artworks in each category.
     */
    public Map<String, Integer> countArtworksByCategory() {
        Map<String, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artworks) {
            String category = artwork.getCategory();
            categoryCount.put(category, categoryCount.getOrDefault(category, 0) + 1);
        }
        return categoryCount;
    }

    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
    }

    // Getters and setters for the properties
}

/**
 * Represents an artwork in the online art gallery.
 */
class Artwork {
    private String title;
    private String description;
    private String category; // e.g., painting, sculpture, architecture
    private double price;

public Artwork() {
    }
    public Artwork(String title, String description, String category, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
    }

    // Getters and setters omitted for brevity
}

/**
 * Represents a membership for an artist in the online art gallery.
 */
class Membership {
    private String id;
    private Date startDate;
    private Date endDate;
    private int rewardPoints;

public Membership() {
    }
    public Membership(String id, Date startDate, Date endDate, int rewardPoints) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
    }

    /**
     * Check if the membership is valid during a specified period.
     * @param start Start date of the period to check.
     * @param end End date of the period to check.
     * @return True if membership is valid during the period; otherwise, false.
     */
    public boolean isValid(Date start, Date end) {
        return (startDate.compareTo(end) <= 0 && endDate.compareTo(start) >= 0);
    }

    public int getRewardPoints() {
        return rewardPoints;
    }

    // Getters and setters omitted for brevity
}
/*=== COMPILE LOG ===
2025-06-30 08:17:30
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\OAGS_sample9\src\FJC.java:39: 错误: 找不到符号
            total += artwork.getPrice();
                            ^
  符号:   方法 getPrice()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\OAGS_sample9\src\FJC.java:64: 错误: 找不到符号
            String category = artwork.getCategory();
                                     ^
  符号:   方法 getCategory()
  位置: 类型为Artwork的变量 artwork
2 个错误
=== END COMPILE LOG ===*/
