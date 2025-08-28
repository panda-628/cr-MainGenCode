import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 enum Category {
    PAINTING,
    SCULPTURE,
    ARCHITECTURE
}

 enum MembershipType {
    INDIVIDUAL,
    AGENCY,
    AFFILIATE
}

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
}

class Membership {
    private String id;
    private String startDate;
    private String endDate;
    private double rewardPoints;
    private MembershipType type;

public Membership() {
    }
    public Membership(String id, String startDate, String endDate, double rewardPoints, MembershipType type) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
        this.type = type;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }
    public double getRewardPoints() { return rewardPoints; }
    public void setRewardPoints(double rewardPoints) { this.rewardPoints = rewardPoints; }
    public MembershipType getType() { return type; }
    public void setType(MembershipType type) { this.type = type; }

    /**
     * Checks if this membership is valid during the given period.
     * @param periodStart the start date of the period
     * @param periodEnd the end date of the period
     * @return true if the membership covers the entire period
     */
    public boolean isValid(String periodStart, String periodEnd) {
        LocalDate thisStart = LocalDate.parse(this.startDate);
        LocalDate thisEnd = LocalDate.parse(this.endDate);
        LocalDate pStart = LocalDate.parse(periodStart);
        LocalDate pEnd = LocalDate.parse(periodEnd);
        return thisStart.isBeforeOrEqual(pStart) && thisEnd.isAfterOrEqual(pEnd);
    }
}

 class Artist {
    private String name;
    private String phone;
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
    public Artist(String name, String phone, String id, String email, String address, String gender) {
        this.name = name;
        this.phone = phone;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.memberships = new ArrayList<>();
        this.artworks = new ArrayList<>();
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
    public List<Membership> getMemberships() { return memberships; }
    public void setMemberships(List<Membership> memberships) { this.memberships = memberships; }
    public List<Artwork> getArtworks() { return artworks; }
    public void setArtworks(List<Artwork> artworks) { this.artworks = artworks; }

    public void addMembership(Membership membership) {
        this.memberships.add(membership);
    }

    public void removeMembership(Membership membership) {
        this.memberships.remove(membership);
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
     * Calculates the total price of all artworks by this artist.
     * @return the total price
     */
    public double calculateTotalPrice() {
        double total = 0.0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Gets the total reward points for this artist within the specified period.
     * @param periodStart the start date of the period in "yyyy-MM-dd" format
     * @param periodEnd the end date of the period in "yyyy-MM-dd" format
     * @return the total reward points if any membership is valid during the period
     */
    public double getRewardPoints(String periodStart, String periodEnd) {
        double totalPoints = 0.0;
        for (Membership membership : memberships) {
            if (membership.isValid(periodStart, periodEnd)) {
                totalPoints += membership.getRewardPoints();
            }
        }
        return totalPoints;
    }

    /**
     * Counts the number of artworks in each category.
     * @return a map where the key is the category and the value is the count
     */
    public Map<Category, Integer> countArtworksByCategory() {
        Map<Category, Integer> counts = new HashMap<>();
        for (Artwork artwork : artworks) {
            Category category = artwork.getCategory();
            counts.put(category, counts.getOrDefault(category, 0) + 1);
        }
        return counts;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:06:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OAGS_sample9\src\FJC.java:84: 错误: 找不到符号
        return thisStart.isBeforeOrEqual(pStart) && thisEnd.isAfterOrEqual(pEnd);
                        ^
  符号:   方法 isBeforeOrEqual(LocalDate)
  位置: 类型为LocalDate的变量 thisStart
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OAGS_sample9\src\FJC.java:84: 错误: 找不到符号
        return thisStart.isBeforeOrEqual(pStart) && thisEnd.isAfterOrEqual(pEnd);
                                                           ^
  符号:   方法 isAfterOrEqual(LocalDate)
  位置: 类型为LocalDate的变量 thisEnd
2 个错误
=== END COMPILE LOG ===*/
