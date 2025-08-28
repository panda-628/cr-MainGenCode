import java.time.LocalDate;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

 class OnlineArtGallerySystem {

 enum Category {
        PAINTING, SCULPTURE, ARCHITECTURE
    }

 enum MembershipType {
        INDIVIDUAL, AGENCY, AGENCY_AFFILIATE
    }

    public static class Artist {
        private String name;
        private String phoneNumber;
        private String id;
        private String email;
        private String address;
        private String gender;
        private List<Artwork> artworks = new ArrayList<>();
        private Membership membership;

        // Getters and setters
public OnlineArtGallerySystem() {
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
            return new ArrayList<>(artworks);
        }

        public void setArtworks(List<Artwork> artworks) {
            this.artworks = new ArrayList<>(artworks);
            for (Artwork artwork : this.artworks) {
                artwork.setArtist(this);
            }
        }

        public Membership getMembership() {
            return membership;
        }

        public void setMembership(Membership membership) {
            if (this.membership == membership) {
                return;
            }
            Membership oldMembership = this.membership;
            this.membership = membership;
            if (oldMembership != null) {
                oldMembership.setArtist(null);
            }
            if (membership != null) {
                membership.setArtist(this);
            }
        }

        // Bidirectional relationship management
        public void addArtwork(Artwork artwork) {
            if (artwork == null) return;
            if (!artworks.contains(artwork)) {
                artworks.add(artwork);
                artwork.setArtist(this);
            }
        }

        public void removeArtwork(Artwork artwork) {
            if (artwork == null) return;
            if (artworks.remove(artwork)) {
                artwork.setArtist(null);
            }
        }

        /**
         * Calculates the total price of all artworks belonging to this artist.
         * 
         * @return Sum of prices of all artworks as a double value
         */
        public double calculateTotalPriceOfArtworks() {
            double total = 0.0;
            for (Artwork artwork : artworks) {
                total += artwork.getPrice();
            }
            return total;
        }

        /**
         * Retrieves reward points if the artist's membership is valid during the specified period.
         * 
         * @param start Start date of the period (inclusive)
         * @param end End date of the period (inclusive)
         * @return Reward points if membership is valid, 0 otherwise
         */
        public int getRewardPointsInPeriod(LocalDate start, LocalDate end) {
            if (membership == null) return 0;
            if (membership.isValidInPeriod(start, end)) {
                return membership.getRewardPoints();
            }
            return 0;
        }

        /**
         * Counts artworks by category for this artist.
         * 
         * @return Map with category as key and count of artworks as value
         */
        public Map<Category, Integer> countArtworksByCategory() {
            Map<Category, Integer> counts = new EnumMap<>(Category.class);
            for (Category category : Category.values()) {
                counts.put(category, 0);
            }
            for (Artwork artwork : artworks) {
                Category category = artwork.getCategory();
                counts.put(category, counts.get(category) + 1);
            }
            return counts;
        }
    }

    public static class Artwork {
        private String title;
        private String description;
        private Category category;
        private double price;
        private Artist artist;

        // Getters and setters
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

        public void setArtist(Artist artist) {
            if (this.artist == artist) {
                return;
            }
            Artist oldArtist = this.artist;
            this.artist = artist;
            if (oldArtist != null) {
                oldArtist.removeArtwork(this);
            }
            if (artist != null) {
                artist.addArtwork(this);
            }
        }
    }

    public static class Membership {
        private String id;
        private LocalDate startDate;
        private LocalDate endDate;
        private int rewardPoints;
        private MembershipType type;
        private Artist artist;

        // Getters and setters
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

        public MembershipType getType() {
            return type;
        }

        public void setType(MembershipType type) {
            this.type = type;
        }

        public Artist getArtist() {
            return artist;
        }

        public void setArtist(Artist artist) {
            if (this.artist == artist) {
                return;
            }
            Artist oldArtist = this.artist;
            this.artist = artist;
            if (oldArtist != null) {
                oldArtist.setMembership(null);
            }
            if (artist != null) {
                artist.setMembership(this);
            }
        }

        /**
         * Checks if membership is valid during the specified period.
         * 
         * @param start Start date of the period (inclusive)
         * @param end End date of the period (inclusive)
         * @return true if membership covers the entire period, false otherwise
         */
        public boolean isValidInPeriod(LocalDate start, LocalDate end) {
            if (start == null || end == null || startDate == null || endDate == null) {
                return false;
            }
            return !start.isAfter(end) && 
                   !start.isBefore(startDate) && 
                   !end.isAfter(endDate);
        }
    }
}start.isBefore(startDate) && 
                   !end.isAfter(endDate);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:34:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
