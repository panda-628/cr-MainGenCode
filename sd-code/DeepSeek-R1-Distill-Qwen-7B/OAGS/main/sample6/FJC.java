package online_art_galeria_system;

import java.util.ArrayList;
import java.util.List;
import java.util.date.Date;
import java.util.time.LocalDateTime;

 class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private String gender;
    private List<Membership> memberships;
    private List<Artwork> artworks;

public Artist() {
        this.memberships = new ArrayList<>();
    }
    public Artist(String name, String phoneNumber, String id, String email, String address, String gender) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.memberships = new ArrayList<>();
        this artworks = new ArrayList<>();
    }

    public Artist addMembership(Membership membership) {
        memberships.add(membership);
        return this;
    }

    public Artist addArtwork(Artwork artwork) {
        artworks.add(artwork);
        return this;
    }

    /**
     * Calculate the total price of an artist’s artworks.
     * @param artist The artist to calculate the total price for.
     * @return The sum of all artwork prices.
     */
    public double getTotalArtworkPrice() {
        double total = 0.0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Get reward points within a specific period.
     * @param artist The artist to query.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The sum of reward points for valid memberships during the period.
     */
    public int getRewardPointsInRange(Artist artist, Date startDate, Date endDate) {
        int totalPoints = 0;
        for (Membership membership : artist.memberships) {
            if (isMembershipActive(membership, startDate, endDate)) {
                totalPoints += membership.getRewardPoints();
            }
        }
        return totalPoints;
    }

    /**
     * Count an artist’s artworks by category.
     * @param artist The artist to query.
     * @return A map with category counts.
     */
    public java.util.Map<String, Integer> getArtworkCategoryCount() {
        java.util.Map<String, Integer> counts = new java.util.HashMap<>();
        for (Artwork artwork : artworks) {
            String category = artwork.getCategory();
            counts.put(category, counts.getOrDefault(category, 0) + 1);
        }
        return counts;
    }

    private boolean isMembershipActive(Membership membership, Date startDate, Date endDate) {
        if (membership.getStartDate() == null || membership.getEndDate() == null) {
            return false;
        }
        return startDate >= membership.getStartDate() && endDate <= membership.getEndDate();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    // ... (Repeat similar getters/setters for all fields)
}

package online_art_galeria_system;

 class Membership {
    private String id;
    private Date startDate;
    private Date endDate;
    private int rewardPoints;

public Membership() {
    }
    public Membership(String id, Date startDate, Date endDate, int rewardPoints) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
    }

    public Membership(String id, Date startDate, Date endDate, int rewardPoints) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public Date getStartDate() {
        return startDate;
    }
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public int getRewardPoints() {
        return rewardPoints;
    }
    public void setRewardPoints(int rewardPoints) {
        this.rewardPoints = rewardPoints;
    }

    // Getters and Setters
    public String toString() {
        return String.format("Membership ID: %s, Start Date: %s, End Date: %s, Reward Points: %d", id, startDate, endDate, rewardPoints);
    }
}

package online_art_galeria_system;

 class Artwork {
    private String title;
    private String description;
    private String category;
    private double price;

public Artwork() {
    }
    public Artwork(String title, String description, String category, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
    }

    public Artwork(String title, String description, String category, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    // Getters and Setters
    public String toString() {
        return String.format("Artwork: %s, Description: %s, Category: %s, Price: %.2f", title, description, category, price);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:13:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample6\src\FJC.java:26: 错误: 不是语句
        this artworks = new ArrayList<>();
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample6\src\FJC.java:26: 错误: 需要';'
        this artworks = new ArrayList<>();
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample6\src\FJC.java:101: 错误: 需要 class、interface、enum 或 record
package online_art_galeria_system;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample6\src\FJC.java:157: 错误: 需要 class、interface、enum 或 record
package online_art_galeria_system;
^
4 个错误
=== END COMPILE LOG ===*/
