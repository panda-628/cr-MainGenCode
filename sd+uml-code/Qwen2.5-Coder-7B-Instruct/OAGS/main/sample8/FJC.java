import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 enum Gender {
    MALE,
    FEMALE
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

    public double calculateTotalArtworkPrice() {
        /**
         * Calculate the total price of an artist's artworks.
         * @return Total price of all artworks.
         */
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }
}

 enum ArtworkCategory {
    PAINTING,
    SCULPTURE,
    ARCHITECTURE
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

    public boolean isWithinPeriod(Date startDate, Date endDate) {
        /**
         * Check if the membership is valid within the specified period.
         * @param startDate Start date of the period.
         * @param endDate End date of the period.
         * @return True if valid, false otherwise.
         */
        return this.startDate.before(endDate) && this.endDate.after(startDate);
    }

    public int getRewardPointsWithinPeriod(Date startDate, Date endDate) {
        /**
         * Get reward points within a specific period if the membership is valid.
         * @param startDate Start date of the period.
         * @param endDate End date of the period.
         * @return Reward points within the period.
         */
        if (isWithinPeriod(startDate, endDate)) {
            return rewardPoint;
        } else {
            throw new IllegalArgumentException("Membership is not valid within the specified period.");
        }
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:12:04
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
