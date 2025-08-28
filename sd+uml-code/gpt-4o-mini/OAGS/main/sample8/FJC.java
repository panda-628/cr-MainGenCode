import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

enum Gender {
    MALE, FEMALE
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

    public Artist(String name, String phoneNumber, String id, String email, String address, Gender gender) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artworks = new ArrayList<>();
    }

    // Getter and Setter methods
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
     * Add an artwork to the artist's collection and set the author reference in the artwork.
     * @param artwork The artwork to be added to the artist.
     */
    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
        artwork.setArtist(this);
    }

    /**
     * Calculate the total price of the artist's artworks.
     * @return The total price of all artworks.
     */
    public double calculateTotalPrice() {
        double total = 0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Count the number of artworks of each category for the artist.
     * @return A map with the category as the key and the count as the value.
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        Map<ArtworkCategory, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artworks) {
            categoryCount.put(artwork.getCategory(), categoryCount.getOrDefault(artwork.getCategory(), 0) + 1);
        }
        return categoryCount;
    }

    /**
     * Get the reward points of the artist's membership for a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The reward points if the membership is valid during the period, otherwise 0.
     */
    public int getRewardPoints(Date startDate, Date endDate) {
        if (membership != null && !membership.getStartDate().after(endDate) && !membership.getEndDate().before(startDate)) {
            return membership.getRewardPoint();
        }
        return 0;
    }

    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
}

enum ArtworkCategory {
    PAINTING, SCULPTURE, ARCHITECTURE
}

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

    // Getter and Setter methods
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

enum MembershipType {
    INDIVIDUAL, AGENCY, AGENCY_AFFILIATE
}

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

    // Getter and Setter methods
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
2025-06-30 12:26:34
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
