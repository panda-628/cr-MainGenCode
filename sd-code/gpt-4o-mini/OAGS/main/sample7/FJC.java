import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.text.ParseException;
import java.text.SimpleDateFormat;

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

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
        artwork.setArtist(this); // Maintain back-reference
    }

    public double calculateTotalPrice() {
        double totalPrice = 0;
        for (Artwork artwork : artworks) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    public int getArtworkCountByCategory(String category) {
        int count = 0;
        for (Artwork artwork : artworks) {
            if (artwork.getCategory().equalsIgnoreCase(category)) {
                count++;
            }
        }
        return count;
    }

    public List<Artwork> getArtworks() {
        return artworks;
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
}

class Membership {
    private String id;
    private Date startDate;
    private Date endDate;
    private int rewardPoints;

public Membership() {
    }
    public Membership(String id, String startDate, String endDate, int rewardPoints) throws ParseException {
        this.id = id;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        this.startDate = sdf.parse(startDate);
        this.endDate = sdf.parse(endDate);
        this.rewardPoints = rewardPoints;
    }

    public boolean isValidDuring(Date start, Date end) {
        return !startDate.after(end) && !endDate.before(start);
    }

    public int getRewardPoints() {
        return rewardPoints;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }
    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }
}

class Artwork {
    private String title;
    private String description;
    private String category; // e.g., painting, sculpture, architecture
    private double price;
    private Artist artist;

public Artwork() {
    }
    public Artwork(String title, String description, String category, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
    }

    public void setArtist(Artist artist) {
        this.artist = artist; // Maintain back-reference
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
/*=== COMPILE LOG ===
2025-06-30 08:29:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
