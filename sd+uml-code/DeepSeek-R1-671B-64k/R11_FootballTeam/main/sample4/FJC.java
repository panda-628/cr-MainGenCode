import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
     * Calculate the total number of goal-scoring announcements for starting eleven players.
     * Counts SCORE announcements made by FORWARD players in the first eleven.
     * @return Total count of valid goal-scoring announcements.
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
     * Find the midfielder with the highest player number in the team.
     * Searches all players in the team's player list.
     * @return Midfielder player with highest number, or null if none exist.
     */
    public Player findMidfielderWithHighestNumber() {
        Player highestMidfielder = null;
        int maxNumber = -1;
        for (Player player : players) {
            if (player.getPosition() == Position.MIDFIELD && player.getNumber() > maxNumber) {
                maxNumber = player.getNumber();
                highestMidfielder = player;
            }
        }
        return highestMidfielder;
    }

    /**
     * Calculate the average age of spare team players.
     * @return Average age as double. Returns 0.0 if spare team is empty.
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
     * Count goal-saving announcements made by goalkeepers.
     * @return Total count of SAVE announcements by GOALKEEPER players.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int count = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getType() == AnnouncementType.SAVE && 
                announcement.getPlayer().getPosition() == Position.GOALKEEPER) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate total announcements made by all forward players.
     * @return Total count of SCORE announcements by FORWARD players.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        int count = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getType() == AnnouncementType.SCORE && 
                announcement.getPlayer().getPosition() == Position.FORWARD) {
                count++;
            }
        }
        return count;
    }
}

enum Position {
    FORWARD, MIDFIELD, DEFENSE, GOALKEEPER
}

enum AnnouncementType {
    SCORE, SAVE
}

class Player {
    private String name;
    private int age;
    private int number;
    private Position position;
    private FootballTeam team;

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

    public FootballTeam getTeam() {
        return team;
    }

    public void setTeam(FootballTeam team) {
        this.team = team;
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
/*=== COMPILE LOG ===
2025-06-27 12:48:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
