import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

enum Gender {
    MALE, FEMALE
}

enum ArtworkCategory {
    PAINTING, SCULPTURE, ARCHITECTURE
}

enum MembershipType {
    INDIVIDUAL, AGENCY, AGENCY_AFFILIATE
}

class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private Gender gender;
    private List<Artwork> artworks;
    private Membership membership;

    public Artist() {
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
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }

    /**
     * Adds an artwork to the artist's list of artworks.
     * @param artwork The artwork to be added.
     */
    public void addArtwork(Artwork artwork) {
        if (!artworks.contains(artwork)) {
            artworks.add(artwork);
            artwork.setArtist(this); // Maintain bidirectional relationship
        }
    }

    /**
     * Calculates the total price of all artworks associated with the artist.
     * @return The total price of the artist's artworks.
     */
    public double calculateTotalPrice() {
        double totalPrice = 0;
        for (Artwork artwork : artworks) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    /**
     * Retrieves the reward points of the artist's membership within a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The reward points if the membership is valid during the period; otherwise, -1.
     */
    public int getRewardPointsInPeriod(Date startDate, Date endDate) {
        if (membership == null) {
            return -1; // No membership
        }
        Date membershipStart = membership.getStartDate();
        Date membershipEnd = membership.getEndDate();
        if ((membershipStart.before(endDate) || membershipStart.equals(endDate)) &&
            (membershipEnd.after(startDate) || membershipEnd.equals(startDate))) {
            return membership.getRewardPoint();
        }
        return -1; // Membership not valid during the period
    }

    /**
     * Counts the number of artworks in each category.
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

    /**
     * Sets the artist for the artwork and maintains the bidirectional relationship.
     * @param artist The artist to be associated with the artwork.
     */
    public void setArtist(Artist artist) {
        if (this.artist != artist) {
            if (this.artist != null) {
                this.artist.getArtworks().remove(this); // Remove from previous artist
            }
            this.artist = artist;
            if (artist != null && !artist.getArtworks().contains(this)) {
                artist.addArtwork(this); // Add to new artist
            }
        }
    }
}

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
}
/*=== COMPILE LOG ===
2025-07-02 15:27:34
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
