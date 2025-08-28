import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Enum representing the gender of the artist.
 */
enum Gender {
    MALE,
    FEMALE
}

/**
 * Class representing an artist in the art gallery system.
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

    /**
     * Adds an artwork to the artist and sets the artist reference in the artwork.
     * @param artwork The artwork to be added.
     */
    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
        artwork.setArtist(this);
    }

    /**
     * Calculates the total price of all artworks by the artist.
     * @return Total price of artworks.
     */
    public double calculateTotalPrice() {
        double total = 0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Counts the number of artworks by category.
     * @return A map with category names as keys and the number of artworks as values.
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        Map<ArtworkCategory, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artworks) {
            categoryCount.put(artwork.getCategory(), categoryCount.getOrDefault(artwork.getCategory(), 0) + 1);
        }
        return categoryCount;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public Membership getMembership() {
        return membership;
    }
}

/**
 * Enum representing categories of artworks.
 */
enum ArtworkCategory {
    PAINTING,
    SCULPTURE,
    ARCHITECTURE
}

/**
 * Class representing an artwork in the art gallery system.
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
 * Enum representing the types of membership.
 */
enum MembershipType {
    INDIVIDUAL,
    AGENCY,
    AGENCY_AFFILIATE
}

/**
 * Class representing a membership of an artist in the art gallery system.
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

    // Getters and Setters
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

    /**
     * Gets the reward points for the membership if it is valid during the specified period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return Reward points if membership is valid, otherwise 0.
     */
    public int getRewardPointsWithinPeriod(Date startDate, Date endDate) {
        if ((startDate.compareTo(this.startDate) >= 0 && startDate.compareTo(this.endDate) <= 0) ||
            (endDate.compareTo(this.startDate) >= 0 && endDate.compareTo(this.endDate) <= 0)) {
            return rewardPoint;
        }
        return 0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 12:31:28
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
