import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;

 class Main {
public Main() {
    }
    public static void main(String[] args) {
        // Example usage
        Artist artist = new Artist("John Doe", "1234567890", "1", "john@example.com", "123 Main St", "Male");
        IndividualMembership membership = new IndividualMembership("1", "2023-01-01", "2024-01-01", 100);
        artist.setMembership(membership);

        Artwork artwork1 = new Artwork("Painting", "A beautiful painting", "painting", 500);
        Artwork artwork2 = new Artwork("Sculpture", "A unique sculpture", "sculpture", 300);
        artist.addArtwork(artwork1);
        artist.addArtwork(artwork2);

        System.out.println("Total Price: " + artist.calculateTotalPrice());
        System.out.println("Reward Points: " + artist.getMembership().getRewardPoints());
        System.out.println("Artworks by Category: " + artist.countArtworksByCategory());
    }
}

class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private String gender;
    private Membership membership;
    private List<Artwork> artworks;

public Artist() {
        this.artworks = new ArrayList<>();
    }
    public Artist(String name, String phoneNumber, String id, String email, String address, String gender) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artworks = new ArrayList<>();
    }

    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
    }

    public void removeArtwork(Artwork artwork) {
        artworks.remove(artwork);
    }

    public double calculateTotalPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public Map<String, Integer> countArtworksByCategory() {
        Map<String, Integer> countMap = new HashMap<>();
        for (Artwork artwork : artworks) {
            String category = artwork.getCategory();
            countMap.put(category, countMap.getOrDefault(category, 0) + 1);
        }
        return countMap;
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
}

abstract class Membership {
    private String id;
    private String startDate;
    private String endDate;
    private int rewardPoints;

public Membership() {
    }
    public Membership(String id, String startDate, String endDate, int rewardPoints) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
    }

    public boolean isValid(Date startDate, Date endDate) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date start = dateFormat.parse(this.startDate);
            Date end = dateFormat.parse(this.endDate);
            return !startDate.before(start) && !endDate.after(end);
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int getRewardPoints() {
        return rewardPoints;
    }

    public void setRewardPoints(int rewardPoints) {
        this.rewardPoints = rewardPoints;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

class AgencyAffiliateMembership extends Membership {
public AgencyAffiliateMembership() {
    }
    public AgencyAffiliateMembership(String id, String startDate, String endDate, int rewardPoints) {
        super(id, startDate, endDate, rewardPoints);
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

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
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
2025-06-29 22:33:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample1\src\FJC.java:245: 错误: 已在类 Artwork中定义了方法 getCategory()
    public String getCategory() {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OAGS_sample1\src\FJC.java:253: 错误: 已在类 Artwork中定义了方法 getPrice()
    public double getPrice() {
                  ^
2 个错误
=== END COMPILE LOG ===*/
