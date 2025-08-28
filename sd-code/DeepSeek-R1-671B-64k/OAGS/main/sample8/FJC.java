import java.time.LocalDate;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

enum Category {
   PAINTING, SCULPTURE, ARCHITECTURE
}

class Artist {
   private String name;
   private String phoneNumber;
   private String id;
   private String email;
   private String address;
   private String gender;
   private List<Artwork> artworks = new ArrayList<>();
   private List<Membership> memberships = new ArrayList<>();

   // Getters and setters
public Artist() {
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

   public String getGender() {
      return gender;
   }

   public void setGender(String gender) {
      this.gender = gender;
   }

   public List<Artwork> getArtworks() {
      return artworks;
   }

   public List<Membership> getMemberships() {
      return memberships;
   }

   /**
    * Helper method to add artwork while maintaining bidirectional relationship.
    * 
    * @param artwork The artwork to add to this artist.
    */
   public void addArtwork(Artwork artwork) {
      if (artwork == null)
         return;
      if (!artworks.contains(artwork)) {
         artworks.add(artwork);
         artwork.setArtist(this); // Sets back-reference
      }
   }

   /**
    * Helper method to remove artwork while maintaining bidirectional relationship.
    * 
    * @param artwork The artwork to remove from this artist.
    */
   public void removeArtwork(Artwork artwork) {
      if (artwork == null)
         return;
      if (artworks.remove(artwork)) {
         artwork.setArtist(null); // Clears back-reference
      }
   }

   /**
    * Helper method to add membership.
    * 
    * @param membership The membership to add to this artist.
    */
   public void addMembership(Membership membership) {
      if (membership != null && !memberships.contains(membership)) {
         memberships.add(membership);
      }
   }

   /**
    * Helper method to remove membership.
    * 
    * @param membership The membership to remove from this artist.
    */
   public void removeMembership(Membership membership) {
      if (membership != null) {
         memberships.remove(membership);
      }
   }

   /**
    * Calculate the total price of all artworks for this artist.
    * 
    * @return The sum of prices for all artworks. Returns 0.0 if artist has no
    *         artworks.
    */
   public double calculateTotalArtworkPrice() {
      double total = 0.0;
      for (Artwork artwork : artworks) {
         total += artwork.getPrice();
      }
      return total;
   }

   /**
     * Get reward points from a membership valid during the specified period.
     * The method checks if any membership covers the entire period (inclusive of boundaries).
     * 
     * @param periodStart Start date of the period (inclusive).
     * @param periodEnd End date of the period (inclusive).
     * @return Reward points of the first valid membership found. Returns 0 if no valid membership exists.
     */
    public int getRewardPointsInPeriod(LocalDate periodStart, LocalDate periodEnd) {
        for (Membership membership : memberships) {
            LocalDate start = membership.getStartDate();
            LocalDate end = membership.getEndDate();
            // Check if membership covers entire period (inclusive boundaries)
            if ((periodStart.isEqual(start) || periodStart.isAfter(start)) && 
                (periodEnd.isEqual(end) || periodEnd.isBefore(end)) {
                return membership.getRewardPoints();
            }
        }
        return 0;
    }

   /**
    * Count artworks by category for this artist.
    * 
    * @return A map with each category as key and count of artworks as value.
    *         Includes all categories (even with 0 count).
    */
   public Map<Category, Integer> countArtworksByCategory() {
      Map<Category, Integer> counts = new EnumMap<>(Category.class);
      // Initialize counts for all categories
      for (Category category : Category.values()) {
         counts.put(category, 0);
      }
      // Count artworks per category
      for (Artwork artwork : artworks) {
         Category category = artwork.getCategory();
         counts.put(category, counts.get(category) + 1);
      }
      return counts;
   }
}

class Artwork {
   private String title;
   private String description;
   private Category category;
   private double price;
   private Artist artist; // Back-reference to artist

   // Getters and setters
public Artwork() {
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

   public Category getCategory() {
      return category;
   }

   public void setCategory(Category category) {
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

   /**
    * Set the artist for this artwork and maintain bidirectional relationship.
    * 
    * @param artist The artist to associate with this artwork.
    */
   void setArtist(Artist artist) {
      if (this.artist == artist) {
         return; // No change needed
      }
      // Clear existing artist reference
      if (this.artist != null) {
         this.artist.removeArtwork(this);
      }
      // Set new artist and update back-reference
      this.artist = artist;
      if (artist != null) {
         artist.addArtwork(this);
      }
   }
}

class Membership {
   private String id;
   private LocalDate startDate;
   private LocalDate endDate;
   private int rewardPoints;

   // Getters and setters
public Membership() {
   }
   public String getId() {
      return id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public LocalDate getStartDate() {
      return startDate;
   }

   public void setStartDate(LocalDate startDate) {
      this.startDate = startDate;
   }

   public LocalDate getEndDate() {
      return endDate;
   }

   public void setEndDate(LocalDate endDate) {
      this.endDate = endDate;
   }

   public int getRewardPoints() {
      return rewardPoints;
   }

   public void setRewardPoints(int rewardPoints) {
      this.rewardPoints = rewardPoints;
   }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 19:27:50
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan
 * -DeepSeek-R1-671B-64k\OAGS_sample9\src\FJC.java:107: 错误: 需要')'
 * (periodEnd.isEqual(end) || periodEnd.isBefore(end)) {
 * ^
 * 1 个错误
 * === END COMPILE LOG ===
 */
