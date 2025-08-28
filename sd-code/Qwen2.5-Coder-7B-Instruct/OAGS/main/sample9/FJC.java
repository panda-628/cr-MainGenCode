import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents an artist with relevant information.
 */
 class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private String gender;
    private Membership membership;
    private List<Artwork> artworks;

    /**
     * Constructor for Artist.
     * @param name The name of the artist.
     * @param phoneNumber The phone number of the artist.
     * @param id The ID of the artist.
     * @param email The email of the artist.
     * @param address The address of the artist.
     * @param gender The gender of the artist.
     */
public Artist() {
        this.artworks = new ArrayList<>();
    }
    public Artist(String name, String phoneNumber, String id, String email, String address, String gender) {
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

    public void addArtwork(Artwork artwork) {
        this.artworks.add(artwork);
        artwork.setArtist(this);
    }

    public void removeArtwork(Artwork artwork) {
        this.artworks.remove(artwork);
        artwork.setArtist(null);
    }

    /**
     * Calculate the total price of an artist’s artworks.
     * @return The total price of the artist’s artworks.
     */
    public double calculateTotalPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }
}

/**
 * Represents a membership of an artist.
 */
 class Membership {
    private String id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoints;

    /**
     * Constructor for Membership.
     * @param id The ID of the membership.
     * @param startDate The start date of the membership.
     * @param endDate The end date of the membership.
     * @param rewardPoints The reward points of the membership.
     */
public Membership() {
    }
    public Membership(String id, LocalDate startDate, LocalDate endDate, int rewardPoints) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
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

    /**
     * Check if the membership is valid within a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return True if the membership is valid within the period, false otherwise.
     */
    public boolean isValid(LocalDate startDate, LocalDate endDate) {
        return this.startDate.isBefore(endDate) && this.endDate.isAfter(startDate);
    }
}

/**
 * Represents an artwork created by an artist.
 */
 class Artwork {
    private String title;
    private String description;
    private String category;
    private double price;
    private Artist artist;

    /**
     * Constructor for Artwork.
     * @param title The title of the artwork.
     * @param description The description of the artwork.
     * @param category The category of the artwork.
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

    /**
     * Count the number of artworks in each category.
     * @return A map with category as key and count as value.
     */
    public Map<String, Long> countArtworksByCategory() {
        return artist.getArtworks().stream()
                .collect(Collectors.groupingBy(Artwork::getCategory, Collectors.counting()));
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:48:07
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
