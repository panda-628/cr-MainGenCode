import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

 class Artist {
    private String id;
    private String name;
    private String phoneNumber;
    private String email;
    private String address;
    private String gender;
    private Membership membership;
    private List<Artwork> artworks = new ArrayList<>();

public Artist() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public List<Artwork> getArtworks() {
        return artworks;
    }

    public void setArtworks(List<Artwork> artworks) {
        this.artworks = artworks;
    }

    /**
     * Adds an artwork to the artist's collection and sets the artist reference in the artwork.
     * @param artwork The artwork to add.
     */
    public void addArtwork(Artwork artwork) {
        if (artwork != null && !artworks.contains(artwork)) {
            artworks.add(artwork);
            artwork.setArtist(this);
        }
    }

    /**
     * Removes an artwork from the artist's collection and clears the artist reference in the artwork.
     * @param artwork The artwork to remove.
     */
    public void removeArtwork(Artwork artwork) {
        if (artwork != null && artworks.remove(artwork)) {
            artwork.setArtist(null);
        }
    }

    /**
     * Calculates the total price of all artworks of this artist.
     * 
     * @return The sum of prices of all artworks as a double value.
     */
    public double calculateTotalPrice() {
        double total = 0.0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Retrieves the reward points of the artist's membership if the membership is valid 
     * during the entire specified period (inclusive of boundary dates).
     * 
     * @param startDateStr The start date of the period in "yyyy-MM-dd" format.
     * @param endDateStr The end date of the period in "yyyy-MM-dd" format.
     * @return The reward points of the membership if valid for the entire period; 
     *         otherwise, returns 0.
     * @throws DateTimeParseException if the provided date strings are not in the correct format.
     */
    public int getRewardPointsInPeriod(String startDateStr, String endDateStr) throws DateTimeParseException {
        if (membership == null) {
            return 0;
        }
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate periodStart = LocalDate.parse(startDateStr, formatter);
        LocalDate periodEnd = LocalDate.parse(endDateStr, formatter);
        LocalDate membershipStart = LocalDate.parse(membership.getStartDate(), formatter);
        LocalDate membershipEnd = LocalDate.parse(membership.getEndDate(), formatter);
        
        // Check if membership covers the entire period (inclusive)
        if (!membershipStart.isAfter(periodStart) && !membershipEnd.isBefore(periodEnd)) {
            return membership.getRewardPoints();
        }
        return 0;
    }

    /**
     * Counts the number of artworks in each category for this artist.
     * 
     * @return A map with keys as categories (PAINTING, SCULPTURE, ARCHITECTURE) and 
     *         values as counts. All categories are included even if count is zero.
     */
    public Map<Category, Integer> countArtworksByCategory() {
        Map<Category, Integer> categoryCounts = new EnumMap<>(Category.class);
        Arrays.stream(Category.values()).forEach(cat -> categoryCounts.put(cat, 0));
        
        for (Artwork artwork : artworks) {
            Category cat = artwork.getCategory();
            categoryCounts.put(cat, categoryCounts.get(cat) + 1);
        }
        return categoryCounts;
    }
}

class Artwork {
    private String title;
    private String description;
    private Category category;
    private double price;
    private Artist artist;

public Artwork() {
    }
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

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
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
    private String id;
    private String startDate;
    private String endDate;
    private int rewardPoints;
    private MembershipType type;

public Membership() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public int getRewardPoints() {
        return rewardPoints;
    }

    public void setRewardPoints(int rewardPoints) {
        this.rewardPoints = rewardPoints;
    }

    public MembershipType getType() {
        return type;
    }

    public void setType(MembershipType type) {
        this.type = type;
    }
}

enum Category {
    PAINTING, SCULPTURE, ARCHITECTURE
}

enum MembershipType {
    INDIVIDUAL, AGENCY, AGENCY_AFFILIATE
}
/*=== COMPILE LOG ===
2025-06-30 19:33:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
