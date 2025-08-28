import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Represents the category of an artwork.
 */
enum Category {
    PAINTING, SCULPTURE, ARCHITECTURE
}

/**
 * Represents the type of membership an artist can have.
 */
enum MembershipType {
    INDIVIDUAL, AGENCY, AGENCY_AFFILIATE
}

/**
 * Represents an artist who can place artworks for auction.
 */
class Artist {
    private String id;
    private String name;
    private String phoneNumber;
    private String email;
    private String address;
    private String gender;
    private List<Artwork> artworks = new ArrayList<>();
    private List<Membership> memberships = new ArrayList<>();

    // Getters and setters
public Artist() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public List<Artwork> getArtworks() { return Collections.unmodifiableList(artworks); }
    public List<Membership> getMemberships() { return Collections.unmodifiableList(memberships); }

    /**
     * Adds an artwork to the artist's collection and maintains bidirectional relationship.
     * @param artwork The artwork to add.
     */
    public void addArtwork(Artwork artwork) {
        if (artwork != null && !artworks.contains(artwork)) {
            artworks.add(artwork);
            if (artwork.getArtist() != this) {
                artwork.setArtist(this);
            }
        }
    }

    /**
     * Removes an artwork from the artist's collection and maintains bidirectional relationship.
     * @param artwork The artwork to remove.
     */
    public void removeArtwork(Artwork artwork) {
        if (artwork != null && artworks.contains(artwork)) {
            artworks.remove(artwork);
            if (artwork.getArtist() == this) {
                artwork.setArtist(null);
            }
        }
    }

    /**
     * Adds a membership to the artist and maintains bidirectional relationship.
     * @param membership The membership to add.
     */
    public void addMembership(Membership membership) {
        if (membership != null && !memberships.contains(membership)) {
            memberships.add(membership);
            if (membership.getArtist() != this) {
                membership.setArtist(this);
            }
        }
    }

    /**
     * Removes a membership from the artist and maintains bidirectional relationship.
     * @param membership The membership to remove.
     */
    public void removeMembership(Membership membership) {
        if (membership != null && memberships.contains(membership)) {
            memberships.remove(membership);
            if (membership.getArtist() == this) {
                membership.setArtist(null);
            }
        }
    }

    /**
     * Calculates the total price of all artworks created by the artist.
     * @return The sum of prices of all artworks as a double.
     */
    public double calculateTotalPriceOfArtworks() {
        return artworks.stream()
                .mapToDouble(Artwork::getPrice)
                .sum();
    }

    /**
     * Retrieves reward points if the artist has a valid membership during the specified period.
     * The period is inclusive of both start and end dates. The membership must cover the entire period.
     *
     * @param start The start date of the period (inclusive).
     * @param end The end date of the period (inclusive).
     * @return Reward points of the valid membership, or 0 if no valid membership exists.
     */
    public int getRewardPointsInPeriod(LocalDate start, LocalDate end) {
        if (start == null || end == null || start.isAfter(end)) {
            return 0;
        }
        
        for (Membership membership : memberships) {
            LocalDate mStart = membership.getStartDate();
            LocalDate mEnd = membership.getEndDate();
            if (!start.isBefore(mStart) && !end.isAfter(mEnd)) {
                return membership.getRewardPoints();
            }
        }
        return 0;
    }

    /**
     * Counts the number of artworks in each category for the artist.
     * @return A map with categories as keys and corresponding artwork counts as values.
     */
    public Map<Category, Integer> countArtworksByCategory() {
        Map<Category, Integer> countMap = new EnumMap<>(Category.class);
        for (Artwork artwork : artworks) {
            Category category = artwork.getCategory();
            countMap.put(category, countMap.getOrDefault(category, 0) + 1);
        }
        return countMap;
    }
}

/**
 * Represents a membership for an artist to participate in auctions.
 */
class Membership {
    private String id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoints;
    private MembershipType type;
    private Artist artist;

    // Getters and setters
public Membership() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public int getRewardPoints() { return rewardPoints; }
    public void setRewardPoints(int rewardPoints) { this.rewardPoints = rewardPoints; }
    public MembershipType getType() { return type; }
    public void setType(MembershipType type) { this.type = type; }
    public Artist getArtist() { return artist; }

    /**
     * Sets the artist for this membership and updates bidirectional relationship.
     * @param artist The artist to associate with this membership.
     */
    public void setArtist(Artist artist) {
        if (this.artist == artist) {
            return;
        }
        Artist oldArtist = this.artist;
        this.artist = artist;
        
        if (oldArtist != null) {
            oldArtist.removeMembership(this);
        }
        if (artist != null && !artist.getMemberships().contains(this)) {
            artist.addMembership(this);
        }
    }
}

/**
 * Represents an artwork created by an artist.
 */
class Artwork {
    private String title;
    private String description;
    private Category category;
    private double price;
    private Artist artist;

    // Getters and setters
public Artwork() {
    }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public Artist getArtist() { return artist; }

    /**
     * Sets the artist for this artwork and updates bidirectional relationship.
     * @param artist The artist to associate with this artwork.
     */
    public void setArtist(Artist artist) {
        if (this.artist == artist) {
            return;
        }
        Artist oldArtist = this.artist;
        this.artist = artist;
        
        if (oldArtist != null) {
            oldArtist.removeArtwork(this);
        }
        if (artist != null && !artist.getArtworks().contains(this)) {
            artist.addArtwork(this);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:32:17
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
