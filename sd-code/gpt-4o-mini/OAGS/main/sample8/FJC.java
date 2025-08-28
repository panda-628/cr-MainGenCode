import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.text.ParseException;
import java.text.SimpleDateFormat;

// Class representing an Artist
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

    // Getter and setter methods
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    
    public String getId() { return id; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { 
        this.membership = membership; 
    }

    public List<Artwork> getArtworks() { return artworks; }

    /**
     * Calculate the total price of the artist's artworks.
     * @return The total price of all artworks owned by the artist.
     */
    public double calculateTotalPrice() {
        double total = 0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Get reward points for the artist within a specified period.
     * @param startDate The start date of the period in "yyyy-MM-dd" format.
     * @param endDate The end date of the period in "yyyy-MM-dd" format.
     * @return Total reward points if membership is valid, otherwise 0.
     * @throws ParseException if the date format is incorrect.
     */
    public int getRewardPoints(String startDate, String endDate) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date start = sdf.parse(startDate);
        Date end = sdf.parse(endDate);
        if (membership != null && membership.isValid(start, end)) {
            return membership.getRewardPoints();
        }
        return 0;
    }

    /**
     * Count the number of artworks by category.
     * @return A map containing the counts of artworks by category.
     */
    public Map<String, Integer> countArtworksByCategory() {
        Map<String, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artworks) {
            String category = artwork.getCategory();
            categoryCount.put(category, categoryCount.getOrDefault(category, 0) + 1);
        }
        return categoryCount;
    }
}

// Class representing an Artwork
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

    // Getter and setter methods
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}

// Class representing a Membership
class Membership {
    private String id;
    private Date startDate;
    private Date endDate;
    private int rewardPoints;

public Membership() {
    }
    public Membership(String id, String startDate, String endDate, int rewardPoints) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        this.id = id;
        this.startDate = sdf.parse(startDate);
        this.endDate = sdf.parse(endDate);
        this.rewardPoints = rewardPoints;
    }

    // Getter and setter methods
    public String getId() { return id; }

    public Date getStartDate() { return startDate; }
    
    public Date getEndDate() { return endDate; }

    public int getRewardPoints() { return rewardPoints; }
    public void setRewardPoints(int rewardPoints) { this.rewardPoints = rewardPoints; }

    /**
     * Check if the membership is valid within a specific date range.
     * @param start The start date to check.
     * @param end The end date to check.
     * @return True if membership is valid within the date range, otherwise false.
     */
    public boolean isValid(Date start, Date end) {
        return (startDate.compareTo(end) <= 0) && (endDate.compareTo(start) >= 0);
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:29:28
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
