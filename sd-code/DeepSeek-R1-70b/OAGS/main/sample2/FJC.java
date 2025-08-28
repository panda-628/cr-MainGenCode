import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Long;

/**
 * Represents an artist in the Online Art Gallery System.
 */
class Artist {
    private String name;
    private String phone;
    private String id;
    private String email;
    private String address;
    private String gender;
    private List<Artwork> artworks;
    private Membership membership;

    public Artist() {
        this.artworks = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public List<Artwork> getArtworks() { return artworks; }
    public void setArtworks(List<Artwork> artworks) { this.artworks = artworks; }
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }

    /**
     * Adds an artwork to the artist's collection and sets the artist for the artwork.
     * @param artwork The artwork to be added.
     */
    public void addArtwork(Artwork artwork) {
        this.artworks.add(artwork);
        artwork.setArtist(this);
    }

    /**
     * Calculates the total price of all the artist's artworks.
     * @return The total price as a double.
     */
    public double calculateTotalPrice() {
        double totalPrice = 0.0;
        for (Artwork artwork : artworks) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    /**
     * Retrieves the artist's reward points if their membership is valid during the specified period.
     * @param periodStart The start date of the period in "yyyy-MM-dd" format.
     * @param periodEnd The end date of the period in "yyyy-MM-dd" format.
     * @return The reward points if the membership is valid during the period, otherwise 0.
     * @throws IllegalArgumentException If the start date is after the end date.
     * @throws DateTimeException If the date format is invalid.
     */
    public int getRewardPointsInPeriod(String periodStart, String periodEnd) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate start = LocalDate.parse(periodStart, formatter);
        LocalDate end = LocalDate.parse(periodEnd, formatter);

        if (start.isAfter(end)) {
            throw new IllegalArgumentException("Start date cannot be after end date.");
        }

        if (membership != null && membership.isMembershipValidDuringPeriod(start, end)) {
            return membership.getRewardPoints();
        } else {
            return 0;
        }
    }

    /**
     * Counts the number of artworks the artist has in each category.
     * @return A map where the key is the category and the value is the count of artworks in that category.
     */
    public Map<Category, Long> countArtworksByCategory() {
        Map<Category, Long> categoryCount = new HashMap<>();
        categoryCount.put(Category.PAINTING, 0L);
        categoryCount.put(Category.SCULPTURE, 0L);
        categoryCount.put(Category.ARCHITECTURE, 0L);

        for (Artwork artwork : artworks) {
            Category category = artwork.getCategory();
            categoryCount.put(category, categoryCount.get(category) + 1);
        }
        return categoryCount;
    }
}

/**
 * Represents a membership for an artist.
 */
class Membership {
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoints;

    // Getters and Setters
public Membership() {
    }
    public String getStartDate() {
        return startDate != null ? startDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) : null;
    }
    public void setStartDate(String startDate) {
        this.startDate = LocalDate.parse(startDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }
    public String getEndDate() {
        return endDate != null ? endDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) : null;
    }
    public void setEndDate(String endDate) {
        this.endDate = LocalDate.parse(endDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }
    public int getRewardPoints() { return rewardPoints; }
    public void setRewardPoints(int rewardPoints) { this.rewardPoints = rewardPoints; }

    /**
     * Checks if the membership is valid during the specified period.
     * @param periodStart The start date of the period to check.
     * @param periodEnd The end date of the period to check.
     * @return True if the membership period overlaps with the specified period, false otherwise.
     */
    public boolean isMembershipValidDuringPeriod(LocalDate periodStart, LocalDate periodEnd) {
        return !periodStart.isAfter(this.endDate) && !periodEnd.isBefore(this.startDate);
    }
}

/**
 * Represents an artwork in the gallery.
 */
class Artwork {
    private String title;
    private String description;
    private Category category;
    private double price;
    private Artist artist;

    // Getters and Setters
public Artwork() {
    }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public Artist getArtist() { return artist; }
    public void setArtist(Artist artist) { this.artist = artist; }
}

/**
 * Enumerates the possible categories of artwork.
 */
enum Category {
    PAINTING,
    SCULPTURE,
    ARCHITECTURE
}
/*=== COMPILE LOG ===
2025-06-29 19:05:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OAGS_sample2\src\FJC.java:7: 错误: 找不到符号
import java.util.Long;
                ^
  符号:   类 Long
  位置: 程序包 java.util
1 个错误
=== END COMPILE LOG ===*/
