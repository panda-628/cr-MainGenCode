import java.util.ArrayList;
import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
    }

    /**
     * Calculate the total price of an artist’s artworks.
     * @return The total price of all artworks owned by the artist.
     */
    public double calculateTotalArtworkPrice() {
        double totalPrice = 0;
        for (Artwork artwork : artworks) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    /**
     * Get reward points within a specific period.
     * @param startDate The start date of the period in "yyyy-MM-dd" format.
     * @param endDate The end date of the period in "yyyy-MM-dd" format.
     * @return The reward points if the membership is valid during the interval, otherwise 0.
     * @throws ParseException if the date format is invalid.
     */
    public int getRewardPoints(String startDate, String endDate) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date start = sdf.parse(startDate);
        Date end = sdf.parse(endDate);
        Date membershipStart = sdf.parse(membership.getStartDate());
        Date membershipEnd = sdf.parse(membership.getEndDate());

        // Check if the membership is valid during the specified period
        if (membershipStart.compareTo(end) <= 0 && membershipEnd.compareTo(start) >= 0) {
            return membership.getRewardPoints();
        }
        return 0;
    }

    /**
     * Count an artist’s artworks by category.
     * @return A map containing the count of artworks grouped by category.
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

class Membership {
    private String id;
    private String startDate; // format "yyyy-MM-dd"
    private String endDate;   // format "yyyy-MM-dd"
    private int rewardPoints;

public Membership() {
    }
    public Membership(String id, String startDate, String endDate, int rewardPoints) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public int getRewardPoints() { return rewardPoints; }
    public void setRewardPoints(int rewardPoints) { this.rewardPoints = rewardPoints; }
}
/*=== COMPILE LOG ===
2025-06-30 08:26:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
