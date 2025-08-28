import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a position of a football player.
 */
 enum PlayerPosition {
    FORWARD,
    MIDFIELD,
    DEFENSE
}

/**
 * Represents a football player with attributes like name, age, number, and duty.
 */
 class FootballPlayer {
    private String name;
    private int age;
    private int number;
    private PlayerPosition duty;

    /**
     * Constructs a new FootballPlayer with the given attributes.
     *
     * @param name the name of the player
     * @param age the age of the player
     * @param number the number of the player
     * @param duty the position of the player
     */
public FootballPlayer() {
    }
    public FootballPlayer(String name, int age, int number, PlayerPosition duty) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.duty = duty;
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

    public PlayerPosition getDuty() {
        return duty;
    }

    public void setDuty(PlayerPosition duty) {
        this.duty = duty;
    }
}

/**
 * Represents a football team with attributes like name and players.
 */
 class FootballTeam {
    private String name;
    private List<FootballPlayer> players;

    /**
     * Constructs a new FootballTeam with the given name and empty player list.
     *
     * @param name the name of the team
     */
public FootballTeam() {
        this.players = new ArrayList<>();
    }
    public FootballTeam(String name) {
        this.name = name;
        this.players = new ArrayList<>();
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

    public void setPlayers(List<FootballPlayer> players) {
        this.players = players;
    }

    /**
     * Adds a player to the team.
     *
     * @param player the player to add
     */
    public void addPlayer(FootballPlayer player) {
        players.add(player);
    }

    /**
     * Removes a player from the team.
     *
     * @param player the player to remove
     */
    public void removePlayer(FootballPlayer player) {
        players.remove(player);
    }

    /**
     * Identifies available players based on the given position.
     *
     * @param position the position to filter by
     * @return a list of players in the given position
     */
    public List<FootballPlayer> identifyAvailablePlayers(PlayerPosition position) {
        return players.stream()
                .filter(player -> player.getDuty() == position)
                .collect(Collectors.toList());
    }

    /**
     * Calculates the total number of goal-scoring announcements for the starting eleven players.
     *
     * @return the total number of goal-scoring announcements
     */
    public int calculateGoalScoringAnnouncements() {
        List<FootballPlayer> forwards = identifyAvailablePlayers(PlayerPosition.FORWARD);
        return forwards.size();
    }

    /**
     * Identifies the midfielder with the highest number.
     *
     * @return the midfielder with the highest number or null if no midfielder found
     */
    public FootballPlayer findMidfielderWithHighestNumber() {
        List<FootballPlayer> midfielders = identifyAvailablePlayers(PlayerPosition.MIDFIELD);
        if (midfielders.isEmpty()) {
            return null;
        }
        return midfielders.stream()
                .max(Comparator.comparingInt(FootballPlayer::getNumber))
                .orElse(null);
    }

    /**
     * Calculates the average age of spare team players.
     *
     * @return the average age of spare team players as a floating-point number
     */
    public double calculateAverageAgeOfSpareTeamPlayers() {
        List<FootballPlayer> spareTeam = identifyAvailablePlayers(PlayerPosition.DEFENSE);
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        return spareTeam.stream()
                .mapToInt(FootballPlayer::getAge)
                .average()
                .orElse(0.0);
    }

    /**
     * Counts the number of goal-saving announcements made by all goalkeepers.
     *
     * @return the total number of goal-saving announcements
     */
    public int countGoalSavingAnnouncements() {
        List<FootballPlayer> goalkeepers = identifyAvailablePlayers(PlayerPosition.DEFENSE);
        return goalkeepers.size();
    }

    /**
     * Calculates the total number of announcements made by all forwards.
     *
     * @return the total number of announcements
     */
    public int calculateTotalAnnouncementsByForwards() {
        List<FootballPlayer> forwards = identifyAvailablePlayers(PlayerPosition.FORWARD);
        return forwards.size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:18:04
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
