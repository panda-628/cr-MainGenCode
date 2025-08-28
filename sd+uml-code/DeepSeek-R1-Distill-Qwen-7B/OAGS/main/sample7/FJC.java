import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Calendar;
import java.util.Collections;

enum Gender {
    MALE
    FEMALE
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

    public String getName() {
        return name;
    }

    public String setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public String setAddress(String address) {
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

    public void setArtworks(List<Artwork> artworks) {
        this.artworks = artworks;
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public double getTotalArtworkPrice() {
        double total = 0.0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    private Date parseDate(String dateStr) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.parse(dateStr);
    }

    private Date nextDay(Date current) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, 1);
        return calendar.toDate();
    }

    public int getRewardPointsInPeriod(Artist artist, Date date1, Date date2) {
        if (artist == null || artist.membership == null) {
            return 0;
        }
        Date start = parseDate(date1);
        Date end = parseDate(date2);
        if (start > end) {
            return 0;
        }
        Membership mem = artist.membership;
        int totalPoints = 0;
        for (Date current = start; current <= end; current = nextDay(current)) {
            if (mem(startDate) <= current && current <= mem.endDate) {
                totalPoints += mem.rewardPoint;
            }
        }
        return totalPoints;
    }

    public Map<String, Integer> getArtworkCategoryCount() {
        Map<String, Integer> count = new HashMap<>();
        for (Artwork artwork : artworks) {
            String category = artwork.category;
            count.put(category, count.getOrDefault(category, 0) + 1);
        }
        return count;
    }
}

enum ArtworkCategory {
    PAINTING
    SCULPTURE
    ARCHITECTURE
}

class Artwork {
    private String title;
    private String description;
    private ArtworkCategory category;
    private double price;
    private String artist;

    public String getTitle() {
        return title;
    }

    public String setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public String setDescription(String description) {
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

    public String getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }
}

enum MembershipType {
    INDIVIDUAL
    AGENCY
    AGENCY_AFFILIATE
}

class Membership {
    private String ID;
    private String startDate;
    private String endDate;
    private int rewardPoint;
    private MembershipType type;

    public String getID() {
        return ID;
    }

    public void setId(String ID) {
        this.ID = ID;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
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
2025-06-29 03:00:42
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:9: 错误: 需要',', '}'或';'
    MALE
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:120: 错误: 需要',', '}'或';'
    PAINTING
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:121: 错误: 需要',', '}'或';'
    SCULPTURE
             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:174: 错误: 需要',', '}'或';'
    INDIVIDUAL
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OAGS_sample7\src\FJC.java:175: 错误: 需要',', '}'或';'
    AGENCY
          ^
5 个错误
=== END COMPILE LOG ===*/
