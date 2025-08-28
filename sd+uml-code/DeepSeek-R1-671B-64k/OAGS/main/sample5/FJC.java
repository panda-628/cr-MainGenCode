import java.util.ArrayList;
import java.util.Date;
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

    /**
     * Checks if the membership is valid during the entire specified period.
     * @param periodStart Start date of the period (inclusive)
     * @param periodEnd End date of the period (inclusive)
     * @return true if membership is active during the entire period, false otherwise
     */
    public boolean isValidDuring(Date periodStart, Date periodEnd) {
        if (startDate == null || endDate == null || periodStart == null || periodEnd == null) {
            return false;
        }
        return !periodStart.before(startDate) && !periodEnd.after(endDate);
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

    /**
     * Sets the artist for this artwork and maintains bidirectional relationship.
     * @param artist The new artist for this artwork
     */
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
        return new ArrayList<>(artworks);
    }

    public void setArtworks(List<Artwork> artworks) {
        List<Artwork> currentArtworks = new ArrayList<>(this.artworks);
        for (Artwork artwork : currentArtworks) {
            removeArtwork(artwork);
        }
        for (Artwork artwork : artworks) {
            addArtwork(artwork);
        }
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    /**
     * Adds an artwork to the artist's collection and maintains bidirectional relationship.
     * @param artwork The artwork to add
     */
    public void addArtwork(Artwork artwork) {
        if (artwork != null && !artworks.contains(artwork)) {
            artworks.add(artwork);
            artwork.setArtist(this);
        }
    }

    /**
     * Removes an artwork from the artist's collection and maintains bidirectional relationship.
     * @param artwork The artwork to remove
     */
    public void removeArtwork(Artwork artwork) {
        if (artwork != null && artworks.remove(artwork)) {
            artwork.setArtist(null);
        }
    }

    /**
     * Calculates the total price of all artworks created by this artist.
     * @return Sum of prices of all artworks. Returns 0.0 if no artworks exist.
     */
    public double calculateTotalArtworkPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Retrieves reward points if the artist's membership is valid during the specified period.
     * @param periodStart Start date of the validation period (inclusive)
     * @param periodEnd End date of the validation period (inclusive)
     * @return Reward points if membership is valid, 0 otherwise
     */
    public int getRewardPointsInPeriod(Date periodStart, Date periodEnd) {
        if (membership == null || periodStart == null || periodEnd == null) {
            return 0;
        }
        return membership.isValidDuring(periodStart, periodEnd) ? membership.getRewardPoint() : 0;
    }

    /**
     * Counts artworks per category, including zero counts for unused categories.
     * @return EnumMap with category counts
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
2025-06-27 12:27:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
