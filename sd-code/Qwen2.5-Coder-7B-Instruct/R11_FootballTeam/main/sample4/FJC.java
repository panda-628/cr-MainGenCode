import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

 class FootballPlayer {
    private String name;
    private int age;
    private int number;
    private String position;

    // Getters and Setters
public FootballPlayer() {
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

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}

 class FootballTeam {
    private List<FootballPlayer> startingEleven;
    private List<FootballPlayer> spareTeam;

    public FootballTeam() {
        startingEleven = new ArrayList<>();
        spareTeam = new ArrayList<>();
    }

    /**
     * Adds a player to the starting eleven.
     * @param player The player to add.
     */
    public void addPlayerToStartingEleven(FootballPlayer player) {
        startingEleven.add(player);
    }

    /**
     * Adds a player to the spare team.
     * @param player The player to add.
     */
    public void addPlayerToSpareTeam(FootballPlayer player) {
        spareTeam.add(player);
    }

    /**
     * Calculates the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateTotalScoringAnnouncements() {
        int count = 0;
        for (FootballPlayer player : startingEleven) {
            if ("FORWARD".equalsIgnoreCase(player.getPosition())) {
                count++;
            }
        }
        return count;
    }

    /**
     * Identifies the midfielder with the highest number.
     * @return The midfielder with the highest number, or null if no midfielders found.
     */
    public FootballPlayer findHighestNumberMidfielder() {
        Optional<FootballPlayer> highestNumberMidfielder = spareTeam.stream()
                .filter(player -> "MIDFIELD".equalsIgnoreCase(player.getPosition()))
                .max((p1, p2) -> Integer.compare(p1.getNumber(), p2.getNumber()));
        return highestNumberMidfielder.orElse(null);
    }

    /**
     * Calculates the average age of spare team players.
     * @return The average age of spare team players.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        int totalAge = spareTeam.stream().mapToInt(FootballPlayer::getAge).sum();
        return (double) totalAge / spareTeam.size();
    }

    /**
     * Counts the number of goal-saving announcements made by all goalkeepers.
     * @return The total number of goal-saving announcements.
     */
    public int calculateTotalGoalSavingsAnnouncements() {
        int count = 0;
        for (FootballPlayer player : startingEleven) {
            if ("GOALKEEPER".equalsIgnoreCase(player.getPosition())) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the total number of announcements made by all forwards.
     * @return The total number of announcements.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int count = 0;
        for (FootballPlayer player : startingEleven) {
            if ("FORWARD".equalsIgnoreCase(player.getPosition())) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:22:17
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
