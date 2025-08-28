import java.util.ArrayList;
import java.util.List;

/**
 * Represents the position of a football player.
 */
enum Position {
    FORWARD, MIDFIELDER, GOALKEEPER, DEFENDER
}

/**
 * Represents a football player.
 */
class FootballPlayer {
    private String team;
    private String name;
    private int age;
    private int number;
    private Position position;
    private int goalAnnouncements;
    private int saveAnnouncements;

    // Constructor
public FootballPlayer() {
        this.goalAnnouncements = 0;
        this.saveAnnouncements = 0;
    }
    public FootballPlayer(String team, String name, int age, int number, Position position) {
        this.team = team;
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.goalAnnouncements = 0;
        this.saveAnnouncements = 0;
    }

    // Getters and Setters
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

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public int getGoalAnnouncements() {
        return goalAnnouncements;
    }

    public int getSaveAnnouncements() {
        return saveAnnouncements;
    }

    /**
     * Simulates a goal-scoring action for forwards.
     * @return A message announcing the goal if the player is a forward, otherwise null.
     */
    public String scoreGoal() {
        if (this.position == Position.FORWARD) {
            goalAnnouncements++;
            return "Goal scored by " + name + " (Number: " + number + ")";
        }
        return null;
    }

    /**
     * Simulates a goal-saving action for goalkeepers.
     * @return A message announcing the save if the player is a goalkeeper, otherwise null.
     */
    public String saveGoal() {
        if (this.position == Position.GOALKEEPER) {
            saveAnnouncements++;
            return "Goal saved by " + name + " (Number: " + number + ")";
        }
        return null;
    }
}

/**
 * Represents a football team.
 */
class FootballTeam {
    private List<FootballPlayer> startingEleven;
    private List<FootballPlayer> spareTeam;

    // Constructor
    public FootballTeam() {
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

    // Getters and Setters
    public List<FootballPlayer> getStartingEleven() {
        return startingEleven;
    }

    public void setStartingEleven(List<FootballPlayer> startingEleven) {
        this.startingEleven = startingEleven;
    }

    public List<FootballPlayer> getSpareTeam() {
        return spareTeam;
    }

    public void setSpareTeam(List<FootballPlayer> spareTeam) {
        this.spareTeam = spareTeam;
    }

    /**
     * Adds a player to the starting eleven.
     * @param player The player to add.
     */
    public void addToStartingEleven(FootballPlayer player) {
        startingEleven.add(player);
    }

    /**
     * Adds a player to the spare team.
     * @param player The player to add.
     */
    public void addToSpareTeam(FootballPlayer player) {
        spareTeam.add(player);
    }

    /**
     * Calculates the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateTotalGoalScoringAnnouncements() {
        int total = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalAnnouncements();
            }
        }
        return total;
    }

    /**
     * Identifies the midfielder with the highest number.
     * @return The midfielder with the highest number, or null if no midfielders exist.
     */
    public FootballPlayer findMidfielderWithHighestNumber() {
        FootballPlayer highestMidfielder = null;
        int maxNumber = Integer.MIN_VALUE;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.MIDFIELDER && player.getNumber() > maxNumber) {
                highestMidfielder = player;
                maxNumber = player.getNumber();
            }
        }
        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == Position.MIDFIELDER && player.getNumber() > maxNumber) {
                highestMidfielder = player;
                maxNumber = player.getNumber();
            }
        }
        return highestMidfielder;
    }

    /**
     * Calculates the average age of spare team players.
     * @return The average age as a floating-point number, or 0.0 if the spare team is empty.
     */
    public double calculateAverageAgeOfSpareTeamPlayers() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        int totalAge = 0;
        for (FootballPlayer player : spareTeam) {
            totalAge += player.getAge();
        }
        return (double) totalAge / spareTeam.size();
    }

    /**
     * Counts the number of goal-saving announcements made by all goalkeepers.
     * @return The total number of goal-saving announcements.
     */
    public int countGoalSavingAnnouncements() {
        int total = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.GOALKEEPER) {
                total += player.getSaveAnnouncements();
            }
        }
        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == Position.GOALKEEPER) {
                total += player.getSaveAnnouncements();
            }
        }
        return total;
    }

    /**
     * Calculates the total number of announcements made by all forwards.
     * @return The total number of announcements, or 0 if there are no forwards.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int total = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalAnnouncements();
            }
        }
        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalAnnouncements();
            }
        }
        return total;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:57:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
