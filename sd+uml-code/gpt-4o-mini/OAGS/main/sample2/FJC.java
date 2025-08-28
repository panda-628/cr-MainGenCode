import java.util.ArrayList;
import java.util.Date;
import java.util.EnumMap;
import java.util.List;

/**
 * Enum representing gender.
 */
enum Gender {
    MALE,
    FEMALE
}

/**
 * Enum representing artwork categories.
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
 * Class representing an artist in the art gallery system.
 */
class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private Gender gender;
    private List<Artwork> artworks = new ArrayList<>();
    private Membership membership;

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
    
    /**
     * Adds an artwork to the artist's collection and sets back-reference.
     * @param artwork The artwork to be added.
     */
    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
        artwork.setArtist(this);
    }

    /**
     * Calculates the total price of all artworks by this artist.
     * @return The total price of the artist's artworks.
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
     * @return A map with the count of artworks per category.
     */
    public EnumMap<ArtworkCategory, Integer> countArtworksByCategory() {
        EnumMap<ArtworkCategory, Integer> countMap = new EnumMap<>(ArtworkCategory.class);
        for (ArtworkCategory category : ArtworkCategory.values()) {
            countMap.put(category, 0);
        }
        for (Artwork artwork : artworks) {
            countMap.put(artwork.getCategory(), countMap.get(artwork.getCategory()) + 1);
        }
        return countMap;
    }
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
 * Class representing a membership of an artist in the art gallery system.
 */
class Membership {
    private String ID;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    // Getters and Setters
    public String getID() { return ID; }
    public void setID(String ID) { this.ID = ID; }
    
    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }
    
    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }
    
    public int getRewardPoint() { return rewardPoint; }
    public void setRewardPoint(int rewardPoint) { this.rewardPoint = rewardPoint; }
    
    public MembershipType getType() { return type; }
    public void setType(MembershipType type) { this.type = type; }
    
    /**
     * Gets the reward points of the artist if the membership is valid during the specified period.
     * @param start The start date of the period.
     * @param end The end date of the period.
     * @return The reward points if valid, else 0.
     */
    public int getRewardPoints(Date start, Date end) {
        if ((startDate.compareTo(start) <= 0 && endDate.compareTo(end) >= 0) || 
            (startDate.compareTo(end) <= 0 && endDate.compareTo(start) >= 0)) {
            return rewardPoint;
        }
        return 0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 12:33:34
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
