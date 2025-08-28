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
     * @param artist The artist whose artworks' prices need to be summed
     * @return The total price of all the artist's artworks
     */
    public double calculateTotalArtworksPrice(Artist artist) {
        double totalPrice = 0.0;
        for (Artwork artwork : artist.getArtworks()) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    /**
     * Get reward points within a specific period for the artist's membership
     * @param artist The artist whose membership reward points are to be checked
     * @param startDate The start date of the time period
     * @param endDate The end date of the time period
     * @return The reward points during the specific period
     */
    public int getRewardPointsInPeriod(Artist artist, Date startDate, Date endDate) {
        if (artist.getMembership().getStartDate().before(startDate) && artist.getMembership().getEndDate().after(endDate)) {
            return artist.getMembership().getRewardPoint();
        } else {
            return 0;
        }
    }

    /**
     * Count an artist’s artworks by category
     * @param artist The artist whose artworks are to be counted
     * @return The count of artworks in each category (painting, sculpture, architecture)
     */
    public int[] countArtworksByCategory(Artist artist) {
        int[] counts = new int[3]; // Index 0: Painting, Index 1: Sculpture, Index 2: Architecture
        for (Artwork artwork : artist.getArtworks()) {
            switch (artwork.getCategory()) {
                case PAINTING:
                    counts[0]++;
                    break;
                case SCULPTURE:
                    counts[1]++;
                    break;
                case ARCHITECTURE:
                    counts[2]++;
                    break;
            }
        }
        return counts;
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
2025-06-29 03:22:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample3\src\FJC.java:40: 错误: 找不到符号
        for (Artwork artwork : artist.getArtworks()) {
                                     ^
  符号:   方法 getArtworks()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample3\src\FJC.java:41: 错误: 找不到符号
            totalPrice += artwork.getPrice();
                                 ^
  符号:   方法 getPrice()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample3\src\FJC.java:54: 错误: 找不到符号
        if (artist.getMembership().getStartDate().before(startDate) && artist.getMembership().getEndDate().after(endDate)) {
                  ^
  符号:   方法 getMembership()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample3\src\FJC.java:54: 错误: 找不到符号
        if (artist.getMembership().getStartDate().before(startDate) && artist.getMembership().getEndDate().after(endDate)) {
                                                                             ^
  符号:   方法 getMembership()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample3\src\FJC.java:55: 错误: 找不到符号
            return artist.getMembership().getRewardPoint();
                         ^
  符号:   方法 getMembership()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample3\src\FJC.java:68: 错误: 找不到符号
        for (Artwork artwork : artist.getArtworks()) {
                                     ^
  符号:   方法 getArtworks()
  位置: 类型为Artist的变量 artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample3\src\FJC.java:69: 错误: 找不到符号
            switch (artwork.getCategory()) {
                           ^
  符号:   方法 getCategory()
  位置: 类型为Artwork的变量 artwork
7 个错误
=== END COMPILE LOG ===*/
