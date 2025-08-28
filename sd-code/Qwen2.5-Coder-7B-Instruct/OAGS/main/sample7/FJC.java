import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an artist with their details and artworks.
 */
 class Artist {
    private String id;
    private String name;
    private String phoneNumber;
    private String email;
    private String address;
    private String gender;
    private Membership membership;
    private List<Artwork> artworks = new ArrayList<>();

    /**
     * Constructor for Artist.
     * @param id The unique ID of the artist.
     * @param name The name of the artist.
     * @param phoneNumber The phone number of the artist.
     * @param email The email address of the artist.
     * @param address The address of the artist.
     * @param gender The gender of the artist.
     */
public Artist() {
    }
    public Artist(String id, String name, String phoneNumber, String email, String address, String gender) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
        this.gender = gender;
    }

    /**
     * Adds an artwork to the artist's collection.
     * @param artwork The artwork to be added.
     */
    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
    }

    /**
     * Removes an artwork from the artist's collection.
     * @param artwork The artwork to be removed.
     */
    public void removeArtwork(Artwork artwork) {
        artworks.remove(artwork);
    }

    /**
     * Calculates the total price of the artist's artworks.
     * @return The total price of the artworks.
     */
    public double calculateTotalPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public void setArtworks(List<Artwork> artworks) {
        this.artworks = artworks;
    }
}

/**
 * Represents a membership with details.
 */
 class Membership {
    private String id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoints;
    private MembershipType type;

    /**
     * Constructor for Membership.
     * @param id The unique ID of the membership.
     * @param startDate The start date of the membership.
     * @param endDate The end date of the membership.
     * @param rewardPoints The reward points of the membership.
     * @param type The type of the membership.
     */
public Membership() {
    }
    public Membership(String id, LocalDate startDate, LocalDate endDate, int rewardPoints, MembershipType type) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
        this.type = type;
    }

    /**
     * Checks if the membership is valid within a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return True if the membership is valid within the period, false otherwise.
     */
    public boolean isValid(LocalDate startDate, LocalDate endDate) {
        return this.startDate.isBefore(endDate) && this.endDate.isAfter(startDate);
    }

    /**
     * Returns the reward points within a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The reward points within the period.
     */
    public int getRewardPoints(LocalDate startDate, LocalDate endDate) {
        if (isValid(startDate, endDate)) {
            return rewardPoints;
        } else {
            return 0;
        }
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public int getRewardPoints() {
        return rewardPoints;
    }

    public void setRewardPoints(int rewardPoints) {
        this.rewardPoints = rewardPoints;
    }

    public MembershipType getType() {
        return type;
    }

    public void setType(MembershipType type) {
        this.type = type;
    }
}

/**
 * Represents a membership type with details.
 */
 class MembershipType {
    private String name;

    /**
     * Constructor for MembershipType.
     * @param name The name of the membership type.
     */
public MembershipType() {
    }
    public MembershipType(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents an artwork with details.
 */
 class Artwork {
    private String title;
    private String description;
    private String category;
    private double price;

    /**
     * Constructor for Artwork.
     * @param title The title of the artwork.
     * @param description The description of the artwork.
     * @param category The category of the artwork (painting, sculpture, architecture).
     * @param price The price of the artwork.
     */
public Artwork() {
    }
    public Artwork(String title, String description, String category, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
    }

    /**
     * Returns the price of the artwork.
     * @return The price of the artwork.
     */
    public double getPrice() {
        return price;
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

    public void setPrice(double price) {
        this.price = price;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:42:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
