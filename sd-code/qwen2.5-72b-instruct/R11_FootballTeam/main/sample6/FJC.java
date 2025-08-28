import java.util.ArrayList;
import java.util.List;

/**
 * Enum representing the positions of football players.
 */
 enum Position {
    FORWARD, MIDFIELDER, DEFENSE, GOALKEEPER
}

/**
 * Class representing a football player.
 */
 class FootballPlayer {
    private String name;
    private int age;
    private int number;
    private Position position;
    private FootballTeam team;

    /**
     * Constructor for FootballPlayer.
     * @param name The name of the player.
     * @param age The age of the player.
     * @param number The jersey number of the player.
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

    // Getter and Setter methods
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
}

/**
 * Class representing a football team.
 */
 class FootballTeam {
    private List<FootballPlayer> startingEleven;
    private List<FootballPlayer> spareTeam;

    /**
     * Constructor for FootballTeam.
     */
    public FootballTeam() {
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

    /**
     * Adds a player to the starting eleven.
     * @param player The player to add.
     */
    public void addToStartingEleven(FootballPlayer player) {
        if (!startingEleven.contains(player)) {
            startingEleven.add(player);
            player.setTeam(this);
        }
    }

    /**
     * Adds a player to the spare team.
     * @param player The player to add.
     */
    public void addToSpareTeam(FootballPlayer player) {
        if (!spareTeam.contains(player)) {
            spareTeam.add(player);
            player.setTeam(this);
        }
    }

    /**
     * Removes a player from the starting eleven.
     * @param player The player to remove.
     */
    public void removeFromStartingEleven(FootballPlayer player) {
        startingEleven.remove(player);
        player.setTeam(null);
    }

    /**
     * Removes a player from the spare team.
     * @param player The player to remove.
     */
    public void removeFromSpareTeam(FootballPlayer player) {
        spareTeam.remove(player);
        player.setTeam(null);
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateTotalGoalScoringAnnouncements() {
        int count = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                count += player.getAnnouncements();
            }
        }
        return count;
    }

    /**
     * Identify the midfielder with the highest number.
     * @return The midfielder with the highest number, or null if no midfielders exist.
     */
    public FootballPlayer identifyMidfielderWithHighestNumber() {
        FootballPlayer highestNumberMidfielder = null;
        int maxNumber = Integer.MIN_VALUE;

        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.MIDFIELDER && player.getNumber() > maxNumber) {
                highestNumberMidfielder = player;
                maxNumber = player.getNumber();
            }
        }

        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == Position.MIDFIELDER && player.getNumber() > maxNumber) {
                highestNumberMidfielder = player;
                maxNumber = player.getNumber();
            }
        }

        return highestNumberMidfielder;
    }

    /**
     * Calculate the average age of spare team players.
     * @return The average age as a floating-point number, or 0.0 if the spare team is empty.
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
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The total number of goal-saving announcements.
     */
    public int countGoalSavingAnnouncements() {
        int count = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.GOALKEEPER) {
                count += player.getAnnouncements();
            }
        }

        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == Position.GOALKEEPER) {
                count += player.getAnnouncements();
            }
        }

        return count;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of announcements, or 0 if there are no forwards.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int count = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                count += player.getAnnouncements();
            }
        }

        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == Position.FORWARD) {
                count += player.getAnnouncements();
            }
        }

        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:44:07
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R11_FootballTeam_sample6\src\FJC.java:140: 错误: 找不到符号
                count += player.getAnnouncements();
                               ^
  符号:   方法 getAnnouncements()
  位置: 类型为FootballPlayer的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R11_FootballTeam_sample6\src\FJC.java:196: 错误: 找不到符号
                count += player.getAnnouncements();
                               ^
  符号:   方法 getAnnouncements()
  位置: 类型为FootballPlayer的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R11_FootballTeam_sample6\src\FJC.java:202: 错误: 找不到符号
                count += player.getAnnouncements();
                               ^
  符号:   方法 getAnnouncements()
  位置: 类型为FootballPlayer的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R11_FootballTeam_sample6\src\FJC.java:217: 错误: 找不到符号
                count += player.getAnnouncements();
                               ^
  符号:   方法 getAnnouncements()
  位置: 类型为FootballPlayer的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R11_FootballTeam_sample6\src\FJC.java:223: 错误: 找不到符号
                count += player.getAnnouncements();
                               ^
  符号:   方法 getAnnouncements()
  位置: 类型为FootballPlayer的变量 player
5 个错误
=== END COMPILE LOG ===*/
