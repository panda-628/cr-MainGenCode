import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents an artist with their details and associated artworks and membership.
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

    public void setArtworks(List<Artwork> artworks) {
        this.artworks = artworks;
    }

    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
        artwork.setArtist(this);
    }

    public void removeArtwork(Artwork artwork) {
        artworks.remove(artwork);
        artwork.setArtist(null);
    }

    public double calculateTotalArtworkPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }
}

/**
 * Represents a membership with details and associated artist.
 */
 class Membership {
    private String id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoints;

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

    public boolean isValidWithinPeriod(LocalDate startDate, LocalDate endDate) {
        return !this.startDate.isAfter(endDate) && !this.endDate.isBefore(startDate);
    }
}

/**
 * Represents an artwork with details and associated artist.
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
}

/**
 * Represents an individual membership.
 */
 class IndividualMembership extends Membership {
public IndividualMembership() {
    }
    public IndividualMembership(String id, LocalDate startDate, LocalDate endDate, int rewardPoints) {
        super(id, startDate, endDate, rewardPoints);
    }
}

/**
 * Represents an agency membership.
 */
 class AgencyMembership extends Membership {
public AgencyMembership() {
    }
    public AgencyMembership(String id, LocalDate startDate, LocalDate endDate, int rewardPoints) {
        super(id, startDate, endDate, rewardPoints);
    }
}

/**
 * Represents an agency affiliate membership.
 */
 class AgencyAffiliateMembership extends Membership {
public AgencyAffiliateMembership() {
    }
    public AgencyAffiliateMembership(String id, LocalDate startDate, LocalDate endDate, int rewardPoints) {
        super(id, startDate, endDate, rewardPoints);
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:45:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
