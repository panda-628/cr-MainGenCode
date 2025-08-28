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
     * Calculate the total price of an artist’s artworks.
     * @return Total price of all artworks.
     */
    public double calculateTotalArtworksPrice() {
        double totalPrice = 0;
        for (Artwork artwork : artworks) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    /**
     * Count the number of artworks in each category for the artist.
     * @return Number of artworks in each category.
     */
    public int[] countArtworksByCategory() {
        int[] count = new int[3]; // Index 0 - Painting, 1 - Sculpture, 2 - Architecture
        for (Artwork artwork : artworks) {
            switch (artwork.getCategory()) {
                case PAINTING:
                    count[0]++;
                    break;
                case SCULPTURE:
                    count[1]++;
                    break;
                case ARCHITECTURE:
                    count[2]++;
                    break;
            }
        }
        return count;
    }

    /**
     * Get reward points within a specific period.
     * @param startDate Start date of the period.
     * @param endDate End date of the period.
     * @return Reward points within the specified period.
     * @throws IllegalArgumentException if start date is after end date.
     */
    public int getRewardPointsWithinPeriod(Date startDate, Date endDate) {
        if (startDate.after(endDate)) {
            throw new IllegalArgumentException("Start date cannot be after end date");
        }
        if (membership.getStartDate().before(startDate) && membership.getEndDate().after(endDate)) {
            return membership.getRewardPoint();
        }
        return 0;
    }
}

 class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    // Getter and Setter methods for all private properties
}

 class Membership {
    private String ID;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    // Getter and Setter methods for all private properties
}
/*=== COMPILE LOG ===
2025-06-29 03:22:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample4\src\FJC.java:40: 错误: 找不到符号
            totalPrice += artwork.getPrice();
                                 ^
  符号:   方法 getPrice()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample4\src\FJC.java:52: 错误: 找不到符号
            switch (artwork.getCategory()) {
                           ^
  符号:   方法 getCategory()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample4\src\FJC.java:78: 错误: 找不到符号
        if (membership.getStartDate().before(startDate) && membership.getEndDate().after(endDate)) {
                      ^
  符号:   方法 getStartDate()
  位置: 类型为Membership的变量 membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample4\src\FJC.java:78: 错误: 找不到符号
        if (membership.getStartDate().before(startDate) && membership.getEndDate().after(endDate)) {
                                                                     ^
  符号:   方法 getEndDate()
  位置: 类型为Membership的变量 membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample4\src\FJC.java:79: 错误: 找不到符号
            return membership.getRewardPoint();
                             ^
  符号:   方法 getRewardPoint()
  位置: 类型为Membership的变量 membership
5 个错误
=== END COMPILE LOG ===*/
