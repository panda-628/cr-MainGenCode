import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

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
        if (artwork != null && !artworks.contains(artwork)) {
            artworks.add(artwork);
            if (artwork.getArtist() != this) {
                artwork.setArtist(this);
            }
        }
    }

    public void removeArtwork(Artwork artwork) {
        if (artwork != null && artworks.remove(artwork)) {
            if (artwork.getArtist() == this) {
                artwork.setArtist(null);
            }
        }
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    /**
     * Calculates the total price of all artworks created by this artist.
     * @return Sum of all artwork prices as a double value.
     */
    public double calculateTotalArtworkPrice() {
        return artworks.stream()
                .mapToDouble(Artwork::getPrice)
                .sum();
    }

    /**
     * Retrieves reward points if the membership is active during the specified period.
     * @param periodStart Start date in "yyyy-MM-dd" format
     * @param periodEnd End date in "yyyy-MM-dd" format
     * @return Reward points if valid, 0 otherwise
     * @throws IllegalArgumentException For invalid date formats or invalid period range
     * @throws IllegalStateException If artist has no membership
     */
    public int getRewardPointsForPeriod(String periodStart, String periodEnd) {
        if (membership == null) {
            throw new IllegalStateException("Artist has no active membership");
        }

        try {
            LocalDate start = LocalDate.parse(periodStart);
            LocalDate end = LocalDate.parse(periodEnd);
            LocalDate membershipStart = LocalDate.parse(membership.getStartDate());
            LocalDate membershipEnd = LocalDate.parse(membership.getEndDate());

            if (start.isAfter(end)) {
                throw new IllegalArgumentException("Invalid date range");
            }

            boolean isValid = !membershipStart.isAfter(end) && !membershipEnd.isBefore(start);
            return isValid ? membership.getRewardPoint() : 0;
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid date format", e);
        }
    }

    /**
     * Counts artworks grouped by their category.
     * @return Map with ArtworkCategory keys and count values
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        Map<ArtworkCategory, Integer> categoryCounts = new EnumMap<>(ArtworkCategory.class);
        for (Artwork artwork : artworks) {
            ArtworkCategory category = artwork.getCategory();
            categoryCounts.put(category, categoryCounts.getOrDefault(category, 0) + 1);
        }
        return categoryCounts;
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
            previousArtist.removeArtwork(this);
        }

        if (artist != null) {
            artist.addArtwork(this);
        }
    }
}

class Membership {
    private String ID;
    private String startDate;
    private String endDate;
    private int rewardPoint;
    private MembershipType type;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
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

enum Gender { MALE, FEMALE }
enum ArtworkCategory { PAINTING, SCULPTURE, ARCHITECTURE }
enum MembershipType { INDIVIDUAL, AGENCY, AGENCY_AFFILIATE }
/*=== COMPILE LOG ===
2025-06-27 12:28:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
