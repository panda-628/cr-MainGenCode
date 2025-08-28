import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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

    /**
     * Adds an artwork to the artist's collection and manages bidirectional association.
     * @param artwork The artwork to add
     */
    public void addArtwork(Artwork artwork) {
        if (artwork == null) return;
        if (artwork.getArtist() != null) {
            artwork.getArtist().removeArtwork(artwork);
        }
        artworks.add(artwork);
        artwork.setArtist(this);
    }

    /**
     * Removes an artwork from the artist's collection and clears bidirectional association.
     * @param artwork The artwork to remove
     */
    public void removeArtwork(Artwork artwork) {
        if (artworks.remove(artwork)) {
            artwork.setArtist(null);
        }
    }

    /**
     * Calculates the total price of all artworks belonging to this artist.
     * @return The sum of prices of all artworks as a double
     */
    public double calculateTotalArtworkPrice() {
        return artworks.stream()
                .mapToDouble(Artwork::getPrice)
                .sum();
    }

    /**
     * Retrieves reward points if the membership is valid during the specified period.
     * @param periodStart Start date of the period
     * @param periodEnd End date of the period
     * @return Reward points if valid, 0 otherwise
     * @throws IllegalArgumentException if period dates are invalid
     */
    public int getRewardPointsInPeriod(Date periodStart, Date periodEnd) {
        if (periodStart.compareTo(periodEnd) > 0) {
            throw new IllegalArgumentException("periodStart must not be after periodEnd");
        }
        if (membership == null) return 0;
        Date membershipStart = membership.getStartDate();
        Date membershipEnd = membership.getEndDate();
        if (membershipStart.compareTo(periodStart) <= 0 && membershipEnd.compareTo(periodEnd) >= 0) {
            return membership.getRewardPoint();
        }
        return 0;
    }

    /**
     * Counts artworks grouped by their category.
     * @return A map with ArtworkCategory keys and count values
     */
    public Map<ArtworkCategory, Long> countArtworksByCategory() {
        return artworks.stream()
                .collect(Collectors.groupingBy(Artwork::getCategory, Collectors.counting()));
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
        this.artist = artist;
    }
}

 class Membership {
    private String ID;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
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
/*=== COMPILE LOG ===
2025-06-27 12:28:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
