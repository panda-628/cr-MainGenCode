import java.util.ArrayList;
import java.util.List;
import java.util.INFO;
import java.util.Set;

 enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE,
    GOALKEEPER;
}

 enum AnnouncementType {
    SCORE,
    SAVE;
}

 class Player {
    private String name;
    private int age;
    private int number;
    private Position position;

    public Player(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }
    public Position getPosition() { return position; }
    public void setPosition(Position position) { this.position = position; }

    private int announcementCount = 0;

    public void makeGoal(int playerId) {
        this.announcementCount++;
    }

    public void makeSave(int playerId) {
        this.announcementCount++;
    }

    @Override
    public String toString() {
        return String.format("%s %d #%d", name, age, number);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Player)) return false;
        return name.equals(((Player) obj).name) && age.equals(((Player) obj).age) && number.equals(((Player) obj).number);
    }

    @Override
    public int hashCode() {
        return name.hashCode() * 31 + age.hashCode() * 31 + number.hashCode();
    }
}

 class Announcement {
    private Date time;
    private Type type;
    private Player player;

 enum Type {
        SCORE,
        SAVE;
    }

    public announcements(Date time, Type type, Player player) {
        this.time = time;
        this.type = type;
        this.player = player;
    }

    @Override
    public String toString() {
        return String.format("%s @ %s %d", time, player.getName(), type);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Announcement)) return false;
        return time.equals(((Announcement) obj).time) && type.equals(((Announcement) obj).type) && player.equals(((Announcement) obj).player);
    }

    @Override
    public int hashCode() {
        return time.hashCode() * 31 + type.hashCode() * 31 + player.hashCode();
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

    public void addPlayer(Player p) {
        firstEleven.add(p);
        players.add(p);
        announcements.add(new Announcement(Date.now(), AnnouncementType.SCORE, p));
    }

    public void removePlayer(Player p) {
        firstEleven.remove(p);
        players.remove(p);
        announcements.remove(new Object(p));
    }

    public void addFirstEleven(Player p) {
        firstEleven.add(p);
        players.add(p);
        announcements.add(new Announcement(Date.now(), AnnotationType.SCORE, p));
    }

    public void removeFromFirstEleven(Player p) {
        firstEleven.remove(p);
        players.remove(p);
        announcements.remove(new Object(p));
    }

    public void addSpareTeam(Player p) {
        spareTeam.add(p);
        players.add(p);
        announcements.add(new Annotation(Date.now(), AnnotationType.SCORE, p));
    }

    public void removeFromSpareTeam(Player p) {
        spareTeam.remove(p);
        players.remove(p);
        announcements.remove(new Object(p));
    }

    @Override
    public List<Player> getFirstEleven() {
        return new ArrayList<>(firstEleven);
    }

    @Override
    public List<Player> getSpareTeam() {
        return new ArrayList<>(spareTeam);
    }

    @Override
    public List<Player> getPlayers() {
        return new ArrayList<>(players);
    }

    @Override
    public List<Announcement> getAnnouncements() {
        return new ArrayList<>(announcements);
    }

    /**
     * Calculates the total number of goal-scoring announcements made by the starting eleven players.
     * @param firstEleven the list of first eleven players
     * @return the count of such announcements
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int count = 0;
        for (Player p : firstEleven) {
            for (Announcement a : announcements) {
                if (a.getPlayer().equals(p) && a.getType() == AnnotationType.SCORE) {
                    count++;
                    break;
                }
            }
        }
        return count;
    }

    /**
     * Finds the player with the highest number in the team. Returns null if no such player exists.
     * @param team the team
     * @return the player with the highest number or null
     */
    public Player findMidfielderWithHighestNumber() {
        Position midPosition = Position.MIDFIELD;
        Integer maxNumber = null;
        for (Player p : players) {
            if (p.position == midPosition) {
                if (maxNumber == null || p.number > maxNumber) {
                    maxNumber = p.number;
                }
            }
        }
        if (maxNumber != null) {
            return players.get(players.stream().filter(p -> p.position == midPosition && p.number == maxNumber).findFirst());
        }
        return null;
    }

    /**
     * Calculates the average age of the players in the spare team. Returns 0 if the team is empty.
     * @param spareTeam the spare team
     * @return the average age
     */
    public double calculateAverageAgeOfSpareTeam() {
        List<Player> spare = getSpareTeam();
        int sum = 0;
        for (Player p : spare) {
            sum += p.age;
        }
        int size = spare.size();
        return size > 0 ? (double) sum / size : 0.0;
    }

    /**
     * Calculates the number of goal-saving announcements made by goalkeepers.
     * @param announcements the list of announcements
     * @return the count of such announcements
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int count = 0;
        for (Announcement a : getAnnouncements()) {
            if (a.getType() == AnnotationType.SAVE && a.getPlayer().position == Position.GOALKEEPER) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the total number of announcements made by forward players.
     * @param players the list of players
     * @return the count of such announcements
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        int count = 0;
        for (Player p : players) {
            if (p.position == Position.FORWARD) {
                count += p.announcementCount;
            }
        }
        return count;
    }

    @Override
    public String getName() {
        return " Football Team";
    }

    @Override
    public String toString() {
        return " Football Team";
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:06:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample8\src\FJC.java:78: 错误: 方法声明无效; 需要返回类型
    public announcements(Date time, Type type, Player player) {
           ^
1 个错误
=== END COMPILE LOG ===*/
