import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Enum representing categories of artwork.
 */
 enum Category {
    PAINTING, SCULPTURE, ARCHITECTURE
}

/**
 * Enum representing types of memberships.
 */
 enum MembershipType {
    INDIVIDUAL, AGENCY, AGENCY_AFFILIATE
}

/**
 * Represents an artist's membership.
 */
 class Membership {
    private String id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoints;
    private MembershipType type;

    public Membership() {}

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
 * Represents an artwork created by an artist.
 */
 class Artwork {
    private String title;
    private String description;
    private Category category;
    private double price;
    private Artist artist;

    public Artwork() {}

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

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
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
     * Sets the artist for this artwork and updates bidirectional relationship.
     * 
     * @param artist the artist to associate with this artwork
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
        if (artist != null) {
            artist.addArtwork(this);
        }
    }
}

/**
 * Represents an artist in the online art gallery system.
 */
 class Artist {
    private String id;
    private String name;
    private String phone;
    private String email;
    private String address;
    private String gender;
    private Membership membership;
    private List<Artwork> artworks = new ArrayList<>();

    public Artist() {}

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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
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
        return new ArrayList<>(artworks);
    }

    /**
     * Adds an artwork to this artist's collection and updates bidirectional relationship.
     * 
     * @param artwork the artwork to add
     */
    public void addArtwork(Artwork artwork) {
        if (artwork == null || artworks.contains(artwork)) {
            return;
        }
        artworks.add(artwork);
        if (artwork.getArtist() != this) {
            artwork.setArtist(this);
        }
    }

    /**
     * Removes an artwork from this artist's collection and updates bidirectional relationship.
     * 
     * @param artwork the artwork to remove
     */
    public void removeArtwork(Artwork artwork) {
        if (artwork == null || !artworks.remove(artwork)) {
            return;
        }
        if (artwork.getArtist() == this) {
            artwork.setArtist(null);
        }
    }

    /**
     * Calculates the total price of all artworks created by this artist.
     * 
     * @return the sum of prices of all artworks. Returns 0.0 if there are no artworks.
     */
    public double calculateTotalArtworksPrice() {
        double total = 0.0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Retrieves the reward points if the artist's membership is valid during the entire specified period.
     * 
     * @param periodStartStr start date of the period (inclusive) in "yyyy-MM-dd" format
     * @param periodEndStr end date of the period (inclusive) in "yyyy-MM-dd" format
     * @return reward points if membership exists and covers the entire period; otherwise 0
     * @throws DateTimeParseException if date strings are in invalid format
     */
    public int getRewardPointsInPeriod(String periodStartStr, String periodEndStr) throws DateTimeParseException {
        if (this.membership == null) {
            return 0;
        }
        LocalDate periodStart = LocalDate.parse(periodStartStr);
        LocalDate periodEnd = LocalDate.parse(periodEndStr);
        
        if (membership.getStartDate().compareTo(periodStart) <= 0 && 
            membership.getEndDate().compareTo(periodEnd) >= 0) {
            return membership.getRewardPoints();
        }
        return 0;
    }

    /**
     * Counts the number of artworks in each category.
     * 
     * @return a map with each category as key and corresponding artwork count as value.
     *         Includes all categories with zero counts if no artworks exist.
     */
    public Map<Category, Integer> countArtworksByCategory() {
        Map<Category, Integer> counts = new EnumMap<>(Category.class);
        for (Category category : Category.values()) {
            counts.put(category, 0);
        }
        for (Artwork artwork : artworks) {
            Category category = artwork.getCategory();
            counts.put(category, counts.get(category) + 1);
        }
        return counts;
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:34:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
