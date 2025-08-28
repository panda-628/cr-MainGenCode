import java.util.ArrayList;
import java.util.List;

/**
 * Represents a football player with attributes like team, name, age, number, and position.
 */
class FootballPlayer {
    private String team;
    private String name;
    private int age;
    private int number;
    private Position position;

    // Constructor
public FootballPlayer() {
    }
    public FootballPlayer(String team, String name, int age, int number, Position position) {
        this.team = team;
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
    }

    // Enum for player positions
 enum Position {
        FORWARD, MIDFIELD, DEFENSE, GOALKEEPER
    }

    // Announce a goal scored by a forward
    public String announceGoal() {
        if (this.position == Position.FORWARD) {
            return "Goal scored by #" + this.number + " " + this.name;
        }
        return null;
    }

    // Announce a goal saved by a goalkeeper
    public String announceGoalSave() {
        if (this.position == Position.GOALKEEPER) {
            return "Goal saved by #" + this.number + " " + this.name;
        }
        return null;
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
}

/**
 * Represents a football team with starting eleven and spare team players.
 */
class FootballTeam {
    private List<FootballPlayer> startingEleven;
    private List<FootballPlayer> spareTeam;

    // Constructor
    public FootballTeam() {
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateGoalScoringAnnouncements() {
        int count = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == FootballPlayer.Position.FORWARD && player.announceGoal() != null) {
                count++;
            }
        }
        return count;
    }

    /**
     * Identify the midfielder with the highest number within all players of a football team.
     * @return The midfielder with the highest number, or null if no midfielders are found.
     */
    public FootballPlayer identifyMidfielderWithHighestNumber() {
        FootballPlayer highestNumberMidfielder = null;
        int maxNumber = Integer.MIN_VALUE;

        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == FootballPlayer.Position.MIDFIELD && player.getNumber() > maxNumber) {
                maxNumber = player.getNumber();
                highestNumberMidfielder = player;
            }
        }

        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == FootballPlayer.Position.MIDFIELD && player.getNumber() > maxNumber) {
                maxNumber = player.getNumber();
                highestNumberMidfielder = player;
            }
        }

        return highestNumberMidfielder;
    }

    /**
     * Calculate the average age of spare team players.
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
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The total number of goal-saving announcements.
     */
    public int countGoalSavingAnnouncements() {
        int count = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == FootballPlayer.Position.GOALKEEPER && player.announceGoalSave() != null) {
                count++;
            }
        }

        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == FootballPlayer.Position.GOALKEEPER && player.announceGoalSave() != null) {
                count++;
            }
        }

        return count;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of announcements, or 0 if there are no forwards.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int count = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == FootballPlayer.Position.FORWARD && player.announceGoal() != null) {
                count++;
            }
        }

        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == FootballPlayer.Position.FORWARD && player.announceGoal() != null) {
                count++;
            }
        }

        return count;
    }

    // Add a player to the starting eleven
    public void addToStartingEleven(FootballPlayer player) {
        startingEleven.add(player);
    }

    // Add a player to the spare team
    public void addToSpareTeam(FootballPlayer player) {
        spareTeam.add(player);
    }

    // Getters for starting eleven and spare team
    public List<FootballPlayer> getStartingEleven() {
        return startingEleven;
    }

    public List<FootballPlayer> getSpareTeam() {
        return spareTeam;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:05:09
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
