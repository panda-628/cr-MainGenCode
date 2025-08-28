import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Represents different categories of artwork.
 */
 enum Category {
    PAINTING,
    SCULPTURE,
    ARCHITECTURE
}

/**
 * Represents different types of memberships for artists.
 */
 enum MembershipType {
    INDIVIDUAL,
    AGENCY,
    AGENCY_AFFILIATE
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
    private List<Artwork> artworks = new ArrayList<>();
    private List<Membership> memberships = new ArrayList<>();

public Artist() {
    }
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

    public List<Artwork> getArtworks() {
        return artworks;
    }

    public void setArtworks(List<Artwork> artworks) {
        this.artworks = artworks;
        for (Artwork artwork : artworks) {
            if (artwork.getArtist() != this) {
                artwork.setArtist(this);
            }
        }
    }

    public List<Membership> getMemberships() {
        return memberships;
    }

    public void setMemberships(List<Membership> memberships) {
        this.memberships = memberships;
    }

    /**
     * Adds an artwork to the artist's collection and sets back-reference.
     * @param artwork The artwork to add
     */
    public void addArtwork(Artwork artwork) {
        if (!artworks.contains(artwork)) {
            artworks.add(artwork);
            if (artwork.getArtist() != this) {
                artwork.setArtist(this);
            }
        }
    }

    /**
     * Removes an artwork from the artist's collection and clears back-reference.
     * @param artwork The artwork to remove
     */
    public void removeArtwork(Artwork artwork) {
        if (artworks.remove(artwork)) {
            if (artwork.getArtist() == this) {
                artwork.setArtist(null);
            }
        }
    }

    /**
     * Adds a membership to the artist's membership list.
     * @param membership The membership to add
     */
    public void addMembership(Membership membership) {
        if (!memberships.contains(membership)) {
            memberships.add(membership);
        }
    }

    /**
     * Removes a membership from the artist's membership list.
     * @param membership The membership to remove
     */
    public void removeMembership(Membership membership) {
        memberships.remove(membership);
    }

    /**
     * Calculates the total price of all artworks by this artist.
     * @return The total price of all artworks
     */
    public double calculateTotalArtworkPrice() {
        double total = 0.0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Retrieves reward points from a valid membership covering the specified period.
     * @param periodStart Start date of the period in "yyyy-MM-dd" format
     * @param periodEnd End date of the period in "yyyy-MM-dd" format
     * @return Reward points if valid membership exists, otherwise 0
     * @throws DateTimeParseException If date format is invalid
     */
    public int getRewardPointsInPeriod(String periodStart, String periodEnd) throws DateTimeParseException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate startDate = LocalDate.parse(periodStart, formatter);
        LocalDate endDate = LocalDate.parse(periodEnd, formatter);

        for (Membership membership : memberships) {
            LocalDate membershipStart = membership.getStartDate();
            LocalDate membershipEnd = membership.getEndDate();

            if (!startDate.isBefore(membershipStart) && !endDate.isAfter(membershipEnd)) {
                return membership.getRewardPoints();
            }
        }
        return 0;
    }

    /**
     * Counts artworks by each category.
     * @return A map with category as key and count as value
     */
    public Map<Category, Integer> countArtworksByCategory() {
        Map<Category, Integer> categoryCount = new EnumMap<>(Category.class);
        for (Category category : Category.values()) {
            categoryCount.put(category, 0);
        }

        for (Artwork artwork : artworks) {
            Category category = artwork.getCategory();
            categoryCount.put(category, categoryCount.get(category) + 1);
        }
        return categoryCount;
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

public Artwork() {
    }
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
     * Sets the artist for this artwork and maintains bidirectional relationship.
     * @param artist The artist to associate
     */
    public void setArtist(Artist artist) {
        if (this.artist != artist) {
            Artist previousArtist = this.artist;
            this.artist = artist;

            if (previousArtist != null) {
                previousArtist.removeArtwork(this);
            }

            if (artist != null) {
                artist.addArtwork(this);
            }
        }
    }
}

/**
 * Represents a membership for an artist.
 */
 class Membership {
    private String id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoints;
    private MembershipType type;

public Membership() {
    }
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
/*=== COMPILE LOG ===
2025-06-30 19:28:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
