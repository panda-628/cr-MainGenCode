import java.util.Date;
import java.util.List;

enum Gender {
    MALE,
    FEMALE
}

enum ArtworkCategory {
    PAINTING,
    SCULPTURE,
    ARCHITECTURE
}

enum MembershipType {
    INDIVIDUAL,
    AGENCY,
    AGENCY_AFFILIATE
}

class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private Gender gender;
    private List<Artwork> artworks;
    private Membership membership;

    // Getter and setter methods for all private properties

    // Method to calculate the total price of an artist's artworks
    /**
     * Calculate the total price of an artist’s artworks.
     * @return The total price of all the artist's artworks.
     */
    public double calculateTotalArtworkPrice() {
        double totalPrice = 0;
        for (Artwork artwork : artworks) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    // Method to get reward points within a specific period
    /**
     * Get reward points within a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The reward points earned within the specified period.
     */
    public int getRewardPointsWithinPeriod(Date startDate, Date endDate) {
        if (membership.getStartDate().before(startDate) && membership.getEndDate().after(endDate)) {
            return membership.getRewardPoint();
        }
        return 0;
    }

    // Method to count an artist’s artworks by category
    /**
     * Count an artist’s artworks by category.
     * @return A map containing the count of artworks in each category.
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        Map<ArtworkCategory, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artworks) {
            ArtworkCategory category = artwork.getCategory();
            categoryCount.put(category, categoryCount.getOrDefault(category, 0) + 1);
        }
        return categoryCount;
    }
}

class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    // Getter and setter methods for all private properties
}

class Membership {
    private String ID;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    // Getter and setter methods for all private properties
}
/*=== COMPILE LOG ===
2025-06-29 03:22:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample2\src\FJC.java:65: 错误: 找不到符号
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
           ^
  符号:   类 Map
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample2\src\FJC.java:41: 错误: 找不到符号
            totalPrice += artwork.getPrice();
                                 ^
  符号:   方法 getPrice()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample2\src\FJC.java:54: 错误: 找不到符号
        if (membership.getStartDate().before(startDate) && membership.getEndDate().after(endDate)) {
                      ^
  符号:   方法 getStartDate()
  位置: 类型为Membership的变量 membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample2\src\FJC.java:54: 错误: 找不到符号
        if (membership.getStartDate().before(startDate) && membership.getEndDate().after(endDate)) {
                                                                     ^
  符号:   方法 getEndDate()
  位置: 类型为Membership的变量 membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample2\src\FJC.java:55: 错误: 找不到符号
            return membership.getRewardPoint();
                             ^
  符号:   方法 getRewardPoint()
  位置: 类型为Membership的变量 membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample2\src\FJC.java:66: 错误: 找不到符号
        Map<ArtworkCategory, Integer> categoryCount = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample2\src\FJC.java:66: 错误: 找不到符号
        Map<ArtworkCategory, Integer> categoryCount = new HashMap<>();
                                                          ^
  符号:   类 HashMap
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample2\src\FJC.java:68: 错误: 找不到符号
            ArtworkCategory category = artwork.getCategory();
                                              ^
  符号:   方法 getCategory()
  位置: 类型为Artwork的变量 artwork
8 个错误
=== END COMPILE LOG ===*/
