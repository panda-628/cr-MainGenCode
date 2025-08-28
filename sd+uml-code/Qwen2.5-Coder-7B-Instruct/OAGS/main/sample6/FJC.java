import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an artist in the online art gallery system.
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
     * Constructs an Artist with the given details.
     * @param name Name of the artist.
     * @param phoneNumber Phone number of the artist.
     * @param id Unique ID of the artist.
     * @param email Email of the artist.
     * @param address Address of the artist.
     * @param gender Gender of the artist.
     */
    public Artist(String name, String phoneNumber, String id, String email, String address, Gender gender) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artworks = new ArrayList<>();
        this.membership = null;
    }

    // Getters and Setters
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
        this.artworks.add(artwork);
        artwork.setArtist(this);
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }
}

/**
 * Represents an artwork in the online art gallery system.
 */
 class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private Artist artist;

    /**
     * Constructs an Artwork with the given details.
     * @param title Title of the artwork.
     * @param description Description of the artwork.
     * @param category Category of the artwork.
     * @param price Price of the artwork.
     */
    public Artwork(String title, String description, ArtworkCategory category, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
        this.artist = null;
    }

    // Getters and Setters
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

/**
 * Represents a membership for artists in the online art gallery system.
 */
 class Membership {
    private String ID;
    private Date startDate;
    private Date endDate;
    private int rewardPoint;
    private MembershipType type;

    /**
     * Constructs a Membership with the given details.
     * @param ID Unique ID of the membership.
     * @param startDate Start date of the membership.
     * @param endDate End date of the membership.
     * @param rewardPoint Reward points of the membership.
     * @param type Type of the membership.
     */
    public Membership(String ID, Date startDate, Date endDate, int rewardPoint, MembershipType type) {
        this.ID = ID;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoint = rewardPoint;
        this.type = type;
    }

    // Getters and Setters
    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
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

/**
 * Represents the online art gallery system.
 */
 class OnlineArtGallery {
    private Map<String, Artist> artists;

    /**
     * Constructs an OnlineArtGallery.
     */
    public OnlineArtGallery() {
        this.artists = new HashMap<>();
    }

    /**
     * Adds an artist to the gallery.
     * @param artist The artist to add.
     */
    public void addArtist(Artist artist) {
        artists.put(artist.getId(), artist);
    }

    /**
     * Calculates the total price of an artist's artworks.
     * @param artistId ID of the artist.
     * @return Total price of the artist's artworks.
     */
    public double calculateTotalPrice(String artistId) {
        Artist artist = artists.get(artistId);
        if (artist == null) {
            return 0;
        }
        return artist.getArtworks().stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Calculates the reward points within a specific period for an artist.
     * @param artistId ID of the artist.
     * @param startDate Start date of the period.
     * @param endDate End date of the period.
     * @return Reward points within the period.
     */
    public int calculateRewardPoints(String artistId, Date startDate, Date endDate) {
        Artist artist = artists.get(artistId);
        if (artist == null || artist.getMembership() == null) {
            return 0;
        }
        Membership membership = artist.getMembership();
        if (membership.getStartDate().before(startDate) && membership.getEndDate().after(endDate)) {
            return membership.getRewardPoint();
        }
        return 0;
    }

    /**
     * Counts an artist's artworks by category.
     * @param artistId ID of the artist.
     * @return A map of category to the count of artworks in that category.
     */
    public Map<ArtworkCategory, Long> countArtworksByCategory(String artistId) {
        Artist artist = artists.get(artistId);
        if (artist == null) {
            return new HashMap<>();
        }
        Map<ArtworkCategory, Long> categoryCount = new HashMap<>();
        for (Artwork artwork : artist.getArtworks()) {
            categoryCount.merge(artwork.getCategory(), 1L, Long::sum);
        }
        return categoryCount;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:00:30
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample6\src\FJC.java:15: 错误: 找不到符号
    private Gender gender;
            ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample6\src\FJC.java:28: 错误: 找不到符号
    public Artist(String name, String phoneNumber, String id, String email, String address, Gender gender) {
                                                                                            ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample6\src\FJC.java:80: 错误: 找不到符号
    public Gender getGender() {
           ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample6\src\FJC.java:84: 错误: 找不到符号
    public void setGender(Gender gender) {
                          ^
  符号:   类 Gender
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample6\src\FJC.java:181: 错误: 找不到符号
    private MembershipType type;
            ^
  符号:   类 MembershipType
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample6\src\FJC.java:191: 错误: 找不到符号
    public Membership(String ID, Date startDate, Date endDate, int rewardPoint, MembershipType type) {
                                                                                ^
  符号:   类 MembershipType
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample6\src\FJC.java:232: 错误: 找不到符号
    public MembershipType getType() {
           ^
  符号:   类 MembershipType
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample6\src\FJC.java:236: 错误: 找不到符号
    public void setType(MembershipType type) {
                        ^
  符号:   类 MembershipType
  位置: 类 Membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample6\src\FJC.java:112: 错误: 找不到符号
    private ArtworkCategory category;
            ^
  符号:   类 ArtworkCategory
  位置: 类 Artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample6\src\FJC.java:123: 错误: 找不到符号
    public Artwork(String title, String description, ArtworkCategory category, double price) {
                                                     ^
  符号:   类 ArtworkCategory
  位置: 类 Artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample6\src\FJC.java:148: 错误: 找不到符号
    public ArtworkCategory getCategory() {
           ^
  符号:   类 ArtworkCategory
  位置: 类 Artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample6\src\FJC.java:152: 错误: 找不到符号
    public void setCategory(ArtworkCategory category) {
                            ^
  符号:   类 ArtworkCategory
  位置: 类 Artwork
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample6\src\FJC.java:299: 错误: 找不到符号
    public Map<ArtworkCategory, Long> countArtworksByCategory(String artistId) {
               ^
  符号:   类 ArtworkCategory
  位置: 类 OnlineArtGallery
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample6\src\FJC.java:35: 错误: 找不到符号
        this.artworks = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Artist
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample6\src\FJC.java:304: 错误: 找不到符号
        Map<ArtworkCategory, Long> categoryCount = new HashMap<>();
            ^
  符号:   类 ArtworkCategory
  位置: 类 OnlineArtGallery
15 个错误
=== END COMPILE LOG ===*/
