import java.util.ArrayList;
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
    private FootballTeam team;
    private String name;
    private int age;
    private int number;
    private Position position;

    public FootballTeam getTeam() {
        return team;
    }

    public void setTeam(FootballTeam team) {
        this.team = team;
    }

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

    /**
     * Calculates total goal-scoring announcements by starting eleven forwards.
     * Filters announcements to count SCORE types from first eleven's FORWARD players.
     * @return Total valid goal announcements.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int count = 0;
        for (Announcement a : announcements) {
            if (a.getType() == AnnouncementType.SCORE) {
                Player p = a.getPlayer();
                if (firstEleven.contains(p) && p.getPosition() == Position.FORWARD) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Finds midfielder with highest player number.
     * Searches all players for MIDFIELD position and compares numbers.
     * @return Midfielder with maximum number or null if none.
     */
    public Player findMidfielderWithHighestNumber() {
        Player result = null;
        int max = -1;
        for (Player p : players) {
            if (p.getPosition() == Position.MIDFIELD && p.getNumber() > max) {
                max = p.getNumber();
                result = p;
            }
        }
        return result;
    }

    /**
     * Calculates average age of spare team players.
     * @return Average age as double. Returns 0.0 for empty team.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) return 0.0;
        int total = spareTeam.stream().mapToInt(Player::getAge).sum();
        return (double) total / spareTeam.size();
    }

    /**
     * Counts goalkeeper SAVE announcements.
     * @return Total saves by GOALKEEPER players.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int count = 0;
        for (Announcement a : announcements) {
            if (a.getType() == AnnouncementType.SAVE && 
                a.getPlayer().getPosition() == Position.GOALKEEPER) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts all announcements made by FORWARD players.
     * @return Total announcements from forwards.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        return (int) announcements.stream()
            .filter(a -> a.getPlayer().getPosition() == Position.FORWARD)
            .count();
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:47:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
