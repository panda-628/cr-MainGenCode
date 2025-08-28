import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

 class FootballTeam {
    private List<Player> firstEleven;
    private List<Player> spareTeam;
    private List<Player> players;
    private List<Announcement> announcements;

    public FootballTeam() {
        firstEleven = new ArrayList<>();
        spareTeam = new ArrayList<>();
        players = new ArrayList<>();
        announcements = new ArrayList<>();
    }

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

    public void addToFirstEleven(Player player) {
        if (firstEleven.size() < 11 && !firstEleven.contains(player)) {
            firstEleven.add(player);
            if (!players.contains(player)) {
                players.add(player);
            }
        }
    }

    public void addToSpareTeam(Player player) {
        if (!spareTeam.contains(player)) {
            spareTeam.add(player);
            if (!players.contains(player)) {
                players.add(player);
            }
        }
    }

    /**
     * Calculate the total number of goal-scoring announcements made by starting eleven forwards.
     * Only considers SCORE-type announcements from players in the first eleven with FORWARD position.
     * @return Total count of valid goal announcements.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int count = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getType() == AnnouncementType.SCORE) {
                Player player = announcement.getPlayer();
                if (firstEleven.contains(player) && player.getPosition() == Position.FORWARD) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Identify the midfielder with the highest jersey number in the team.
     * @return Midfielder with highest number or null if none exist.
     */
    public Player findMidfielderWithHighestNumber() {
        return players.stream()
                .filter(p -> p.getPosition() == Position.MIDFIELD)
                .max(Comparator.comparingInt(Player::getNumber))
                .orElse(null);
    }

    /**
     * Calculate average age of spare team players.
     * @return Average age as double, 0.0 if spare team is empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        int totalAge = spareTeam.stream().mapToInt(Player::getAge).sum();
        return (double) totalAge / spareTeam.size();
    }

    /**
     * Count goal-saving announcements by goalkeepers.
     * @return Total count of SAVE announcements by GOALKEEPER players.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        return (int) announcements.stream()
                .filter(a -> a.getType() == AnnouncementType.SAVE)
                .filter(a -> a.getPlayer().getPosition() == Position.GOALKEEPER)
                .count();
    }

    /**
     * Calculate total announcements by forward players.
     * @return Total count of announcements by FORWARD players.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        return (int) announcements.stream()
                .filter(a -> a.getPlayer().getPosition() == Position.FORWARD)
                .count();
    }
}

enum Position {
    FORWARD, MIDFIELD, DEFENSE, GOALKEEPER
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

enum AnnouncementType {
    SCORE, SAVE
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
/*=== COMPILE LOG ===
2025-06-27 12:48:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
