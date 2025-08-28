import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

 class Player {
    private String name;
    private String number;
    private int age;
    private String position;

public Player() {
    }
    public Player(String name, String number, int age, String position) {
        this.name = name;
        this.number = number;
        this.age = age;
        this.position = position;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public String getNumber() {
        return number;
    }

    public int getAge() {
        return age;
    }

    public String getPosition() {
        return position;
    }
}

 class Team {
    private ArrayList<Player> startingTeam;
    private ArrayList<Player> reserveTeam;

    public Team() {
        startingTeam = new ArrayList<>();
        reserveTeam = new ArrayList<>();
    }

    public void setStartingTeam(ArrayList<Player> startingTeam) {
        this.startingTeam = startingTeam;
    }

    public void setReserveTeam(ArrayList<Player> reserveTeam) {
        this.reserveTeam = reserveTeam;
    }

    public ArrayList<Player> getStartingTeam() {
        return startingTeam;
    }

    public ArrayList<Player> getReserveTeam() {
        return reserveTeam;
    }

    public int totalGoalScoringAnnouncements() {
        int count = 0;
        for (Player p : getStartingTeam()) {
            if (p.getPosition().equals("forward")) {
                count++;
            }
        }
        return count;
    }

    public Player findMidfielderWithHighestNumber() {
        List<Player> midfielders = new ArrayList<>();
        for (Player p : getStartingTeam()) {
            if (p.getPosition().equals("midfielder")) {
                midfielders.add(p);
            }
        }
        for (Player p : getReserveTeam()) {
            if (p.getPosition().equals("midfielder")) {
                midfielders.add(p);
            }
        }
        if (midfielders.isEmpty()) {
            return null;
        }
        int maxNumber = -1;
        Player maxPlayer = null;
        for (Player p : midfielders) {
            if (p.getNumber() > maxNumber) {
                maxNumber = p.getNumber();
                maxPlayer = p;
            }
        }
        return maxPlayer;
    }

    public double averageAgeOfReserve() {
        int sum = 0;
        for (Player p : getReserveTeam()) {
            sum += p.getAge();
        }
        int count = getReserveTeam().size();
        if (count == 0) {
            return 0.0;
        }
        return (double) sum / count;
    }

    public int countGoalkeeperAnnouncements() {
        int count = 0;
        for (Player p : getStartingTeam()) {
            if (p.getPosition().equals("goalkeeper")) {
                count++;
            }
        }
        for (Player p : getReserveTeam()) {
            if (p.getPosition().equals("goalkeeper")) {
                count++;
            }
        }
        return count;
    }

    public int totalForwardsAnnouncements() {
        int count = 0;
        for (Player p : getStartingTeam()) {
            if (p.getPosition().equals("forward")) {
                count++;
            }
        }
        for (Player p : getReserveTeam()) {
            if (p.getPosition().equals("forward")) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:32:42
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample4\src\FJC.java:104: 错误: 二元运算符 '>' 的操作数类型错误
            if (p.getNumber() > maxNumber) {
                              ^
  第一个类型:  String
  第二个类型: int
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample4\src\FJC.java:105: 错误: 不兼容的类型: String无法转换为int
                maxNumber = p.getNumber();
                                       ^
2 个错误
=== END COMPILE LOG ===*/
