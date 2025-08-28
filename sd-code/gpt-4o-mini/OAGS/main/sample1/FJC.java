import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an artist who can place artworks in an auction.
 */
class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private String gender;
    private Membership membership;
    private List<Artwork> artworks;

public Artist() {
        this.artworks = new ArrayList<>();
    }
    public Artist(String name, String phoneNumber, String id, String email, String address, String gender) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artworks = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }

    public List<Artwork> getArtworks() { return artworks; }

    /**
     * Calculates the total price of all artworks for this artist.
     * @return The total price of the artworks.
     */
    public double calculateTotalPrice() {
        double totalPrice = 0;
        for (Artwork artwork : artworks) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    /**
     * Gets the reward points for this artist within a specific date range.
     * @param startDate The start date of the period in "yyyy-MM-dd" format.
     * @param endDate The end date of the period in "yyyy-MM-dd" format.
     * @return The reward points if the membership is valid, otherwise 0.
     */
    public int getRewardPoints(String startDate, String endDate) {
        if (membership.isValidMembership(startDate, endDate)) {
            return membership.getRewardPoints();
        }
        return 0;
    }

    /**
     * Counts the number of artworks by category for this artist.
     * @return A map with categories as keys and counts as values.
     */
    public Map<String, Integer> countArtworksByCategory() {
        Map<String, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artworks) {
            categoryCount.put(artwork.getCategory(), categoryCount.getOrDefault(artwork.getCategory(), 0) + 1);
        }
        return categoryCount;
    }

    /**
     * Adds an artwork to the artist's collection.
     * @param artwork The artwork to be added.
     */
    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
    }
}

/**
 * Represents the membership of an artist.
 */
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

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }

    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }

    public int getRewardPoints() { return rewardPoints; }
    public void setRewardPoints(int rewardPoints) { this.rewardPoints = rewardPoints; }

    /**
     * Checks if the membership is valid within the specified date range.
     * @param startDate The start date to check in "yyyy-MM-dd" format.
     * @param endDate The end date to check in "yyyy-MM-dd" format.
     * @return true if the membership is valid during the period, false otherwise.
     */
    public boolean isValidMembership(String startDate, String endDate) {
        // Implement the logic to check date validity
        // Assume the dates are parsed and compared correctly
        Date start = java.sql.Date.valueOf(startDate);
        Date end = java.sql.Date.valueOf(endDate);
        return !(start.after(endDate) || end.before(startDate));
    }
}

/**
 * Represents an artwork created by an artist.
 */
class Artwork {
    private String title;
    private String description;
    private String category; // e.g., painting, sculpture, architecture
    private double price;

public Artwork() {
    }
    public Artwork(String title, String description, String category, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
/*=== COMPILE LOG ===
2025-06-30 08:17:36
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\OAGS_sample1\src\FJC.java:140: 错误: 不兼容的类型: String无法转换为Date
        return !(start.after(endDate) || end.before(startDate));
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\OAGS_sample1\src\FJC.java:140: 错误: 不兼容的类型: String无法转换为Date
        return !(start.after(endDate) || end.before(startDate));
                                                    ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
2 个错误
=== END COMPILE LOG ===*/
