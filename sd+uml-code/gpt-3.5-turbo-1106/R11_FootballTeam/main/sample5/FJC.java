import java.util.List;
import java.util.Date;

 class FootballTeam {
    private List<Player> firstEleven;
    private List<Player> spareTeam;
    private List<Player> players;
    private List<Announcement> announcements;

    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int totalGoals = 0;
        for (Player player : firstEleven) {
            if (player.getPosition() == Position.FORWARD) {
                totalGoals += countGoalsForPlayer(player);
            }
        }
        return totalGoals;
    }

    private int countGoalsForPlayer(Player player) {
        int goals = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getType() == AnnouncementType.SCORE && announcement.getPlayer() == player) {
                goals++;
            }
        }
        return goals;
    }

    public Player findMidfielderWithHighestNumber() {
        Player highestMidfielder = null;
        int maxNumber = 0;
        for (Player player : players) {
            if (player.getPosition() == Position.MIDFIELD && player.getNumber() > maxNumber) {
                maxNumber = player.getNumber();
                highestMidfielder = player;
            }
        }
        return highestMidfielder;
    }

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

    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int totalSaves = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getType() == AnnouncementType.SAVE && announcement.getPlayer().getPosition() == Position.GOALKEEPER) {
                totalSaves++;
            }
        }
        return totalSaves;
    }

    public int calculateTotalAnnouncementsForForwardPlayers() {
        int totalAnnouncements = 0;
        for (Player player : players) {
            if (player.getPosition() == Position.FORWARD) {
                totalAnnouncements += countAnnouncementsForPlayer(player);
            }
        }
        return totalAnnouncements;
    }

    private int countAnnouncementsForPlayer(Player player) {
        int announcements = 0;
        for (Announcement announcement : this.announcements) {
            if (announcement.getPlayer() == player) {
                announcements++;
            }
        }
        return announcements;
    }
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
/*=== COMPILE LOG ===
2025-06-29 04:05:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
