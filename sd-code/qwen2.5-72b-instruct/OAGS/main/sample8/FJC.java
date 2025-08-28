import java.time.LocalDate;
import java.util.*;

/**
 * Represents an Artist in the Online Art Gallery System.
 */
 class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private String gender;
    private Membership membership;
    private List<Artwork> artworks;

public Artist() {
        this.artworks = new ArrayList<>();
    }
    public Artist(String name, String phoneNumber, String id, String email, String address, String gender) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artworks = new ArrayList<>();
    }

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

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }

    public List<Artwork> getArtworks() { return Collections.unmodifiableList(artworks); }

    /**
     * Adds an artwork to the artist's collection.
     * @param artwork The artwork to be added.
     */
    public void addArtwork(Artwork artwork) {
        if (!artworks.contains(artwork)) {
            artworks.add(artwork);
            artwork.setArtist(this);
        }
    }

    /**
     * Removes an artwork from the artist's collection.
     * @param artwork The artwork to be removed.
     */
    public void removeArtwork(Artwork artwork) {
        if (artworks.contains(artwork)) {
            artworks.remove(artwork);
            artwork.setArtist(null);
        }
    }

    /**
     * Calculate the total price of an artist’s artworks.
     * @return The total price of all artworks.
     */
    public double calculateTotalPriceOfArtworks() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Count an artist’s artworks by category.
     * @return A map where keys are categories and values are counts.
     */
    public Map<String, Integer> countArtworksByCategory() {
        Map<String, Integer> categoryCounts = new HashMap<>();
        for (Artwork artwork : artworks) {
            String category = artwork.getCategory();
            categoryCounts.put(category, categoryCounts.getOrDefault(category, 0) + 1);
        }
        return categoryCounts;
    }
}

/**
 * Represents an Artwork created by an artist.
 */
 class Artwork {
    private String title;
    private String description;
    private String category; // painting, sculpture, architecture
    private double price;
    private Artist artist;

public Artwork() {
    }
    public Artwork(String title, String description, String category, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public Artist getArtist() { return artist; }
    public void setArtist(Artist artist) { this.artist = artist; }
}

/**
 * Abstract class representing a membership.
 */
public abstract class Membership {
    private String id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoints;

public Membership() {
    }
    public Membership(String id, LocalDate startDate, LocalDate endDate, int rewardPoints) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public int getRewardPoints() { return rewardPoints; }
    public void setRewardPoints(int rewardPoints) { this.rewardPoints = rewardPoints; }

    /**
     * Checks if the membership is valid during a specific period.
     * @param periodStart The start date of the period.
     * @param periodEnd The end date of the period.
     * @return True if the membership is valid during the period, false otherwise.
     */
    public boolean isValidDuringPeriod(LocalDate periodStart, LocalDate periodEnd) {
        return !periodStart.isAfter(endDate) && !periodEnd.isBefore(startDate);
    }
}

/**
 * Concrete class representing an Individual Membership.
 */
 class IndividualMembership extends Membership {
public IndividualMembership() {
    }
    public IndividualMembership(String id, LocalDate startDate, LocalDate endDate, int rewardPoints) {
        super(id, startDate, endDate, rewardPoints);
    }
}

/**
 * Computational Utility Class.
 */
 class ArtGalleryUtils {

    /**
     * Get reward points within a specific period.
     * @param artist The artist whose membership is being checked.
     * @param periodStart The start date of the period.
     * @param periodEnd The end date of the period.
     * @return The reward points if the membership is valid, or -1 if invalid.
     */
public ArtGalleryUtils() {
    }
    public static int getRewardPointsWithinPeriod(Artist artist, LocalDate periodStart, LocalDate periodEnd) {
        Membership membership = artist.getMembership();
        if (membership != null && membership.isValidDuringPeriod(periodStart, periodEnd)) {
            return membership.getRewardPoints();
        }
        return -1; // Invalid membership
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:17:47
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\OAGS_sample8\src\FJC.java:132: 错误: 类 Membership 是公共的, 应在名为 Membership.java 的文件中声明
public abstract class Membership {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Membership() {
}
