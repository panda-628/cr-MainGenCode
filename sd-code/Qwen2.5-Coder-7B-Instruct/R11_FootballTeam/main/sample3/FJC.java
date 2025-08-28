import java.util.ArrayList;
import java.util.List;

/**
 * Represents a football player with their team, name, age, number, and position.
 */
 class Player {
    private String team;
    private String name;
    private int age;
    private int number;
    private String position;

    /**
     * Creates a new player with the specified details.
     * @param team The team the player belongs to.
     * @param name The name of the player.
     * @param age The age of the player.
     * @param number The player's number.
     * @param position The position of the player (e.g., "forward", "midfield", "defense").
     */
public Player() {
    }
    public Player(String team, String name, int age, int number, String position) {
        this.team = team;
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
    }

    // Getters and setters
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

/**
 * Represents a football team with players, including both the starting eleven and spare team.
 */
 class FootballTeam {
    private String teamName;
    private List<Player> startingEleven;
    private List<Player> spareTeam;

    /**
     * Creates a new football team with the specified name and initial player lists.
     * @param teamName The name of the football team.
     * @param startingEleven The list of players in the starting eleven.
     * @param spareTeam The list of players in the spare team.
     */
public FootballTeam() {
    }
    public FootballTeam(String teamName, List<Player> startingEleven, List<Player> spareTeam) {
        this.teamName = teamName;
        this.startingEleven = startingEleven;
        this.spareTeam = spareTeam;
    }

    // Getters and setters
    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public List<Player> getStartingEleven() {
        return startingEleven;
    }

    public void setStartingEleven(List<Player> startingEleven) {
        this.startingEleven = startingEleven;
    }

    public List<Player> getSpareTeam() {
        return spareTeam;
    }

    public void setSpareTeam(List<Player> spareTeam) {
        this.spareTeam = spareTeam;
    }

    /**
     * Calculates the total number of goal-scoring announcements for the starting eleven players of the team.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateGoalScoringAnnouncements() {
        int count = 0;
        for (Player player : startingEleven) {
            if ("forward".equals(player.getPosition())) {
                count++;
            }
        }
        return count;
    }

    /**
     * Identifies the midfielder with the highest number.
     * @return The midfielder player with the highest number, or null if no midfielders are found.
     */
    public Player identifyMidfielderWithHighestNumber() {
        Player highestNumberMidfielder = null;
        for (Player player : startingEleven) {
            if ("midfield".equals(player.getPosition())) {
                if (highestNumberMidfielder == null || player.getNumber() > highestNumberMidfielder.getNumber()) {
                    highestNumberMidfielder = player;
                }
            }
        }
        return highestNumberMidfielder;
    }

    /**
     * Calculates the average age of spare team players.
     * @return The average age of spare team players, or 0.0 if the spare team is empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        int totalAge = 0;
        for (Player player : spareTeam) {
            totalAge += player.getAge();
        }
        return (double) totalAge / spareTeam.size();
    }

    /**
     * Counts the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The number of goal-saving announcements.
     */
    public int countGoalSavingAnnouncements() {
        int count = 0;
        for (Player player : startingEleven) {
            if ("defense".equals(player.getPosition())) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the total number of announcements made by all forwards on the team.
     * @return The total number of announcements made by forwards.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int count = 0;
        for (Player player : startingEleven) {
            if ("forward".equals(player.getPosition())) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:18:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
