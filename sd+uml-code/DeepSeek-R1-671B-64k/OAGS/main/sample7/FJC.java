import java.time.LocalDate;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

enum Gender {
    MALE,
    FEMALE
}

enum ArtworkCategory {
    PAINTING,
    SCULPTURE,
    ARCHITECTURE
}

enum MembershipType {
    INDIVIDUAL,
    AGENCY,
    AGENCY_AFFILIATE
}

class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private Gender gender;
    private List<Artwork> artworks = new ArrayList<>();
    private Membership membership;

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
    public List<Artwork> getArtworks() { return Collections.unmodifiableList(artworks); }
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }

    void addArtworkInternal(Artwork artwork) {
        if (!artworks.contains(artwork)) {
            artworks.add(artwork);
        }
    }

    void removeArtworkInternal(Artwork artwork) {
        artworks.remove(artwork);
    }

    public void addArtwork(Artwork artwork) {
        if (artwork != null) {
            artwork.setArtist(this);
        }
    }

    public void removeArtwork(Artwork artwork) {
        if (artwork != null) {
            artwork.setArtist(null);
        }
    }

    /**
     * Calculates the total price of all the artist's artworks.
     * @return The sum of the prices of all artworks.
     */
    public double calculateTotalArtworksPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Retrieves the reward points of the artist's membership if valid during the specified period.
     * @param periodStart Start date of the period (inclusive)
     * @param periodEnd End date of the period (inclusive)
     * @return Membership reward points
     * @throws IllegalStateException if artist has no membership
     * @throws IllegalArgumentException for invalid date range or inactive membership
     */
    public int getRewardPointsInPeriod(LocalDate periodStart, LocalDate periodEnd) {
        if (membership == null) throw new IllegalStateException("Artist has no membership");
        if (periodStart.isAfter(periodEnd)) throw new IllegalArgumentException("Invalid date range");
        
        LocalDate memStart = membership.getStartDate();
        LocalDate memEnd = membership.getEndDate();
        
        if (memStart.isAfter(periodEnd) || memEnd.isBefore(periodStart)) {
            throw new IllegalArgumentException("Membership inactive in specified period");
        }
        return membership.getRewardPoint();
    }

    /**
     * Counts artworks across all categories, including zero counts.
     * @return Map with artwork counts per category
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        Map<ArtworkCategory, Integer> counts = new EnumMap<>(ArtworkCategory.class);
        for (ArtworkCategory cat : ArtworkCategory.values()) counts.put(cat, 0);
        artworks.forEach(art -> counts.merge(art.getCategory(), 1, Integer::sum));
        return counts;
    }
}

class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public ArtworkCategory getCategory() { return category; }
    public void setCategory(ArtworkCategory category) { this.category = category; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public Artist getArtist() { return artist; }

    public void setArtist(Artist newArtist) {
        if (this.artist == newArtist) return;
        Artist oldArtist = this.artist;
        this.artist = newArtist;
        if (oldArtist != null) oldArtist.removeArtworkInternal(this);
        if (newArtist != null) newArtist.addArtworkInternal(this);
    }
}

class Membership {
    private String ID;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoint;
    private MembershipType type;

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
/*=== COMPILE LOG ===
2025-06-27 12:29:17
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
