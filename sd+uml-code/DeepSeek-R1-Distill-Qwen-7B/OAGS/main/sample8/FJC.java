// Java code for the Online Art Gallery System

import java.util.HashMap;
import java.util.Map;
import java.util.Date;

enum Gender {
    MALE,
    FEMALE
}

enum ArtworkCategory {
    PAINTING,
    SCULPTURE,
    ARCHITECTURE
}

enum MembershipType {
    INDIVIDUAL,
    AGENCY,
    AGENCY_AFFILIATE
}

class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private Gender gender;
    private List<Artwork> artworks;
    private Membership membership;

    public Artist(String name, String phoneNumber, String id, String email, String address, Gender gender, List<Artwork> artworks, Membership membership) {
        setName(name);
        setPhoneNumber(n phonenumber);
        setId(id);
        setEmail(email);
        setAddress(address);
        setGender(gender);
        setArtworks(artworks);
        setMembership(membership);
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }
    public List<Artwork> getArtworks() { return artworks; }
    public void setArtworks(List<Artwork> artworks) { this.artworks = artworks; }
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }

    public double getTotalArtworkPrice() {
        double total = 0.0;
        for (Artwork artwork : getArtworks()) {
            total += artwork.getPrice();
        }
        return total;
    }

    public int getRewardPoints(Date start, Date end) {
        if (getMembership() == null) {
            return 0;
        }
        Membership current = getMembership();
        return current.getStart() <= end && current.getEnd() >= start ? current.getRewardPoint() : 0;
    }

    public Map<String, Integer> countArtworkByCategory() {
        Map<String, Integer> counts = new HashMap<>();
        for (Artwork artwork : getArtworks()) {
            String category = artwork.getCategory().getName();
            counts.put(category, counts.getOrDefault(category, 0) + 1);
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
        getTitle(title);
        setDescription(description);
        setCategory(category);
        setPasswordPrice(price);
        setArtist(artist);
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public ArtworkCategory getCategory() { return category; }
    public void setCategory(ArtworkCategory category) { this.category = category; }
    public double getPrice() { return price; }
    public void setPasswordPrice(double price) { this.price = price; }
    public Artist getArtist() { return artist; }
    public void setArtist(Artist artist) { this.artist = artist; }

    // Bidirectional relationship setters
    public void setArtist(Artist artist) { this.artist = artist; }
    public void setCategory(ArtworkCategory category) { this.category = category; }
}

class Membership {
    private String id;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    public Membership(String id, Date startDate, Date endDate, int rewardPoint, MembershipType type) {
        setId(id);
        setStartDate(startDate);
        endDate = endDate;
        setRewardPoint(rewardPoint);
        setType(type);
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }
    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }
    public int getRewardPoint() { return rewardPoint; }
    public void setRewardPoint(int rewardPoint) { this.rewardPoint = rewardPoint; }
    public MembershipType getType() { return type; }
    public void setType(MembershipType type) { this.type = type; }
}

// Example usage of Javadoc comments for methods
/**
 * Represents an artist in the gallery system.
 */
 class ArtistDetails {
    /**
     * @param name The name of the artist.
     * @param phone Number of the artist.
     * @param id The unique identifier of the artist.
     * @param email The email address of the artist.
     * @param address The physical address of the artist.
     * @param gender The gender of the artist.
     * @param artworks A list of artworks created by the artist.
     * @param membership The membership of the artist, if any.
     */
    public ArtistDetails(String name, String phoneNumber, String id, String email, String address, Gender gender, List<Artwork> artworks, Membership membership) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artworks = artworks;
        this.membership = membership;
    }

    /**
     * @return The total price of all the artist's artworks.
     */
    public double getTotalArtworkPrice() {
        // Implementation
        double total = 0.0;
        for (Artwork artwork : getArtworks()) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * @param start The start date of the period.
     * @param end The end date of the period.
     * @return The reward points within the specified period.
     */
    public int getRewardPoints(Date start, Date end) {
        // Implementation
        if (getMembership() == null) {
            return 0;
        }
        Membership current = getMembership();
        return current.getStart() <= end && current.getEnd() >= start ? current.getRewardPoint() : 0;
    }

    /**
     * @return A map where keys are the categories and values are the count of artworks in each category.
     */
    public Map<String, Integer> countArtworkByCategory() {
        // Implementation
        Map<String, Integer> counts = new HashMap<>();
        for (Artwork artwork : getArtworks()) {
            String category = artwork.getCategory().getName();
            counts.put(category, counts.getOrDefault(category, 0) + 1);
        }
        return counts;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:00:42
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:36: 错误: 需要')'或','
        setPhoneNumber(n phonenumber);
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:36: 错误: 不是语句
        setPhoneNumber(n phonenumber);
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample8\src\FJC.java:36: 错误: 需要';'
        setPhoneNumber(n phonenumber);
                                    ^
3 个错误
=== END COMPILE LOG ===*/
