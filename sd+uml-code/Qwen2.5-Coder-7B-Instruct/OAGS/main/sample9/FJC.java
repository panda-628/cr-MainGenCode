import java.util.*;

 class OnlineArtGallerySystem {
    private List<Artist> artists;

    public OnlineArtGallerySystem() {
        this.artists = new ArrayList<>();
    }

    public void addArtist(Artist artist) {
        artists.add(artist);
    }

    public Artist getArtistById(String id) {
        for (Artist artist : artists) {
            if (artist.getId().equals(id)) {
                return artist;
            }
        }
        return null;
    }

    /**
     * Calculate the total price of an artist's artworks.
     * @param artist The artist whose artworks' total price is to be calculated.
     * @return The total price of the artist's artworks.
     */
    public double calculateTotalPriceOfArtworks(Artist artist) {
        return artist.getArtworks().stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Get reward points within a specific period for an artist.
     * @param artist The artist whose reward points are to be checked.
     * @param startDate The start date of the period (inclusive).
     * @param endDate The end date of the period (inclusive).
     * @return The reward points within the specified period, or -1 if the membership is invalid.
     */
    public int getRewardPointsWithinPeriod(Artist artist, Date startDate, Date endDate) {
        Membership membership = artist.getMembership();
        if (membership == null || membership.getStartDate().after(endDate) || membership.getEndDate().before(startDate)) {
            return -1;
        }
        return membership.getRewardPoint();
    }

    /**
     * Count an artist's artworks by category.
     * @param artist The artist whose artworks are to be counted by category.
     * @return A map where keys are categories and values are the counts of artworks in those categories.
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory(Artist artist) {
        Map<ArtworkCategory, Integer> categoryCount = new EnumMap<>(ArtworkCategory.class);
        for (ArtworkCategory category : ArtworkCategory.values()) {
            categoryCount.put(category, 0);
        }
        for (Artwork artwork : artist.getArtworks()) {
            categoryCount.put(artwork.getCategory(), categoryCount.get(artwork.getCategory()) + 1);
        }
        return categoryCount;
    }
}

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

    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
        artwork.setArtist(this);
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }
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
/*=== COMPILE LOG ===
2025-06-28 21:14:09
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
