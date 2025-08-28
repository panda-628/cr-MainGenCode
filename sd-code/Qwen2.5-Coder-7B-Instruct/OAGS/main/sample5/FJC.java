import java.util.*;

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
    public List<Membership> getMemberships() { return memberships; }
    public void setMemberships(List<Membership> memberships) { this.memberships = memberships; }
    public List<Artwork> getArtworks() { return artworks; }
    public void setArtworks(List<Artwork> artworks) { this.artworks = artworks; }

    /**
     * Calculate the total price of an artist’s artworks.
     * @return The total price of all artworks.
     */
    public double calculateTotalPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Get reward points within a specific period.
     * @param startDate The start date of the period (yyyy-MM-dd).
     * @param endDate The end date of the period (yyyy-MM-dd).
     * @return The total reward points within the period.
     */
    public int getRewardPointsWithinPeriod(String startDate, String endDate) {
        int totalPoints = 0;
        for (Membership membership : memberships) {
            if (membership.isValid(startDate, endDate)) {
                totalPoints += membership.getRewardPoints();
            }
        }
        return totalPoints;
    }

    /**
     * Count an artist’s artworks by category.
     * @return A map with category as key and count as value.
     */
    public Map<String, Integer> countArtworksByCategory() {
        Map<String, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artworks) {
            categoryCount.put(artwork.getCategory(), categoryCount.getOrDefault(artwork.getCategory(), 0) + 1);
        }
        return categoryCount;
    }
}

public abstract class Membership {
    private String id;
    private String startDate;
    private String endDate;
    private int rewardPoints;
    private Artist artist;

public Membership() {
    }
    public Membership(String id, String startDate, String endDate, int rewardPoints) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }
    public int getRewardPoints() { return rewardPoints; }
    public void setRewardPoints(int rewardPoints) { this.rewardPoints = rewardPoints; }
    public Artist getArtist() { return artist; }
    public void setArtist(Artist artist) { this.artist = artist; }

    /**
     * Check if the membership is valid within a specific period.
     * @param startDate The start date of the period (yyyy-MM-dd).
     * @param endDate The end date of the period (yyyy-MM-dd).
     * @return True if the membership is valid, false otherwise.
     */
    public abstract boolean isValid(String startDate, String endDate);
}

 class IndividualMembership extends Membership {
public IndividualMembership() {
    }
    public IndividualMembership(String id, String startDate, String endDate, int rewardPoints) {
        super(id, startDate, endDate, rewardPoints);
    }

    @Override
    public boolean isValid(String startDate, String endDate) {
        return startDate.compareTo(this.startDate) >= 0 && endDate.compareTo(this.endDate) <= 0;
    }
}

 class AgencyMembership extends Membership {
public AgencyMembership() {
    }
    public AgencyMembership(String id, String startDate, String endDate, int rewardPoints) {
        super(id, startDate, endDate, rewardPoints);
    }

    @Override
    public boolean isValid(String startDate, String endDate) {
        return startDate.compareTo(this.startDate) >= 0 && endDate.compareTo(this.endDate) <= 0;
    }
}

 class AgencyAffiliateMembership extends Membership {
public AgencyAffiliateMembership() {
    }
    public AgencyAffiliateMembership(String id, String startDate, String endDate, int rewardPoints) {
        super(id, startDate, endDate, rewardPoints);
    }

    @Override
    public boolean isValid(String startDate, String endDate) {
        return startDate.compareTo(this.startDate) >= 0 && endDate.compareTo(this.endDate) <= 0;
    }
}

 class Artwork {
    private String title;
    private String description;
    private String category;
    private double price;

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
}
/*=== COMPILE LOG ===
2025-06-29 22:32:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:79: 错误: 类 Membership 是公共的, 应在名为 Membership.java 的文件中声明
public abstract class Membership {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:121: 错误: startDate 在 Membership 中是 private 访问控制
        return startDate.compareTo(this.startDate) >= 0 && endDate.compareTo(this.endDate) <= 0;
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:121: 错误: endDate 在 Membership 中是 private 访问控制
        return startDate.compareTo(this.startDate) >= 0 && endDate.compareTo(this.endDate) <= 0;
                                                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:132: 错误: startDate 在 Membership 中是 private 访问控制
        return startDate.compareTo(this.startDate) >= 0 && endDate.compareTo(this.endDate) <= 0;
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:132: 错误: endDate 在 Membership 中是 private 访问控制
        return startDate.compareTo(this.startDate) >= 0 && endDate.compareTo(this.endDate) <= 0;
                                                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:143: 错误: startDate 在 Membership 中是 private 访问控制
        return startDate.compareTo(this.startDate) >= 0 && endDate.compareTo(this.endDate) <= 0;
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample5\src\FJC.java:143: 错误: endDate 在 Membership 中是 private 访问控制
        return startDate.compareTo(this.startDate) >= 0 && endDate.compareTo(this.endDate) <= 0;
                                                                                 ^
7 个错误
=== END COMPILE LOG ===*/
public Membership() {
}
