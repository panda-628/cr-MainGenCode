import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

 class Player {
    private String name;
    private int number;
    private String position;
    private int age;
    private int goals;
    private int saveCount;
    private boolean isStarting;

public Player() {
    }
    public Player(String name, int number, String position, int age, int goals, int saveCount, boolean isStarting) {
        this.name = name;
        this.number = number;
        this.position = position;
        this.age = age;
        this.goals = goals;
        this.saveCount = saveCount;
        this.isStarting = isStarting;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getGoals() {
        return goals;
    }

    public void setGoals(int goals) {
        this.goals = goals;
    }

    public int getSaveCount() {
        return saveCount;
    }

    public void setSaveCount(int saveCount) {
        this.saveCount = saveCount;
    }

    public boolean isStarting() {
        return isStarting;
    }

    public void setIsStarting(boolean isStarting) {
        this.isStarting = isStarting;
    }
}

 class FootballTeam {
    private List<Player> startingTeam;
    private List<Player> reserveTeam;

    public FootballTeam() {
        this.startingTeam = new ArrayList<>();
        thisreserveTeam = new ArrayList<>();
    }

    public List<Player> getStartingTeam() {
        return startingTeam;
    }

    public void setStartingTeam(List<Player> startingTeam) {
        this.startingTeam = startingTeam;
    }

    public List<Player> getReserveTeam() {
        return reserveTeam;
    }

    public void setReserveTeam(List<Player> reserveTeam) {
        this.reserveTeam = reserveTeam;
    }

    public void addPlayer(Player p) {
        if (startingTeam.contains(p)) {
            reserveTeam.add(p);
        } else {
            reserveTeam.add(p);
        }
    }

    public void removePlayer(Player p) {
        if (startingTeam.contains(p)) {
            startingTeam.remove(p);
        } else if (reserveTeam.contains(p)) {
            reserveTeam.remove(p);
        }
    }

    public void setStartingTeam(List<Player> team) {
        startingTeam = team;
        reserveTeam.removeAll(team);
        startingTeam.addAll(team);
    }

    public int totalGoalAnnouncements() {
        int count = 0;
        for (Player p : startingTeam) {
            if (p.position.equals("forward")) {
                count += p.goals;
            }
        }
        return count;
    }

    public Player findMidfielderWithHighestNumber() {
        List<Player> allMidfielders = new ArrayList<>();
        allMidfielders.addAll(startingTeam);
        allMidfielders.addAll(reserveTeam);
        if (allMidfielders.isEmpty()) {
            return null;
        }
        return allMidfielders.stream()
            .filter(p -> p.position.equals("midfielder"))
            .max((a, b) -> Integer.compare(a.number, b.number))
            .orElse(null);
    }

    public double averageReserveTeamAge() {
        int sum = 0;
        int count = 0;
        for (Player p : reserveTeam) {
            sum += p.age;
            count++;
        }
        return count == 0 ? 0.0 : (double) sum / count;
    }

    public int totalGoalkeeperAnnouncements() {
        int count = 0;
        for (Player p : startingTeam) {
            if (p.position.equals("goalkeeper")) {
                count += p.saveCount;
            }
        }
        return count;
    }

    public int totalForwardAnnouncements() {
        int count = 0;
        for (Player p : startingTeam) {
            if (p.position.equals("forward")) {
                count += p.goals;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:32:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample1\src\FJC.java:123: 错误: 已在类 FootballTeam中定义了方法 setStartingTeam(List<Player>)
    public void setStartingTeam(List<Player> team) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample1\src\FJC.java:88: 错误: 找不到符号
        thisreserveTeam = new ArrayList<>();
        ^
  符号:   变量 thisreserveTeam
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample1\src\FJC.java:132: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("forward")) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample1\src\FJC.java:133: 错误: goals 在 Player 中是 private 访问控制
                count += p.goals;
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample1\src\FJC.java:147: 错误: position 在 Player 中是 private 访问控制
            .filter(p -> p.position.equals("midfielder"))
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample1\src\FJC.java:148: 错误: number 在 Player 中是 private 访问控制
            .max((a, b) -> Integer.compare(a.number, b.number))
                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample1\src\FJC.java:148: 错误: number 在 Player 中是 private 访问控制
            .max((a, b) -> Integer.compare(a.number, b.number))
                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample1\src\FJC.java:156: 错误: age 在 Player 中是 private 访问控制
            sum += p.age;
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample1\src\FJC.java:165: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("goalkeeper")) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample1\src\FJC.java:166: 错误: saveCount 在 Player 中是 private 访问控制
                count += p.saveCount;
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample1\src\FJC.java:175: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("forward")) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample1\src\FJC.java:176: 错误: goals 在 Player 中是 private 访问控制
                count += p.goals;
                          ^
12 个错误
=== END COMPILE LOG ===*/
