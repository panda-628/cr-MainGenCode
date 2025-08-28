import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

enum Gender {
    MALE, FEMALE
}

enum ArtworkCategory {
    PAINTING, SCULPTURE, ARCHITECTURE
}

enum MembershipType {
    INDIVIDUAL, AGENCY, AGENCY_AFFILIATE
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

    // Getters and Setters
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

    public List<Artwork> getArtworks() { return artworks; }

    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }

    /**
     * Adds an artwork to the artist's collection and updates the artwork's artist reference.
     * @param artwork The artwork to add.
     */
    public void addArtwork(Artwork artwork) {
        if (!artworks.contains(artwork)) {
            artworks.add(artwork);
            artwork.setArtist(this);
        }
    }

    /**
     * Removes an artwork from the artist's collection and clears the artwork's artist reference.
     * @param artwork The artwork to remove.
     */
    public void removeArtwork(Artwork artwork) {
        if (artworks.contains(artwork)) {
            artworks.remove(artwork);
            artwork.setArtist(null);
        }
    }

    /**
     * Calculate the total price of an artist’s artworks.
     * @return The total price of all artworks owned by the artist.
     */
    public double calculateTotalPriceOfArtworks() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Counts the number of artworks in each category for the artist.
     * @return A map where keys are categories and values are counts.
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        Map<ArtworkCategory, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artworks) {
            ArtworkCategory category = artwork.getCategory();
            categoryCount.put(category, categoryCount.getOrDefault(category, 0) + 1);
        }
        return categoryCount;
    }
}

class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public ArtworkCategory getCategory() { return category; }
    public void setCategory(ArtworkCategory category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public Artist getArtist() { return artist; }

    /**
     * Sets the artist for this artwork and updates the artist's artwork list.
     * @param artist The artist to associate with this artwork.
     */
    public void setArtist(Artist artist) {
        if (this.artist != null && this.artist.getArtworks().contains(this)) {
            this.artist.removeArtwork(this);
        }
        this.artist = artist;
        if (artist != null && !artist.getArtworks().contains(this)) {
            artist.addArtwork(this);
        }
    }
}

class Membership {
    private String ID;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    // Getters and Setters
    public String getID() { return ID; }
    public void setID(String ID) { this.ID = ID; }

    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }

    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }

    public int getRewardPoint() { return rewardPoint; }
    public void setRewardPoint(int rewardPoint) { this.rewardPoint = rewardPoint; }

    public MembershipType getType() { return type; }
    public void setType(MembershipType type) { this.type = type; }

    /**
     * Checks if the membership is valid within a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return True if the membership is valid during the period, false otherwise.
     */
    public boolean isValidDuringPeriod(Date startDate, Date endDate) {
        return !(this.endDate.before(startDate) || this.startDate.after(endDate));
    }
}

 class OnlineArtGallerySystem {
    /**
     * Gets the reward points of an artist's membership within a specific period.
     * @param artist The artist whose reward points are to be calculated.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The reward points if the membership is valid during the period, or -1 if invalid.
     */
    public static int getRewardPointsWithinPeriod(Artist artist, Date startDate, Date endDate) {
        Membership membership = artist.getMembership();
        if (membership != null && membership.isValidDuringPeriod(startDate, endDate)) {
            return membership.getRewardPoint();
        }
        return -1; // Invalid membership
    }

    public static void main(String[] args) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        // Example usage
        Artist artist = new Artist();
        artist.setName("John Doe");
        artist.setPhoneNumber("1234567890");
        artist.setEmail("john.doe@example.com");

        Membership membership = new Membership();
        membership.setID("M123");
        membership.setStartDate(dateFormat.parse("2023-01-01"));
        membership.setEndDate(dateFormat.parse("2023-12-31"));
        membership.setRewardPoint(500);
        membership.setType(MembershipType.INDIVIDUAL);
        artist.setMembership(membership);

        Artwork artwork1 = new Artwork();
        artwork1.setTitle("Sunset");
        artwork1.setDescription("A beautiful sunset painting.");
        artwork1.setCategory(ArtworkCategory.PAINTING);
        artwork1.setPrice(1000.0);

        Artwork artwork2 = new Artwork();
        artwork2.setTitle("Statue");
        artwork2.setDescription("A marble sculpture.");
        artwork2.setCategory(ArtworkCategory.SCULPTURE);
        artwork2.setPrice(1500.0);

        artist.addArtwork(artwork1);
        artist.addArtwork(artwork2);

        System.out.println("Total Price of Artworks: " + artist.calculateTotalPriceOfArtworks());
        System.out.println("Artworks by Category: " + artist.countArtworksByCategory());

        Date periodStart = dateFormat.parse("2023-06-01");
        Date periodEnd = dateFormat.parse("2023-06-30");
        System.out.println("Reward Points in Period: " + getRewardPointsWithinPeriod(artist, periodStart, periodEnd));
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:27:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
