import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 enum Category {
    PAINTING, SCULPTURE, ARCHITECTURE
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
}

abstract class Membership {
    private String id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoints;

public Membership() {
    }
    public Membership(String id, String startDate, String endDate, int rewardPoints) {
        this.id = id;
        this.startDate = LocalDate.parse(startDate);
        this.endDate = LocalDate.parse(endDate);
        this.rewardPoints = rewardPoints;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = LocalDate.parse(startDate);
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = LocalDate.parse(endDate);
    }

    public int getRewardPoints() {
        return rewardPoints;
    }

    public void setRewardPoints(int rewardPoints) {
        this.rewardPoints = rewardPoints;
    }
}

class IndividualMembership extends Membership {
public IndividualMembership() {
    }
    public IndividualMembership(String id, String startDate, String endDate, int rewardPoints) {
        super(id, startDate, endDate, rewardPoints);
    }
}

class AgencyMembership extends Membership {
public AgencyMembership() {
    }
    public AgencyMembership(String id, String startDate, String endDate, int rewardPoints) {
        super(id, startDate, endDate, rewardPoints);
    }
}

class AffiliateMembership extends Membership {
public AffiliateMembership() {
    }
    public AffiliateMembership(String id, String startDate, String endDate, int rewardPoints) {
        super(id, startDate, endDate, rewardPoints);
    }
}

 class Artist {
    private String id;
    private String name;
    private String phone;
    private String email;
    private String address;
    private String gender;
    private List<Membership> memberships;
    private List<Artwork> artworks;

    public Artist() {
        this.memberships = new ArrayList<>();
        this.artworks = new ArrayList<>();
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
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

    public void setMemberships(List<Membership> memberships) {
        this.memberships = memberships;
    }

    public List<Artwork> getArtworks() {
        return artworks;
    }

    public void setArtworks(List<Artwork> artworks) {
        this.artworks = artworks;
    }

    public void addMembership(Membership membership) {
        this.memberships.add(membership);
    }

    public void addArtwork(Artwork artwork) {
        this.artworks.add(artwork);
    }

    /**
     * Calculate the total price of all the artist's artworks.
     * @return The sum of the prices of all artworks.
     */
    public double calculateTotalPrice() {
        return this.artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Get the total reward points for the artist's memberships within a specific period.
     * @param periodStart The start date of the period in "yyyy-MM-dd" format.
     * @param periodEnd The end date of the period in "yyyy-MM-dd" format.
     * @return The total reward points from all valid memberships during the period.
     * @throws DateTimeException If the dates are not in the correct format.
     */
    public int getRewardPointsWithinPeriod(String periodStart, String periodEnd) {
        LocalDate start = LocalDate.parse(periodStart);
        LocalDate end = LocalDate.parse(periodEnd);
        int totalPoints = 0;
        for (Membership membership : this.memberships) {
            LocalDate mStart = membership.getStartDate();
            LocalDate mEnd = membership.getEndDate();
            if (!(mEnd.isBefore(start) || mStart.isAfter(end))) {
                totalPoints += membership.getRewardPoints();
            }
        }
        return totalPoints;
    }

    /**
     * Count the number of artworks in each category for the artist.
     * @return A map where the key is the category and the value is the count.
     */
    public Map<Category, Integer> countArtworksByCategory() {
        Map<Category, Integer> counts = new HashMap<>();
        for (Artwork artwork : this.artworks) {
            Category category = artwork.getCategory();
            counts.put(category, counts.getOrDefault(category, 0) + 1);
        }
        return counts;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:12:28
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
