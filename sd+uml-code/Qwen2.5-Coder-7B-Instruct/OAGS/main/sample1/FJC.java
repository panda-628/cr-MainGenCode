import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents the gender of an artist.
 */
enum Gender {
    MALE,
    FEMALE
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
    private Gender gender;
    private List<Artwork> artworks = new ArrayList<>();
    private Membership membership;

    /**
     * Gets the name of the artist.
     * @return The name of the artist.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the artist.
     * @param name The name of the artist.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the phone number of the artist.
     * @return The phone number of the artist.
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Sets the phone number of the artist.
     * @param phoneNumber The phone number of the artist.
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Gets the ID of the artist.
     * @return The ID of the artist.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the artist.
     * @param id The ID of the artist.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the email of the artist.
     * @return The email of the artist.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email of the artist.
     * @param email The email of the artist.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the address of the artist.
     * @return The address of the artist.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the artist.
     * @param address The address of the artist.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the gender of the artist.
     * @return The gender of the artist.
     */
    public Gender getGender() {
        return gender;
    }

    /**
     * Sets the gender of the artist.
     * @param gender The gender of the artist.
     */
    public void setGender(Gender gender) {
        this.gender = gender;
    }

    /**
     * Gets the list of artworks created by the artist.
     * @return The list of artworks.
     */
    public List<Artwork> getArtworks() {
        return artworks;
    }

    /**
     * Adds an artwork to the artist's list of artworks.
     * @param artwork The artwork to add.
     */
    public void addArtwork(Artwork artwork) {
        artwork.setArtist(this);
        artworks.add(artwork);
    }

    /**
     * Calculates the total price of the artist's artworks.
     * @return The total price of the artworks.
     */
    public double calculateTotalArtworkPrice() {
        double total = 0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }
}

/**
 * Represents the category of an artwork.
 */
enum ArtworkCategory {
    PAINTING,
    SCULPTURE,
    ARCHITECTURE
}

/**
 * Represents an artwork in the online art gallery system.
 */
class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    /**
     * Gets the title of the artwork.
     * @return The title of the artwork.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the artwork.
     * @param title The title of the artwork.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the description of the artwork.
     * @return The description of the artwork.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the artwork.
     * @param description The description of the artwork.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the category of the artwork.
     * @return The category of the artwork.
     */
    public ArtworkCategory getCategory() {
        return category;
    }

    /**
     * Sets the category of the artwork.
     * @param category The category of the artwork.
     */
    public void setCategory(ArtworkCategory category) {
        this.category = category;
    }

    /**
     * Gets the price of the artwork.
     * @return The price of the artwork.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the price of the artwork.
     * @param price The price of the artwork.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Gets the artist who created the artwork.
     * @return The artist.
     */
    public Artist getArtist() {
        return artist;
    }

    /**
     * Sets the artist who created the artwork.
     * @param artist The artist.
     */
    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    /**
     * Counts the number of artworks in each category for the given artist.
     * @return A map with categories as keys and counts as values.
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        Map<ArtworkCategory, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artist.getArtworks()) {
            categoryCount.put(artwork.getCategory(), categoryCount.getOrDefault(artwork.getCategory(), 0) + 1);
        }
        return categoryCount;
    }
}

/**
 * Represents the type of membership an artist has.
 */
enum MembershipType {
    INDIVIDUAL,
    AGENCY,
    AGENCY_AFFILIATE
}

/**
 * Represents a membership in the online art gallery system.
 */
class Membership {
    private String ID;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    /**
     * Gets the ID of the membership.
     * @return The ID of the membership.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the ID of the membership.
     * @param ID The ID of the membership.
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Gets the start date of the membership.
     * @return The start date of the membership.
     */
    public Date getStartDate() {
        return startDate;
    }

    /**
     * Sets the start date of the membership.
     * @param startDate The start date of the membership.
     */
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    /**
     * Gets the end date of the membership.
     * @return The end date of the membership.
     */
    public Date getEndDate() {
        return endDate;
    }

    /**
     * Sets the end date of the membership.
     * @param endDate The end date of the membership.
     */
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    /**
     * Gets the reward points of the membership.
     * @return The reward points of the membership.
     */
    public int getRewardPoint() {
        return rewardPoint;
    }

    /**
     * Sets the reward points of the membership.
     * @param rewardPoint The reward points of the membership.
     */
    public void setRewardPoint(int rewardPoint) {
        this.rewardPoint = rewardPoint;
    }

    /**
     * Gets the type of the membership.
     * @return The type of the membership.
     */
    public MembershipType getType() {
        return type;
    }

    /**
     * Sets the type of the membership.
     * @param type The type of the membership.
     */
    public void setType(MembershipType type) {
        this.type = type;
    }

    /**
     * Checks if the membership is valid within the given period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return true if the membership is valid within the period, false otherwise.
     */
    public boolean isValidWithinPeriod(Date startDate, Date endDate) {
        return this.startDate.before(endDate) && this.endDate.after(startDate);
    }

    /**
     * Gets the reward points within the given period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The reward points within the period.
     */
    public int getRewardPointsWithinPeriod(Date startDate, Date endDate) {
        if (isValidWithinPeriod(startDate, endDate)) {
            return getRewardPoint();
        } else {
            return 0;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:16:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
