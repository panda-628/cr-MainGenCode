import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;

/**
 * Represents a football player with attributes like team, name, age, number, and position.
 */
 class Player {
    private Team team;
    private String name;
    private int age;
    private int number;
    private Position position;

    /**
     * Constructs a Player with the given attributes.
     * @param team The team the player belongs to.
     * @param name The name of the player.
     * @param age The age of the player.
     * @param number The number of the player.
     * @param position The position of the player.
     */
public Player() {
    }
    public Player(Team team, String name, int age, int number, Position position) {
        this.team = team;
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
    }

    // Getters and Setters
    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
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

    /**
     * Announces a goal if the player is a striker.
     */
    public void scoreGoal() {
        if (position == Position.FORWARD) {
            team.announceGoal(this.getNumber());
        }
    }

    /**
     * Announces a save if the player is a goalkeeper.
     */
    public void saveGoal() {
        if (position == Position.DEFENSE) {
            team.announceSave(this.getNumber());
        }
    }
}

/**
 * Represents a football team with methods to manage the starting eleven, spare team, and goal announcements.
 */
 class Team {
    private List<Player> startingEleven = new ArrayList<>();
    private List<Player> spareTeam = new ArrayList<>();
    private List<Integer> goalAnnouncements = new ArrayList<>();
    private List<Integer> saveAnnouncements = new ArrayList<>();

    /**
     * Adds a player to the team.
     * @param player The player to add.
     */
    public void addPlayer(Player player) {
        if (startingEleven.size() < 11) {
            startingEleven.add(player);
            player.setTeam(this);
        } else {
            spareTeam.add(player);
            player.setTeam(this);
        }
    }

    /**
     * Removes a player from the team.
     * @param player The player to remove.
     */
    public void removePlayer(Player player) {
        startingEleven.remove(player);
        spareTeam.remove(player);
        player.setTeam(null);
    }

    // Getters for starting eleven, spare team, and players
    public List<Player> getStartingEleven() {
        return startingEleven;
    }

    public List<Player> getSpareTeam() {
        return spareTeam;
    }

    /**
     * Announces a goal based on the player's number.
     * @param playerId The number of the player who scored a goal.
     */
    private void announceGoal(Integer playerId) {
        goalAnnouncements.add(playerId);
    }

    /**
     * Announces a save based on the player's number.
     * @param playerId The number of the player who saved a goal.
     */
    private void announceSave(Integer playerId) {
        saveAnnouncements.add(playerId);
    }

    /**
     * Calculates the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateGoalAnnouncements() {
        return goalAnnouncements.stream().filter(startingEleven::contains).mapToInt(Integer::intValue).sum();
    }

    /**
     * Identifies the midfielder with the highest number.
     * @return The player with the highest number, or null if no midfielder found.
     */
    public Player findMidfielderWithHighestNumber() {
        return startingEleven.stream()
                .filter(player -> player.getPosition() == Position.MIDFIELD)
                .max((p1, p2) -> Integer.compare(p1.getNumber(), p2.getNumber()))
                .orElse(null);
    }

    /**
     * Calculates the average age of spare team players.
     * @return The average age of spare team players, or 0.0 if the reserve team is empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        OptionalDouble averageAge = spareTeam.stream().mapToInt(Player::getAge).average();
        return averageAge.getAsDouble();
    }

    /**
     * Counts the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The total number of goal-saving announcements.
     */
    public int countGoalSavingAnnouncements() {
        return saveAnnouncements.size();
    }

    /**
     * Calculates the total number of announcements made by all forwards on the team.
     * @return The total number of announcements.
     */
    public int calculateTotalForwardAnnouncements() {
        return goalAnnouncements.size() + saveAnnouncements.size();
    }
}

/**
 * Enum representing the different positions of a player.
 */
enum Position {
    FORWARD, MIDFIELD, DEFENSE
}
/*=== COMPILE LOG ===
2025-06-29 22:58:49
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample2\src\FJC.java:77: 错误: announceGoal(Integer) 在 Team 中是 private 访问控制
            team.announceGoal(this.getNumber());
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample2\src\FJC.java:86: 错误: announceSave(Integer) 在 Team 中是 private 访问控制
            team.announceSave(this.getNumber());
                ^
2 个错误
=== END COMPILE LOG ===*/
