import java.util.ArrayList;
import java.util.List;

/**
 * Enum representing the position of a football player.
 */
enum Position {
    FORWARD, MIDFIELD, DEFENSE
}

/**
 * Class representing a football player with relevant attributes and behaviors.
 */
class FootballPlayer {
    private String team;
    private String name;
    private int age;
    private int number;
    private Position position;
    private int goalsScored;
    private int savesMade;

public FootballPlayer() {
        this.goalsScored = 0;
        this.savesMade = 0;
    }
    public FootballPlayer(String team, String name, int age, int number, Position position) {
        this.team = team;
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.goalsScored = 0;
        this.savesMade = 0;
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

    public int getGoalsScored() {
        return goalsScored;
    }

    public void scoreGoal() {
        goalsScored++;
    }

    public int getSavesMade() {
        return savesMade;
    }

    public void makeSave() {
        savesMade++;
    }
}

/**
 * Class representing a football team with players and relevant calculations.
 */
class Team {
    private List<FootballPlayer> startingEleven;
    private List<FootballPlayer> spareTeam;

    public Team() {
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

    public void addToStartingEleven(FootballPlayer player) {
        startingEleven.add(player);
    }

    public void addToSpareTeam(FootballPlayer player) {
        spareTeam.add(player);
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goals scored by forwards in the starting eleven.
     */
    public int totalGoalScoringAnnouncements() {
        int totalGoals = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                totalGoals += player.getGoalsScored();
            }
        }
        return totalGoals;
    }

    /**
     * Identify the midfielder with the highest number.
     * @return The midfielder with the highest number, or null if no midfielders exist.
     */
    public FootballPlayer highestNumberMidfielder() {
        FootballPlayer highest = null;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (highest == null || player.getNumber() > highest.getNumber()) {
                    highest = player;
                }
            }
        }
        return highest;
    }

    /**
     * Calculate the average age of spare team players.
     * @return The average age of spare team players as a floating-point number, or 0.0 if empty.
     */
    public double averageAgeOfSpareTeam() {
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
     * Count the number of goal-saving announcements made by all goalkeepers.
     * @return The total number of saves made by goalkeepers, or 0 if none.
     */
    public int totalGoalSavingAnnouncements() {
        int totalSaves = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.DEFENSE) {
                totalSaves += player.getSavesMade();
            }
        }
        return totalSaves;
    }

    /**
     * Calculate the total number of announcements made by all forwards.
     * @return The total number of goals scored by forwards, or 0 if none.
     */
    public int totalForwardAnnouncements() {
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
2025-06-30 09:08:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
