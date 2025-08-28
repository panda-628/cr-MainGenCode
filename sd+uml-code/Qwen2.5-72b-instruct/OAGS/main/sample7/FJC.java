import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Enum representing the gender of an artist.
 */
enum Gender {
    MALE, FEMALE
}

/**
 * Enum representing the category of an artwork.
 */
enum ArtworkCategory {
    PAINTING, SCULPTURE, ARCHITECTURE
}

/**
 * Enum representing the type of membership.
 */
enum MembershipType {
    INDIVIDUAL, AGENCY, AGENCY_AFFILIATE
}

/**
 * Class representing an artist in the online art gallery system.
 */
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

    public List<Artwork> getArtworks() { return new ArrayList<>(artworks); }

    /**
     * Adds an artwork to the artist's collection.
     * Ensures bidirectional relationship by setting the artist in the artwork.
     * @param artwork The artwork to be added.
     */
    public void addArtwork(Artwork artwork) {
        if (!artworks.contains(artwork)) {
            artworks.add(artwork);
            artwork.setArtist(this);
        }
    }

    /**
     * Calculates the total price of all artworks created by the artist.
     * @return The total price of the artist's artworks.
     */
    public double calculateTotalPriceOfArtworks() {
        double totalPrice = 0;
        for (Artwork artwork : artworks) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    /**
     * Counts the number of artworks created by the artist, grouped by category.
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

    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
}

/**
 * Class representing an artwork in the online art gallery system.
 */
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
     * Sets the artist for the artwork.
     * Ensures bidirectional relationship by adding the artwork to the artist's collection.
     * @param artist The artist to be associated with the artwork.
     */
    public void setArtist(Artist artist) {
        if (this.artist != artist) {
            if (this.artist != null) {
                this.artist.getArtworks().remove(this);
            }
            this.artist = artist;
            if (artist != null && !artist.getArtworks().contains(this)) {
                artist.addArtwork(this);
            }
        }
    }
}

/**
 * Class representing a membership in the online art gallery system.
 */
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
     * Checks if the membership is valid during a specific period.
     * @param start The start date of the period.
     * @param end The end date of the period.
     * @return True if the membership is valid during the period, false otherwise.
     */
    public boolean isValidDuringPeriod(Date start, Date end) {
        return !(start.after(endDate) || end.before(startDate));
    }
}

/**
 * Utility class for computational requirements.
 */
 class OnlineArtGallerySystem {
    /**
     * Calculates the total price of an artist's artworks.
     * @param artist The artist whose artworks' total price is to be calculated.
     * @return The total price of the artist's artworks.
     */
    public static double calculateTotalPriceOfArtworks(Artist artist) {
        return artist.calculateTotalPriceOfArtworks();
    }

    /**
     * Gets the reward points of an artist's membership within a specific period.
     * @param artist The artist whose reward points are to be retrieved.
     * @param start The start date of the period.
     * @param end The end date of the period.
     * @return The reward points if the membership is valid during the period, 0 otherwise.
     */
    public static int getRewardPointsWithinPeriod(Artist artist, Date start, Date end) {
        Membership membership = artist.getMembership();
        if (membership != null && membership.isValidDuringPeriod(start, end)) {
            return membership.getRewardPoint();
        }
        return 0;
    }

    /**
     * Counts the number of artworks created by an artist, grouped by category.
     * @param artist The artist whose artworks are to be counted.
     * @return A map where keys are categories and values are counts.
     */
    public static Map<ArtworkCategory, Integer> countArtworksByCategory(Artist artist) {
        return artist.countArtworksByCategory();
    }

    public static void main(String[] args) {
        // Example usage
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        try {
            // Create an artist
            Artist artist = new Artist();
            artist.setName("John Doe");
            artist.setGender(Gender.MALE);

            // Create artworks
            Artwork painting = new Artwork();
            painting.setTitle("Sunset");
            painting.setCategory(ArtworkCategory.PAINTING);
            painting.setPrice(500.0);

            Artwork sculpture = new Artwork();
            sculpture.setTitle("Statue");
            sculpture.setCategory(ArtworkCategory.SCULPTURE);
            sculpture.setPrice(1000.0);

            // Add artworks to the artist
            artist.addArtwork(painting);
            artist.addArtwork(sculpture);

            // Create a membership
            Membership membership = new Membership();
            membership.setID("M123");
            membership.setStartDate(dateFormat.parse("2023-01-01"));
            membership.setEndDate(dateFormat.parse("2023-12-31"));
            membership.setRewardPoint(500);
            membership.setType(MembershipType.INDIVIDUAL);

            artist.setMembership(membership);

            // Calculate total price of artworks
            System.out.println("Total Price: " + calculateTotalPriceOfArtworks(artist));

            // Get reward points within a period
            Date start = dateFormat.parse("2023-06-01");
            Date end = dateFormat.parse("2023-06-30");
            System.out.println("Reward Points: " + getRewardPointsWithinPeriod(artist, start, end));

            // Count artworks by category
            Map<ArtworkCategory, Integer> categoryCount = countArtworksByCategory(artist);
            System.out.println("Artwork Counts: " + categoryCount);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:27:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
