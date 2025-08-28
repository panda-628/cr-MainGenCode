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

    // Getter and Setter methods for all private properties

    /**
     * Calculate the total price of an artist’s artworks
     * @return Total price of the artist's artworks
     */
    public double calculateTotalArtworkPrice() {
        double totalPrice = 0.0;
        for (Artwork artwork : artworks) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    /**
     * Get reward points within a specific period
     * @param startDate Start date of the period
     * @param endDate End date of the period
     * @return Reward points within the specified period
     */
    public int getRewardPointsWithinPeriod(Date startDate, Date endDate) {
        if (membership.getStartDate().before(startDate) && membership.getEndDate().after(endDate)) {
            return membership.getRewardPoint();
        } else {
            return 0;
        }
    }

    /**
     * Count an artist’s artworks by category
     * @return A map containing the count of artworks in each category
     */
    public int countArtworksByCategory(ArtworkCategory category) {
        int count = 0;
        for (Artwork artwork : artworks) {
            if (artwork.getCategory() == category) {
                count++;
            }
        }
        return count;
    }

    // Other helper/accessor/update methods
}

 class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    // Getter and Setter methods for all private properties

    // Other helper/accessor/update methods
}

 class Membership {
    private String ID;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    // Getter and Setter methods for all private properties

    // Other helper/accessor/update methods
}
/*=== COMPILE LOG ===
2025-06-29 03:22:34
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample9\src\FJC.java:40: 错误: 找不到符号
            totalPrice += artwork.getPrice();
                                 ^
  符号:   方法 getPrice()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample9\src\FJC.java:52: 错误: 找不到符号
        if (membership.getStartDate().before(startDate) && membership.getEndDate().after(endDate)) {
                      ^
  符号:   方法 getStartDate()
  位置: 类型为Membership的变量 membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample9\src\FJC.java:52: 错误: 找不到符号
        if (membership.getStartDate().before(startDate) && membership.getEndDate().after(endDate)) {
                                                                     ^
  符号:   方法 getEndDate()
  位置: 类型为Membership的变量 membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample9\src\FJC.java:53: 错误: 找不到符号
            return membership.getRewardPoint();
                             ^
  符号:   方法 getRewardPoint()
  位置: 类型为Membership的变量 membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample9\src\FJC.java:66: 错误: 找不到符号
            if (artwork.getCategory() == category) {
                       ^
  符号:   方法 getCategory()
  位置: 类型为Artwork的变量 artwork
5 个错误
=== END COMPILE LOG ===*/
