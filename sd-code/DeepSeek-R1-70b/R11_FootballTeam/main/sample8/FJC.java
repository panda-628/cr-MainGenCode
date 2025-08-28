/**
 * Represents a football player with their attributes and announcement methods.
 */
 class FootballPlayer {
    private String team;
    private String name;
    private int age;
    private int number;
    private Position position;
    private boolean isGoalkeeper;
    private int goalScoringAnnouncements;
    private int goalSavingAnnouncements;

public FootballPlayer() {
        this.goalScoringAnnouncements = 0;
        this.goalSavingAnnouncements = 0;
    }
    public FootballPlayer(String name, int age, int number, Position position, boolean isGoalkeeper) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.isGoalkeeper = isGoalkeeper;
        this.goalScoringAnnouncements = 0;
        this.goalSavingAnnouncements = 0;
    }

    // Getters and Setters
    public String getTeam() { return team; }
    public void setTeam(String team) { this.team = team; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }
    public Position getPosition() { return position; }
    public void setPosition(Position position) { this.position = position; }
    public boolean isGoalkeeper() { return isGoalkeeper; }
    public void setGoalkeeper(boolean goalkeeper) { isGoalkeeper = goalkeeper; }
    public int getGoalScoringAnnouncements() { return goalScoringAnnouncements; }
    public void setGoalScoringAnnouncements(int goalScoringAnnouncements) { this.goalScoringAnnouncements = goalScoringAnnouncements; }
    public int getGoalSavingAnnouncements() { return goalSavingAnnouncements; }
    public void setGoalSavingAnnouncements(int goalSavingAnnouncements) { this.goalSavingAnnouncements = goalSavingAnnouncements; }

    /**
     * Announces a goal scored by this player, incrementing their goal-scoring announcement count.
     * This method is only effective if the player's position is FORWARD.
     */
    public void announceGoalScored() {
        if (this.position == Position.FORWARD) {
            this.goalScoringAnnouncements++;
        }
    }

    /**
     * Announces a goal saved by this player, incrementing their goal-saving announcement count.
     * This method is only effective if the player's position is DEFENSE and they are a goalkeeper.
     */
    public void announceGoalSaved() {
        if (this.position == Position.DEFENSE && this.isGoalkeeper) {
            this.goalSavingAnnouncements++;
        }
    }
}

/**
 * Represents a football team with its players and computational methods.
 */
 class FootballTeam {
    private String name;
    private List<FootballPlayer> startingEleven;
    private List<FootballPlayer> sparesTeam;

public FootballTeam() {
        this.startingEleven = new ArrayList<>();
        this.sparesTeam = new ArrayList<>();
    }
    public FootballTeam(String name) {
        this.name = name;
        this.startingEleven = new ArrayList<>();
        this.sparesTeam = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<FootballPlayer> getStartingEleven() { return startingEleven; }
    public void setStartingEleven(List<FootballPlayer> startingEleven) { this.startingEleven = startingEleven; }
    public List<FootballPlayer> getSparesTeam() { return sparesTeam; }
    public void setSparesTeam(List<FootballPlayer> sparesTeam) { this.sparesTeam = sparesTeam; }

    /**
     * Adds a player to the starting eleven.
     * @param player the player to add
     */
    public void addToStartingEleven(FootballPlayer player) {
        if (!this.startingEleven.contains(player)) {
            this.startingEleven.add(player);
            player.setTeam(this.name);
        }
    }

    /**
     * Adds a player to the spares team.
     * @param player the player to add
     */
    public void addToSparesTeam(FootballPlayer player) {
        if (!this.sparesTeam.contains(player)) {
            this.sparesTeam.add(player);
            player.setTeam(this.name);
        }
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * Only forwards are considered.
     * @return The total number of announcements
     */
    public int countStartingElevenForwardGoalAnnouncements() {
        int total = 0;
        for (FootballPlayer player : this.startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalScoringAnnouncements();
            }
        }
        return total;
    }

    /**
     * Identify the midfielder with the highest number in the team.
     * @return The midfielder with the highest number, or null if none found
     */
    public FootballPlayer findMidfielderWithHighestNumber() {
        FootballPlayer highest = null;
        int highestNumber = -1;
        for (FootballPlayer player : this.startingEleven) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (player.getNumber() > highestNumber) {
                    highestNumber = player.getNumber();
                    highest = player;
                }
            }
        }
        for (FootballPlayer player : this.sparesTeam) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (player.getNumber() > highestNumber) {
                    highestNumber = player.getNumber();
                    highest = player;
                }
            }
        }
        return highest;
    }

    /**
     * Calculate the average age of the spare team players.
     * @return The average age, or 0.0 if the spare team is empty
     */
    public double calculateSpareTeamAverageAge() {
        if (this.sparesTeam.isEmpty()) {
            return 0.0;
        }
        double totalAge = 0.0;
        for (FootballPlayer player : this.sparesTeam) {
            totalAge += player.getAge();
        }
        return totalAge / this.sparesTeam.size();
    }

    /**
     * Count the number of goal-saving announcements made by all goalkeepers in the team.
     * @return The total number of announcements
     */
    public int countGoalkeeperGoalSavingAnnouncements() {
        int total = 0;
        for (FootballPlayer player : this.startingEleven) {
            if (player.getPosition() == Position.DEFENSE && player.isGoalkeeper()) {
                total += player.getGoalSavingAnnouncements();
            }
        }
        for (FootballPlayer player : this.sparesTeam) {
            if (player.getPosition() == Position.DEFENSE && player.isGoalkeeper()) {
                total += player.getGoalSavingAnnouncements();
            }
        }
        return total;
    }

    /**
     * Calculate the total number of announcements made by all forwards in the team.
     * @return The total number of announcements
     */
    public int countAllForwardsAnnouncements() {
        int total = 0;
        for (FootballPlayer player : this.startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalScoringAnnouncements();
            }
        }
        for (FootballPlayer player : this.sparesTeam) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalScoringAnnouncements();
            }
        }
        return total;
    }
}

/**
 * Enum representing the possible positions of a football player.
 */
enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE
}
/*=== COMPILE LOG ===
2025-06-29 19:39:51
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R11_FootballTeam_sample8\src\FJC.java:68: 错误: 找不到符号
    private List<FootballPlayer> startingEleven;
            ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R11_FootballTeam_sample8\src\FJC.java:69: 错误: 找不到符号
    private List<FootballPlayer> sparesTeam;
            ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R11_FootballTeam_sample8\src\FJC.java:80: 错误: 找不到符号
    public List<FootballPlayer> getStartingEleven() { return startingEleven; }
           ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R11_FootballTeam_sample8\src\FJC.java:81: 错误: 找不到符号
    public void setStartingEleven(List<FootballPlayer> startingEleven) { this.startingEleven = startingEleven; }
                                  ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R11_FootballTeam_sample8\src\FJC.java:82: 错误: 找不到符号
    public List<FootballPlayer> getSparesTeam() { return sparesTeam; }
           ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R11_FootballTeam_sample8\src\FJC.java:83: 错误: 找不到符号
    public void setSparesTeam(List<FootballPlayer> sparesTeam) { this.sparesTeam = sparesTeam; }
                              ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R11_FootballTeam_sample8\src\FJC.java:73: 错误: 找不到符号
        this.startingEleven = new ArrayList<>();
                                  ^
  符号:   类 ArrayList
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R11_FootballTeam_sample8\src\FJC.java:74: 错误: 找不到符号
        this.sparesTeam = new ArrayList<>();
                              ^
  符号:   类 ArrayList
  位置: 类 FootballTeam
8 个错误
=== END COMPILE LOG ===*/
