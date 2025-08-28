package online_art_gallery;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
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

    public Artist(String name, String phoneNumber, String id, String email, String address, Gender gender) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artworks = new ArrayList<>();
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
        artworks.add(new Artwork/artwork);
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public void updateMembershipAuthor(Artist artist) {
        if (this.membership != null && this.membership.author != artist) {
            this.membership.author = artist;
        }
    }

    /**
     * Calculate the total price of all artworks by this artist.
     * @return The total price of all artworks.
     */
    public double getTotalArtworkPrice() {
        double total = 0.0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Get the total reward points within a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @param artist The artist whose membership is checked.
     * @return The total reward points within the period.
     * @throws IllegalArgumentException If the start date is after the end date.
     */
    public int getRewardPointsInRange(Date startDate, Date endDate) {
        if (startDate > endDate) {
            throw new IllegalArgumentException("Start date must be before end date.");
        }

        if (this.membership == null) {
            return 0;
        }

        if (this.membership.getStartDate() > endDate) {
            return 0;
        }

        if (this.membership.getEndDate() < startDate) {
            return 0;
        }

        int totalPoints = 0;
        for (Membership m : this.membership.getAffiliateMemberships()) {
            for (int points : m.getPointsInPeriod(startDate, endDate)) {
                totalPoints += points;
            }
        }
        return totalPoints;
    }

    /**
     * Count the number of artworks in each category.
     * @return A map with category as key and count as value.
     */
    public Map<ArtworkCategory, Integer> countArtworkByCategory() {
        Map<ArtworkCategory, Integer> counts = new HashMap<>();
        for (Artwork artwork : artworks) {
            counts.put(artwork.getCategory(), counts.getOrDefault(artwork.getCategory(), 0) + 1);
        }
        return counts;
    }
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

enum MembershipType {
    INDIVIDUAL,
    AGENCY,
    AGENCY_AFFILIATE
}
/*=== COMPILE LOG ===
2025-06-29 03:00:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample4\src\FJC.java:93: 错误: 需要'('或'['
        artworks.add(new Artwork/artwork);
                                ^
1 个错误
=== END COMPILE LOG ===*/
