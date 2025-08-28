import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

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
     * @param artwork The artwork to be added.
     */
    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
        artwork.setArtist(this); // Maintain bidirectional relationship
    }

    /**
     * Removes an artwork from the artist's collection.
     * @param artwork The artwork to be removed.
     */
    public void removeArtwork(Artwork artwork) {
        artworks.remove(artwork);
        artwork.setArtist(null); // Clear back-reference
    }

    /**
     * Calculate the total price of an artist’s artworks.
     * @return The sum of prices of all artworks.
     */
    public double calculateTotalPriceOfArtworks() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Count the number of artworks in each category.
     * @return A map where keys are categories and values are counts.
     */
    public Map<ArtworkCategory, Integer> countArtworksByCategory() {
        Map<ArtworkCategory, Integer> categoryCount = new HashMap<>();
        for (ArtworkCategory category : ArtworkCategory.values()) {
            categoryCount.put(category, 0);
        }
        for (Artwork artwork : artworks) {
            categoryCount.put(artwork.getCategory(), categoryCount.get(artwork.getCategory()) + 1);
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
     * Checks if the membership is valid within a specific period.
     * @param periodStart The start date of the period.
     * @param periodEnd The end date of the period.
     * @return True if the membership is valid during the period, false otherwise.
     */
    public boolean isValidMembership(Date periodStart, Date periodEnd) {
        return !periodStart.after(endDate) && !periodEnd.before(startDate);
    }
}

 class OnlineArtGallerySystem {
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    /**
     * Get reward points within a specific period.
     * @param artist The artist whose membership is being checked.
     * @param periodStart The start date of the period.
     * @param periodEnd The end date of the period.
     * @return The reward points if the membership is valid during the period, or -1 if invalid.
     * @throws IllegalArgumentException If the dates are invalid.
     */
    public static int getRewardPointsWithinPeriod(Artist artist, String periodStart, String periodEnd) {
        try {
            Date startDate = dateFormat.parse(periodStart);
            Date endDate = dateFormat.parse(periodEnd);
            Membership membership = artist.getMembership();
            if (membership != null && membership.isValidMembership(startDate, endDate)) {
                return membership.getRewardPoint();
            }
            return -1; // Invalid membership
        } catch (ParseException e) {
            throw new IllegalArgumentException("Invalid date format. Expected format: yyyy-MM-dd");
        }
    }

    public static void main(String[] args) {
        // Example usage
        Artist artist = new Artist();
        artist.setName("John Doe");
        artist.setMembership(new Membership());
        artist.getMembership().setID("M123");
        artist.getMembership().setStartDate(dateFormat.parse("2023-01-01"));
        artist.getMembership().setEndDate(dateFormat.parse("2023-12-31"));
        artist.getMembership().setRewardPoint(500);

        Artwork artwork1 = new Artwork();
        artwork1.setTitle("Sunset");
        artwork1.setCategory(ArtworkCategory.PAINTING);
        artwork1.setPrice(1000);

        Artwork artwork2 = new Artwork();
        artwork2.setTitle("Statue");
        artwork2.setCategory(ArtworkCategory.SCULPTURE);
        artwork2.setPrice(2000);

        artist.addArtwork(artwork1);
        artist.addArtwork(artwork2);

        System.out.println("Total Price of Artworks: " + artist.calculateTotalPriceOfArtworks());
        System.out.println("Artworks by Category: " + artist.countArtworksByCategory());
        System.out.println("Reward Points: " + getRewardPointsWithinPeriod(artist, "2023-06-01", "2023-06-30"));
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:27:24
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OAGS_sample14\src\FJC.java:182: 错误: 未报告的异常错误ParseException; 必须对其进行捕获或声明以便抛出
        artist.getMembership().setStartDate(dateFormat.parse("2023-01-01"));
                                                            ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OAGS_sample14\src\FJC.java:183: 错误: 未报告的异常错误ParseException; 必须对其进行捕获或声明以便抛出
        artist.getMembership().setEndDate(dateFormat.parse("2023-12-31"));
                                                          ^
2 个错误
=== END COMPILE LOG ===*/
