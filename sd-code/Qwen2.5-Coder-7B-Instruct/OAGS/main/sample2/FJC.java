import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an artist with their personal information and artworks.
 */
 class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private String gender;
    private List<Artwork> artworks;
    private Membership membership;

    // Getters and Setters
public Artist() {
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

    public List<Artwork> getArtworks() {
        return artworks;
    }

    public void setArtworks(List<Artwork> artworks) {
        this.artworks = artworks;
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    /**
     * Calculate the total price of an artist’s artworks.
     * @return Total price of the artworks.
     */
    public double getTotalPriceOfArtworks() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Get reward points within a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return Reward points within the specified period.
     */
    public int getRewardPointsWithinPeriod(LocalDate startDate, LocalDate endDate) {
        if (membership != null && membership.isValidDuringPeriod(startDate, endDate)) {
            return membership.getRewardPoints();
        }
        return 0;
    }

    /**
     * Count an artist’s artworks by category.
     * @return A map of category to the count of artworks in that category.
     */
    public Map<String, Integer> countArtworksByCategory() {
        Map<String, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artworks) {
            String category = artwork.getCategory();
            categoryCount.put(category, categoryCount.getOrDefault(category, 0) + 1);
        }
        return categoryCount;
    }
}

/**
 * Represents a membership with a reward points system.
 */
public abstract class Membership {
    private String id;
    private LocalDate startDate;
    private LocalDate endDate;

    // Getters and Setters
public Membership() {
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

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    /**
     * Check if the membership is valid during a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return True if the membership is valid, false otherwise.
     */
    public abstract boolean isValidDuringPeriod(LocalDate startDate, LocalDate endDate);

    /**
     * Get the reward points of the membership.
     * @return Reward points.
     */
    public abstract int getRewardPoints();
}

/**
 * Represents an individual membership.
 */
 class IndividualMembership extends Membership {
    @Override
public IndividualMembership() {
    }
    public boolean isValidDuringPeriod(LocalDate startDate, LocalDate endDate) {
        return !startDate.isAfter(getEndDate()) && !endDate.isBefore(getStartDate());
    }

    @Override
    public int getRewardPoints() {
        return 100;
    }
}

/**
 * Represents an agency membership.
 */
 class AgencyMembership extends Membership {
    @Override
public AgencyMembership() {
    }
    public boolean isValidDuringPeriod(LocalDate startDate, LocalDate endDate) {
        return !startDate.isAfter(getEndDate()) && !endDate.isBefore(getStartDate());
    }

    @Override
    public int getRewardPoints() {
        return 200;
    }
}

/**
 * Represents an agency affiliate membership.
 */
 class AgencyAffiliateMembership extends Membership {
    @Override
public AgencyAffiliateMembership() {
    }
    public boolean isValidDuringPeriod(LocalDate startDate, LocalDate endDate) {
        return !startDate.isAfter(getEndDate()) && !endDate.isBefore(getStartDate());
    }

    @Override
    public int getRewardPoints() {
        return 150;
    }
}

/**
 * Represents an artwork with its details.
 */
 class Artwork {
    private String title;
    private String description;
    private String category;
    private double price;

    // Getters and Setters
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
}
/*=== COMPILE LOG ===
2025-06-29 22:32:52
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample2\src\FJC.java:122: 错误: 类 Membership 是公共的, 应在名为 Membership.java 的文件中声明
public abstract class Membership {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Membership() {
}
