import java.util.ArrayList;
import java.util.List;

 class Player {
    private int number;
    private String name;
    private String position;
    private int age;
    private boolean isStarting;

public Player() {
    }
    public Player(int number, String name, String position, int age, boolean isStarting) {
        this.number = number;
        this.name = name;
        this.position = position;
        this.age = age;
        this.isStarting = isStarting;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isStarting() {
        return isStarting;
    }

    public void setIsStarting(boolean isStarting) {
        this.isStarting = isStarting;
    }
}

 class Team {
    private List<Player> players = new ArrayList<>();

    public Team() {
        this.players = new ArrayList<>();
    }

    public void addPlayer(Player player) {
        this.players.add(player);
    }

    public void removePlayer(Player player) {
        this.players.remove(player);
    }

    /**
     * Counts the number of goal-scoring announcements by forwards.
     * @param team The team to analyze.
     * @return The count of goal-scoring announcements by forwards.
     */
    public long countGoalAnnouncements() {
        int count = 0;
        for (Player p : this.players) {
            if (p.position.equals("forward") && p.isStarting && p.hasAnnouncement()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the midfielder with the highest number. Returns null if none.
     * @param team The team to analyze.
     * @return The player with the highest number or null.
     */
    public Player findMidfielderWithHighestNumber() {
        List<Player> midfielders = new ArrayList<>();
        for (Player p : this.players) {
            if (p.position.equals("midfielder")) {
                midfielders.add(p);
            }
        }
        if (midfielders.isEmpty()) {
            return null;
        }
        Player maxPlayer = midfielders.get(0);
        for (Player p : midfielders) {
            if (p.getNumber() > maxPlayer.getNumber()) {
                maxPlayer = p;
            }
        }
        return maxPlayer;
    }

    /**
     * Calculates the average age of reserve team players.
     * @param team The team to analyze.
     * @return The average age as a floating-point number, or 0.0 if no reserve players.
     */
    public double calculateReserveTeamAverageAge() {
        double sum = 0.0;
        int count = 0;
        for (Player p : this.players) {
            if (p.isStarting == false) {
                sum += p.getAge();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    /**
     * Counts the number of saving announcements by goalkeepers.
     * @param team The team to analyze.
     * @return The count of saving announcements by goalkeepers.
     */
    public long countGoalkeeperAnnouncements() {
        int count = 0;
        for (Player p : this.players) {
            if (p.position.equals("goalkeeper") && p.isStarting && p.hasAnnouncement()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the total number of announcements by forwards.
     * @param team The team to analyze.
     * @return The total count of announcements by forwards.
     */
    public long countForwardAnnouncements() {
        int count = 0;
        for (Player p : this.players) {
            if (p.position.equals("forward") && p.isStarting && p.hasAnnouncement()) {
                count++;
            }
        }
        return count;
    }
}

 interface HasAnnouncement {
    boolean hasAnnouncement();
}
/*=== COMPILE LOG ===
2025-06-29 17:31:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample10\src\FJC.java:83: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("forward") && p.isStarting && p.hasAnnouncement()) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample10\src\FJC.java:83: 错误: isStarting 在 Player 中是 private 访问控制
            if (p.position.equals("forward") && p.isStarting && p.hasAnnouncement()) {
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample10\src\FJC.java:83: 错误: 找不到符号
            if (p.position.equals("forward") && p.isStarting && p.hasAnnouncement()) {
                                                                 ^
  符号:   方法 hasAnnouncement()
  位置: 类型为Player的变量 p
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample10\src\FJC.java:98: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("midfielder")) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample10\src\FJC.java:123: 错误: isStarting 在 Player 中是 private 访问控制
            if (p.isStarting == false) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample10\src\FJC.java:142: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("goalkeeper") && p.isStarting && p.hasAnnouncement()) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample10\src\FJC.java:142: 错误: isStarting 在 Player 中是 private 访问控制
            if (p.position.equals("goalkeeper") && p.isStarting && p.hasAnnouncement()) {
                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample10\src\FJC.java:142: 错误: 找不到符号
            if (p.position.equals("goalkeeper") && p.isStarting && p.hasAnnouncement()) {
                                                                    ^
  符号:   方法 hasAnnouncement()
  位置: 类型为Player的变量 p
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample10\src\FJC.java:157: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("forward") && p.isStarting && p.hasAnnouncement()) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample10\src\FJC.java:157: 错误: isStarting 在 Player 中是 private 访问控制
            if (p.position.equals("forward") && p.isStarting && p.hasAnnouncement()) {
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample10\src\FJC.java:157: 错误: 找不到符号
            if (p.position.equals("forward") && p.isStarting && p.hasAnnouncement()) {
                                                                 ^
  符号:   方法 hasAnnouncement()
  位置: 类型为Player的变量 p
11 个错误
=== END COMPILE LOG ===*/
