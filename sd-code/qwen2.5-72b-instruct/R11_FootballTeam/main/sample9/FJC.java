import java.util.ArrayList;
import java.util.List;

/**
 * Enumeration representing the positions of football players.
 */
enum Position {
    FORWARD, MIDFIELDER, DEFENDER, GOALKEEPER
}

/**
 * Class representing a football player.
 */
class FootballPlayer {
    private String name;
    private int age;
    private int number;
    private Position position;
    private FootballTeam team;

    /**
     * Constructor for FootballPlayer.
     * @param name The name of the player.
     * @param age The age of the player.
     * @param number The jersey number of the player.
     * @param position The position of the player.
     */
public FootballPlayer() {
    }
    public FootballPlayer(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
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

    public FootballTeam getTeam() {
        return team;
    }

    public void setTeam(FootballTeam team) {
        this.team = team;
    }
}

/**
 * Class representing a football team.
 */
class FootballTeam {
    private String name;
    private List<FootballPlayer> players;
    private List<FootballPlayer> startingEleven;
    private List<FootballPlayer> spareTeam;

    /**
     * Constructor for FootballTeam.
     * @param name The name of the team.
     */
public FootballTeam() {
        this.players = new ArrayList<>();
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }
    public FootballTeam(String name) {
        this.name = name;
        this.players = new ArrayList<>();
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<FootballPlayer> getPlayers() {
        return players;
    }

    public List<FootballPlayer> getStartingEleven() {
        return startingEleven;
    }

    public List<FootballPlayer> getSpareTeam() {
        return spareTeam;
    }

    /**
     * Adds a player to the team.
     * @param player The player to add.
     */
    public void addPlayer(FootballPlayer player) {
        if (!players.contains(player)) {
            players.add(player);
            player.setTeam(this);
        }
    }

    /**
     * Removes a player from the team.
     * @param player The player to remove.
     */
    public void removePlayer(FootballPlayer player) {
        players.remove(player);
        startingEleven.remove(player);
        spareTeam.remove(player);
        player.setTeam(null);
    }

    /**
     * Adds a player to the starting eleven.
     * @param player The player to add to the starting eleven.
     */
    public void addToStartingEleven(FootballPlayer player) {
        if (players.contains(player) && !startingEleven.contains(player)) {
            startingEleven.add(player);
        }
    }

    /**
     * Adds a player to the spare team.
     * @param player The player to add to the spare team.
     */
    public void addToSpareTeam(FootballPlayer player) {
        if (players.contains(player) && !spareTeam.contains(player)) {
            spareTeam.add(player);
        }
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateGoalScoringAnnouncements() {
        int announcements = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                announcements++;
            }
        }
        return announcements;
    }

    /**
     * Identify the midfielder with the highest number.
     * @return The midfielder with the highest number, or null if no midfielders exist.
     */
    public FootballPlayer findMidfielderWithHighestNumber() {
        FootballPlayer highestNumberMidfielder = null;
        for (FootballPlayer player : players) {
            if (player.getPosition() == Position.MIDFIELDER) {
                if (highestNumberMidfielder == null || player.getNumber() > highestNumberMidfielder.getNumber()) {
                    highestNumberMidfielder = player;
                }
            }
        }
        return highestNumberMidfielder;
    }

    /**
     * Calculate the average age of spare team players.
     * @return The average age of spare team players, or 0.0 if the spare team is empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        double totalAge = 0;
        for (FootballPlayer player : spareTeam) {
            totalAge += player.getAge();
        }
        return totalAge / spareTeam.size();
    }

    /**
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The total number of goal-saving announcements.
     */
    public int countGoalSavingAnnouncements() {
        int announcements = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition() == Position.GOALKEEPER) {
                announcements++;
            }
        }
        return announcements;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of announcements made by forwards.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int announcements = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition() == Position.FORWARD) {
                announcements++;
            }
        }
        return announcements;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:05:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
