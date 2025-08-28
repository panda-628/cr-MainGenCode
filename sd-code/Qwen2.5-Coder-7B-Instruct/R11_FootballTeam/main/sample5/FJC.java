/**
 * Enum representing the positions of the football players.
 */
 enum Position {
    FORWARD, MIDFIELD, DEFENSE, GOALKEEPER
}

/**
 * Represents a football player.
 */
 class FootballPlayer {
    private String name;
    private int age;
    private int number;
    private Position position;

    /**
     * Constructor to initialize a football player.
     * @param name The name of the player.
     * @param age The age of the player.
     * @param number The number of the player.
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
}

/**
 * Represents a football team.
 */
 class Team {
    private List<FootballPlayer> startingEleven;
    private List<FootballPlayer> spareTeam;
    private List<FootballPlayer> allPlayers;

    /**
     * Constructor to initialize a football team.
     */
    public Team() {
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
        this.allPlayers = new ArrayList<>();
    }

    /**
     * Adds a player to the starting eleven.
     * @param player The player to add.
     */
    public void addToStartingEleven(FootballPlayer player) {
        startingEleven.add(player);
        allPlayers.add(player);
    }

    /**
     * Adds a player to the spare team.
     * @param player The player to add.
     */
    public void addToSpareTeam(FootballPlayer player) {
        spareTeam.add(player);
        allPlayers.add(player);
    }

    /**
     * Calculates the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateGoalScoringAnnouncements() {
        int count = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                count++;
            }
        }
        return count;
    }

    /**
     * Identifies the midfielder with the highest number.
     * @return The midfielder with the highest number or null if no midfielders found.
     */
    public FootballPlayer identifyMidfielderWithHighestNumber() {
        FootballPlayer midfielderWithHighestNumber = null;
        for (FootballPlayer player : allPlayers) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (midfielderWithHighestNumber == null || player.getNumber() > midfielderWithHighestNumber.getNumber()) {
                    midfielderWithHighestNumber = player;
                }
            }
        }
        return midfielderWithHighestNumber;
    }

    /**
     * Calculates the average age of spare team players.
     * @return The average age of spare team players.
     */
    public double calculateAverageAgeOfSpareTeamPlayers() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        int totalAge = 0;
        for (FootballPlayer player : spareTeam) {
            totalAge += player.getAge();
        }
        return (double) totalAge / spareTeam.size();
    }

    /**
     * Counts the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The number of goal-saving announcements.
     */
    public int countGoalSavingAnnouncements() {
        int count = 0;
        for (FootballPlayer player : allPlayers) {
            if (player.getPosition() == Position.GOALKEEPER) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the total number of announcements made by all forwards on the team.
     * @return The total number of announcements.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int count = 0;
        for (FootballPlayer player : allPlayers) {
            if (player.getPosition() == Position.FORWARD) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:58:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample5\src\FJC.java:69: 错误: 找不到符号
    private List<FootballPlayer> startingEleven;
            ^
  符号:   类 List
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample5\src\FJC.java:70: 错误: 找不到符号
    private List<FootballPlayer> spareTeam;
            ^
  符号:   类 List
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample5\src\FJC.java:71: 错误: 找不到符号
    private List<FootballPlayer> allPlayers;
            ^
  符号:   类 List
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample5\src\FJC.java:77: 错误: 找不到符号
        this.startingEleven = new ArrayList<>();
                                  ^
  符号:   类 ArrayList
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample5\src\FJC.java:78: 错误: 找不到符号
        this.spareTeam = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample5\src\FJC.java:79: 错误: 找不到符号
        this.allPlayers = new ArrayList<>();
                              ^
  符号:   类 ArrayList
  位置: 类 Team
6 个错误
=== END COMPILE LOG ===*/
