/**
 * The Artist class represents an artist with their personal information and artworks.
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
     * @param artist The artist whose artworks' prices need to be summed.
     * @return The total price of the artist's artworks.
     */
public Artist() {
    }
    public double calculateTotalArtworksPrice(Artist artist) {
        double totalPrice = 0;
        for (Artwork artwork : artist.getArtworks()) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    /**
     * Count the number of artworks in each category for the artist.
     * @param artist The artist whose artworks are to be counted.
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

    /**
     * Get the reward points of the artist within a specific period.
     * @param artist The artist whose reward points are to be obtained.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The reward points of the artist within the specified period.
     * @throws MembershipExpiredException If the artist's membership is expired during the specified period.
     */
    public int getRewardPointsWithinPeriod(Artist artist, String startDate, String endDate) throws MembershipExpiredException {
        if (artist.getMembership().isValidDuringPeriod(startDate, endDate)) {
            return artist.getMembership().getRewardPoints();
        } else {
            throw new MembershipExpiredException("Artist's membership is expired during the specified period");
        }
    }
}

/**
 * The Artwork class represents an artwork with its details.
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
 * The Membership class represents the membership of an artist.
 */
 class Membership {
    private String memberId;
    private String startDate;
    private String endDate;
    private int rewardPoints;

    // Getter and setter methods for all private properties

    /**
     * Check if the membership is valid during a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return True if the membership is valid during the specified period, false otherwise.
     */
public Membership() {
    }
    public boolean isValidDuringPeriod(String startDate, String endDate) {
        return (this.startDate.compareTo(startDate) <= 0 && this.endDate.compareTo(endDate) >= 0);
    }
}

/**
 * Custom exception class for handling membership expired scenario.
 */
 class MembershipExpiredException extends Exception {
public MembershipExpiredException() {
    }
    public MembershipExpiredException(String message) {
        super(message);
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:26:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample9\src\FJC.java:11: 错误: 找不到符号
    private List<Artwork> artworks;
            ^
  符号:   类 List
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample9\src\FJC.java:34: 错误: 找不到符号
    public Map<String, Integer> countArtworksByCategory(Artist artist) {
           ^
  符号:   类 Map
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample9\src\FJC.java:23: 错误: 找不到符号
        for (Artwork artwork : artist.getArtworks()) {
                                     ^
  符号:   方法 getArtworks()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample9\src\FJC.java:24: 错误: 找不到符号
            totalPrice += artwork.getPrice();
                                 ^
  符号:   方法 getPrice()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample9\src\FJC.java:35: 错误: 找不到符号
        Map<String, Integer> categoryCount = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample9\src\FJC.java:35: 错误: 找不到符号
        Map<String, Integer> categoryCount = new HashMap<>();
                                                 ^
  符号:   类 HashMap
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample9\src\FJC.java:36: 错误: 找不到符号
        for (Artwork artwork : artist.getArtworks()) {
                                     ^
  符号:   方法 getArtworks()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample9\src\FJC.java:37: 错误: 找不到符号
            String category = artwork.getCategory();
                                     ^
  符号:   方法 getCategory()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample9\src\FJC.java:52: 错误: 找不到符号
        if (artist.getMembership().isValidDuringPeriod(startDate, endDate)) {
                  ^
  符号:   方法 getMembership()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample9\src\FJC.java:53: 错误: 找不到符号
            return artist.getMembership().getRewardPoints();
                         ^
  符号:   方法 getMembership()
  位置: 类型为Artist的变量 artist
10 个错误
=== END COMPILE LOG ===*/
