import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

/**
 * Represents a football team with a first eleven, spare team, players, and announcements.
 */
 class FootballTeam {
    private List<Player> firstEleven;
    private List<Player> spareTeam;
    private List<Player> players;
    private List<Announcement> announcements;

    /**
     * Constructs a new FootballTeam.
     */
    public FootballTeam() {
        this.firstEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
        this.players = new ArrayList<>();
        this.announcements = new ArrayList<>();
    }

    /**
     * Adds a player to the first eleven.
     * @param player The player to add.
     */
    public void addToFirstEleven(Player player) {
        firstEleven.add(player);
        players.add(player);
    }

    /**
     * Adds a player to the spare team.
     * @param player The player to add.
     */
    public void addToSpareTeam(Player player) {
        spareTeam.add(player);
        players.add(player);
    }

    /**
     * Calculates the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        return (int) announcements.stream()
                .filter(ann -> ann.getType() == AnnouncementType.SCORE)
                .filter(ann -> firstEleven.contains(ann.getPlayer()))
                .count();
    }

    /**
     * Finds the midfielder with the highest number.
     * @return The midfielder with the highest number, or null if no midfielders are found.
     */
    public Player findMidfielderWithHighestNumber() {
        return players.stream()
                .filter(player -> player.getPosition() == Position.MIDFIELD)
                .max((p1, p2) -> Integer.compare(p1.getNumber(), p2.getNumber()))
                .orElse(null);
    }

    /**
     * Calculates the average age of spare team players.
     * @return The average age of spare team players, or 0.0 if the spare team is empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        int totalAge = spareTeam.stream().mapToInt(Player::getAge).sum();
        return (double) totalAge / spareTeam.size();
    }

    /**
     * Calculates the total number of goal-saving announcements by all goalkeepers.
     * @return The total number of goal-saving announcements.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        return (int) announcements.stream()
                .filter(ann -> ann.getType() == AnnouncementType.SAVE)
                .filter(ann -> ann.getPlayer().getPosition() == Position.GOALKEEPER)
                .count();
    }

    /**
     * Calculates the total number of announcements made by all forwards.
     * @return The total number of announcements.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        return (int) announcements.stream()
                .filter(ann -> ann.getPlayer().getPosition() == Position.FORWARD)
                .count();
    }

    // Getters and Setters
    public List<Player> getFirstEleven() {
        return firstEleven;
    }

    public void setFirstEleven(List<Player> firstEleven) {
        this.firstEleven = firstEleven;
    }

    public List<Player> getSpareTeam() {
        return spareTeam;
    }

    public void setSpareTeam(List<Player> spareTeam) {
        this.spareTeam = spareTeam;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public List<Announcement> getAnnouncements() {
        return announcements;
    }

    public void setAnnouncements(List<Announcement> announcements) {
        this.announcements = announcements;
    }
}

/**
 * Represents the position of a player.
 */
enum Position {
    FORWARD, MIDFIELD, DEFENSE, GOALKEEPER
}

/**
 * Represents a player with a name, age, number, and position.
 */
class Player {
    private String name;
    private int age;
    private int number;
    private Position position;

    /**
     * Constructs a new Player.
     * @param name The player's name.
     * @param age The player's age.
     * @param number The player's number.
     * @param position The player's position.
     */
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
}

/**
 * Represents an announcement with a time, type, and player.
 */
class Announcement {
    private Date time;
    private AnnouncementType type;
    private Player player;

    /**
     * Constructs a new Announcement.
     * @param time The time of the announcement.
     * @param type The type of the announcement.
     * @param player The player associated with the announcement.
     */
    public Announcement(Date time, AnnouncementType type, Player player) {
        this.time = time;
        this.type = type;
        this.player = player;
    }

    // Getters and Setters
    public Date getTime() {
        return time;
    }

    public void setTime(Date time) {
        this.time = time;
    }

    public AnnouncementType getType() {
        return type;
    }

    public void setType(AnnouncementType type) {
        this.type = type;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:18:44
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample3\src\FJC.java:201: 错误: 找不到符号
    private AnnouncementType type;
            ^
  符号:   类 AnnouncementType
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample3\src\FJC.java:210: 错误: 找不到符号
    public Announcement(Date time, AnnouncementType type, Player player) {
                                   ^
  符号:   类 AnnouncementType
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample3\src\FJC.java:225: 错误: 找不到符号
    public AnnouncementType getType() {
           ^
  符号:   类 AnnouncementType
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample3\src\FJC.java:229: 错误: 找不到符号
    public void setType(AnnouncementType type) {
                        ^
  符号:   类 AnnouncementType
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample3\src\FJC.java:49: 错误: 找不到符号
                .filter(ann -> ann.getType() == AnnouncementType.SCORE)
                                                ^
  符号:   变量 AnnouncementType
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample3\src\FJC.java:83: 错误: 找不到符号
                .filter(ann -> ann.getType() == AnnouncementType.SAVE)
                                                ^
  符号:   变量 AnnouncementType
  位置: 类 FootballTeam
6 个错误
=== END COMPILE LOG ===*/
