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

    // Getters and Setters
    // ...

    /**
     * Calculate the total price of an artist’s artworks.
     * @return Total price of the artist's artworks.
     */
    public double calculateTotalArtworkPrice() {
        double total = 0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Get reward points within a specific period.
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
     * Count an artist’s artworks by category.
     * @return Number of artworks in each category (painting, sculpture, architecture)
     */
    public int[] countArtworksByCategory() {
        int[] count = new int[3]; // 0: painting, 1: sculpture, 2: architecture
        for (Artwork artwork : artworks) {
            if (artwork.getCategory() == ArtworkCategory.PAINTING) {
                count[0]++;
            } else if (artwork.getCategory() == ArtworkCategory.SCULPTURE) {
                count[1]++;
            } else if (artwork.getCategory() == ArtworkCategory.ARCHITECTURE) {
                count[2]++;
            }
        }
        return count;
    }
}

class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    // Getters and Setters
    // ...

    // Constructor
    public Artwork(String title, String description, ArtworkCategory category, double price, Artist artist) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
        this.artist = artist;
    }
}

class Membership {
    private String ID;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    // Getters and Setters
    // ...

    // Constructor
    public Membership(String ID, Date startDate, Date endDate, int rewardPoint, MembershipType type) {
        this.ID = ID;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoint = rewardPoint;
        this.type = type;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:22:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample7\src\FJC.java:41: 错误: 找不到符号
            total += artwork.getPrice();
                            ^
  符号:   方法 getPrice()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample7\src\FJC.java:53: 错误: 找不到符号
        if (membership.getStartDate().before(startDate) && membership.getEndDate().after(endDate)) {
                      ^
  符号:   方法 getStartDate()
  位置: 类型为Membership的变量 membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample7\src\FJC.java:53: 错误: 找不到符号
        if (membership.getStartDate().before(startDate) && membership.getEndDate().after(endDate)) {
                                                                     ^
  符号:   方法 getEndDate()
  位置: 类型为Membership的变量 membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample7\src\FJC.java:54: 错误: 找不到符号
            return membership.getRewardPoint();
                             ^
  符号:   方法 getRewardPoint()
  位置: 类型为Membership的变量 membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample7\src\FJC.java:67: 错误: 找不到符号
            if (artwork.getCategory() == ArtworkCategory.PAINTING) {
                       ^
  符号:   方法 getCategory()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample7\src\FJC.java:69: 错误: 找不到符号
            } else if (artwork.getCategory() == ArtworkCategory.SCULPTURE) {
                              ^
  符号:   方法 getCategory()
  位置: 类型为Artwork的变量 artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OAGS_sample7\src\FJC.java:71: 错误: 找不到符号
            } else if (artwork.getCategory() == ArtworkCategory.ARCHITECTURE) {
                              ^
  符号:   方法 getCategory()
  位置: 类型为Artwork的变量 artwork
7 个错误
=== END COMPILE LOG ===*/
