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
    private String name;
    private int age;
    private int number;
    private Position position;

    public Player() {}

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

    public Announcement() {}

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
    private List<Player> firstEleven;
    private List<Player> spareTeam;
    private List<Player> players;
    private List<Announcement> announcements;

    public FootballTeam() {
        this.firstEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
        this.players = new ArrayList<>();
        this.announcements = new ArrayList<>();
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

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * @return The number of goal-scoring announcements made by forwards in the first eleven.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int count = 0;
        for (Announcement announcement : this.announcements) {
            if (announcement.getType() == AnnouncementType.SCORE) {
                Player player = announcement.getPlayer();
                if (player.getPosition() == Position.FORWARD && this.firstEleven.contains(player)) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Find the midfielder with the highest jersey number.
     * @return The midfielder with the highest number, or null if there are no midfielders.
     */
    public Player findMidfielderWithHighestNumber() {
        Player highest = null;
        int highestNumber = -1;
        for (Player player : this.players) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (player.getNumber() > highestNumber) {
                    highestNumber = player.getNumber();
                    highest = player;
                }
            }
        }
        return highest;
    }

    /**
     * Calculate the average age of the spare team players.
     * @return The average age as a floating-point number. Returns 0.0 if the spare team is empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (this.spareTeam.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (Player player : this.spareTeam) {
            sum += player.getAge();
        }
        return (double) sum / this.spareTeam.size();
    }

    /**
     * Count the number of goal-saving announcements made by goalkeepers.
     * @return The number of goal-saving announcements. Returns 0 if there are none.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int count = 0;
        for (Announcement announcement : this.announcements) {
            if (announcement.getType() == AnnouncementType.SAVE) {
                Player player = announcement.getPlayer();
                if (player.getPosition() == Position.GOALKEEPER) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Calculate the total number of announcements made by all forward players.
     * @return The total number of announcements. Returns 0 if there are no forwards or announcements.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        int count = 0;
        for (Announcement announcement : this.announcements) {
            Player player = announcement.getPlayer();
            if (player.getPosition() == Position.FORWARD) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:03:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
