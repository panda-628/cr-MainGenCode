import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Represents a football player with attributes like name, age, number, and position.
 */
 class Player {
    private String name;
    private int age;
    private int number;
    private Position position;
    private FootballTeam team;

    // Constructor
public Player() {
    }
    public Player(String name, int age, int number, Position position) {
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
 * Represents a football team with starting eleven and spare team players.
 */
 class FootballTeam {
    private List<Player> startingEleven;
    private List<Player> spareTeam;

    // Constructor
    public FootballTeam() {
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

    // Getters and Setters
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
     * @param player The player to add.
     */
    public void addToStartingEleven(Player player) {
        if (!startingEleven.contains(player)) {
            startingEleven.add(player);
            player.setTeam(this);
        }
    }

    /**
     * Adds a player to the spare team.
     * @param player The player to add.
     */
    public void addToSpareTeam(Player player) {
        if (!spareTeam.contains(player)) {
            spareTeam.add(player);
            player.setTeam(this);
        }
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * Only forwards generate goal-scoring announcements.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateTotalGoalScoringAnnouncements() {
        return (int) startingEleven.stream()
                .filter(player -> player.getPosition() == Position.FORWARD)
                .count();
    }

    /**
     * Identify the midfielder with the highest number.
     * @return The midfielder with the highest number, or null if no midfielders exist.
     */
    public Player findMidfielderWithHighestNumber() {
        Optional<Player> result = startingEleven.stream()
                .filter(player -> player.getPosition() == Position.MIDFIELDER)
                .max((p1, p2) -> Integer.compare(p1.getNumber(), p2.getNumber()));
        return result.orElse(null);
    }

    /**
     * Calculate the average age of spare team players.
     * @return The average age as a floating-point number, or 0.0 if the spare team is empty.
     */
    public double calculateAverageAgeOfSpareTeamPlayers() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        double totalAge = spareTeam.stream().mapToInt(Player::getAge).sum();
        return totalAge / spareTeam.size();
    }

    /**
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The total number of goal-saving announcements, or 0 if no goalkeepers exist.
     */
    public int countGoalSavingAnnouncements() {
        return (int) startingEleven.stream()
                .filter(player -> player.getPosition() == Position.GOALKEEPER)
                .count();
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of announcements, or 0 if no forwards exist.
     */
    public int calculateTotalAnnouncementsByForwards() {
        return (int) startingEleven.stream()
                .filter(player -> player.getPosition() == Position.FORWARD)
                .count();
    }
}

/**
 * Enum representing the position of a football player.
 */
 enum Position {
    FORWARD, MIDFIELDER, DEFENDER, GOALKEEPER
}
/*=== COMPILE LOG ===
2025-06-29 09:03:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
