import java.util.ArrayList;
import java.util.List;

/**
 * Represents a football team with players and functionalities to manage them.
 */
 class FootballTeam {
    private List<Player> startingEleven;
    private List<Player> spareTeam;

    public FootballTeam() {
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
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
     * Calculates the total number of goal-scoring announcements for the starting eleven players.
     * Only forwards generate score announcements.
     * @return Total number of goal-scoring announcements.
     */
    public int calculateTotalGoalScoringAnnouncements() {
        int announcements = 0;
        for (Player player : startingEleven) {
            if (player instanceof Striker) {
                announcements += ((Striker) player).getGoalsScored();
            }
        }
        return announcements;
    }

    /**
     * Identifies the midfielder with the highest number.
     * @return The midfielder with the highest number or null if no midfielders are found.
     */
    public Midfielder identifyMidfielderWithHighestNumber() {
        Midfielder highestMidfielder = null;
        for (Player player : startingEleven) {
            if (player instanceof Midfielder) {
                if (highestMidfielder == null || player.getNumber() > highestMidfielder.getNumber()) {
                    highestMidfielder = (Midfielder) player;
                }
            }
        }
        return highestMidfielder;
    }

    /**
     * Calculates the average age of spare team players.
     * @return The average age of spare team players or 0.0 if the reserve team is empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        double totalAge = 0;
        for (Player player : spareTeam) {
            totalAge += player.getAge();
        }
        return totalAge / spareTeam.size();
    }

    /**
     * Counts the number of goal-saving announcements made by all goalkeepers on the team.
     * @return Total number of goal-saving announcements or 0 if no such announcements exist.
     */
    public int countGoalSavingAnnouncements() {
        int announcements = 0;
        for (Player player : startingEleven) {
            if (player instanceof Goalkeeper) {
                announcements += ((Goalkeeper) player).getSavesMade();
            }
        }
        return announcements;
    }

    /**
     * Calculates the total number of announcements made by all forwards on the team.
     * @return Total number of announcements made by forwards or 0 if there are no forwards.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int totalAnnouncements = 0;
        for (Player player : startingEleven) {
            if (player instanceof Striker) {
                totalAnnouncements += ((Striker) player).getAnnouncements();
            }
        }
        return totalAnnouncements;
    }
}

/**
 * Base class representing a football player.
 */
abstract class Player {
    private String name;
    private int age;
    private int number;

public Player() {
    }
    public Player(String name, int age, int number) {
        this.name = name;
        this.age = age;
        this.number = number;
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
}

/**
 * Class representing a goalkeeper in the football team.
 */
class Goalkeeper extends Player {
    private int savesMade;

public Goalkeeper() {
        this.savesMade = 0;
    }
    public Goalkeeper(String name, int age, int number) {
        super(name, age, number);
        this.savesMade = 0;
    }

    public int getSavesMade() {
        return savesMade;
    }

    public void incrementSavesMade() {
        this.savesMade++;
    }
}

/**
 * Class representing a midfielder in the football team.
 */
class Midfielder extends Player {
public Midfielder() {
    }
    public Midfielder(String name, int age, int number) {
        super(name, age, number);
    }
}

/**
 * Class representing a striker in the football team.
 */
class Striker extends Player {
    private int goalsScored;
    private int announcements;

public Striker() {
        this.goalsScored = 0;
        this.announcements = 0;
    }
    public Striker(String name, int age, int number) {
        super(name, age, number);
        this.goalsScored = 0;
        this.announcements = 0;
    }

    public int getGoalsScored() {
        return goalsScored;
    }

    public void scoreGoal() {
        this.goalsScored++;
        this.announcements++;
    }

    public int getAnnouncements() {
        return announcements;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:12:12
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
