import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

 class Player {
    private String position;
    private int number;
    private String name;
    private int age;
    private boolean isStarting;
    private boolean saves;

public Player() {
        this.isStarting = false;
        this.saves = false;
    }
    public Player(String position, int number, String name, int age) {
        this.position = position;
        this.number = number;
        this.name = name;
        this.age = age;
        this.isStarting = false;
        this.saves = false;
    }

    public void setIsStarting(boolean starting) {
        this.isStarting = starting;
    }

    public void setSaves(boolean save) {
        this.saves = save;
    }

    public boolean isStarting() {
        return isStarting;
    }

    public boolean getSaves() {
        return saves;
    }

    public String getPosition() {
        return position;
    }

    public String getName() {
        return name;
    }
}

 class Team {
    private List<Player> players = new ArrayList<>();
    private List<Player> startingTeam = new ArrayList<>();
    private List<Player> spareTeam = new ArrayList<>();

    public Team() {
        this.players = new ArrayList<>();
        this.startingTeam = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

    public void addPlayer(Player p, boolean isStart) {
        if (isStart) {
            startingTeam.add(p);
        } else {
            spareTeam.add(p);
        }
        players.add(p);
    }

    public void removePlayer(Player p) {
        if (startingTeam.contains(p)) {
            startingTeam.remove(p);
        }
        if (spareTeam.contains(p)) {
            spareTeam.remove(p);
        }
        players.remove(p);
    }

    public List<Player> getStartingTeam() {
        return new ArrayList<>(startingTeam);
    }

    public List<Player> getSpareTeam() {
        return new ArrayList<>(spareTeam);
    }

    public Map<String, List<String>> getPositions() {
        Map<String, List<String>> posMap = new HashMap<>();
        for (Player p : players) {
            String pos = p.position;
            if (!posMap.containsKey(pos)) {
                posMap.put(pos, new ArrayList<>());
            }
            posMap.get(pos).add(p.name);
        }
        return posMap;
    }

    public int countForwards() {
        int count = 0;
        for (Player p : startingTeam) {
            if (p.position.equals("forward")) {
                count++;
            }
        }
        return count;
    }

    public int countMidfielders() {
        int count = 0;
        for (Player p : startingTeam) {
            if (p.position.equals("midfield")) {
                count++;
            }
        }
        return count;
    }

    public int countDefenders() {
        int count = 0;
        for (Player p : startingTeam) {
            if (p.position.equals("defense")) {
                count++;
            }
        }
        return count;
    }

    public int totalScoreAnnouncements() {
        int count = 0;
        for (Player p : startingTeam) {
            if (p.position.equals("forward") && p.getSaves()) {
                count++;
            }
        }
        return count;
    }

    public Player findMidfielderWithHighestNumber() {
        List<Player> midfielders = new ArrayList<>();
        for (Player p : startingTeam) {
            if (p.position.equals("midfield")) {
                midfielders.add(p);
            }
        }
        if (midfielders.isEmpty()) {
            return null;
        }
        Player maxPlayer = midfielders.get(0);
        for (Player p : midfielders) {
            if (p.number > maxPlayer.number) {
                maxPlayer = p;
            }
        }
        return maxPlayer;
    }

    public double averageSpareTeamAge() {
        double sum = 0;
        int count = 0;
        for (Player p : spareTeam) {
            sum += p.age;
            count++;
        }
        return count == 0 ? 0.0 : sum / count;
    }

    public int countGoalkeeperAnnouncements() {
        int count = 0;
        for (Player p : startingTeam) {
            if (p.position.equals("defense") && p.getSaves()) {
                count++;
            }
        }
        return count;
    }

    public int countForwardAnnouncements() {
        int count = 0;
        for (Player p : startingTeam) {
            if (p.position.equals("forward") && p.getSaves()) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:32:21
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:89: 错误: position 在 Player 中是 private 访问控制
            String pos = p.position;
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:93: 错误: name 在 Player 中是 private 访问控制
            posMap.get(pos).add(p.name);
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:101: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("forward")) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:111: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("midfield")) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:121: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("defense")) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:131: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("forward") && p.getSaves()) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:141: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("midfield")) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:150: 错误: number 在 Player 中是 private 访问控制
            if (p.number > maxPlayer.number) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:150: 错误: number 在 Player 中是 private 访问控制
            if (p.number > maxPlayer.number) {
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:161: 错误: age 在 Player 中是 private 访问控制
            sum += p.age;
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:170: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("defense") && p.getSaves()) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:180: 错误: position 在 Player 中是 private 访问控制
            if (p.position.equals("forward") && p.getSaves()) {
                 ^
12 个错误
=== END COMPILE LOG ===*/
