import java.util.*;
import java.util.stream.Collectors;

 class FootballSystem {

    /**
     * Represents a football team with players and announcements.
     */
    public static class FootballTeam {
        private List<Player> firstEleven = new ArrayList<>();
        private List<Player> spareTeam = new ArrayList<>();
        private List<Player> players = new ArrayList<>();
        private List<Announcement> announcements = new ArrayList<>();

        /**
         * Calculate the total number of goal-scoring announcements for the starting eleven players.
         * @return Total number of SCORE announcements made by forwards in the first eleven.
         */
        public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
            return (int) announcements.stream()
                    .filter(a -> a.getType() == AnnouncementType.SCORE)
                    .filter(a -> firstEleven.contains(a.getPlayer()))
                    .filter(a -> a.getPlayer().getPosition() == Position.FORWARD)
                    .count();
        }

        /**
         * Find the midfielder with the highest number among all players.
         * @return The midfielder with the highest number, or null if no midfielders exist.
         */
        public Player findMidfielderWithHighestNumber() {
            return players.stream()
                    .filter(p -> p.getPosition() == Position.MIDFIELD)
                    .max(Comparator.comparingInt(Player::getNumber))
                    .orElse(null);
        }

        /**
         * Calculate the average age of spare team players.
         * @return Average age as a floating-point number, or 0.0 if the spare team is empty.
         */
        public double calculateAverageAgeOfSpareTeam() {
            if (spareTeam.isEmpty()) {
                return 0.0;
            }
            return spareTeam.stream()
                    .mapToInt(Player::getAge)
                    .average()
                    .orElse(0.0);
        }

        /**
         * Count the number of goal-saving announcements made by all goalkeepers.
         * @return Total number of SAVE announcements made by goalkeepers.
         */
        public int calculateGoalSavingAnnouncementsByGoalkeeper() {
            return (int) announcements.stream()
                    .filter(a -> a.getType() == AnnouncementType.SAVE)
                    .filter(a -> a.getPlayer().getPosition() == Position.GOALKEEPER)
                    .count();
        }

        /**
         * Calculate the total number of announcements made by all forwards.
         * @return Total number of announcements made by forwards, or 0 if none exist.
         */
        public int calculateTotalAnnouncementsForForwardPlayers() {
            return (int) announcements.stream()
                    .filter(a -> a.getPlayer().getPosition() == Position.FORWARD)
                    .count();
        }

        // Getters and setters
        public List<Player> getFirstEleven() {
            return firstEleven;
        }

        public void setFirstEleven(List<Player> firstEleven) {
            this.firstEleven = firstEleven;
        }

        public List<Player> getSpareTeam() {
            return spareTeam;
        }

        public void setSpareTeam(List<Player> spareTeam) {
            this.spareTeam = spareTeam;
        }

        public List<Player> getPlayers() {
            return players;
        }

        public void setPlayers(List<Player> players) {
            this.players = players;
        }

        public List<Announcement> getAnnouncements() {
            return announcements;
        }

        public void setAnnouncements(List<Announcement> announcements) {
            this.announcements = announcements;
        }
    }

    /**
     * Represents a football player with name, age, number, and position.
     */
    public static class Player {
        private String name;
        private int age;
        private int number;
        private Position position;

        // Constructor
        public Player(String name, int age, int number, Position position) {
            this.name = name;
            this.age = age;
            this.number = number;
            this.position = position;
        }

        // Getters and setters
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public int getNumber() {
            return number;
        }

        public void setNumber(int number) {
            this.number = number;
        }

        public Position getPosition() {
            return position;
        }

        public void setPosition(Position position) {
            this.position = position;
        }
    }

    /**
     * Represents an announcement made during a match.
     */
    public static class Announcement {
        private Date time;
        private AnnouncementType type;
        private Player player;

        // Constructor
        public Announcement(Date time, AnnouncementType type, Player player) {
            this.time = time;
            this.type = type;
            this.player = player;
        }

        // Getters and setters
        public Date getTime() {
            return time;
        }

        public void setTime(Date time) {
            this.time = time;
        }

        public AnnouncementType getType() {
            return type;
        }

        public void setType(AnnouncementType type) {
            this.type = type;
        }

        public Player getPlayer() {
            return player;
        }

        public void setPlayer(Player player) {
            this.player = player;
        }
    }

    /**
     * Enum representing player positions.
     */
 enum Position {
        FORWARD, MIDFIELD, DEFENSE, GOALKEEPER
    }

    /**
     * Enum representing announcement types.
     */
 enum AnnouncementType {
        SCORE, SAVE
    }

    // Main method for testing
    public static void main(String[] args) {
        // Example usage
        FootballTeam team = new FootballTeam();

        // Create players
        Player forward1 = new Player("John", 25, 10, Position.FORWARD);
        Player midfielder1 = new Player("Alice", 22, 8, Position.MIDFIELD);
        Player goalkeeper1 = new Player("Bob", 28, 1, Position.GOALKEEPER);

        // Add players to the team
        team.setPlayers(Arrays.asList(forward1, midfielder1, goalkeeper1));
        team.setFirstEleven(Arrays.asList(forward1, midfielder1));
        team.setSpareTeam(Arrays.asList(goalkeeper1));

        // Create announcements
        Announcement scoreAnnouncement = new Announcement(new Date(), AnnouncementType.SCORE, forward1);
        Announcement saveAnnouncement = new Announcement(new Date(), AnnouncementType.SAVE, goalkeeper1);

        team.setAnnouncements(Arrays.asList(scoreAnnouncement, saveAnnouncement));

        // Test methods
        System.out.println("Total Goal Scoring Announcements: " + team.calculateTotalGoalScoringAnnouncementsForFirstEleven());
        System.out.println("Midfielder with Highest Number: " + team.findMidfielderWithHighestNumber().getName());
        System.out.println("Average Age of Spare Team: " + team.calculateAverageAgeOfSpareTeam());
        System.out.println("Goal Saving Announcements: " + team.calculateGoalSavingAnnouncementsByGoalkeeper());
        System.out.println("Total Announcements for Forwards: " + team.calculateTotalAnnouncementsForForwardPlayers());
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:30:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
