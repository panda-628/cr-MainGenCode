import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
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

class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    public Artwork(String title, String description, ArtworkCategory category, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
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

    public Membership(String ID, Date startDate, Date endDate, int rewardPoint, MembershipType type) {
        this.ID = ID;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoint = rewardPoint;
        this.type = type;
    }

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

class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private Gender gender;
    private List<Artwork> artworks;
    private Membership membership;

    public Artist(String name, String phoneNumber, String id, String email, String address, Gender gender) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artworks = new ArrayList<>();
    }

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
        this.artworks.add(artwork);
        artwork.setArtist(this);
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    /**
     * Calculates the total price of all artworks owned by this artist.
     * @return The total price as a double.
     * @example If the artist has two artworks priced at 100.0 and 200.0, the method returns 300.0.
     */
    public double calculateTotalPrice() {
        double totalPrice = 0.0;
        for (Artwork artwork : artworks) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    /**
     * Determines the reward points for this artist within a specific date range.
     * Checks if the artist's membership is active during any part of the given period.
     * @param periodStart The start date of the period to check.
     * @param periodEnd The end date of the period to check.
     * @return The reward points if the membership is valid during the period; otherwise, 0.
     * @throws IllegalArgumentException If the dates are null or periodStart is after periodEnd.
     */
    public int getRewardPointsInPeriod(Date periodStart, Date periodEnd) {
        if (periodStart == null || periodEnd == null) {
            throw new IllegalArgumentException("Dates must not be null.");
        }
        if (periodStart.after(periodEnd)) {
            throw new IllegalArgumentException("Period start must be before or equal to period end.");
        }
        if (membership == null) {
            return 0;
        }
        Date membershipStart = membership.getStartDate();
        Date membershipEnd = membership.getEndDate();
        
        if (periodEnd.before(membershipStart) || periodStart.after(membershipEnd)) {
            return 0;
        } else {
            return membership.getRewardPoint();
        }
    }

    /**
     * Counts the number of artworks in each category for this artist.
     * @return A map where keys are ArtworkCategory and values are the counts.
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        Map<ArtworkCategory, Integer> categoryCount = new HashMap<>();
        for (ArtworkCategory category : ArtworkCategory.values()) {
            categoryCount.put(category, 0);
        }
        for (Artwork artwork : artworks) {
            ArtworkCategory category = artwork.getCategory();
            categoryCount.put(category, categoryCount.get(category) + 1);
        }
        return categoryCount;
    }
}
/*=== COMPILE LOG ===
2025-06-28 15:22:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
