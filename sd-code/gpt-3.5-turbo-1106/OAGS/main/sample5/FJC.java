/**
 * This class represents an Artist in the Online Art Gallery System.
 */
 class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private String gender;
    private List<Artwork> artworks;
    private List<Membership> memberships;

    // Getter and Setter methods for all properties

    /**
     * Calculate the total price of the artist's artworks.
     * @param artist The artist for whom the total price needs to be calculated.
     * @return The total price of the artist's artworks.
     */
public Artist() {
    }
    public double calculateTotalArtworkPrice(Artist artist) {
        double total = 0;
        for (Artwork artwork : artist.getArtworks()) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Get reward points within a specific period for the artist.
     * @param artist The artist for whom reward points are to be retrieved.
     * @param startDate The start date of the time period.
     * @param endDate The end date of the time period.
     * @return The reward points earned by the artist within the specified period.
     * @throws MembershipValidityException If the artist's membership is not valid during the specified interval.
     */
    public int getRewardPointsWithinPeriod(Artist artist, String startDate, String endDate) throws MembershipValidityException {
        int totalRewardPoints = 0;
        for (Membership membership : artist.getMemberships()) {
            if (membership.isValidDuringPeriod(startDate, endDate)) {
                totalRewardPoints += membership.getRewardPoints();
            }
        }
        return totalRewardPoints;
    }

    /**
     * Count the number of artworks of each category for the artist.
     * @param artist The artist for whom the artworks are to be counted.
     * @return A map containing the count of artworks in each category.
     */
    public Map<String, Integer> countArtworksByCategory(Artist artist) {
        Map<String, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artist.getArtworks()) {
            String category = artwork.getCategory();
            categoryCount.put(category, categoryCount.getOrDefault(category, 0) + 1);
        }
        return categoryCount;
    }
}

/**
 * This class represents an Artwork in the Online Art Gallery System.
 */
 class Artwork {
    private String title;
    private String description;
    private String category;
    private double price;

    // Getter and Setter methods for all properties
public Artwork() {
    }
}

/**
 * This class represents a Membership in the Online Art Gallery System.
 */
 class Membership {
    private String id;
    private String startDate;
    private String endDate;
    private int rewardPoints;

    // Getter and Setter methods for all properties

    /**
     * Check if the membership is valid during a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return True if the membership is valid during the specified period, false otherwise.
     */
public Membership() {
    }
    public boolean isValidDuringPeriod(String startDate, String endDate) {
        // Logic to check if the membership is valid during the specified period
    }
}

/**
 * Custom exception class for handling invalid membership validity.
 */
 class MembershipValidityException extends Exception {
public MembershipValidityException() {
    }
    public MembershipValidityException(String message) {
        super(message);
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:26:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample5\src\FJC.java:11: 错误: 找不到符号
    private List<Artwork> artworks;
            ^
  符号:   类 List
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample5\src\FJC.java:12: 错误: 找不到符号
    private List<Membership> memberships;
            ^
  符号:   类 List
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample5\src\FJC.java:52: 错误: 找不到符号
    public Map<String, Integer> countArtworksByCategory(Artist artist) {
           ^
  符号:   类 Map
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample5\src\FJC.java:23: 错误: 找不到符号
        for (Artwork artwork : artist.getArtworks()) {
                                     ^
  符号:   方法 getArtworks()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample5\src\FJC.java:24: 错误: 找不到符号
            total += artwork.getPrice();
                            ^
  符号:   方法 getPrice()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample5\src\FJC.java:39: 错误: 找不到符号
        for (Membership membership : artist.getMemberships()) {
                                           ^
  符号:   方法 getMemberships()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample5\src\FJC.java:41: 错误: 找不到符号
                totalRewardPoints += membership.getRewardPoints();
                                               ^
  符号:   方法 getRewardPoints()
  位置: 类型为Membership的变量 membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample5\src\FJC.java:53: 错误: 找不到符号
        Map<String, Integer> categoryCount = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample5\src\FJC.java:53: 错误: 找不到符号
        Map<String, Integer> categoryCount = new HashMap<>();
                                                 ^
  符号:   类 HashMap
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample5\src\FJC.java:54: 错误: 找不到符号
        for (Artwork artwork : artist.getArtworks()) {
                                     ^
  符号:   方法 getArtworks()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample5\src\FJC.java:55: 错误: 找不到符号
            String category = artwork.getCategory();
                                     ^
  符号:   方法 getCategory()
  位置: 类型为Artwork的变量 artwork
11 个错误
=== END COMPILE LOG ===*/
