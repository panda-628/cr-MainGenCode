import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Enum representing gender options.
 */
enum Gender {
    MALE,
    FEMALE
}

/**
 * Enum representing artwork category options.
 */
enum ArtworkCategory {
    PAINTING,
    SCULPTURE,
    ARCHITECTURE
}

/**
 * Enum representing membership types.
 */
enum MembershipType {
    INDIVIDUAL,
    AGENCY,
    AGENCY_AFFILIATE
}

/**
 * Represents an artwork in the gallery system.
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
        this.artist = null;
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

    public ArtworkCategory getCategory() {
        return category;
    }

    public void setCategory(ArtworkCategory category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }
}

/**
 * Represents a membership in the gallery system.
 */
class Membership {
    private String ID;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    public Membership(String ID, Date startDate, Date endDate, int rewardPoint, MembershipType type) {
        this.ID = ID;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoint = rewardPoint;
        this.type = type;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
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

    public int getRewardPoint() {
        return rewardPoint;
    }

    public void setRewardPoint(int rewardPoint) {
        this.rewardPoint = rewardPoint;
    }

    public MembershipType getType() {
        return type;
    }

    public void setType(MembershipType type) {
        this.type = type;
    }
}

/**
 * Represents an artist in the gallery system.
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
        this.membership = null;
    }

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

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public List<Artwork> getArtworks() {
        return artworks;
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    /**
     * Adds an artwork to this artist's collection.
     * @param artwork The artwork to add.
     */
    public void addArtwork(Artwork artwork) {
        this.artworks.add(artwork);
        artwork.setArtist(this);
    }

    /**
     * Calculates the total price of all artworks belonging to this artist.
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
     * Retrieves the reward points for this artist's membership within a specific date range.
     * @param startDate The start of the period to check.
     * @param endDate The end of the period to check.
     * @return The reward points if the membership is valid during the period; otherwise, 0.
     */
    public int getRewardPointsDuringPeriod(Date startDate, Date endDate) {
        if (membership == null) {
            return 0;
        }

        // Check if the given period overlaps with the membership period
        if (!(startDate.before(membership.getEndDate()) && endDate.after(membership.getStartDate()))) {
            return 0;
        }

        return membership.getRewardPoint();
    }

    /**
     * Counts the number of artworks this artist has in each category.
     * @return A map where keys are categories and values are the counts.
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        Map<ArtworkCategory, Integer> counts = new HashMap<>();
        counts.put(ArtworkCategory.PAINTING, 0);
        counts.put(ArtworkCategory.SCULPTURE, 0);
        counts.put(ArtworkCategory.ARCHITECTURE, 0);

        for (Artwork artwork : artworks) {
            counts.put(artwork.getCategory(), counts.get(artwork.getCategory()) + 1);
        }

        return counts;
    }
}
/*=== COMPILE LOG ===
2025-06-28 15:21:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
