import java.util.ArrayList;
import java.util.List;

/**
 * Represents a football player with attributes like name, age, number, position, and announcements.
 */
 class Player {
    private String name;
    private int age;
    private int number;
    private Position position;
    private List<String> announcements;
    private FootballTeam team;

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

    // Getter and Setter methods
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

    public void setAnnouncements(List<String> announcements) {
        this.announcements = announcements;
    }

    public FootballTeam getTeam() {
        return team;
    }

    public void setTeam(FootballTeam team) {
        this.team = team;
    }

    /**
     * Adds an announcement for the player.
     * @param announcement The announcement message to be added.
     */
    public void addAnnouncement(String announcement) {
        this.announcements.add(announcement);
    }
}

/**
 * Enum representing the possible positions of a football player.
 */
 enum Position {
    FORWARD, MIDFIELDER, DEFENDER, GOALKEEPER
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

    // Getter and Setter methods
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
     * Adds a player to the starting eleven.
     * @param player The player to be added.
     */
    public void addToStartingEleven(Player player) {
        if (!startingEleven.contains(player)) {
            startingEleven.add(player);
            player.setTeam(this);
        }
    }

    /**
     * Adds a player to the spare team.
     * @param player The player to be added.
     */
    public void addToSpareTeam(Player player) {
        if (!spareTeam.contains(player)) {
            spareTeam.add(player);
            player.setTeam(this);
        }
    }

    /**
     * Removes a player from the team.
     * @param player The player to be removed.
     */
    public void removeFromTeam(Player player) {
        startingEleven.remove(player);
        spareTeam.remove(player);
        player.setTeam(null);
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateTotalGoalScoringAnnouncements() {
        int count = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                count += player.getAnnouncements().size();
            }
        }
        return count;
    }

    /**
     * Identify the midfielder with the highest number.
     * @return The midfielder with the highest number, or null if no midfielders exist.
     */
    public Player findMidfielderWithHighestNumber() {
        Player highestNumberMidfielder = null;
        int highestNumber = Integer.MIN_VALUE;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.MIDFIELDER && player.getNumber() > highestNumber) {
                highestNumber = player.getNumber();
                highestNumberMidfielder = player;
            }
        }
        for (Player player : spareTeam) {
            if (player.getPosition() == Position.MIDFIELDER && player.getNumber() > highestNumber) {
                highestNumber = player.getNumber();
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
        for (Player player : spareTeam) {
            totalAge += player.getAge();
        }
        return (double) totalAge / spareTeam.size();
    }

    /**
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The total number of goal-saving announcements.
     */
    public int countGoalSavingAnnouncementsByGoalkeepers() {
        int count = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.GOALKEEPER) {
                count += player.getAnnouncements().size();
            }
        }
        for (Player player : spareTeam) {
            if (player.getPosition() == Position.GOALKEEPER) {
                count += player.getAnnouncements().size();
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
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                count += player.getAnnouncements().size();
            }
        }
        for (Player player : spareTeam) {
            if (player.getPosition() == Position.FORWARD) {
                count += player.getAnnouncements().size();
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:57:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
