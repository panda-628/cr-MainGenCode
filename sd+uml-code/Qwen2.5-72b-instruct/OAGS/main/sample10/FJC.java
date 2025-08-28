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
     * Adds an artwork to the artist's collection.
     * @param artwork The artwork to add.
     */
    public void addArtwork(Artwork artwork) {
        if (!artworks.contains(artwork)) {
            artworks.add(artwork);
            artwork.setArtist(this); // Maintain bidirectional relationship
        }
    }

    /**
     * Calculates the total price of all artworks owned by the artist.
     * @return The total price of all artworks.
     */
    public double calculateTotalArtworkPrice() {
        double total = 0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Retrieves reward points within a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The reward points if the membership is valid during the period, otherwise -1.
     */
    public int getRewardPointsWithinPeriod(Date startDate, Date endDate) {
        if (membership == null || !membership.isValidDuringPeriod(startDate, endDate)) {
            return -1; // Membership invalid or not available
        }
        return membership.getRewardPoint();
    }

    /**
     * Counts the number of artworks by category.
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
    public void setArtist(Artist artist) { this.artist = artist; }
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
     * Checks if the membership is valid during a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return True if the membership is valid during the period, otherwise false.
     */
    public boolean isValidDuringPeriod(Date startDate, Date endDate) {
        return !(this.startDate.after(endDate) || this.endDate.before(startDate));
    }
}

 class OnlineArtGallerySystem {
    public static void main(String[] args) throws ParseException {
        // Example usage
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        // Create an artist
        Artist artist = new Artist();
        artist.setName("John Doe");
        artist.setPhoneNumber("123-456-7890");
        artist.setId("A001");
        artist.setEmail("john.doe@example.com");
        artist.setAddress("123 Art Lane");
        artist.setGender(Gender.MALE);

        // Create a membership
        Membership membership = new Membership();
        membership.setID("M001");
        membership.setStartDate(dateFormat.parse("2023-01-01"));
        membership.setEndDate(dateFormat.parse("2023-12-31"));
        membership.setRewardPoint(500);
        membership.setType(MembershipType.INDIVIDUAL);
        artist.setMembership(membership);

        // Create artworks
        Artwork artwork1 = new Artwork();
        artwork1.setTitle("Sunset");
        artwork1.setDescription("A beautiful sunset painting.");
        artwork1.setCategory(ArtworkCategory.PAINTING);
        artwork1.setPrice(1000);

        Artwork artwork2 = new Artwork();
        artwork2.setTitle("Statue");
        artwork2.setDescription("A marble sculpture.");
        artwork2.setCategory(ArtworkCategory.SCULPTURE);
        artwork2.setPrice(1500);

        // Add artworks to the artist
        artist.addArtwork(artwork1);
        artist.addArtwork(artwork2);

        // Calculate total artwork price
        System.out.println("Total Artwork Price: $" + artist.calculateTotalArtworkPrice());

        // Get reward points within a period
        Date startDate = dateFormat.parse("2023-06-01");
        Date endDate = dateFormat.parse("2023-06-30");
        System.out.println("Reward Points: " + artist.getRewardPointsWithinPeriod(startDate, endDate));

        // Count artworks by category
        Map<ArtworkCategory, Integer> categoryCount = artist.countArtworksByCategory();
        System.out.println("Artwork Category Count: " + categoryCount);
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:27:27
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
