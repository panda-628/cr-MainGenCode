import java.util.Date;
import java.util.List;

 class FootballTeam {
    private List<Player> firstEleven;
    private List<Player> spareTeam;
    private List<Player> players;
    private List<Announcement> announcements;

    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int totalGoalScoringAnnouncements = 0;
        for (Player player : firstEleven) {
            if (player.getPosition() == Position.FORWARD) {
                totalGoalScoringAnnouncements++;
            }
        }
        return totalGoalScoringAnnouncements;
    }

    public Player findMidfielderWithHighestNumber() {
        Player midfielderWithHighestNumber = null;
        int highestNumber = Integer.MIN_VALUE;
        for (Player player : players) {
            if (player.getPosition() == Position.MIDFIELD && player.getNumber() > highestNumber) {
                highestNumber = player.getNumber();
                midfielderWithHighestNumber = player;
            }
        }
        return midfielderWithHighestNumber;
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
        int goalSavingAnnouncements = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getType() == AnnouncementType.SAVE && announcement.getPlayer().getPosition() == Position.GOALKEEPER) {
                goalSavingAnnouncements++;
            }
        }
        return goalSavingAnnouncements;
    }

    public int calculateTotalAnnouncementsForForwardPlayers() {
        int totalForwardAnnouncements = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getPlayer().getPosition() == Position.FORWARD) {
                totalForwardAnnouncements++;
            }
        }
        return totalForwardAnnouncements;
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
2025-06-29 04:02:44
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
