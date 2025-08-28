import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents an artist with their artworks and membership.
 */
 class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private String gender;
    private List<Membership> memberships;
    private List<Artwork> artworks;

public Artist() {
        this.memberships = new ArrayList<>();
        this.artworks = new ArrayList<>();
    }
    public Artist(String name, String phoneNumber, String id, String email, String address, String gender) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.memberships = new ArrayList<>();
        this.artworks = new ArrayList<>();
    }

    /**
     * Adds a membership to the artist.
     * @param membership The membership to add.
     */
    public void addMembership(Membership membership) {
        memberships.add(membership);
    }

    /**
     * Removes a membership from the artist.
     * @param membership The membership to remove.
     */
    public void removeMembership(Membership membership) {
        memberships.remove(membership);
    }

    /**
     * Adds an artwork to the artist.
     * @param artwork The artwork to add.
     */
    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
        artwork.setArtist(this);
    }

    /**
     * Removes an artwork from the artist.
     * @param artwork The artwork to remove.
     */
    public void removeArtwork(Artwork artwork) {
        artworks.remove(artwork);
        artwork.setArtist(null);
    }

    /**
     * Calculates the total price of all artworks by the artist.
     * @return The total price.
     */
    public double calculateTotalArtworkPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Gets reward points within a specific period for the artist's valid memberships.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The total reward points.
     */
    public int getRewardPointsWithinPeriod(LocalDate startDate, LocalDate endDate) {
        return memberships.stream()
                .filter(membership -> membership.isValidDuringPeriod(startDate, endDate))
                .mapToInt(Membership::getRewardPoints)
                .sum();
    }

    /**
     * Counts the number of artworks by category.
     * @return The count of artworks by category.
     */
    public Map<String, Long> countArtworksByCategory() {
        return artworks.stream()
                .collect(Collectors.groupingBy(Artwork::getCategory, Collectors.counting()));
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
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public List<Membership> getMemberships() { return memberships; }
    public void setMemberships(List<Membership> memberships) { this.memberships = memberships; }
    public List<Artwork> getArtworks() { return artworks; }
    public void setArtworks(List<Artwork> artworks) { this.artworks = artworks; }
}

/**
 * Represents a membership with a type, start date, end date, and reward points.
 */
 class Membership {
    private String id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoints;
    private MembershipType membershipType;

public Membership() {
    }
    public Membership(String id, LocalDate startDate, LocalDate endDate, int rewardPoints, MembershipType membershipType) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
        this.membershipType = membershipType;
    }

    /**
     * Checks if the membership is valid during a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return True if the membership is valid, false otherwise.
     */
    public boolean isValidDuringPeriod(LocalDate startDate, LocalDate endDate) {
        return this.startDate.compareTo(startDate) <= 0 && this.endDate.compareTo(endDate) >= 0;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public int getRewardPoints() { return rewardPoints; }
    public void setRewardPoints(int rewardPoints) { this.rewardPoints = rewardPoints; }
    public MembershipType getMembershipType() { return membershipType; }
    public void setMembershipType(MembershipType membershipType) { this.membershipType = membershipType; }
}

/**
 * Represents the type of membership.
 */
 class MembershipType {
    private String type;

public MembershipType() {
    }
    public MembershipType(String type) {
        this.type = type;
    }

    // Getters and Setters
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}

/**
 * Represents an artwork with a title, description, category, price, and artist.
 */
 class Artwork {
    private String title;
    private String description;
    private String category;
    private double price;
    private Artist artist;

public Artwork() {
    }
    public Artwork(String title, String description, String category, double price) {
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
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public Artist getArtist() { return artist; }
    public void setArtist(Artist artist) { this.artist = artist; }
}
/*=== COMPILE LOG ===
2025-06-29 22:44:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
