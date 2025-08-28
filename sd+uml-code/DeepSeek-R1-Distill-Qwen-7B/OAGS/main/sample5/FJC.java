package onlineArtGallerySystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;

 class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private Gender gender;
    private List<Artwork> artworks;
    private Membership membership;

    public Artist(String name, String phoneNumber, String id, String email, String address, Gender gender, Membership membership) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artworks = new ArrayList<>();
        this.membership = membership;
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

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public List<Artwork> getArtworks() {
        return artworks;
    }

    public void addArtwork(Artwork artwork) {
        this.artworks.add(new Artwork/artwork);
        artwork.setArtist(this);
    }

    public void removeArtwork(Artwork artwork) {
        this.artworks.remove(new Artwork/artwork);
        artwork.setArtist(null);
    }

    public void addMembership(Membership membership) {
        this.membership = new Membership/membership;
        membership.setArtist(this);
    }

    public void removeMembership(Membership membership) {
        if (this.membership != null && this.membership.getId().equals(membership.getId())) {
            this.membership = null;
            membership.setArtist(null);
        }
    }

    /**
     * Calculate the total price of an artist’s artworks.
     * @param artist The artist whose artworks' total price is to be calculated
     * @return The total price of the artist's artworks
     */
    public double getTotalArtworkPrice() {
        double total = 0.0;
        for (Artwork artwork : getArtworks()) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Get reward points within a specific period.
     * @param artist The artist whose membership points are to be calculated
     * @param startDate The start date of the period
     * @param endDate The end date of the period
     * @return The sum of reward points for memberships within the period
     */
    public int getMembershipRewardPoints(Artist artist, Date startDate, Date endDate) {
        if (artist == null || artist.membership == null) {
            return 0;
        }
        int totalPoints = 0;
        for (Membership membership : artist.membership) {
            if (isMembershipActive(membership, startDate, endDate)) {
                totalPoints += membership.getRewardPoint();
            }
        }
        return totalPoints;
    }

    /**
     * Count an artist’s artworks by category.
     * @param artist The artist whose artworks by category are to be counted
     * @return A map with category names as keys and counts as values
     */
    public java.util.HashMap<String, java.util.Integer> getArtworkCategoryCounts() {
        java.util.HashMap<String, java.util.Integer> counts = new java.util.HashMap<>();
        counts.put("PAINTING", 0);
        counts.put("SCULPTURE", 0);
        counts.put("ARCHITECTURE", 0);
        for (Artwork artwork : getArtworks()) {
            String category = artwork.getCategory().getName();
            counts.put(category, counts.get(category) + 1);
        }
        return counts;
    }

    private boolean isMembershipActive(Membership membership, Date startDate, Date endDate) {
        if (membership.getStartDate() == null || membership.getEndDate() == null) {
            return false;
        }
        return membership.getStartDate().equals(startDate) &&
                membership.getEndDate().equals(endDate) &&
                !membership.getStartDate().equals(endDate);
    }
}

enum Gender {
    MALE
    FEMALE
}

class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    public Artwork(String title, String description, ArtworkCategory category, double price, Artist artist) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
        this.artist = artist;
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

    public ArtworkCategory getCategory() {
        return category;
    }

    public void setCategory(ArtworkCategory category) {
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

enum ArtworkCategory {
    PAINTING
    SCULPTURE
    ARCHITECTURE
}

class Membership {
    private String id;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    public Membership(String id, Date startDate, Date endDate, int rewardPoint, MembershipType type) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoint = rewardPoint;
        this.type = type;
    }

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

    public int getRewardPoint() {
        return rewardPoint;
    }

    public void setRewardPoint(int rewardPoint) {
        this.rewardPoint = rewardPoint;
    }

    public MembershipType getType() {
        return type;
    }

    public void setType(MembershipType type) {
        this.type = type;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:00:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample5\src\FJC.java:81: 错误: 需要'('或'['
        this.artworks.add(new Artwork/artwork);
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample5\src\FJC.java:86: 错误: 需要'('或'['
        this.artworks.remove(new Artwork/artwork);
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample5\src\FJC.java:91: 错误: 需要'('或'['
        this.membership = new Membership/membership;
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample5\src\FJC.java:163: 错误: 需要',', '}'或';'
    MALE
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample5\src\FJC.java:224: 错误: 需要',', '}'或';'
    PAINTING
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample5\src\FJC.java:225: 错误: 需要',', '}'或';'
    SCULPTURE
             ^
6 个错误
=== END COMPILE LOG ===*/
