import java.util.*;
import java.util.stream.Collectors;
import java.time.LocalDate;

/**
 * Enum representing the gender of an artist.
 */
enum Gender {
    MALE,
    FEMALE
}

/**
 * Enum representing the category of an artwork.
 */
enum ArtworkCategory {
    PAINTING,
    SCULPTURE,
    ARCHITECTURE
}

/**
 * Enum representing the type of membership.
 */
enum MembershipType {
    INDIVIDUAL,
    AGENCY,
    AGENCY_AFFILIATE
}

/**
 * Represents an artwork in the gallery.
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
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoint;
    private MembershipType type;

    public Membership(String ID, LocalDate startDate, LocalDate endDate, int rewardPoint, MembershipType type) {
        this.ID = ID;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoint = rewardPoint;
        this.type = type;
    }

    // Getters and Setters
    public String getID() { return ID; }
    public void setID(String ID) { this.ID = ID; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public int getRewardPoint() { return rewardPoint; }
    public void setRewardPoint(int rewardPoint) { this.rewardPoint = rewardPoint; }
    public MembershipType getType() { return type; }
    public void setType(MembershipType type) { this.type = type; }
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
    public void setArtworks(List<Artwork> artworks) { this.artworks = artworks; }
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }

    /**
     * Adds an artwork to this artist's collection.
     * @param artwork The artwork to add.
     */
    public void addArtwork(Artwork artwork) {
        this.artworks.add(artwork);
        artwork.setArtist(this);
    }

    /**
     * Calculates the total price of all artworks by this artist.
     * @return The total price.
     */
    public double calculateTotalPrice() {
        return this.artworks.stream()
                .mapToDouble(Artwork::getPrice)
                .sum();
    }

    /**
     * Checks if the artist's membership is valid within a specified date range and returns the reward points.
     * @param startDate The start of the period (inclusive).
     * @param endDate The end of the period (inclusive).
     * @return The reward points if membership is valid during the period, otherwise 0.
     */
    public int getRewardPoints(LocalDate startDate, LocalDate endDate) {
        if (this.membership == null) {
            return 0;
        }

        LocalDate membershipStart = this.membership.getStartDate();
        LocalDate membershipEnd = this.membership.getEndDate();

        if (membershipStart == null || membershipEnd == null) {
            return 0;
        }

        boolean isValid = !membershipStart.isAfter(endDate) && !membershipEnd.isBefore(startDate);
        return isValid ? this.membership.getRewardPoint() : 0;
    }

    /**
     * Counts the number of artworks in each category.
     * @return A map with categories as keys and counts as values.
     */
    public Map<ArtworkCategory, Long> countArtworksByCategory() {
        return this.artworks.stream()
                .collect(Collectors.groupingBy(
                        Artwork::getCategory,
                        Collectors.counting()
                ));
    }
}
/*=== COMPILE LOG ===
2025-06-28 15:19:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
