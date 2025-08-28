import java.util.ArrayList;
import java.util.List;

// Class for Football Player
 class FootballPlayer {
    private String team;
    private String name;
    private int age;
    private int number;
    private String position;

    // Getters and Setters
public FootballPlayer() {
    }
    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }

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

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}

// Class for Football Team
 class FootballTeam {
    private List<FootballPlayer> players;

    // Constructor
    public FootballTeam() {
        this.players = new ArrayList<>();
    }

    // Method to add a player to the team
    public void addPlayer(FootballPlayer player) {
        players.add(player);
    }

    // Method to remove a player from the team
    public void removePlayer(FootballPlayer player) {
        players.remove(player);
    }

    // Getters and Setters
    public List<FootballPlayer> getPlayers() {
        return players;
    }

    // Method to calculate the total number of goal-scoring announcements for the starting eleven players
    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players of a given football team.
     * @return Total number of goal-scoring announcements
     */
    public int calculateTotalGoalScoringAnnouncements() {
        int totalAnnouncements = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition().equals("forward")) {
                // Logic to count goal-scoring announcements
                totalAnnouncements++;
            }
        }
        return totalAnnouncements;
    }

    // Method to identify midfielder with the highest number
    /**
     * Identify midfielder with the highest number.
     * @return FootballPlayer object representing the midfielder with the highest number
     */
    public FootballPlayer identifyMidfielderWithHighestNumber() {
        FootballPlayer highestMidfielder = null;
        int maxNumber = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition().equals("midfield")) {
                if (player.getNumber() > maxNumber) {
                    maxNumber = player.getNumber();
                    highestMidfielder = player;
                }
            }
        }
        return highestMidfielder;
    }

    // Method to calculate the average age of spare team players
    /**
     * Calculate the average age of spare team players.
     * @return Average age of spare team players
     */
    public float calculateAverageAgeOfSpareTeamPlayers() {
        int totalAge = 0;
        int sparePlayersCount = 0;
        for (FootballPlayer player : players) {
            if (!player.getPosition().equals("starting")) {
                totalAge += player.getAge();
                sparePlayersCount++;
            }
        }
        if (sparePlayersCount == 0) {
            return 0.0f;
        }
        return (float) totalAge / sparePlayersCount;
    }

    // Method to count the number of goal-saving announcements made by all goalkeepers on the team
    /**
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return Number of goal-saving announcements made by goalkeepers
     */
    public int countGoalSavingAnnouncementsByGoalkeepers() {
        int totalGoalSavingAnnouncements = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition().equals("goalkeeper")) {
                // Logic to count goal-saving announcements
                totalGoalSavingAnnouncements++;
            }
        }
        return totalGoalSavingAnnouncements;
    }

    // Method to calculate the total number of announcements made by all forwards on the team
    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return Total number of announcements made by forwards
     */
    public int calculateTotalAnnouncementsByForwards() {
        int totalAnnouncementsByForwards = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition().equals("forward")) {
                // Logic to count announcements made by forwards
                totalAnnouncementsByForwards++;
            }
        }
        return totalAnnouncementsByForwards;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:46:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
