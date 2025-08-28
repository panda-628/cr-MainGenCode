/**
 * Represents an Artist in the Online Art Gallery System.
 */
 class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private String gender;
    private List<Artwork> artworks;
    private Membership membership;

    // Getter and Setter methods for all the private properties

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
     * Get reward points within a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The reward points within the specified period.
     */
    public int getRewardPointsWithinPeriod(String startDate, String endDate) {
        if (membership.isValidDuringPeriod(startDate, endDate)) {
            return membership.getRewardPoints();
        } else {
            return 0;
        }
    }

    /**
     * Count the artist's artworks by category.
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
}

/**
 * Represents a Membership in the Online Art Gallery System.
 */
 class Membership {
    private String id;
    private String startDate;
    private String endDate;
    private int rewardPoints;

    // Getter and Setter methods for all the private properties

    /**
     * Check if the membership is valid during a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return True if the membership is valid during the period, false otherwise.
     */
public Membership() {
    }
    public boolean isValidDuringPeriod(String startDate, String endDate) {
        // Logic to check if the membership is valid during the specified period
    }
}

/**
 * Represents an Artwork in the Online Art Gallery System.
 */
 class Artwork {
    private String title;
    private String description;
    private String category;
    private double price;

    // Getter and Setter methods for all the private properties
public Artwork() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:26:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample6\src\FJC.java:11: 错误: 找不到符号
    private List<Artwork> artworks;
            ^
  符号:   类 List
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample6\src\FJC.java:46: 错误: 找不到符号
    public Map<String, Integer> countArtworksByCategory() {
           ^
  符号:   类 Map
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample6\src\FJC.java:23: 错误: 找不到符号
            totalPrice += artwork.getPrice();
                                 ^
  符号:   方法 getPrice()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample6\src\FJC.java:36: 错误: 找不到符号
            return membership.getRewardPoints();
                             ^
  符号:   方法 getRewardPoints()
  位置: 类型为Membership的变量 membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample6\src\FJC.java:47: 错误: 找不到符号
        Map<String, Integer> categoryCount = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample6\src\FJC.java:47: 错误: 找不到符号
        Map<String, Integer> categoryCount = new HashMap<>();
                                                 ^
  符号:   类 HashMap
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample6\src\FJC.java:49: 错误: 找不到符号
            String category = artwork.getCategory();
                                     ^
  符号:   方法 getCategory()
  位置: 类型为Artwork的变量 artwork
7 个错误
=== END COMPILE LOG ===*/
