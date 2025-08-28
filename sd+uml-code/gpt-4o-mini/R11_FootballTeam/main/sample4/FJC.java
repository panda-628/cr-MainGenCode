import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a football team containing players and announcements.
 */
class FootballTeam {
    private List<Player> firstEleven = new ArrayList<>();
    private List<Player> spareTeam = new ArrayList<>();
    private List<Player> players = new ArrayList<>();
    private List<Announcement> announcements = new ArrayList<>();

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * Only forwards can generate score announcements.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int totalAnnouncements = 0;
        for (Player player : firstEleven) {
            for (Announcement announcement : announcements) {
                if (announcement.getPlayer().equals(player) && announcement.getType() == AnnouncementType.SCORE) {
                    totalAnnouncements++;
                }
            }
        }
        return totalAnnouncements;
    }

    /**
     * Identify the midfielder with the highest number.
     * @return The midfielder player with the highest number, or null if no midfielders found.
     */
    public Player findMidfielderWithHighestNumber() {
        Player highestMidfielder = null;
        for (Player player : players) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (highestMidfielder == null || player.getNumber() > highestMidfielder.getNumber()) {
                    highestMidfielder = player;
                }
            }
        }
        return highestMidfielder;
    }

    /**
     * Calculate the average age of spare team players.
     * @return The average age as a floating-point number. Returns 0.0 if the spare team is empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        int totalAge = 0;
        for (Player player : spareTeam) {
            totalAge += player.getAge();
        }
        return (double) totalAge / spareTeam.size();
    }

    /**
     * Count the number of goal-saving announcements made by all goalkeepers.
     * @return The total number of save announcements. Returns 0 if no goalkeepers exist.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int totalSaves = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getPlayer().getPosition() == Position.GOALKEEPER && announcement.getType() == AnnouncementType.SAVE) {
                totalSaves++;
            }
        }
        return totalSaves;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of announcements made by forwards. Returns 0 if there are no forwards or announcements.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        int totalAnnouncements = 0;
        for (Player player : players) {
            if (player.getPosition() == Position.FORWARD) {
                for (Announcement announcement : announcements) {
                    if (announcement.getPlayer().equals(player)) {
                        totalAnnouncements++;
                    }
                }
            }
        }
        return totalAnnouncements;
    }

    // Getters and Setters for firstEleven, spareTeam, players, announcements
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
 * Enum representing the position of a player.
 */
enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE,
    GOALKEEPER
}

/**
 * Represents a football player with specific attributes.
 */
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

/**
 * Enum representing the type of announcement made during a match.
 */
enum AnnouncementType {
    SCORE,
    SAVE
}

/**
 * Represents an announcement made by a player during a match.
 */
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
2025-06-30 13:23:47
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
