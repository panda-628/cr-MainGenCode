import java.time.LocalDate;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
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

 class Membership {
    private String ID;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoint;
    private MembershipType type;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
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

    public int getRewardPoint() {
        return rewardPoint;
    }

    public void setRewardPoint(int rewardPoint) {
        this.rewardPoint = rewardPoint;
    }

    public MembershipType getType() {
        return type;
    }

    public void setType(MembershipType type) {
        this.type = type;
    }
}

 class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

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

    public ArtworkCategory getCategory() {
        return category;
    }

    public void setCategory(ArtworkCategory category) {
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
        if (this.artist == artist) {
            return;
        }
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

 class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private Gender gender;
    private List<Artwork> artworks = new ArrayList<>();
    private Membership membership;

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

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public List<Artwork> getArtworks() {
        return artworks;
    }

    public void setArtworks(List<Artwork> artworks) {
        this.artworks = artworks;
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public void addArtwork(Artwork artwork) {
        if (artwork != null && !artworks.contains(artwork)) {
            artworks.add(artwork);
            artwork.setArtist(this);
        }
    }

    public void removeArtwork(Artwork artwork) {
        if (artwork != null && artworks.remove(artwork)) {
            artwork.setArtist(null);
        }
    }

    /**
     * Calculates the total price of all artworks created by the artist.
     * 
     * @return The sum of the prices of all the artist's artworks.
     */
    public double calculateTotalPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Retrieves the reward points of the artist's membership if the membership is valid during the specified period.
     * 
     * @param periodStart The start date of the period (inclusive).
     * @param periodEnd The end date of the period (inclusive).
     * @return The reward points if the membership is valid during the period; 0 otherwise.
     * @throws IllegalArgumentException if periodStart is after periodEnd.
     */
    public int getRewardPoints(LocalDate periodStart, LocalDate periodEnd) {
        if (membership == null) return 0;
        if (periodStart.isAfter(periodEnd)) {
            throw new IllegalArgumentException("periodStart must not be after periodEnd");
        }
        LocalDate membershipStart = membership.getStartDate();
        LocalDate membershipEnd = membership.getEndDate();
        return (!membershipStart.isAfter(periodStart) && !membershipEnd.isBefore(periodEnd)) ? membership.getRewardPoint() : 0;
    }

    /**
     * Counts the number of artworks in each category for the artist.
     * 
     * @return A map where each key is an ArtworkCategory and the value is the count of artworks in that category.
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        Map<ArtworkCategory, Integer> counts = new EnumMap<>(ArtworkCategory.class);
        for (ArtworkCategory category : ArtworkCategory.values()) {
            counts.put(category, 0);
        }
        for (Artwork artwork : artworks) {
            ArtworkCategory category = artwork.getCategory();
            counts.put(category, counts.get(category) + 1);
        }
        return counts;
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:28:46
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
