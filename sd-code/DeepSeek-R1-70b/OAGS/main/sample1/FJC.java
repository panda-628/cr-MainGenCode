import java.time.LocalDate;
import java.util.*;

enum Category {
    PAINTING, SCULPTURE, ARCHITECTURE
}

enum MembershipType {
    INDIVIDUAL, AGENCY, AGENCY_AFFILIATE
}

class Membership {
    private String id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoints;
    private MembershipType type;

public Membership() {
    }
    public Membership(String id, String startDate, String endDate, int rewardPoints, MembershipType type) {
        this.id = id;
        this.startDate = LocalDate.parse(startDate);
        this.endDate = LocalDate.parse(endDate);
        this.rewardPoints = rewardPoints;
        this.type = type;
    }

    public boolean isValidDuring(LocalDate date) {
        return !date.isBefore(startDate) && !date.isAfter(endDate);
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = LocalDate.parse(startDate); }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = LocalDate.parse(endDate); }
    public int getRewardPoints() { return rewardPoints; }
    public void setRewardPoints(int rewardPoints) { this.rewardPoints = rewardPoints; }
    public MembershipType getType() { return type; }
    public void setType(MembershipType type) { this.type = type; }
}

class Artwork {
    private String title;
    private String description;
    private Category category;
    private double price;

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
}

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
    public Artist(String name, String phone, String id, String email, String address, String gender) {
        this.name = name;
        this.phone = phone;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artworks = new ArrayList<>();
    }

    public void addArtwork(Artwork artwork) {
        this.artworks.add(artwork);
    }

    public void removeArtwork(Artwork artwork) {
        this.artworks.remove(artwork);
    }

    public double calculateTotalPrice() {
        return this.artworks.stream()
                .mapToDouble(Artwork::getPrice)
                .sum();
    }

    /**
     * Returns the reward points of the artist's membership if valid during the specified period.
     * @param periodStart the start date of the period
     * @param periodEnd the end date of the period
     * @return the reward points if membership is valid, otherwise 0
     */
    public int getRewardPointsInPeriod(LocalDate periodStart, LocalDate periodEnd) {
        if (membership == null) {
            return 0;
        }
        LocalDate earliest = periodStart.isBefore(periodEnd) ? periodStart : periodEnd;
        LocalDate latest = periodStart.isAfter(periodEnd) ? periodStart : periodEnd;
        return membership.isValidDuring(earliest) && membership.isValidDuring(latest) ? 
                membership.getRewardPoints() : 0;
    }

    /**
     * Counts the number of artworks in each category for this artist.
     * @return A map where keys are Category and values are counts
     */
    public Map<Category, Integer> countArtworksByCategory() {
        Map<Category, Integer> counts = new HashMap<>();
        for (Artwork artwork : artworks) {
            Category category = artwork.getCategory();
            counts.put(category, counts.getOrDefault(category, 0) + 1);
        }
        return counts;
    }

    // Getters and setters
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
}
/*=== COMPILE LOG ===
2025-06-29 19:10:44
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
