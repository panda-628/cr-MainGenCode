/**
 * Represents a football player with specific attributes and duties.
 */
 class Player {
    private String name;
    private int age;
    private int number;
    private String position;
    private Team team;

    /**
     * Constructs a Player object with given attributes.
     * @param name The name of the player.
     * @param age The age of the player.
     * @param number The number of the player.
     * @param position The position of the player.
     * @param team The team the player belongs to.
     */
public Player() {
    }
    public Player(String name, int age, int number, String position, Team team) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.team = team;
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

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }
}

/**
 * Represents a football team with players and team-related operations.
 */
 class Team {
    private String name;
    private List<Player> startingEleven;
    private List<Player> spareTeam;

    /**
     * Constructs a Team object with given name and empty player lists.
     * @param name The name of the team.
     */
    public Team(String name) {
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
     * Calculates the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateGoalScoringAnnouncements() {
        int count = 0;
        for (Player player : startingEleven) {
            if ("FORWARD".equals(player.getPosition())) {
                count++;
            }
        }
        return count;
    }

    /**
     * Identifies the midfielder with the highest number.
     * @return The midfielder with the highest number, or null if no midfielders found.
     */
    public Player identifyMidfielderWithHighestNumber() {
        Player midfielder = null;
        for (Player player : startingEleven) {
            if ("MIDFIELDER".equals(player.getPosition())) {
                if (midfielder == null || player.getNumber() > midfielder.getNumber()) {
                    midfielder = player;
                }
            }
        }
        return midfielder;
    }

    /**
     * Calculates the average age of spare team players.
     * @return The average age as a floating-point number, or 0.0 if the spare team is empty.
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
     * Counts the number of goal-saving announcements made by all goalkeepers.
     * @return The total number of goal-saving announcements.
     */
    public int countGoalSavingAnnouncements() {
        int count = 0;
        for (Player player : startingEleven) {
            if ("GOALKEEPER".equals(player.getPosition())) {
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
        for (Player player : startingEleven) {
            if ("FORWARD".equals(player.getPosition())) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:58:44
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample1\src\FJC.java:74: 错误: 找不到符号
    private List<Player> startingEleven;
            ^
  符号:   类 List
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample1\src\FJC.java:75: 错误: 找不到符号
    private List<Player> spareTeam;
            ^
  符号:   类 List
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample1\src\FJC.java:96: 错误: 找不到符号
    public List<Player> getStartingEleven() {
           ^
  符号:   类 List
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample1\src\FJC.java:100: 错误: 找不到符号
    public void setStartingEleven(List<Player> startingEleven) {
                                  ^
  符号:   类 List
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample1\src\FJC.java:104: 错误: 找不到符号
    public List<Player> getSpareTeam() {
           ^
  符号:   类 List
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample1\src\FJC.java:108: 错误: 找不到符号
    public void setSpareTeam(List<Player> spareTeam) {
                             ^
  符号:   类 List
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample1\src\FJC.java:83: 错误: 找不到符号
        this.startingEleven = new ArrayList<>();
                                  ^
  符号:   类 ArrayList
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample1\src\FJC.java:84: 错误: 找不到符号
        this.spareTeam = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Team
8 个错误
=== END COMPILE LOG ===*/
