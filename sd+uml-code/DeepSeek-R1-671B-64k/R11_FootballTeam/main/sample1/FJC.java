import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE,
    GOALKEEPER
}

enum AnnouncementType {
    SCORE,
    SAVE
}

class Player {
    private String name;
    private int age;
    private int number;
    private Position position;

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

class Announcement {
    private Date time;
    private AnnouncementType type;
    private Player player;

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

 class FootballTeam {
    private List<Player> firstEleven = new ArrayList<>();
    private List<Player> spareTeam = new ArrayList<>();
    private List<Player> players = new ArrayList<>();
    private List<Announcement> announcements = new ArrayList<>();

    /**
     * Calculates total goal-scoring announcements made by starting eleven forwards.
     * @return Count of valid SCORE announcements from first eleven forwards
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        return (int) announcements.stream()
            .filter(a -> a.getType() == AnnouncementType.SCORE)
            .filter(a -> firstEleven.contains(a.getPlayer()))
            .filter(a -> a.getPlayer().getPosition() == Position.FORWARD)
            .count();
    }

    /**
     * Finds midfielder with highest squad number in the team.
     * @return Midfielder with maximum number or null if none exist
     */
    public Player findMidfielderWithHighestNumber() {
        return players.stream()
            .filter(p -> p.getPosition() == Position.MIDFIELD)
            .max(Comparator.comparingInt(Player::getNumber))
            .orElse(null);
    }

    /**
     * Calculates average age of players in the reserve team.
     * @return Average age as double, 0.0 for empty reserve team
     */
    public double calculateAverageAgeOfSpareTeam() {
        return spareTeam.stream()
            .mapToInt(Player::getAge)
            .average()
            .orElse(0.0);
    }

    /**
     * Counts goalkeeper's goal-saving announcements.
     * @return Total SAVE announcements by goalkeepers
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        return (int) announcements.stream()
            .filter(a -> a.getType() == AnnouncementType.SAVE)
            .filter(a -> a.getPlayer().getPosition() == Position.GOALKEEPER)
            .count();
    }

    /**
     * Counts all announcements made by forward players.
     * @return Total announcements by forwards regardless of type
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        return (int) announcements.stream()
            .filter(a -> a.getPlayer().getPosition() == Position.FORWARD)
            .count();
    }

    // List accessors for test setup
    public List<Player> getFirstEleven() {
        return firstEleven;
    }

    public List<Player> getSpareTeam() {
        return spareTeam;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public List<Announcement> getAnnouncements() {
        return announcements;
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:45:47
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
