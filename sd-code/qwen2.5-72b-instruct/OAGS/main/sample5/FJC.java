import java.util.*;
import java.time.LocalDate;

/**
 * Represents an artwork in the online art gallery system.
 */
class Artwork {
    private String title;
    private String description;
    private String category; // painting, sculpture, architecture
    private double price;

    // Constructor
public Artwork() {
    }
    public Artwork(String title, String description, String category, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
    }

    // Getters and Setters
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
}

/**
 * Abstract base class for membership types.
 */
abstract class Membership {
    private String id;
    private String startDate; // Format: yyyy-MM-dd
    private String endDate;
    private int rewardPoints;

    // Constructor
public Membership() {
    }
    public Membership(String id, String startDate, String endDate, int rewardPoints) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public int getRewardPoints() {
        return rewardPoints;
    }

    public void setRewardPoints(int rewardPoints) {
        this.rewardPoints = rewardPoints;
    }

    /**
     * Verifies if the membership is valid during the specified period and returns reward points.
     * @param startDate The start date of the period (inclusive).
     * @param endDate The end date of the period (inclusive).
     * @return Reward points if the membership is valid during the period; otherwise, 0.
     */
    public int getRewardPointsInPeriod(String startDate, String endDate) {
        LocalDate membershipStart = LocalDate.parse(this.startDate);
        LocalDate membershipEnd = LocalDate.parse(this.endDate);
        LocalDate periodStart = LocalDate.parse(startDate);
        LocalDate periodEnd = LocalDate.parse(endDate);

        if (!membershipStart.isAfter(periodStart) && !membershipEnd.isBefore(periodEnd)) {
            return rewardPoints;
        }
        return 0;
    }
}

/**
 * Represents an individual membership.
 */
class IndividualMembership extends Membership {
public IndividualMembership() {
    }
    public IndividualMembership(String id, String startDate, String endDate, int rewardPoints) {
        super(id, startDate, endDate, rewardPoints);
    }
}

/**
 * Represents an agency membership.
 */
class AgencyMembership extends Membership {
public AgencyMembership() {
    }
    public AgencyMembership(String id, String startDate, String endDate, int rewardPoints) {
        super(id, startDate, endDate, rewardPoints);
    }
}

/**
 * Represents an agency affiliate membership.
 */
class AgencyAffiliateMembership extends Membership {
public AgencyAffiliateMembership() {
    }
    public AgencyAffiliateMembership(String id, String startDate, String endDate, int rewardPoints) {
        super(id, startDate, endDate, rewardPoints);
    }
}

/**
 * Represents an artist in the online art gallery system.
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

    // Constructor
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
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public List<Artwork> getArtworks() {
        return artworks;
    }

    public void addArtwork(Artwork artwork) {
        this.artworks.add(artwork);
    }

    /**
     * Calculates the total price of all artworks by the artist.
     * @return The sum of prices of all artworks.
     */
    public double calculateTotalArtworkPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Counts the number of artworks by category.
     * @return A map where keys are categories and values are counts.
     */
    public Map<String, Integer> countArtworksByCategory() {
        Map<String, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artworks) {
            categoryCount.put(artwork.getCategory(), categoryCount.getOrDefault(artwork.getCategory(), 0) + 1);
        }
        return categoryCount;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:28:16
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
