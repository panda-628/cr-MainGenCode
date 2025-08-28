package gallery;

import java.util.*;

/**
 * Represents an artist in the gallery system.
 */
 class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private Gender gender;
    private List<Artwork> artworks;
    private Membership membership;

    /**
     * Gets the artist's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the artist's name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the artist's phone number.
     */
    public String getPhone() {
        return phoneNumber;
    }

    /**
     * Sets the artist's phone number.
     */
    public void setPhone(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Gets the artist's ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the artist's ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the artist's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the artist's email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the artist's address.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the artist's address.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the artist's gender.
     */
    public Gender getGender() {
        return gender;
    }

    /**
     * Sets the artist's gender.
     */
    public void setGender(Gender gender) {
        this.gender = gender;
    }

    /**
     * Gets the artist's artworks.
     */
    public List<Artwork> getArtworks() {
        return artworks;
    }

    /**
     * Adds an artwork to the artist's list.
     */
    public void addArtwork(Artwork artwork) {
        artworks.add(new Artwork/artwork);
    }

    /**
     * Removes an artwork from the artist's list.
     */
    public void removeArtwork(Artwork artwork) {
        artworks.remove(new Artwork/artwork);
    }

    /**
     * Calculates the total price of all the artist's artworks.
     * @param artworks the list of artworks
     * @return the total price
     */
    public double getTotalPrice() {
        double totalPrice = 0;
        for (Artwork artwork : artworks) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    /**
     * Gets the reward points within a specific period.
     * @param start the start date of the period
     * @param end the end date of the period
     * @return the total reward points
     */
    public int getRewardPoints(Date start, Date end) {
        if (membership == null) {
            return 0;
        }
        int totalPoints = 0;
        if (membership.getStartDate() < start && membership.getEndDate() > end) {
            totalPoints = membership.getRewardPoint();
        }
        return totalPoints;
    }

    /**
     * Counts the number of artworks in each category.
     * @return a map with category counts
     */
    public Map<ArtworkCategory, Integer> getArtworkCategories() {
        Map<ArtworkCategory, Integer> counts = new HashMap<>();
        for (Artwork artwork : artworks) {
            if (counts.containsKey.artworkCategoryartwork.getCategory())) {
                counts.put((ArtworkCategory) artwork.getCategory(), counts.get((ArtworkCategory) artwork.getCategory()) + 1);
            } else {
                counts.put((ArtworkCategory) artwork.getCategory(), 1);
            }
        }
        return counts;
    }
}

/**
 * Represents an artwork in the gallery system.
 */
 class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist author;

    /**
     * Gets the artwork's title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the artwork's title.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the artwork's description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the artwork's description.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the artwork's category.
     */
    public ArtworkCategory getCategory() {
        return category;
    }

    /**
     * Sets the artwork's category.
     */
    public void setCategory(ArtworkCategory category) {
        this.category = category;
    }

    /**
     * Gets the artwork's price.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the artwork's price.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Gets the artwork's author.
     */
    public Artist getAuthor() {
        return author;
    }

    /**
     * Sets the artwork's author.
     */
    public void setAuthor(Artist author) {
        this.author = author;
    }
}

/**
 * Represents a membership in the gallery system.
 */
 class Membership {
    private String id;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    /**
     * Gets the membership's ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the membership's ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the membership's start date.
     */
    public Date getStartDate() {
        return startDate;
    }

    /**
     * Sets the membership's start date.
     */
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    /**
     * Gets the membership's end date.
     */
    public Date getEndDate() {
        return endDate;
    }

    /**
     * Sets the membership's end date.
     */
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    /**
     * Gets the membership's reward points.
     */
    public int getRewardPoint() {
        return rewardPoint;
    }

    /**
     * Sets the membership's reward points.
     */
    public void setRewardPoint(int rewardPoint) {
        this.rewardPoint = rewardPoint;
    }

    /**
     * Gets the membership's type.
     */
    public MembershipType getType() {
        return type;
    }

    /**
     * Sets the membership's type.
     */
    public void setType(MembershipType type) {
        this.type = type;
    }
}

/**
 * Creates a bidirectional relationship between Artist and Membership.
 */
 class ArtistMembership extends AbstractBiMap {
    private final Map(Artist, Membership) artistMap;
    private final Map(Membership, Artist) membershipMap;

    public ArtistMembership() {
        artistMap = new HashMap<>();
        membershipMap = new HashMap<>();
    }

    public void addArtist(Artist artist) {
        if (artistMap.containsKey(artist)) {
            return;
        }
        artistMap.put(artist, new Membership/artist);
        membershipMap.put(new Membership/artist, artist);
    }

    public void addMembership(Membership membership) {
        if (membershipMap.containsKey(membership)) {
            return;
        }
        membershipMap.put(membership, new Artist/membership);
        artistMap.put(new Artist/membership, membership);
    }

    public Set<Artist> getArtists() {
        return artistMap.values();
    }

    public Set<Membership> getMemberships() {
        return membershipMap.values();
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:00:21
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample3\src\FJC.java:113: 错误: 需要'('或'['
        artworks.add(new Artwork/artwork);
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample3\src\FJC.java:120: 错误: 需要'('或'['
        artworks.remove(new Artwork/artwork);
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample3\src\FJC.java:160: 错误: 非法的表达式开始
            if (counts.containsKey.artworkCategoryartwork.getCategory())) {
                                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample3\src\FJC.java:162: 错误: 有 'if', 但是没有 'else'
            } else {
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample3\src\FJC.java:336: 错误: 方法声明无效; 需要返回类型
    private final Map(Artist, Membership) artistMap;
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample3\src\FJC.java:336: 错误: 需要<标识符>
    private final Map(Artist, Membership) artistMap;
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample3\src\FJC.java:336: 错误: 需要<标识符>
    private final Map(Artist, Membership) artistMap;
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample3\src\FJC.java:336: 错误: 需要';'
    private final Map(Artist, Membership) artistMap;
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample3\src\FJC.java:337: 错误: 方法声明无效; 需要返回类型
    private final Map(Membership, Artist) membershipMap;
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample3\src\FJC.java:337: 错误: 需要<标识符>
    private final Map(Membership, Artist) membershipMap;
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample3\src\FJC.java:337: 错误: 需要<标识符>
    private final Map(Membership, Artist) membershipMap;
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample3\src\FJC.java:337: 错误: 需要';'
    private final Map(Membership, Artist) membershipMap;
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample3\src\FJC.java:348: 错误: 需要'('或'['
        artistMap.put(artist, new Membership/artist);
                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample3\src\FJC.java:349: 错误: 需要'('或'['
        membershipMap.put(new Membership/artist, artist);
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample3\src\FJC.java:356: 错误: 需要'('或'['
        membershipMap.put(membership, new Artist/membership);
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample3\src\FJC.java:357: 错误: 需要'('或'['
        artistMap.put(new Artist/membership, membership);
                                ^
16 个错误
=== END COMPILE LOG ===*/
