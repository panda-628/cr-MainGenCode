import java.util.ArrayList;
import java.util.List;

 class Player {
    private String position;
    private String name;
    private int age;
    private int number;

public Player() {
    }
    public Player(String position, String name, int age, int number) {
        this.position = position;
        this.name = name;
        this.age = age;
        this.number = number;
    }

    public String getPosition() {
        return position;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getNumber() {
        return number;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setNumber(int number) {
        this.number = number;
    }
}

 class Team {
    private List<Player> startingEleven;
    private List<Player> reserve;

    public Team() {
        startingEleven = new ArrayList<>();
        reserve = new ArrayList<>();
    }

    public void addPlayer(Player p) {
        startingEleven.add(p);
    }

    public void removePlayer(Player p) {
        startingEleven.remove(p);
    }

    public List<Player> getStartingEleven() {
        return startingEleven;
    }

    public List<Player> getReserve() {
        return reserve;
    }

    /**
     * Counts the number of goal-scoring announcements made by forwards in the starting eleven.
     * Each forward in the starting eleven contributes one announcement.
     * Returns 0 if there are no forwards.
     */
    public int countScoreAnnouncements() {
        int count = 0;
        for (Player p : startingEleven) {
            if (p.position.equals("forward")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the midfielder with the highest number in the team. Returns null if there are none.
     */
    public Player findMidfielderWithHighestNumber() {
        List<Player> midList = getAllMidfielders();
        if (midList.isEmpty()) {
            return null;
        }
        Player maxPlayer = midList.get(0);
        for (Player p : midList) {
            if (p.number > maxPlayer.number) {
                maxPlayer = p;
            }
        }
        return maxPlayer;
    }

    private List<Player> getAllMidfielders() {
        List<Player> midList = new ArrayList<>();
        for (Player p : players) {
            if (p.position.equals("midfield")) {
                midList.add(p);
            }
        }
        return midList;
    }

    /**
     * Calculates the average age of the reserve team. Returns 0.0 if the reserve is empty.
     */
    public double averageAgeOfReserve() {
        List<Player> reserve = getReserve();
        int sum = 0;
        for (Player p : reserve) {
            sum += p.age;
        }
        if (reserve.isEmpty()) {
            return 0.0;
        }
        return (double) sum / reserve.size();
    }

    /**
     * Counts the number of goalkeeper announcements in the starting eleven.
     */
    public int countGoalkeeperAnnouncements() {
        int count = 0;
        for (Player p : startingEleven) {
            if (p.position.equals("goalkeeper")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the number of forward announcements in the starting eleven.
     */
    public int totalForwardsAnnouncements() {
        int count = 0;
        for (Player p : startingEleven) {
            if (p.position.equals("forward")) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:32:56
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample5\src\FJC.java:83: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("forward")) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample5\src\FJC.java:100: 错误: number 在 Player 中是 private 访问控制
            if (p.number > maxPlayer.number) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample5\src\FJC.java:100: 错误: number 在 Player 中是 private 访问控制
            if (p.number > maxPlayer.number) {
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample5\src\FJC.java:109: 错误: 找不到符号
        for (Player p : players) {
                        ^
  符号:   变量 players
  位置: 类 Team
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample5\src\FJC.java:110: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("midfield")) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample5\src\FJC.java:124: 错误: age 在 Player 中是 private 访问控制
            sum += p.age;
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample5\src\FJC.java:138: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("goalkeeper")) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample5\src\FJC.java:151: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("forward")) {
                 ^
8 个错误
=== END COMPILE LOG ===*/
