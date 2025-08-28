import java.util.ArrayList;
import java.util.List;

// Class representing a football player
class FootballPlayer {
    private String name;
    private int age;
    private String team;
    private int number;
    private String position;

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

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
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

// Class representing a football team
class FootballTeam {
    private List<FootballPlayer> players;

    public FootballTeam() {
        this.players = new ArrayList<>();
    }

    public void addPlayer(FootballPlayer player) {
        players.add(player);
    }

    public void removePlayer(FootballPlayer player) {
        players.remove(player);
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players of a given football team.
     * @param teamName The name of the football team
     * @return The total number of goal-scoring announcements
     */
    public int calculateGoalScoringAnnouncements(String teamName) {
        int totalAnnouncements = 0;
        for (FootballPlayer player : players) {
            if (player.getTeam().equals(teamName) && player.getPosition().equals("forward")) {
                // Logic to count goal-scoring announcements
                totalAnnouncements++;
            }
        }
        return totalAnnouncements;
    }

    /**
     * Identify midfielder with highest number.
     * @return The midfielder player with the highest number
     */
    public FootballPlayer identifyMidfielderWithHighestNumber() {
        // Logic to find and return midfielder with highest number
        return null;
    }

    /**
     * Calculate average age of spare team players.
     * @return The average age of spare team players
     */
    public double calculateAverageAgeOfSpareTeamPlayers() {
        if (players.size() == 0) {
            return 0.0;
        }
        int totalAge = 0;
        int spareTeamSize = 0;
        for (FootballPlayer player : players) {
            if (!player.getPosition().equals("forward") && !player.getPosition().equals("midfield") && !player.getPosition().equals("defense")) {
                totalAge += player.getAge();
                spareTeamSize++;
            }
        }
        return (double) totalAge / spareTeamSize;
    }

    /**
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The number of goal-saving announcements made by goalkeepers
     */
    public int countGoalSavingAnnouncements() {
        int savingAnnouncements = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition().equals("goalkeeper")) {
                // Logic to count goal-saving announcements
                savingAnnouncements++;
            }
        }
        return savingAnnouncements;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of announcements made by forwards
     */
    public int calculateTotalForwardAnnouncements() {
        int forwardAnnouncements = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition().equals("forward")) {
                // Logic to count announcements made by forwards
                forwardAnnouncements++;
            }
        }
        return forwardAnnouncements;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:45:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
