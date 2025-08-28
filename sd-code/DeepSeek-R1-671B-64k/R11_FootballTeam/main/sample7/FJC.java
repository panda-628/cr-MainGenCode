/**
 * Represents the position of a football player.
 */
 enum Position {
    FORWARD, MIDFIELD, GOALKEEPER, DEFENDER
}

/**
 * Represents a football player with attributes and actions.
 */
 class Player {
    private String name;
    private int age;
    private int number;
    private Position position;
    private FootballTeam team;
    private int goalsScored;
    private int goalsSaved;

    /**
     * Constructs a Player with given attributes.
     * 
     * @param name     The player's name.
     * @param age      The player's age.
     * @param number   The player's jersey number.
     * @param position The player's position.
     */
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

    public int getGoalsScored() {
        return goalsScored;
    }

    public void setGoalsScored(int goalsScored) {
        this.goalsScored = goalsScored;
    }

    public int getGoalsSaved() {
        return goalsSaved;
    }

    public void setGoalsSaved(int goalsSaved) {
        this.goalsSaved = goalsSaved;
    }

    /**
     * Records a goal scored by the player. Only forwards can score goals.
     */
    public void scoreGoal() {
        if (this.position == Position.FORWARD) {
            this.goalsScored++;
        }
    }

    /**
     * Records a goal saved by the player. Only goalkeepers can save goals.
     */
    public void saveGoal() {
        if (this.position == Position.GOALKEEPER) {
            this.goalsSaved++;
        }
    }
}

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a football team with players and operations.
 */
 class FootballTeam {
    private String name;
    private List<Player> startingEleven;
    private List<Player> spareTeam;

    /**
     * Constructs a FootballTeam with a name and initializes player lists.
     * 
     * @param name The team's name.
     */
public FootballTeam() {
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }
    public FootballTeam(String name) {
        this.name = name;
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
     * Adds a player to the starting eleven. Removes from spare team if present.
     * 
     * @param player The player to add.
     */
    public void addToStartingEleven(Player player) {
        if (spareTeam.contains(player)) {
            spareTeam.remove(player);
        }
        if (!startingEleven.contains(player)) {
            startingEleven.add(player);
            if (player.getTeam() != this) {
                if (player.getTeam() != null) {
                    player.getTeam().removePlayer(player);
                }
                player.setTeam(this);
            }
        }
    }

    /**
     * Adds a player to the spare team. Removes from starting eleven if present.
     * 
     * @param player The player to add.
     */
    public void addToSpareTeam(Player player) {
        if (startingEleven.contains(player)) {
            startingEleven.remove(player);
        }
        if (!spareTeam.contains(player)) {
            spareTeam.add(player);
            if (player.getTeam() != this) {
                if (player.getTeam() != null) {
                    player.getTeam().removePlayer(player);
                }
                player.setTeam(this);
            }
        }
    }

    /**
     * Removes a player from the team entirely.
     * 
     * @param player The player to remove.
     */
    public void removePlayer(Player player) {
        startingEleven.remove(player);
        spareTeam.remove(player);
        if (player.getTeam() == this) {
            player.setTeam(null);
        }
    }

    /**
     * Calculates total goal-scoring announcements by forwards in the starting eleven.
     * 
     * @return Total goals scored by starting eleven forwards.
     */
    public int calculateTotalGoalScoringAnnouncementsStartingEleven() {
        int total = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalsScored();
            }
        }
        return total;
    }

    /**
     * Finds the midfielder with the highest jersey number in the entire team.
     * 
     * @return Midfielder with highest number, or null if none exist.
     */
    public Player findMidfielderWithHighestNumber() {
        Player highestMidfielder = null;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (highestMidfielder == null || player.getNumber() > highestMidfielder.getNumber()) {
                    highestMidfielder = player;
                }
            }
        }
        for (Player player : spareTeam) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (highestMidfielder == null || player.getNumber() > highestMidfielder.getNumber()) {
                    highestMidfielder = player;
                }
            }
        }
        return highestMidfielder;
    }

    /**
     * Calculates the average age of spare team players.
     * 
     * @return Average age of spare team, or 0.0 if empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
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
     * Counts goal-saving announcements by all goalkeepers in the team.
     * 
     * @return Total saves by goalkeepers.
     */
    public int countGoalSavingAnnouncements() {
        int total = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.GOALKEEPER) {
                total += player.getGoalsSaved();
            }
        }
        for (Player player : spareTeam) {
            if (player.getPosition() == Position.GOALKEEPER) {
                total += player.getGoalsSaved();
            }
        }
        return total;
    }

    /**
     * Calculates total goal-scoring announcements by all forwards in the team.
     * 
     * @return Total goals scored by forwards.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int total = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalsScored();
            }
        }
        for (Player player : spareTeam) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalsScored();
            }
        }
        return total;
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:45:36
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R11_FootballTeam_sample7\src\FJC.java:111: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R11_FootballTeam_sample7\src\FJC.java:112: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
2 个错误
=== END COMPILE LOG ===*/
