import java.util.ArrayList;
import java.util.List;

/**
 * Enum representing the position of a football player.
 */
enum Position {
    FORWARD, MIDFIELDER, GOALKEEPER
}

/**
 * Class representing a football player.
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
 * Class representing a football team.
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
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateGoalScoringAnnouncements() {
        int count = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                count++;
            }
        }
        return count;
    }

    /**
     * Identify the midfielder with the highest number.
     * @return The midfielder with the highest number, or null if no midfielders exist.
     */
    public FootballPlayer identifyMidfielderWithHighestNumber() {
        FootballPlayer highestMidfielder = null;
        int maxNumber = Integer.MIN_VALUE;

        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.MIDFIELDER && player.getNumber() > maxNumber) {
                maxNumber = player.getNumber();
                highestMidfielder = player;
            }
        }

        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == Position.MIDFIELDER && player.getNumber() > maxNumber) {
                maxNumber = player.getNumber();
                highestMidfielder = player;
            }
        }

        return highestMidfielder;
    }

    /**
     * Calculate the average age of spare team players.
     * @return The average age as a floating-point number, or 0.0 if the spare team is empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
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
     * @return The total number of goal-saving announcements.
     */
    public int countGoalSavingAnnouncements() {
        int count = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.GOALKEEPER) {
                count++;
            }
        }

        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == Position.GOALKEEPER) {
                count++;
            }
        }

        return count;
    }

    /**
     * Calculate the total number of announcements made by all forwards.
     * @return The total number of announcements, or 0 if there are no forwards.
     */
    public int calculateTotalForwardAnnouncements() {
        int count = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                count++;
            }
        }

        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == Position.FORWARD) {
                count++;
            }
        }

        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:04:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
