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
    private Membership membership;

    // Getter and setter methods for all private properties

    /**
     * Calculate the total price of the artist's artworks.
     * @param artist The artist whose artworks' total price needs to be calculated.
     * @return The total price of the artist's artworks.
     */
public Artist() {
    }
    public double calculateTotalPrice(Artist artist) {
        double totalPrice = 0.0;
        for (Artwork artwork : artist.getArtworks()) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    /**
     * Get reward points within a specific period for the artist.
     * @param artist The artist for whom reward points need to be retrieved.
     * @param startDate The start date of the time period.
     * @param endDate The end date of the time period.
     * @return The reward points earned by the artist within the specific time period.
     * @throws InvalidDateException If the date format is invalid.
     */
    public int getRewardPointsWithinPeriod(Artist artist, String startDate, String endDate) throws InvalidDateException {
        // Logic to validate membership and calculate reward points
    }

    /**
     * Count the number of artworks in each category for the artist.
     * @param artist The artist for whom artworks need to be counted by category.
     * @return A map containing the count of artworks in each category (painting, sculpture, architecture).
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
 * Represents an artwork in the gallery.
 */
 class Artwork {
    private String title;
    private String description;
    private String category;
    private double price;

    // Getter and setter methods for all private properties
public Artwork() {
    }
}

/**
 * Represents the membership of an artist.
 */
 class Membership {
    private String id;
    private String startDate;
    private String endDate;
    private int rewardPoints;

    // Getter and setter methods for all private properties
public Membership() {
    }
}

/**
 * Exception to handle invalid date format.
 */
 class InvalidDateException extends Exception {
public InvalidDateException() {
    }
    public InvalidDateException(String message) {
        super(message);
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:26:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample2\src\FJC.java:11: 错误: 找不到符号
    private List<Artwork> artworks;
            ^
  符号:   类 List
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample2\src\FJC.java:46: 错误: 找不到符号
    public Map<String, Integer> countArtworksByCategory(Artist artist) {
           ^
  符号:   类 Map
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample2\src\FJC.java:23: 错误: 找不到符号
        for (Artwork artwork : artist.getArtworks()) {
                                     ^
  符号:   方法 getArtworks()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample2\src\FJC.java:24: 错误: 找不到符号
            totalPrice += artwork.getPrice();
                                 ^
  符号:   方法 getPrice()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample2\src\FJC.java:47: 错误: 找不到符号
        Map<String, Integer> categoryCount = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample2\src\FJC.java:47: 错误: 找不到符号
        Map<String, Integer> categoryCount = new HashMap<>();
                                                 ^
  符号:   类 HashMap
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample2\src\FJC.java:48: 错误: 找不到符号
        for (Artwork artwork : artist.getArtworks()) {
                                     ^
  符号:   方法 getArtworks()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample2\src\FJC.java:49: 错误: 找不到符号
            String category = artwork.getCategory();
                                     ^
  符号:   方法 getCategory()
  位置: 类型为Artwork的变量 artwork
8 个错误
=== END COMPILE LOG ===*/
