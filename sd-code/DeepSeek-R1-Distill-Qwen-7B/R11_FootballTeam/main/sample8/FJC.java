import java.util.ArrayList;
import java.util.List;

 class Player {
    private String name;
    private int number;
    private String position;
    private int age;
    private boolean isStartingEleven;
    private boolean isReserve;

public Player() {
        this.isStartingEleven = false;
        this.isReserve = false;
    }
    public Player(String name, int number, String position, int age) {
        this.name = name;
        this.number = number;
        this.position = position;
        this.age = age;
        this.isStartingEleven = false;
        this.isReserve = false;
    }

    public String getName() {
        return name;
    }

    public String setName(String name) {
        this.name = name;
    }

    public int getNumber() {
        return number;
    }

    public int setNumber(int number) {
        this.number = number;
    }

    public String getPosition() {
        return position;
    }

    public String setPosition(String position) {
        this.position = position;
    }

    public int getAge() {
        return age;
    }

    public void setIsStartingEleven(boolean isStartingEleven) {
        this.isStartingEleven = isStartingEleven;
    }

    public void setIsReserve(boolean isReserve) {
        this.isReserve = isReserve;
    }
}

 class Team {
    private List<Player> startingEleven = new ArrayList<>();
    private List<Player> reserve = new ArrayList<>();

    public Team() {
        // Constructor initializes the team with empty lists for starting and reserve.
    }

    public void addStarting(Player p) {
        startingEleven.add(p);
        p.isStartingEleven = true;
    }

    public void addReserve(Player p) {
        reserve.add(p);
        p.isReserve = true;
    }

    public List<Player> getStartingEleven() {
        return startingEleven;
    }

    public List<Player> getReserve() {
        return reserve;
    }

    /**
     * Calculates the total number of goal-scoring announcements made by the starting eleven players of the team.
     * Only forwards generate score announcements.
     * @return The count of forwards in the starting eleven.
     */
    public int calculateScoreAnnouncements() {
        int count = 0;
        for (Player p : startingEleven) {
            if (p.position.equals("forward")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Identifies the midfielder with the highest number in the entire team (both starting and reserve).
     * @return The player with the highest number, or null if there are no midfielders.
     */
    public Player identifyMidfielderWithHighestNumber() {
        Player highest = null;
        int maxNumber = -1;
        for (Player p : startingEleven) {
            if (p.position.equals("midfielder")) {
                if (p.number > maxNumber) {
                    maxNumber = p.number;
                    highest = p;
                }
            }
        }
        for (Player p : reserve) {
            if (p.position.equals("midfielder")) {
                if (p.number > maxNumber) {
                    maxNumber = p.number;
                    highest = p;
                }
            }
        }
        return highest != null ? highest : null;
    }

    /**
     * Calculates the average age of the reserve team players.
     * @return The average age as a floating-point number, or 0.0 if the reserve is empty.
     */
    public double calculateAverageAgeReserve() {
        int sum = 0;
        int count = 0;
        for (Player p : reserve) {
            sum += p.age;
            count++;
        }
        if (count == 0) {
            return 0.0;
        }
        return (double) sum / count;
    }

    /**
     * Counts the number of goalkeeping announcements made by the starting goalkeepers.
     * @return The count of goalkeepers in the starting team.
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
     * Counts the number of forward announcements made by the starting forwards.
     * @return The count of forwards in the starting team.
     */
    public int countForwardAnnouncements() {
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
2025-06-29 17:32:20
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample8\src\FJC.java:27: 错误: 缺少返回语句
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample8\src\FJC.java:35: 错误: 缺少返回语句
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample8\src\FJC.java:43: 错误: 缺少返回语句
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample8\src\FJC.java:68: 错误: isStartingEleven 在 Player 中是 private 访问控制
        p.isStartingEleven = true;
         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample8\src\FJC.java:73: 错误: isReserve 在 Player 中是 private 访问控制
        p.isReserve = true;
         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample8\src\FJC.java:92: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("forward")) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample8\src\FJC.java:107: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("midfielder")) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample8\src\FJC.java:108: 错误: number 在 Player 中是 private 访问控制
                if (p.number > maxNumber) {
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample8\src\FJC.java:109: 错误: number 在 Player 中是 private 访问控制
                    maxNumber = p.number;
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample8\src\FJC.java:115: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("midfielder")) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample8\src\FJC.java:116: 错误: number 在 Player 中是 private 访问控制
                if (p.number > maxNumber) {
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample8\src\FJC.java:117: 错误: number 在 Player 中是 private 访问控制
                    maxNumber = p.number;
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample8\src\FJC.java:133: 错误: age 在 Player 中是 private 访问控制
            sum += p.age;
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample8\src\FJC.java:149: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("goalkeeper")) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample8\src\FJC.java:163: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("forward")) {
                 ^
15 个错误
=== END COMPILE LOG ===*/
