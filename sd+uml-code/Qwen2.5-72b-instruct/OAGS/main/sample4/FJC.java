import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

class OnlineArtGallerySystem {
}

/**
 * Enum representing the gender of an artist.
 */
enum Gender {
    MALE, FEMALE
}

/**
 * Enum representing the category of an artwork.
 */
enum ArtworkCategory {
    PAINTING, SCULPTURE, ARCHITECTURE
}

/**
 * Enum representing the type of membership.
 */
enum MembershipType {
    INDIVIDUAL, AGENCY, AGENCY_AFFILIATE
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
     * Adds an artwork to the artist's collection.
     * 
     * @param artwork The artwork to be added.
     * @logic Updates the bidirectional relationship between the artist and the
     *        artwork.
     */
    public void addArtwork(Artwork artwork) {
        if (!artworks.contains(artwork)) {
            artworks.add(artwork);
            artwork.setArtist(this); // Update back-reference
        }
    }

    /**
     * Removes an artwork from the artist's collection.
     * 
     * @param artwork The artwork to be removed.
     * @logic Clears the back-reference in the artwork.
     */
    public void removeArtwork(Artwork artwork) {
        if (artworks.remove(artwork)) {
            artwork.setArtist(null); // Clear back-reference
        }
    }

    /**
     * Calculates the total price of all artworks by the artist.
     * 
     * @return The total price of the artist's artworks.
     */
    public double calculateTotalArtworkPrice() {
        double total = 0.0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Counts the number of artworks by category.
     * 
     * @return A map where keys are categories and values are counts.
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
 * Class representing an artwork in the art gallery system.
 */
class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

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

    /**
     * Sets the artist for this artwork.
     * 
     * @param artist The artist to be associated with this artwork.
     * @logic Updates the bidirectional relationship between the artwork and the
     *        artist.
     */
    public void setArtist(Artist artist) {
        this.artist = artist;
    }
}

/**
 * Class representing a membership in the art gallery system.
 */
class Membership {
    private String ID;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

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
     * Checks if the membership is valid within a specific period.
     * 
     * @param startDate The start date of the period.
     * @param endDate   The end date of the period.
     * @return True if the membership is valid during the period, false otherwise.
     */
    public boolean isValidMembership(Date startDate, Date endDate) {
        return !(this.endDate.before(startDate) || this.startDate.after(endDate));
    }
}

/*
 * === COMPILE LOG ===
 * 2025-06-28 01:22:54
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
/*=== COMPILE LOG ===
2025-07-02 15:27:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
