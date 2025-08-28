/**
 * Represents a football team.
 */
 class FootballTeam {
    private String name;
    private List<FootballPlayer> startingEleven;
    private List<FootballPlayer> spareTeam;

    /**
     * Creates a new football team with an empty starting eleven and spare team.
     * @param name The name of the football team.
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

    /**
     * Adds a player to the starting eleven.
     * @param player The player to add.
     */
    public void addToStartingEleven(FootballPlayer player) {
        startingEleven.add(player);
    }

    /**
     * Adds a player to the spare team.
     * @param player The player to add.
     */
    public void addToSpareTeam(FootballPlayer player) {
        spareTeam.add(player);
    }

    /**
     * Calculates the total number of goal-scoring announcements for the starting eleven players.
     * @return The count of goal-scoring announcements.
     */
    public int calculateGoalScoringAnnouncements() {
        return (int) startingEleven.stream()
                .filter(player -> player.getPosition() == Position.FORWARD)
                .mapToInt(FootballPlayer::getScoreAnnouncements)
                .sum();
    }

    /**
     * Identifies the midfielder with the highest number.
     * @return The midfielder with the highest number, or null if no midfielders are found.
     */
    public FootballPlayer findMidfielderWithHighestNumber() {
        return spareTeam.stream()
                .filter(player -> player.getPosition() == Position.MIDFIELD)
                .max(Comparator.comparingInt(FootballPlayer::getNumber))
                .orElse(null);
    }

    /**
     * Calculates the average age of spare team players.
     * @return The average age as a floating-point number.
     */
    public double calculateAverageAgeOfSpareTeam() {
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
     * @return The count of goal-saving announcements.
     */
    public int countGoalSavingAnnouncements() {
        return (int) spareTeam.stream()
                .filter(player -> player.getPosition() == Position.GOALKEEPER)
                .mapToInt(FootballPlayer::getGoalSavingAnnouncements)
                .sum();
    }

    /**
     * Calculates the total number of announcements made by all forwards.
     * @return The total number of announcements.
     */
    public int calculateTotalAnnouncementsByForwards() {
        return (int) startingEleven.stream()
                .filter(player -> player.getPosition() == Position.FORWARD)
                .mapToInt(FootballPlayer::getTotalAnnouncements)
                .sum();
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<FootballPlayer> getStartingEleven() {
        return startingEleven;
    }

    public void setStartingEleven(List<FootballPlayer> startingEleven) {
        this.startingEleven = startingEleven;
    }

    public List<FootballPlayer> getSpareTeam() {
        return spareTeam;
    }

    public void setSpareTeam(List<FootballPlayer> spareTeam) {
        this.spareTeam = spareTeam;
    }
}

/**
 * Represents a football player.
 */
 class FootballPlayer {
    private String name;
    private int age;
    private int number;
    private Position position;
    private int scoreAnnouncements;
    private int goalSavingAnnouncements;
    private int totalAnnouncements;

    /**
     * Creates a new football player.
     * @param name The name of the player.
     * @param age The age of the player.
     * @param number The player's number.
     * @param position The player's position.
     */
public FootballPlayer() {
        this.scoreAnnouncements = 0;
        this.goalSavingAnnouncements = 0;
        this.totalAnnouncements = 0;
    }
    public FootballPlayer(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.scoreAnnouncements = 0;
        this.goalSavingAnnouncements = 0;
        this.totalAnnouncements = 0;
    }

    /**
     * Increments the score announcements count.
     */
    public void incrementScoreAnnouncements() {
        scoreAnnouncements++;
        totalAnnouncements++;
    }

    /**
     * Increments the goal-saving announcements count.
     */
    public void incrementGoalSavingAnnouncements() {
        goalSavingAnnouncements++;
        totalAnnouncements++;
    }

    // Getters and setters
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

    public int getScoreAnnouncements() {
        return scoreAnnouncements;
    }

    public int getGoalSavingAnnouncements() {
        return goalSavingAnnouncements;
    }

    public int getTotalAnnouncements() {
        return totalAnnouncements;
    }
}

/**
 * Represents a position in football.
 */
enum Position {
    FORWARD, MIDFIELD, GOALKEEPER
}
/*=== COMPILE LOG ===
2025-06-29 22:58:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample6\src\FJC.java:6: 错误: 找不到符号
    private List<FootballPlayer> startingEleven;
            ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample6\src\FJC.java:7: 错误: 找不到符号
    private List<FootballPlayer> spareTeam;
            ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample6\src\FJC.java:102: 错误: 找不到符号
    public List<FootballPlayer> getStartingEleven() {
           ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample6\src\FJC.java:106: 错误: 找不到符号
    public void setStartingEleven(List<FootballPlayer> startingEleven) {
                                  ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample6\src\FJC.java:110: 错误: 找不到符号
    public List<FootballPlayer> getSpareTeam() {
           ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample6\src\FJC.java:114: 错误: 找不到符号
    public void setSpareTeam(List<FootballPlayer> spareTeam) {
                             ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample6\src\FJC.java:15: 错误: 找不到符号
        this.startingEleven = new ArrayList<>();
                                  ^
  符号:   类 ArrayList
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample6\src\FJC.java:16: 错误: 找不到符号
        this.spareTeam = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample6\src\FJC.java:53: 错误: 找不到符号
                .max(Comparator.comparingInt(FootballPlayer::getNumber))
                     ^
  符号:   变量 Comparator
  位置: 类 FootballTeam
9 个错误
=== END COMPILE LOG ===*/
