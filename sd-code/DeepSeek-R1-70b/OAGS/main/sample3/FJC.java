import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an artwork with category and price.
 */
class Artwork {
    private String title;
    private String description;
    private Category category;
    private double price;

public Artwork() {
    }
    public Artwork(String title, String description, Category category, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}

enum Category {
    PAINTING, SCULPTURE, ARCHITECTURE
}

/**
 * Represents a membership with start and end dates, reward points, and type.
 */
class Membership {
    private String id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoints;
    private MembershipType type;

public Membership() {
    }
    public Membership(String id, LocalDate startDate, LocalDate endDate, int rewardPoints, MembershipType type) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
        this.type = type;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public int getRewardPoints() { return rewardPoints; }
    public void setRewardPoints(int rewardPoints) { this.rewardPoints = rewardPoints; }
    public MembershipType getType() { return type; }
    public void setType(MembershipType type) { this.type = type; }

    /**
     * Checks if this membership overlaps with the given date range.
     * @param givenStart Start date of the period to check
     * @param givenEnd End date of the period to check
     * @return True if the membership is valid during any part of the period
     */
    public boolean isOverlap(LocalDate givenStart, LocalDate givenEnd) {
        return (!this.startDate.isAfter(givenEnd)) && (!this.endDate.isBefore(givenStart));
    }
}

enum MembershipType {
    INDIVIDUAL, AGENCY, AFFILIATE
}

/**
 * Represents an artist with their details, memberships, and artworks.
 */
 class Artist {
    private String name;
    private String phone;
    private String id;
    private String email;
    private String address;
    private String gender;
    private List<Membership> memberships;
    private List<Artwork> artworks;

public Artist() {
        this.memberships = new ArrayList<>();
        this.artworks = new ArrayList<>();
    }
    public Artist(String name, String phone, String id, String email, String address, String gender) {
        this.name = name;
        this.phone = phone;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.memberships = new ArrayList<>();
        this.artworks = new ArrayList<>();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public List<Membership> getMemberships() { return memberships; }
    public void setMemberships(List<Membership> memberships) { this.memberships = memberships; }
    public List<Artwork> getArtworks() { return artworks; }
    public void setArtworks(List<Artwork> artworks) { this.artworks = artworks; }

    /**
     * Calculates the total price of all artworks belonging to this artist.
     * @return The sum of the prices of all artworks.
     */
    public double calculateTotalArtworkPrice() {
        double total = 0.0;
        for (Artwork artwork : this.artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Calculates the total reward points for this artist within a given date range.
     * @param startDate The start date of the period (inclusive).
     * @param endDate The end date of the period (inclusive).
     * @return The total reward points from all valid memberships during the period.
     */
    public int getRewardPoints(LocalDate startDate, LocalDate endDate) {
        int totalPoints = 0;
        for (Membership membership : this.getMemberships()) {
            if (membership.isOverlap(startDate, endDate)) {
                totalPoints += membership.getRewardPoints();
            }
        }
        return totalPoints;
    }

    /**
     * Counts the number of artworks in each category (painting, sculpture, architecture).
     * @return A map where the keys are the category names and the values are the counts.
     */
    public Map<String, Integer> countArtworksByCategory() {
        Map<String, Integer> counts = new HashMap<>();
        counts.put("painting", 0);
        counts.put("sculpture", 0);
        counts.put("architecture", 0);
        for (Artwork artwork : this.artworks) {
            String category = artwork.getCategory().toString().toLowerCase();
            counts.put(category, counts.get(category) + 1);
        }
        return counts;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:14:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
