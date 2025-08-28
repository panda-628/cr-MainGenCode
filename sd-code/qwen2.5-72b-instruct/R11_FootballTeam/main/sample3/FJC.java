import java.util.ArrayList;
import java.util.List;

/**
 * Represents a football player with attributes such as name, age, number, position, and announcements.
 */
 class Player {
    private String name;
    private int age;
    private int number;
    private Position position;
    private List<String> announcements;

public Player() {
        this.announcements = new ArrayList<>();
    }
    public Player(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.announcements = new ArrayList<>();
    }

    // Getters and Setters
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

    public List<String> getAnnouncements() {
        return announcements;
    }

    public void addAnnouncement(String announcement) {
        this.announcements.add(announcement);
    }
}

/**
 * Represents a football team with starting eleven and spare team players.
 */
 class FootballTeam {
    private String teamName;
    private List<Player> startingEleven;
    private List<Player> spareTeam;

public FootballTeam() {
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }
    public FootballTeam(String teamName) {
        this.teamName = teamName;
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

    // Getters and Setters
    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public List<Player> getStartingEleven() {
        return startingEleven;
    }

    public List<Player> getSpareTeam() {
        return spareTeam;
    }

    /**
     * Adds a player to the starting eleven.
     * @param player The player to be added.
     */
    public void addPlayerToStartingEleven(Player player) {
        startingEleven.add(player);
    }

    /**
     * Adds a player to the spare team.
     * @param player The player to be added.
     */
    public void addPlayerToSpareTeam(Player player) {
        spareTeam.add(player);
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * @return Total number of goal-scoring announcements by forwards in the starting eleven.
     */
    public int calculateTotalGoalScoringAnnouncements() {
        int totalAnnouncements = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                totalAnnouncements += player.getAnnouncements().size();
            }
        }
        return totalAnnouncements;
    }

    /**
     * Identify the midfielder with the highest number.
     * @return The midfielder with the highest number, or null if no midfielders exist.
     */
    public Player findMidfielderWithHighestNumber() {
        Player highestNumberMidfielder = null;
        int maxNumber = Integer.MIN_VALUE;

        for (Player player : startingEleven) {
            if (player.getPosition() == Position.MIDFIELDER && player.getNumber() > maxNumber) {
                maxNumber = player.getNumber();
                highestNumberMidfielder = player;
            }
        }

        for (Player player : spareTeam) {
            if (player.getPosition() == Position.MIDFIELDER && player.getNumber() > maxNumber) {
                maxNumber = player.getNumber();
                highestNumberMidfielder = player;
            }
        }

        return highestNumberMidfielder;
    }

    /**
     * Calculate the average age of spare team players.
     * @return The average age of spare team players as a floating-point number, or 0.0 if the spare team is empty.
     */
    public double calculateAverageAgeOfSpareTeamPlayers() {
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
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return Total number of goal-saving announcements by goalkeepers, or 0 if none exist.
     */
    public int countGoalSavingAnnouncementsByGoalkeepers() {
        int totalAnnouncements = 0;

        for (Player player : startingEleven) {
            if (player.getPosition() == Position.GOALKEEPER) {
                totalAnnouncements += player.getAnnouncements().size();
            }
        }

        for (Player player : spareTeam) {
            if (player.getPosition() == Position.GOALKEEPER) {
                totalAnnouncements += player.getAnnouncements().size();
            }
        }

        return totalAnnouncements;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return Total number of announcements by forwards, or 0 if no forwards exist.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int totalAnnouncements = 0;

        for (Player player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                totalAnnouncements += player.getAnnouncements().size();
            }
        }

        for (Player player : spareTeam) {
            if (player.getPosition() == Position.FORWARD) {
                totalAnnouncements += player.getAnnouncements().size();
            }
        }

        return totalAnnouncements;
    }
}

/**
 * Enum representing the possible positions of a football player.
 */
 enum Position {
    FORWARD, MIDFIELDER, DEFENDER, GOALKEEPER
}
/*=== COMPILE LOG ===
2025-06-29 09:01:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
