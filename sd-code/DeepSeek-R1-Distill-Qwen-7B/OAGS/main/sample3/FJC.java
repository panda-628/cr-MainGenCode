package art gallery system;

import java.util.*;

/**
 * Represents an artist in the gallery system.
 */
 class Artist {
    private String name;
    private String phone;
    private int id;
    private String email;
    private String address;
    private String gender;
    private List<Artwork> artworks;
    private List<Membership> memberships;

    /**
     * Constructs an Artist with name, phone, id, email, address, gender, and no artworks or memberships.
     */
public Artist() {
        this.artworks = new ArrayList<>();
        this.memberships = new ArrayList<>();
    }
    public Artist(String name, String phone, int id, String email, String address, String gender) {
        this.name = name;
        this.phone = phone;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artworks = new ArrayList<>();
        this.memberships = new ArrayList<>();
    }

    /**
     * Adds an artwork to the artist's collection.
     * @param artwork The artwork to add.
     */
    public void addArtwork(Artwork artwork) {
        this.artworks.add-artwork);
    }

    /**
     * Adds a membership to the artist's collection.
     * @param membership The membership to add.
     */
    public void addMembership(Membership membership) {
        this.memberships.add(membership);
    }

    /**
     * Retrieves the total price of all the artist's artworks.
     * @param no parameters, uses the current list of artworks.
     * @return The sum of all artwork prices.
     */
    public double getTotalArtworkPrice() {
        double total = 0;
        for (Artwork artwork : this.artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Gets the reward points of the artist's memberships within a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The sum of reward points for valid memberships within the period.
     */
    public int getRewardPoints(String startDate, String endDate) {
        int totalPoints = 0;
        for (Membership membership : this.memberships) {
            if (isMembershipValid(startDate, endDate, membership)) {
                totalPoints += membership.getRewardPoints();
            }
        }
        return totalPoints;
    }

    /**
     * Counts the number of artworks in each category for the artist.
     * @param no parameters, uses the current list of artworks.
     * @return A map with category counts.
     */
    public Map<String, Integer> countArtworkByCategory() {
        Map<String, Integer> counts = new HashMap<>();
        for (Artwork artwork : this.artworks) {
            String category = artwork.getCategory();
            counts.put(category, counts.getOrDefault(category, 0) + 1);
        }
        return counts;
    }

    /**
     * Gets the artist's name.
     * @return The artist's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the artist's name.
     * @param name The new name.
     */
    public void setName(String name) {
        this.name = name;
    }

    // ... similar getter/setter methods for all fields ...
}

/**
 * Represents a membership of an artist in the gallery system.
 */
 class Membership {
    private int id;
    private String startDate;
    private String endDate;
    private String type;
    private int rewardPoints;

    /**
     * Constructs a membership with id, start date, end date, type, and reward points.
     * @param id The membership id.
     * @param startDate The start date.
     * @param endDate The end date.
     * @param type The type of membership.
     * @param rewardPoints The reward points.
     */
public Membership() {
    }
    public Membership(int id, String startDate, String endDate, String type, int rewardPoints) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.type = type;
        this.rewardPoints = rewardPoints;
    }

    /**
     * Checks if the membership is valid for a given date range.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return true if the membership is valid, false otherwise.
     */
    public boolean isMembershipValid(String startDate, String endDate) {
        return this.startDate != null && this.endDate != null 
                && this.startDate.compareTo(startDate) <= 0 
                && this.endDate.compareTo(endDate) >= 0;
    }

    /**
     * Gets the membership's id.
     * @return The membership's id.
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the membership's id.
     * @param id The new id.
     */
    public void setId(int id) {
        this.id = id;
    }

    // ... similar getter/setter methods for all fields ...
}

/**
 * Represents an artwork in the gallery system.
 */
 class Artwork {
    private String title;
    private String description;
    private String category;
    private double price;

    /**
     * Constructs an artwork with title, description, category, and price.
     * @param title The artwork's title.
     * @param description The artwork's description.
     * @param category The artwork's category.
     * @param price The artwork's price.
     */
public Artwork() {
    }
    public Artwork(String title, String description, String category, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
    }

    /**
     * Gets the artwork's title.
     * @return The artwork's title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the artwork's title.
     * @param title The new title.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    // ... similar getter/setter methods for all fields ...
}
/*=== COMPILE LOG ===
2025-06-29 17:13:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample3\src\FJC.java:1: 错误: 需要';'
package art gallery system;
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample3\src\FJC.java:37: 错误: 不是语句
        this.artworks.add-artwork);
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample3\src\FJC.java:37: 错误: 需要';'
        this.artworks.add-artwork);
                                 ^
3 个错误
=== END COMPILE LOG ===*/
