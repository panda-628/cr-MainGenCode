import java.util.ArrayList;
import java.util.Date;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

 enum Gender {
    MALE, FEMALE
}

 enum ArtworkCategory {
    PAINTING, SCULPTURE, ARCHITECTURE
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
        if (this.artist == artist) return;
        
        Artist previousArtist = this.artist;
        this.artist = artist;
        
        if (previousArtist != null) {
            previousArtist.getArtworks().remove(this);
        }
        
        if (artist != null && !artist.getArtworks().contains(this)) {
            artist.getArtworks().add(this);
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

    /**
     * Calculates the total price of all artworks owned by this artist.
     * @return Sum of all artwork prices as a double value
     */
    public double calculateTotalArtworksPrice() {
        return artworks.stream()
                .mapToDouble(Artwork::getPrice)
                .sum();
    }

    /**
     * Retrieves membership reward points if valid during specified period
     * @param startPeriod Period start date (inclusive)
     * @param endPeriod Period end date (inclusive)
     * @return Reward points if membership is active during period, 0 otherwise
     */
    public int getRewardPointsInPeriod(Date startPeriod, Date endPeriod) {
        if (membership == null) return 0;
        
        Date mStart = membership.getStartDate();
        Date mEnd = membership.getEndDate();
        boolean isValid = !mStart.after(endPeriod) && !mEnd.before(startPeriod);
        
        return isValid ? membership.getRewardPoint() : 0;
    }

    /**
     * Generates category distribution count for artist's artworks
     * @return EnumMap with artwork categories as keys and counts as values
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
2025-06-27 12:27:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
