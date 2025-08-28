import java.util.ArrayList;
import java.util.List;

/**
 * Enumeration to represent player positions.
 */
enum Position {
    FORWARD, MIDFIELDER, DEFENDER, GOALKEEPER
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
    private int goalScoringAnnouncements;
    private int goalSavingAnnouncements;

    // Constructor
public FootballPlayer() {
        this.goalScoringAnnouncements = 0;
        this.goalSavingAnnouncements = 0;
    }
    public FootballPlayer(String team, String name, int age, int number, Position position) {
        this.team = team;
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.goalScoringAnnouncements = 0;
        this.goalSavingAnnouncements = 0;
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

    public int getGoalScoringAnnouncements() {
        return goalScoringAnnouncements;
    }

    public void setGoalScoringAnnouncements(int goalScoringAnnouncements) {
        this.goalScoringAnnouncements = goalScoringAnnouncements;
    }

    public int getGoalSavingAnnouncements() {
        return goalSavingAnnouncements;
    }

    public void setGoalSavingAnnouncements(int goalSavingAnnouncements) {
        this.goalSavingAnnouncements = goalSavingAnnouncements;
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
     * @return Total number of goal-scoring announcements by forwards in the starting eleven.
     */
    public int calculateTotalGoalScoringAnnouncements() {
        int total = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalScoringAnnouncements();
            }
        }
        return total;
    }

    /**
     * Identify the midfielder with the highest number.
     * @return The midfielder with the highest number, or null if no midfielders exist.
     */
    public FootballPlayer findMidfielderWithHighestNumber() {
        FootballPlayer highestNumberMidfielder = null;
        int maxNumber = Integer.MIN_VALUE;

        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.MIDFIELDER && player.getNumber() > maxNumber) {
                maxNumber = player.getNumber();
                highestNumberMidfielder = player;
            }
        }

        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == Position.MIDFIELDER && player.getNumber() > maxNumber) {
                maxNumber = player.getNumber();
                highestNumberMidfielder = player;
            }
        }

        return highestNumberMidfielder;
    }

    /**
     * Calculate the average age of spare team players.
     * @return Average age of spare team players as a floating-point number, or 0.0 if the spare team is empty.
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
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return Total number of goal-saving announcements by goalkeepers, or 0 if none exist.
     */
    public int countGoalSavingAnnouncements() {
        int total = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.GOALKEEPER) {
                total += player.getGoalSavingAnnouncements();
            }
        }

        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == Position.GOALKEEPER) {
                total += player.getGoalSavingAnnouncements();
            }
        }

        return total;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return Total number of announcements by forwards, or 0 if no forwards exist.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int total = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalScoringAnnouncements();
            }
        }

        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalScoringAnnouncements();
            }
        }

        return total;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:58:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
