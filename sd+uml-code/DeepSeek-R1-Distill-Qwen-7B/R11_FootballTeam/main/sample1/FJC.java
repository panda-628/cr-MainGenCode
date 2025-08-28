import java.util.ArrayList;
import java.util.List;

/**
 * Represents a football team with players and their associated announcements.
 */
 class FootballTeam {
    private List<Player> firstEleven;
    private List<Player> spareTeam;
    private List<Player> players;
    private List<Announcement> announcements;

    /**
     * Retrieves the starting eleven players of the team.
     */
    public List<Player> getFirstEleven() {
        return firstEleven;
    }

    /**
     * Sets the starting eleven players of the team.
     */
    public void setFirstEleven(List<Player> firstEleven) {
        this.firstEleven = firstEleven;
    }

    /**
     * Retrieves the spare team players.
     */
    public List<Player> getSpareTeam() {
        return spareTeam;
    }

    /**
     * Sets the spare team players.
     */
    public void setSpareTeam(List<Player> spareTeam) {
        this.spareTeam = spareTeam;
    }

    /**
     * Retrieves all players.
     */
    public List<Player> getPlayers() {
        return players;
    }

    /**
     * Sets all players.
     */
    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    /**
     * Retrieves all announcements.
     */
    public List<Announcement> getAnnouncements() {
        return announcements;
    }

    /**
     * Sets all announcements.
     */
    public void setAnnouncements(List<Announcement> announcements) {
        this.announcements = announcements;
    }

    /**
     * @inheritDoc
     */
    @Override
 class Player implements Comparable<Player> {
        private String name;
        private int age;
        private int number;
        private Position position;

        /**
         * Retrieves the player's name.
         */
        public String getName() {
            return name;
        }

        /**
         * Sets the player's name.
         */
        public void setName(String name) {
            this.name = name;
        }

        /**
         * Retrieves the player's age.
         */
        public int getAge() {
            return age;
        }

        /**
         * Sets the player's age.
         */
        public void setAge(int age) {
            this.age = age;
        }

        /**
         * Retrieves the player's number.
         */
        public int.getNumber() {
            return number;
        }

        /**
         * Sets the player's number.
         */
        public void setNumber(int number) {
            this.number = number;
        }

        /**
         * Retrieves the player's position.
         */
        public Position getPosition() {
            return position;
        }

        /**
         * Sets the player's position.
         */
        public void setPosition(Position position) {
            this.position = position;
        }

        @Override
        public int compareTo(Player other) {
            return Integer.compare(this.number, other.number);
        }
    }

    /**
     * @inheritDoc
     */
    @Override
 class Announcement implements Comparable<Announcement> {
        private Date time;
        private AnnouncementType type;
        private Player player;

        /**
         * Retrieves the announcement's time.
         */
        public Date getTime() {
            return time;
        }

        /**
         * Sets the announcement's time.
         */
        public void setTime(Date time) {
            this.time = time;
        }

        /**
         * Retrieves the announcement's type.
         */
        public AnnouncementType getType() {
            return type;
        }

        /**
         * Sets the announcement's type.
         */
        public void setType(AnnouncementType type) {
            this.type = type;
        }

        /**
         * Retrieves the announcement's player.
         */
        public Player getPlayer() {
            return player;
        }

        /**
         * Sets the announcement's player.
         */
        public void setPlayer(Player player) {
            this.player = player;
        }

        @Override
        public int compareTo(Announcement other) {
            return Integer.compare(this.getAge(), other.getAge());
        }
    }

    /**
     * @inheritDoc
     */
 class FootballTeam extends java.util.Object {
        /**
         * Calculates the total number of goal-scoring announcements by forwards in the first eleven.
         */
        public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
            int count = 0;
            for (Player p : getFirstEleven()) {
                if (p.position == Position.FORWARD) {
                    for (Announcement a : getAnnouncements()) {
                        if (a.player == p && a.type == AnnouncementType.SCORE) {
                            count++;
                        }
                    }
                }
            }
            return count;
        }

        /**
         * Finds the midfielder with the highest number. Returns null if none.
         */
        public Player findMidfielderWithHighestNumber() {
            Player bestPlayer = null;
            int highestNumber = -1;
            for (Player p : getPlayers()) {
                if (p.position == Position.MIDFIELD && p.number > highestNumber) {
                    bestPlayer = p;
                    highestNumber = p.number;
                }
            }
            return bestPlayer;
        }

        /**
         * Calculates the average age of the spare team. Returns 0.0 if empty.
         */
        public double calculateAverageAgeOfSpareTeam() {
            int sum = 0;
            for (Player p : getSpareTeam()) {
                sum += p.getAge();
            }
            return (getSpareTeam().isEmpty()) ? 0.0 : (double) sum / getSpareTeam().size();
        }

        /**
         * Counts the number of goal-saving announcements by goalkeepers.
         */
        public int calculateGoalSavingAnnouncementsByGoalkeeper() {
            int count = 0;
            for (Announcement a : getAnnouncements()) {
                if (a.player.position == Position.GOALKEEPER && a.type == AnnouncementType.SAVE) {
                    count++;
                }
            }
            return count;
        }

        /**
         * Counts the number of announcements by forwards.
         */
        public int calculateTotalAnnouncementsForForwardPlayers() {
            int count = 0;
            for (Announcement a : getAnnouncements()) {
                if (a.player.position == Position.FORWARD && a.type == AnnouncementType.SCORE) {
                    count++;
                }
            }
            return count;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:04:43
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample1\src\FJC.java:110: 错误: 需要<标识符>
        public int.getNumber() {
                            ^
1 个错误
=== END COMPILE LOG ===*/
