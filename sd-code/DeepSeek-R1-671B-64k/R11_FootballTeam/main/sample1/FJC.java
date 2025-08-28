import java.util.ArrayList;
import java.util.List;

 class Player {
    private String teamName;
    private String name;
    private int age;
    private int number;
    private Position position;
    private int goalsScored = 0;
    private int goalsSaved = 0;

public Player() {
    }
    public Player(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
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
     * Records a goal scored by a striker and returns an announcement.
     * Only strikers can score goals; others return null.
     * @return Announcement string or null if not a striker.
     */
    public String scoreGoal() {
        if (this.position != Position.STRIKER) {
            return null;
        }
        goalsScored++;
        return "Goal scored by number " + number + ": " + name;
    }

    /**
     * Records a goal saved by a goalkeeper and returns an announcement.
     * Only goalkeepers can save goals; others return null.
     * @return Announcement string or null if not a goalkeeper.
     */
    public String saveGoal() {
        if (this.position != Position.GOALKEEPER) {
            return null;
        }
        goalsSaved++;
        return "Goal saved by number " + number + ": " + name;
    }
}

 enum Position {
    STRIKER, GOALKEEPER, MIDFIELDER
}

 class FootballTeam {
    private String name;
    private List<Player> startingEleven = new ArrayList<>();
    private List<Player> spareTeam = new ArrayList<>();

public FootballTeam() {
    }
    public FootballTeam(String name) {
        this.name = name;
    }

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
        spareTeam.removeAll(startingEleven);
        for (Player player : startingEleven) {
            player.setTeamName(this.name);
        }
        this.startingEleven = startingEleven;
    }

    public List<Player> getSpareTeam() {
        return spareTeam;
    }

    public void setSpareTeam(List<Player> spareTeam) {
        startingEleven.removeAll(spareTeam);
        for (Player player : spareTeam) {
            player.setTeamName(this.name);
        }
        this.spareTeam = spareTeam;
    }

    public void addPlayerToStartingEleven(Player player) {
        if (spareTeam.contains(player)) {
            spareTeam.remove(player);
        }
        if (!startingEleven.contains(player)) {
            startingEleven.add(player);
            player.setTeamName(this.name);
        }
    }

    public void addPlayerToSpareTeam(Player player) {
        if (startingEleven.contains(player)) {
            startingEleven.remove(player);
        }
        if (!spareTeam.contains(player)) {
            spareTeam.add(player);
            player.setTeamName(this.name);
        }
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * Only goals scored by forwards (strikers) are counted.
     * @return Total goals scored by strikers in the starting eleven.
     */
    public int calculateTotalGoalScoringAnnouncements() {
        int total = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.STRIKER) {
                total += player.getGoalsScored();
            }
        }
        return total;
    }

    /**
     * Identify the midfielder with the highest jersey number among all players.
     * @return Midfielder player with the highest number, or null if none exist.
     */
    public Player findMidfielderWithHighestNumber() {
        Player highestMidfielder = null;
        int highestNumber = Integer.MIN_VALUE;
        List<Player> allPlayers = new ArrayList<>();
        allPlayers.addAll(startingEleven);
        allPlayers.addAll(spareTeam);
        for (Player player : allPlayers) {
            if (player.getPosition() == Position.MIDFIELDER) {
                if (player.getNumber() > highestNumber) {
                    highestNumber = player.getNumber();
                    highestMidfielder = player;
                }
            }
        }
        return highestMidfielder;
    }

    /**
     * Calculate the average age of spare team players.
     * @return Average age as float; 0.0 if spare team is empty.
     */
    public float calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0f;
        }
        int totalAge = 0;
        for (Player player : spareTeam) {
            totalAge += player.getAge();
        }
        return (float) totalAge / spareTeam.size();
    }

    /**
     * Count goal-saving announcements by all goalkeepers in the team.
     * @return Total saves by goalkeepers; 0 if none.
     */
    public int countGoalSavingAnnouncements() {
        int totalSaves = 0;
        List<Player> allPlayers = new ArrayList<>();
        allPlayers.addAll(startingEleven);
        allPlayers.addAll(spareTeam);
        for (Player player : allPlayers) {
            if (player.getPosition() == Position.GOALKEEPER) {
                totalSaves += player.getGoalsSaved();
            }
        }
        return totalSaves;
    }

    /**
     * Calculate total announcements (goals scored) by all forwards (strikers) in the team.
     * @return Total announcements; 0 if none.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int total = 0;
        List<Player> allPlayers = new ArrayList<>();
        allPlayers.addAll(startingEleven);
        allPlayers.addAll(spareTeam);
        for (Player player : allPlayers) {
            if (player.getPosition() == Position.STRIKER) {
                total += player.getGoalsScored();
            }
        }
        return total;
    }
}
/*=== COMPILE LOG ===
2025-06-30 22:01:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
