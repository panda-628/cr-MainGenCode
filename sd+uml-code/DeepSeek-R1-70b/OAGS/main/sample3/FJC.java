import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Represents an artist in the system.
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

    public Artist(String name, String phoneNumber, String id, String email, String address, Gender gender) {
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
     * Calculate the total price of all artworks by this artist.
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
     * Get the reward points for this artist within a specific period.
     * @param startDate The start date of the period (yyyy-MM-dd).
     * @param endDate The end date of the period (yyyy-MM-dd).
     * @return The reward points if the membership is valid during the period.
     * @throws Exception If date parsing fails.
     */
    public int getRewardPointsWithinPeriod(String startDate, String endDate) throws Exception {
        if (membership == null) {
            return 0;
        }
        Date periodStart = new SimpleDateFormat("yyyy-MM-dd").parse(startDate);
        Date periodEnd = new SimpleDateFormat("yyyy-MM-dd").parse(endDate);
        
        Date membershipStart = membership.getStartDate();
        Date membershipEnd = membership.getEndDate();
        
        if (periodEnd.before(membershipStart) || periodStart.after(membershipEnd)) {
            return 0;
        }
        return membership.getRewardPoint();
    }

    /**
     * Count the number of artworks by category.
     * @return A map of category to count.
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        Map<ArtworkCategory, Integer> counts = new EnumMap<>(ArtworkCategory.class);
        counts.put(ArtworkCategory.PAINTING, 0);
        counts.put(ArtworkCategory.SCULPTURE, 0);
        counts.put(ArtworkCategory.ARCHITECTURE, 0);
        
        for (Artwork artwork : artworks) {
            counts.put(artwork.getCategory(), counts.get(artwork.getCategory()) + 1);
        }
        return counts;
    }
}

/**
 * Represents a category of artwork.
 */
enum ArtworkCategory {
    PAINTING,
    SCULPTURE,
    ARCHITECTURE
}

/**
 * Represents an artwork in the system.
 */
class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    public Artwork(String title, String description, ArtworkCategory category, double price) {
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

    public ArtworkCategory getCategory() { return category; }
    public void setCategory(ArtworkCategory category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public Artist getArtist() { return artist; }
    public void setArtist(Artist artist) { this.artist = artist; }
}

/**
 * Represents a membership for an artist.
 */
class Membership {
    private String ID;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    public Membership(String ID, String startDate, String endDate, int rewardPoint, MembershipType type) throws Exception {
        this.ID = ID;
        this.startDate = new SimpleDateFormat("yyyy-MM-dd").parse(startDate);
        this.endDate = new SimpleDateFormat("yyyy-MM-dd").parse(endDate);
        this.rewardPoint = rewardPoint;
        this.type = type;
    }

    // Getters and Setters
    public String getID() { return ID; }
    public void setID(String ID) { this.ID = ID; }

    public Date getStartDate() { return startDate; }
    public void setStartDate(String startDate) throws Exception {
        this.startDate = new SimpleDateFormat("yyyy-MM-dd").parse(startDate);
    }

    public Date getEndDate() { return endDate; }
    public void setEndDate(String endDate) throws Exception {
        this.endDate = new SimpleDateFormat("yyyy-MM-dd").parse(endDate);
    }

    public int getRewardPoint() { return rewardPoint; }
    public void setRewardPoint(int rewardPoint) { this.rewardPoint = rewardPoint; }

    public MembershipType getType() { return type; }
    public void setType(MembershipType type) { this.type = type; }

    /**
     * Check if the membership is valid during a specific period.
     * @param periodStart The start date of the period to check.
     * @param periodEnd The end date of the period to check.
     * @return True if the membership is valid during the period.
     */
    public boolean isMembershipValidDuringPeriod(Date periodStart, Date periodEnd) {
        return !(periodEnd.before(startDate) || periodStart.after(endDate));
    }
}

/**
 * Represents the type of membership.
 */
enum MembershipType {
    INDIVIDUAL,
    AGENCY,
    AGENCY_AFFILIATE
}

/**
 * Represents the gender of an artist.
 */
enum Gender {
    MALE,
    FEMALE
}
/*=== COMPILE LOG ===
2025-06-28 15:20:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
