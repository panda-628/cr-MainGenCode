import java.util.ArrayList;
import java.util.List;

class FootballPlayer {
    private String name;
    private int age;
    private int number;
    private String position;
    private String team;

    // Constructor
public FootballPlayer() {
    }
    public FootballPlayer(String name, int age, int number, String position, String team) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.team = team;
    }

    // Getter and Setter methods for private properties

    /**
     * Get the name of the football player.
     * @return The name of the football player.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the football player.
     * @param name The name of the football player.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the age of the football player.
     * @return The age of the football player.
     */
    public int getAge() {
        return age;
    }

    /**
     * Set the age of the football player.
     * @param age The age of the football player.
     */
    public void setAge(int age) {
        this.age = age;
    }

    // Implement other getter and setter methods for number, position, and team

    // Other methods related to computational requirements can be implemented here
}

class FootballTeam {
    private List<FootballPlayer> players;

    // Constructor
    public FootballTeam() {
        this.players = new ArrayList<>();
    }

    // Getter and Setter methods for private properties

    /**
     * Add a football player to the team.
     * @param player The football player to be added.
     */
    public void addPlayer(FootballPlayer player) {
        players.add(player);
    }

    /**
     * Remove a football player from the team.
     * @param player The football player to be removed.
     */
    public void removePlayer(FootballPlayer player) {
        players.remove(player);
    }

    // Other methods related to computational requirements can be implemented here
}
/*=== COMPILE LOG ===
2025-06-29 14:46:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
