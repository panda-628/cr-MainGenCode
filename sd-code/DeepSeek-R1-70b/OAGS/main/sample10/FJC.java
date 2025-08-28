import java.time.LocalDate;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an artist in the system.
 */
class Artist {
    private String id;
    private String name;
    private String phone;
    private String email;
    private String address;
    private String gender;
    private List<Artwork> artworks;
    private Membership membership;

public Artist() {
        this.artworks = new ArrayList<>();
    }
    public Artist(String id, String name, String phone, String email, String address, String gender) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artworks = new ArrayList<>();
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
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

    public void addArtwork(Artwork artwork) {
        this.artworks.add(artwork);
        artwork.setArtist(this);
    }

    /**
     * Calculate the total price of all artworks by this artist.
     * @return The total price of all artworks.
     */
    public double calculateTotalPrice() {
        double totalPrice = 0.0;
        for (Artwork artwork : artworks) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    /**
     * Count the number of artworks in each category.
     * @return A map where keys are categories and values are counts.
     */
    public Map<Artwork.Category, Integer> getCountByCategory() {
        EnumMap<Artwork.Category, Integer> countMap = new EnumMap<>(Artwork.Category.class);
        for (Artwork.Category category : Artwork.Category.values()) {
            countMap.put(category, 0);
        }
        for (Artwork artwork : artworks) {
            Artwork.Category category = artwork.getCategory();
            countMap.put(category, countMap.get(category) + 1);
        }
        return countMap;
    }
}

/**
 * Represents a membership for an artist.
 */
class Membership {
    private String id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoints;
    private Type type;

public Membership() {
    }
    public Membership(String id, LocalDate startDate, LocalDate endDate, int rewardPoints, Type type) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
        this.type = type;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public int getRewardPoints() { return rewardPoints; }
    public void setRewardPoints(int rewardPoints) { this.rewardPoints = rewardPoints; }
    public Type getType() { return type; }
    public void setType(Type type) { this.type = type; }

    /**
     * Check if the membership is valid during the specified period and return reward points.
     * @param periodStart The start date of the period.
     * @param periodEnd The end date of the period.
     * @return The reward points if the membership is valid during the period.
     */
    public int getRewardPoints(LocalDate periodStart, LocalDate periodEnd) {
        if (periodEnd.isBefore(this.startDate) || periodStart.isAfter(this.endDate)) {
            return 0;
        }
        return this.rewardPoints;
    }

 enum Type {
        INDIVIDUAL,
        AGENCY,
        AFFILIATE
    }
}

/**
 * Represents an artwork in the system.
 */
class Artwork {
    private String title;
    private String description;
    private Category category;
    private double price;
    private Artist artist;

public Artwork() {
    }
    public Artwork(String title, String description, Category category, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
    }

    // Getters and setters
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

 enum Category {
        PAINTING,
        SCULPTURE,
        ARCHITECTURE
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:10:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
