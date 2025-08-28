import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// The Artist class represents an artist in the online art gallery system.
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
    public Artist(String name, String phoneNumber, String id, String email, String address, String gender, Membership membership) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.membership = membership;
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

    // Method to calculate the total price of all artworks by the artist.
    /**
     * Calculate the total price of the artist's artworks.
     * @return The total price of all artworks.
     */
    public double calculateTotalPrice() {
        double totalPrice = 0;
        for (Artwork artwork : artworks) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    // Method to get reward points within a specific period.
    /**
     * Get reward points within a specific period.
     * @param startDate The start date of the period in "yyyy-MM-dd" format.
     * @param endDate The end date of the period in "yyyy-MM-dd" format.
     * @return The reward points if the membership is valid during the period, otherwise 0.
     */
    public int getRewardPoints(String startDate, String endDate) {
        if (membership.isValid(startDate, endDate)) {
            return membership.getRewardPoints();
        }
        return 0;
    }

    // Method to count artworks by category.
    /**
     * Count the number of artworks by category.
     * @return A map containing category names as keys and counts as values.
     */
    public Map<String, Integer> countArtworksByCategory() {
        Map<String, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artworks) {
            categoryCount.put(artwork.getCategory(), categoryCount.getOrDefault(artwork.getCategory(), 0) + 1);
        }
        return categoryCount;
    }

    // Method to add an artwork to the artist's collection.
    /**
     * Add an artwork to the artist's collection.
     * @param artwork The artwork to be added.
     */
    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
    }
}

// The Membership class represents an artist's membership in the online art gallery system.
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

    // Method to check if the membership is valid during a given date range.
    /**
     * Check if the membership is valid during the specified period.
     * @param startDate The start date of the period in "yyyy-MM-dd" format.
     * @param endDate The end date of the period in "yyyy-MM-dd" format.
     * @return True if the membership is valid during the period, otherwise false.
     */
    public boolean isValid(String startDate, String endDate) {
        // Convert string dates to Date objects for comparison
        Date start = DateUtil.parseDate(startDate);
        Date end = DateUtil.parseDate(endDate);
        return (start.compareTo(startDate) >= 0 && end.compareTo(endDate) <= 0);
    }
}

// The Artwork class represents an artwork in the online art gallery system.
class Artwork {
    private String title;
    private String description;
    private String category; // Should be one of "painting", "sculpture", "architecture"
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

// Utility class for date operations
class DateUtil {
    // Method to parse date strings into Date objects
public DateUtil() {
    }
    public static Date parseDate(String dateStr) {
        // Implement date parsing logic here (e.g., using SimpleDateFormat)
        return new Date(); // Placeholder for actual date parsing
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:17:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\OAGS_sample3\src\FJC.java:131: 错误: 不兼容的类型: String无法转换为Date
        return (start.compareTo(startDate) >= 0 && end.compareTo(endDate) <= 0);
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\OAGS_sample3\src\FJC.java:131: 错误: 不兼容的类型: String无法转换为Date
        return (start.compareTo(startDate) >= 0 && end.compareTo(endDate) <= 0);
                                                                 ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
2 个错误
=== END COMPILE LOG ===*/
