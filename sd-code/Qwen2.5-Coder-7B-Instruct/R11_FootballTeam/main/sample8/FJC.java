/**
 * Represents a football player in the Turgutlu team.
 */
 class Player {
    private String name;
    private int age;
    private int number;
    private Position position;
    private Team team;

    /**
     * Constructor for Player.
     * @param name The name of the player.
     * @param age The age of the player.
     * @param number The number of the player.
     * @param position The position of the player.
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

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }
}

/**
 * Enum representing the position of a football player.
 */
enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE,
    GOALKEEPER
}

/**
 * Represents a football team in the Turgutlu system.
 */
 class Team {
    private List<Player> startingEleven;
    private List<Player> spareTeam;

    /**
     * Constructor for Team.
     */
    public Team() {
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

    // Getters and Setters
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
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateGoalScoringAnnouncements() {
        int count = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                count++;
            }
        }
        return count;
    }

    /**
     * Identify the midfielder with the highest number.
     * @return The midfielder with the highest number or null if not found.
     */
    public Player getMidfielderWithHighestNumber() {
        Player midfielder = null;
        int highestNumber = -1;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (player.getNumber() > highestNumber) {
                    highestNumber = player.getNumber();
                    midfielder = player;
                }
            }
        }
        return midfielder;
    }

    /**
     * Calculate the average age of spare team players.
     * @return The average age as a floating-point number.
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
     * Count the number of goal-saving announcements made by all goalkeepers.
     * @return The total number of goal-saving announcements.
     */
    public int calculateGoalSavingAnnouncements() {
        int count = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.GOALKEEPER) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate the total number of announcements made by all forwards.
     * @return The total number of announcements.
     */
    public int calculateAnnouncementsByForwards() {
        int count = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:58:44
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample8\src\FJC.java:81: 错误: 找不到符号
    private List<Player> startingEleven;
            ^
  符号:   类 List
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample8\src\FJC.java:82: 错误: 找不到符号
    private List<Player> spareTeam;
            ^
  符号:   类 List
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample8\src\FJC.java:93: 错误: 找不到符号
    public List<Player> getStartingEleven() {
           ^
  符号:   类 List
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample8\src\FJC.java:97: 错误: 找不到符号
    public void setStartingEleven(List<Player> startingEleven) {
                                  ^
  符号:   类 List
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample8\src\FJC.java:101: 错误: 找不到符号
    public List<Player> getSpareTeam() {
           ^
  符号:   类 List
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample8\src\FJC.java:105: 错误: 找不到符号
    public void setSpareTeam(List<Player> spareTeam) {
                             ^
  符号:   类 List
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample8\src\FJC.java:88: 错误: 找不到符号
        this.startingEleven = new ArrayList<>();
                                  ^
  符号:   类 ArrayList
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample8\src\FJC.java:89: 错误: 找不到符号
        this.spareTeam = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Team
8 个错误
=== END COMPILE LOG ===*/
