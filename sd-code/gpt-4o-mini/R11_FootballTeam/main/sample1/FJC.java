import java.util.ArrayList;
import java.util.List;

/**
 * Enum to represent the position of a football player.
 */
enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE
}

/**
 * Represents a football player with specific attributes.
 */
class FootballPlayer {
    private String name;
    private int age;
    private int number;
    private String team;
    private Position position;
    private int goalsScored;
    private int goalsSaved;

    // Constructor
public FootballPlayer() {
        this.goalsScored = 0;
        this.goalsSaved = 0;
    }
    public FootballPlayer(String name, int age, int number, String team, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.team = team;
        this.position = position;
        this.goalsScored = 0;
        this.goalsSaved = 0;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }

    public String getTeam() { return team; }
    public void setTeam(String team) { this.team = team; }

    public Position getPosition() { return position; }
    public void setPosition(Position position) { this.position = position; }

    public int getGoalsScored() { return goalsScored; }
    public void scoreGoal() {
        this.goalsScored++;
    }

    public int getGoalsSaved() { return goalsSaved; }
    public void saveGoal() {
        this.goalsSaved++;
    }
}

/**
 * Represents a football team that contains players.
 */
class FootballTeam {
    private List<FootballPlayer> startingEleven;
    private List<FootballPlayer> spareTeam;

    public FootballTeam() {
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

    public List<FootballPlayer> getStartingEleven() { return startingEleven; }
    public List<FootballPlayer> getSpareTeam() { return spareTeam; }

    /**
     * Calculates the total number of goal-scoring announcements for starting eleven players.
     * @return The total number of goal-scoring announcements made by forwards.
     */
    public int calculateTotalGoalScoringAnnouncements() {
        int totalAnnouncements = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                totalAnnouncements += player.getGoalsScored();
            }
        }
        return totalAnnouncements;
    }

    /**
     * Identifies the midfielder with the highest number.
     * @return The midfielder with the highest number, or null if no midfielders are found.
     */
    public FootballPlayer identifyMidfielderWithHighestNumber() {
        FootballPlayer highestMidfielder = null;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (highestMidfielder == null || player.getNumber() > highestMidfielder.getNumber()) {
                    highestMidfielder = player;
                }
            }
        }
        return highestMidfielder;
    }

    /**
     * Calculates the average age of spare team players.
     * @return The average age of spare team players as a floating-point number. Returns 0.0 if no players are present.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        double totalAge = 0.0;
        for (FootballPlayer player : spareTeam) {
            totalAge += player.getAge();
        }
        return totalAge / spareTeam.size();
    }

    /**
     * Counts the number of goal-saving announcements made by goalkeepers in the team.
     * @return The total number of goal-saving announcements made by goalkeepers. Returns 0 if there are no goalkeepers.
     */
    public int countGoalSavingAnnouncements() {
        int totalSaves = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.DEFENSE) {
                totalSaves += player.getGoalsSaved();
            }
        }
        return totalSaves;
    }

    /**
     * Calculates the total number of announcements made by all forwards on the team.
     * @return The total number of announcements made by forwards. Returns 0 if there are no forwards or announcements.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int totalAnnouncements = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                totalAnnouncements += player.getGoalsScored();
            }
        }
        return totalAnnouncements;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:11:17
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
