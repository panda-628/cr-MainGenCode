import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Enum for Gender
enum Gender {
    MALE,
    FEMALE
}

// Enum for Artwork Category
enum ArtworkCategory {
    PAINTING,
    SCULPTURE,
    ARCHITECTURE
}

// Enum for Membership Type
enum MembershipType {
    INDIVIDUAL,
    AGENCY,
    AGENCY_AFFILIATE
}

/**
 * Represents an Artist in the system.
 */
class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private Gender gender;
    private List<Artwork> artworks;
    private Membership membership;

    public Artist() {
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

    public Gender getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }

    public List<Artwork> getArtworks() { return artworks; }
    public void addArtwork(Artwork artwork) {
        this.artworks.add(artwork);
        artwork.setArtist(this);
    }

    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }

    /**
     * Calculate the total price of all artworks belonging to this artist.
     * @return The total price of all artworks.
     */
    public double calculateTotalArtworkPrice() {
        double total = 0.0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Count the number of artworks in each category for this artist.
     * @return A map with category as key and count as value.
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        Map<ArtworkCategory, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artworks) {
            ArtworkCategory category = artwork.getCategory();
            categoryCount.put(category, categoryCount.getOrDefault(category, 0) + 1);
        }
        return categoryCount;
    }
}

/**
 * Represents an Artwork in the system.
 */
class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public ArtworkCategory getCategory() { return category; }
    public void setCategory(ArtworkCategory category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public Artist getArtist() { return artist; }
    public void setArtist(Artist artist) { this.artist = artist; }
}

/**
 * Represents a Membership in the system.
 */
class Membership {
    private String ID;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoint;
    private MembershipType type;

    // Getters and Setters
    public String getID() { return ID; }
    public void setID(String ID) { this.ID = ID; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(String startDate) { 
        this.startDate = LocalDate.parse(startDate);
    }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(String endDate) { 
        this.endDate = LocalDate.parse(endDate);
    }

    public int getRewardPoint() { return rewardPoint; }
    public void setRewardPoint(int rewardPoint) { this.rewardPoint = rewardPoint; }

    public MembershipType getType() { return type; }
    public void setType(MembershipType type) { this.type = type; }

    /**
     * Calculate the reward points if the membership is valid within the given period.
     * @param periodStart The start date of the period to check.
     * @param periodEnd The end date of the period to check.
     * @return The reward points if the membership is valid during the period, otherwise 0.
     */
    public int getRewardPointsWithinPeriod(String periodStart, String periodEnd) {
        LocalDate start = LocalDate.parse(periodStart);
        LocalDate end = LocalDate.parse(periodEnd);
        
        LocalDate membershipStart = this.startDate;
        LocalDate membershipEnd = this.endDate;
        
        // Check if there's any overlap
        if (end.isBefore(membershipStart) || start.isAfter(membershipEnd)) {
            return 0;
        }
        return this.rewardPoint;
    }
}
/*=== COMPILE LOG ===
2025-06-28 15:20:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
