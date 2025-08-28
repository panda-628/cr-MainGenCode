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

    /**
     * Adds an artwork to the artist's collection and establishes a bidirectional relationship.
     * @param artwork The artwork to be added.
     */
    public void addArtwork(Artwork artwork) {
        if (!artworks.contains(artwork)) {
            artworks.add(artwork);
            artwork.setArtist(this);
        }
    }

    /**
     * Calculates the total price of all artworks by the artist.
     * @return The total price of all artworks.
     */
    public double calculateTotalPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Counts the number of artworks in each category.
     * @return A map where keys are categories and values are counts.
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        Map<ArtworkCategory, Integer> categoryCount = new EnumMap<>(ArtworkCategory.class);
        for (ArtworkCategory category : ArtworkCategory.values()) {
            categoryCount.put(category, 0);
        }
        for (Artwork artwork : artworks) {
            ArtworkCategory category = artwork.getCategory();
            categoryCount.put(category, categoryCount.get(category) + 1);
        }
        return categoryCount;
    }

    /**
     * Retrieves reward points if the artist's membership is valid within the specified period.
     * @param startDate Start date of the period.
     * @param endDate End date of the period.
     * @return Reward points if valid; otherwise, -1.
     */
    public int getRewardPointsWithinPeriod(Date startDate, Date endDate) {
        if (membership == null || !isMembershipValid(startDate, endDate)) {
            return -1;
        }
        return membership.getRewardPoint();
    }

    private boolean isMembershipValid(Date startDate, Date endDate) {
        return !(membership.getStartDate().after(endDate) || membership.getEndDate().before(startDate));
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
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
        this.artist = artist;
    }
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

 class OnlineArtGallerySystem {
    public static void main(String[] args) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        // Create an artist
        Artist artist = new Artist();
        artist.setName("John Doe");
        artist.setPhoneNumber("1234567890");
        artist.setId("A001");
        artist.setEmail("john.doe@example.com");
        artist.setAddress("123 Art Street");
        artist.setGender(Gender.MALE);

        // Create artworks
        Artwork painting = new Artwork();
        painting.setTitle("Sunset");
        painting.setDescription("A beautiful sunset painting.");
        painting.setCategory(ArtworkCategory.PAINTING);
        painting.setPrice(500.0);

        Artwork sculpture = new Artwork();
        sculpture.setTitle("Statue");
        sculpture.setDescription("A marble statue.");
        sculpture.setCategory(ArtworkCategory.SCULPTURE);
        sculpture.setPrice(1000.0);

        // Add artworks to artist
        artist.addArtwork(painting);
        artist.addArtwork(sculpture);

        // Create membership
        Membership membership = new Membership();
        membership.setID("M001");
        membership.setStartDate(dateFormat.parse("2023-01-01"));
        membership.setEndDate(dateFormat.parse("2023-12-31"));
        membership.setRewardPoint(500);
        membership.setType(MembershipType.INDIVIDUAL);
        artist.setMembership(membership);

        // Computational requirements
        System.out.println("Total Price: " + artist.calculateTotalPrice());
        System.out.println("Artworks by Category: " + artist.countArtworksByCategory());
        System.out.println("Reward Points (2023-06-01 to 2023-06-30): " +
                artist.getRewardPointsWithinPeriod(dateFormat.parse("2023-06-01"), dateFormat.parse("2023-06-30")));
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:27:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
