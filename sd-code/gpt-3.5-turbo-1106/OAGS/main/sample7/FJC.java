import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents an artist in the art gallery system.
 */
 class Artist {
    private String name;
    private String phoneNumber;
    private int id;
    private String email;
    private String address;
    private String gender;
    private List<Artwork> artworks;
    private List<Membership> memberships;

    // Getter and setter methods for all private properties

    /**
     * Calculate the total price of an artist’s artworks.
     * @param artist The artist whose artworks' prices need to be summed.
     * @return The total price of the artist's artworks.
     */
public Artist() {
    }
    public double calculateTotalArtworksPrice(Artist artist) {
        double totalPrice = 0.0;
        for (Artwork artwork : artist.getArtworks()) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    /**
     * Get reward points within a specific period.
     * @param artist The artist for whom reward points need to be retrieved.
     * @param startDate The start date of the time period.
     * @param endDate The end date of the time period.
     * @return The reward points earned by the artist within the specified period.
     * @throws MembershipValidityException if the artist's membership is not valid during the specified interval.
     */
    public int getRewardPointsInPeriod(Artist artist, Date startDate, Date endDate) throws MembershipValidityException {
        for (Membership membership : artist.getMemberships()) {
            if (membership.isValidDuringPeriod(startDate, endDate)) {
                return membership.getRewardPoints();
            }
        }
        throw new MembershipValidityException("Artist's membership is not valid during the specified interval");
    }

    /**
     * Count an artist’s artworks by category.
     * @param artist The artist whose artworks need to be counted.
     * @return A list containing the count of artworks in each category (painting, sculpture, architecture).
     */
    public List<Integer> countArtworksByCategory(Artist artist) {
        int paintingCount = 0;
        int sculptureCount = 0;
        int architectureCount = 0;
        for (Artwork artwork : artist.getArtworks()) {
            if (artwork.getCategory().equals("painting")) {
                paintingCount++;
            } else if (artwork.getCategory().equals("sculpture")) {
                sculptureCount++;
            } else if (artwork.getCategory().equals("architecture")) {
                architectureCount++;
            }
        }
        List<Integer> counts = new ArrayList<>();
        counts.add(paintingCount);
        counts.add(sculptureCount);
        counts.add(architectureCount);
        return counts;
    }
}

/**
 * Represents an artwork in the art gallery system.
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
 * Represents a membership in the art gallery system.
 */
 class Membership {
    private int id;
    private Date startDate;
    private Date endDate;
    private int rewardPoints;
    private String type;

    // Getter and setter methods for all private properties

    /**
     * Check if the membership is valid during a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return True if the membership is valid during the specified period, false otherwise.
     */
public Membership() {
    }
    public boolean isValidDuringPeriod(Date startDate, Date endDate) {
        return (startDate.after(this.startDate) || startDate.equals(this.startDate)) &&
                (endDate.before(this.endDate) || endDate.equals(this.endDate));
    }
}

/**
 * Represents an exception for membership validity.
 */
 class MembershipValidityException extends Exception {
public MembershipValidityException() {
    }
    public MembershipValidityException(String message) {
        super(message);
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:26:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample7\src\FJC.java:27: 错误: 找不到符号
        for (Artwork artwork : artist.getArtworks()) {
                                     ^
  符号:   方法 getArtworks()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample7\src\FJC.java:28: 错误: 找不到符号
            totalPrice += artwork.getPrice();
                                 ^
  符号:   方法 getPrice()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample7\src\FJC.java:42: 错误: 找不到符号
        for (Membership membership : artist.getMemberships()) {
                                           ^
  符号:   方法 getMemberships()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample7\src\FJC.java:44: 错误: 找不到符号
                return membership.getRewardPoints();
                                 ^
  符号:   方法 getRewardPoints()
  位置: 类型为Membership的变量 membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample7\src\FJC.java:59: 错误: 找不到符号
        for (Artwork artwork : artist.getArtworks()) {
                                     ^
  符号:   方法 getArtworks()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample7\src\FJC.java:60: 错误: 找不到符号
            if (artwork.getCategory().equals("painting")) {
                       ^
  符号:   方法 getCategory()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample7\src\FJC.java:62: 错误: 找不到符号
            } else if (artwork.getCategory().equals("sculpture")) {
                              ^
  符号:   方法 getCategory()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OAGS_sample7\src\FJC.java:64: 错误: 找不到符号
            } else if (artwork.getCategory().equals("architecture")) {
                              ^
  符号:   方法 getCategory()
  位置: 类型为Artwork的变量 artwork
8 个错误
=== END COMPILE LOG ===*/
