import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.text.ParseException;
import java.text.SimpleDateFormat;

class Artwork {
    private String title;
    private String description;
    private String category; // "painting", "sculpture", "architecture"
    private double price;

    // Constructor
public Artwork() {
    }
    public Artwork(String title, String description, String category, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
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

class Membership {
    private String id;
    private String startDate; // in "yyyy-MM-dd" format
    private String endDate; // in "yyyy-MM-dd" format
    private int rewardPoints;

    // Constructor
public Membership() {
    }
    public Membership(String id, String startDate, String endDate, int rewardPoints) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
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

    public int getRewardPoints() {
        return rewardPoints;
    }

    public void setRewardPoints(int rewardPoints) {
        this.rewardPoints = rewardPoints;
    }

    /**
     * Check if membership is valid during the specified period.
     * @param startPeriod The start date of the period to check.
     * @param endPeriod The end date of the period to check.
     * @return True if the membership is valid during the period; false otherwise.
     */
    public boolean isValidDuring(String startPeriod, String endPeriod) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date startDateObject = sdf.parse(this.startDate);
            Date endDateObject = sdf.parse(this.endDate);
            Date startPeriodObject = sdf.parse(startPeriod);
            Date endPeriodObject = sdf.parse(endPeriod);
            return !startDateObject.after(endPeriodObject) && !endDateObject.before(startPeriodObject);
        } catch (ParseException e) {
            return false; // Invalid date format
        }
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

    // Constructor
public Artist() {
        this.artworks = new ArrayList<>();
    }
    public Artist(String name, String phoneNumber, String id, String email, String address, String gender, Membership membership) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.membership = membership;
        this.artworks = new ArrayList<>();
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

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public List<Artwork> getArtworks() {
        return artworks;
    }

    /**
     * Calculate the total price of all artworks owned by this artist.
     * @return The total price of the artist's artworks.
     */
    public double calculateTotalPrice() {
        double totalPrice = 0;
        for (Artwork artwork : artworks) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    /**
     * Get the reward points within a specified period if the membership is valid.
     * @param startDate The start date of the period (inclusive).
     * @param endDate The end date of the period (inclusive).
     * @return The reward points if the membership is valid during the period; otherwise, returns 0.
     */
    public int getRewardPoints(String startDate, String endDate) {
        if (membership.isValidDuring(startDate, endDate)) {
            return membership.getRewardPoints();
        } else {
            return 0;
        }
    }

    /**
     * Count the number of artworks categorized by type.
     * @return A map with categories as keys and their respective counts as values.
     */
    public HashMap<String, Integer> countArtworksByCategory() {
        HashMap<String, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artworks) {
            String category = artwork.getCategory();
            categoryCount.put(category, categoryCount.getOrDefault(category, 0) + 1);
        }
        return categoryCount;
    }

    /**
     * Add an artwork to the artist's collection.
     * @param artwork The artwork to be added.
     * @return A message indicating the artwork has been added.
     */
    public String addArtwork(Artwork artwork) {
        artworks.add(artwork);
        return "Artwork '" + artwork.getTitle() + "' has been added.";
    }
    
    /**
     * Remove an artwork from the artist's collection.
     * @param artwork The artwork to be removed.
     * @return A message indicating the artwork has been removed, or an error message if not found.
     */
    public String removeArtwork(Artwork artwork) {
        if (artworks.remove(artwork)) {
            return "Artwork '" + artwork.getTitle() + "' has been removed.";
        } else {
            return "Artwork not found.";
        }
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:28:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
