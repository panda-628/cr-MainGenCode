import java.util.ArrayList;
import java.util.List;

 enum Position {
    FORWARD,
    MIDDLE,
    DEFENDER
}

 class Player {
    private String name;
    private int number;
    private Position position;
    private int age;
    private boolean madeAnnouncement;

public Player() {
    }
    public Player(String name, int number, Position position, int age, boolean madeAnnouncement) {
        this.name = name;
        this.number = number;
        this.position = position;
        this.age = age;
        this.madeAnnouncement = madeAnnouncement;
    }

    public String getName() { return name; }
    public int.getNumber() { return number; }
    public Position getPosition() { return position; }
    public int getAge() { return age; }
    public boolean getMadeAnnouncement() { return madeAnnouncement; }

    public void setName(String name) { this.name = name; }
    public void setNumber(int number) { this.number = number; }
    public void setPosition(String position) { this.position = position; }
    public void setAge(int age) { this.age = age; }
    public void setMadeAnnouncement(boolean madeAnnouncement) { this.madeAnnouncement = madeAnnouncement; }
}

 class Team {
    private ArrayList<Player> starting = new ArrayList<>();
    private ArrayList<Player> reserve = new ArrayList<>();

    public Team() {
        this.starting = new ArrayList<>();
        this.reserve = new ArrayList<>();
    }

    public void add(Player p) {
        this.team.add(p);
        if (starting.size() < 11) {
            starting.add(p);
        } else {
            reserve.add(p);
        }
    }

    public List<Player> getStartingTeam() {
        return new ArrayList<>(starting);
    }

    public List<Player> getReserveTeam() {
        return new ArrayList<>(reserve);
    }

    public void remove(Player p) {
        if (starting.contains(p)) {
            starting.remove(p);
            if (starting.size() < 11) {
                if (!reserve.isEmpty()) {
                    Player toMove = reserve.get(0);
                    starting.add(toMove);
                    reserve.remove(0);
                }
            }
        } else if (reserve.contains(p)) {
            reserve.remove(p);
        }
    }

    public List<Player> getPosition(String position) {
        List<Player> list = new ArrayList<>();
        for (Player p : this.team) {
            if (p getPosition() == position) {
                list.add(p);
            }
        }
        return list;
    }

    public int calculateTotalScoreAnnouncements() {
        int count = 0;
        for (Player p : starting) {
            if (p getPosition() == Position.FORWARD && p.getMadeAnnouncement()) {
                count++;
            }
        }
        return count;
    }

    public Position findMidfielderWithHighestNumber() {
        if (starting.isEmpty()) {
            return null;
        }
        Position maxPosition = null;
        int maxNumber = -1;
        for (Player p : starting) {
            if (p getPosition() == Position.MIDDLE) {
                if (p.getNumber() > maxNumber) {
                    maxNumber = p.getNumber();
                    maxPosition = p;
                }
            }
        }
        return maxPosition;
    }

    public double calculateAverageAgeOfReserve() {
        if (reserve.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Player p : reserve) {
            sum += p.getAge();
        }
        return sum / reserve.size();
    }

    public int countGoalkeeperAnnouncements() {
        int count = 0;
        for (Player p : starting) {
            if (p getPosition() == Position.DEFENDER && p.getMadeAnnouncement()) {
                count++;
            }
        }
        return count;
    }

    public int countForwardAnnouncements() {
        int count = 0;
        for (Player p : starting) {
            if (p getPosition() == Position.FORWARD && p.getMadeAnnouncement()) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:33:30
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:26: 错误: 需要<标识符>
    public int.getNumber() { return number; }
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:82: 错误: 需要')'
            if (p getPosition() == position) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:82: 错误: 不是语句
            if (p getPosition() == position) {
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:82: 错误: 需要';'
            if (p getPosition() == position) {
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:92: 错误: 需要')'
            if (p getPosition() == Position.FORWARD && p.getMadeAnnouncement()) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:92: 错误: 不是语句
            if (p getPosition() == Position.FORWARD && p.getMadeAnnouncement()) {
                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:92: 错误: 需要';'
            if (p getPosition() == Position.FORWARD && p.getMadeAnnouncement()) {
                                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:106: 错误: 需要')'
            if (p getPosition() == Position.MIDDLE) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:106: 错误: 不是语句
            if (p getPosition() == Position.MIDDLE) {
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:106: 错误: 需要';'
            if (p getPosition() == Position.MIDDLE) {
                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:130: 错误: 需要')'
            if (p getPosition() == Position.DEFENDER && p.getMadeAnnouncement()) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:130: 错误: 不是语句
            if (p getPosition() == Position.DEFENDER && p.getMadeAnnouncement()) {
                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:130: 错误: 需要';'
            if (p getPosition() == Position.DEFENDER && p.getMadeAnnouncement()) {
                                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:140: 错误: 需要')'
            if (p getPosition() == Position.FORWARD && p.getMadeAnnouncement()) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:140: 错误: 不是语句
            if (p getPosition() == Position.FORWARD && p.getMadeAnnouncement()) {
                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:140: 错误: 需要';'
            if (p getPosition() == Position.FORWARD && p.getMadeAnnouncement()) {
                                                                              ^
16 个错误
=== END COMPILE LOG ===*/
