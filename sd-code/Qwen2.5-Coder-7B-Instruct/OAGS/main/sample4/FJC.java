import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an artist with artworks and memberships.
 */
 class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private String gender;
    private List<Membership> memberships;
    private List<Artwork> artworks;

public Artist() {
        this.memberships = new ArrayList<>();
        this.artworks = new ArrayList<>();
    }
    public Artist(String name, String phoneNumber, String id, String email, String address, String gender) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.memberships = new ArrayList<>();
        this.artworks = new ArrayList<>();
    }

    // Getters and Setters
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

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public List<Membership> getMemberships() {
        return memberships;
    }

    public void addMembership(Membership membership) {
        this.memberships.add(membership);
        membership.setArtist(this);
    }

    public void removeMembership(Membership membership) {
        this.memberships.remove(membership);
        membership.setArtist(null);
    }

    public List<Artwork> getArtworks() {
        return artworks;
    }

    public void addArtwork(Artwork artwork) {
        this.artworks.add(artwork);
        artwork.setArtist(this);
    }

    public void removeArtwork(Artwork artwork) {
        this.artworks.remove(artwork);
        artwork.setArtist(null);
    }

    /**
     * Calculate the total price of an artist’s artworks.
     * @return Total price of all artworks.
     */
    public double calculateTotalPrice() {
        double total = 0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Get reward points within a specific period.
     * @param startDate Start date of the period.
     * @param endDate End date of the period.
     * @return Total reward points within the specified period.
     */
    public int getRewardPointsWithinPeriod(Date startDate, Date endDate) {
        int totalPoints = 0;
        for (Membership membership : memberships) {
            if (membership.isValidMembership(startDate, endDate)) {
                totalPoints += membership.getRewardPoints();
            }
        }
        return totalPoints;
    }

    /**
     * Count an artist’s artworks by category.
     * @return Map of categories and their counts.
     */
    public Map<String, Integer> countArtworksByCategory() {
        Map<String, Integer> countMap = new HashMap<>();
        for (Artwork artwork : artworks) {
            String category = artwork.getCategory();
            countMap.put(category, countMap.getOrDefault(category, 0) + 1);
        }
        return countMap;
    }
}

/**
 * Represents a membership of an artist.
 */
 class Membership {
    private String id;
    private Date startDate;
    private Date endDate;
    private int rewardPoints;
    private Artist artist;

public Membership() {
    }
    public Membership(String id, Date startDate, Date endDate, int rewardPoints) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public int getRewardPoints() {
        return rewardPoints;
    }

    public void setRewardPoints(int rewardPoints) {
        this.rewardPoints = rewardPoints;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    /**
     * Check if the membership is valid within a specific period.
     * @param startDate Start date of the period.
     * @param endDate End date of the period.
     * @return True if the membership is valid, false otherwise.
     */
    public boolean isValidMembership(Date startDate, Date endDate) {
        return this.startDate.before(startDate) && this.endDate.after(endDate);
    }
}

/**
 * Represents an artwork created by an artist.
 */
 class Artwork {
    private String title;
    private String description;
    private String category;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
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
/*=== COMPILE LOG ===
2025-06-29 22:44:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
