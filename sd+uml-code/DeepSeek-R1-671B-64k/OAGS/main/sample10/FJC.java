import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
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
        return Collections.unmodifiableList(artworks);
    }

    public void addArtwork(Artwork artwork) {
        if (artwork == null) {
            return;
        }
        if (!artworks.contains(artwork)) {
            artworks.add(artwork);
            artwork.setArtist(this);
        }
    }

    public void removeArtwork(Artwork artwork) {
        if (artwork != null) {
            artworks.remove(artwork);
        }
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    /**
     * Calculates the total price of all the artist's artworks.
     * @return The sum of prices of all artworks.
     */
    public double calculateTotalArtworksPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Retrieves the reward points of the artist's membership if it is valid during the specified period.
     * @param periodStart The start date of the period (inclusive).
     * @param periodEnd The end date of the period (inclusive).
     * @return The reward points if the membership is valid during the period; 0 otherwise.
     * @throws IllegalArgumentException if periodStart is after periodEnd.
     */
    public int getRewardPointsInPeriod(LocalDate periodStart, LocalDate periodEnd) {
        if (periodStart.isAfter(periodEnd)) {
            throw new IllegalArgumentException("periodStart must not be after periodEnd");
        }
        if (membership == null) {
            return 0;
        }
        LocalDate membershipStart = membership.getStartDate();
        LocalDate membershipEnd = membership.getEndDate();
        if (!membershipStart.isAfter(periodStart) && !membershipEnd.isBefore(periodEnd)) {
            return membership.getRewardPoint();
        }
        return 0;
    }

    /**
     * Counts the number of artworks in each category for the artist.
     * @return A map where keys are ArtworkCategory and values are the counts.
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        Map<ArtworkCategory, Integer> counts = new EnumMap<>(ArtworkCategory.class);
        for (Artwork artwork : artworks) {
            counts.merge(artwork.getCategory(), 1, Integer::sum);
        }
        return counts;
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
        if (artist != null && !artist.getArtworks().contains(this)) {
            artist.getArtworks().add(this);
        }
    }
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
/*=== COMPILE LOG ===
2025-06-27 12:28:58
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
