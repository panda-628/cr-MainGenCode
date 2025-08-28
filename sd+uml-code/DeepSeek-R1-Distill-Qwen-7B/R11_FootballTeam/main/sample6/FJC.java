import java.util.ArrayList;
import java.util.List;

/**
 * Represents a football team with players, their positions, and associated announcements.
 */
class FootballTeam {
    private List<Player> players = new ArrayList<>();
    private List<Player> firstEleven = new ArrayList<>();
    private List<Player> spareTeam = new ArrayList<>();
    private List<Announcement> announcements = new ArrayList<>();

    /**
     * Maintains the invariant that firstEleven contains the first 11 players of the team.
     * @param player the new player to add to firstEleven
     */
    private void maintainFirstElevenConsistency(final Player player) {
        if (firstEleven.size() < 11) {
            firstEleven.add(player);
            players.add(player);
        } else if (firstEleven.size() > 11) {
            final int indexToRemove = firstEleven.size() - 11;
            firstEleven.remove(indexToRemove);
            Player toRemove = firstEleven.remove(0);
            players.remove(toRemove);
        }
    }

    /**
     * Adds a player to the team.
     * @param player the new player to add
     */
    public void addPlayer(Player player) {
        players.add(player);
        firstEleven.add(player);
        spareTeam.add(player);
        announcements.add(new Announcement(player));
    }

    /**
     * Removes a player from the team.
     * @param player the player to remove
     */
    public void removePlayer(Player player) {
        players.remove(player);
        firstEleven.remove(player);
        spareTeam.remove(player);
        announcements.remove(new Announcement(player));
    }

    /**
     * Retrieves the first eleven players of the team.
     * @return the list of first eleven players
     */
    public List<Player> getFirstEleven() {
        return firstEleven;
    }

    /**
     * Retrieves the spare team players.
     * @return the list of spare team players
     */
    public List<Player> getSpareTeam() {
        return spareTeam;
    }

    /**
     * Retrieves all players of the team.
     * @return the list of all players
     */
    public List<Player> getPlayers() {
        return players;
    }

    /**
     * Retrieves all announcements made by the team.
     * @return the list of announcements
     */
    public List<Announcement> getAnnouncements() {
        return announcements;
    }

    /**
     * Checks if a player is a Forward.
     * @param player the player to check
     * @return true if the player is a Forward
     */
    public boolean isForward(Player player) {
        return player.getPosition() == Position FORWARD;
    }

    /**
     * Checks if a player is a Midfielder.
     * @param player the player to check
     * @return true if the player is a Midfielder
     */
    public boolean isMidfielder(Player player) {
        return player.getPosition() == Position MIDFIELD;
    }

    /**
     * Checks if a player is a Goalkeeper.
     * @param player the player to check
     * @return true if the player is a Goalkeeper
     */
    public boolean isGoalkeeper(Player player) {
        return player.getPosition() == Position GOALKEEPER;
    }

    /**
     * Checks if a player is a Striker.
     * @param player the player to check
     * @return true if the player is a Striker
     */
    public boolean isStriker(Player player) {
        return player.getPosition() == Position STRIKER;
    }

    /**
     * Calculates the total number of goal-scoring announcements for the first eleven players.
     * @return the total count of goal-scoring announcements
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int count = 0;
        for (Player player : firstEleven) {
            if (isForward(player)) {
                for (Announcement announcement : player.getAnnouncements()) {
                    if (announcement.getType() == AnnouncementType SCORE) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    /**
     * Finds the midfielder with the highest number.
     * @return the midfielder with the highest number, or null if none
     */
    public Player findMidfielderWithHighestNumber() {
        Player bestPlayer = null;
        int maxNumber = -1;
        for (Player player : players) {
            if (isMidfielder(player) && player.getNumber() > maxNumber) {
                maxNumber = player.getNumber();
                bestPlayer = player;
            }
        }
        return bestPlayer;
    }

    /**
     * Calculates the average age of the spare team players.
     * @return the average age as a floating-point number
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Player player : spareTeam) {
            sum += player.getAge();
        }
        return sum / spareTeam.size();
    }

    /**
     * Calculates the total number of goal-saving announcements by goalkeepers.
     * @return the total count of goal-saving announcements
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int count = 0;
        for (Player player : players) {
            if (isGoalkeeper(player)) {
                for (Announcement announcement : player.getAnnouncements()) {
                    if (announcement.getType() == AnnouncementType SAVE) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    /**
     * Calculates the total number of score announcements made by forwards.
     * @return the total count of score announcements
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        int count = 0;
        for (Player player : players) {
            if (isForward(player)) {
                for (Announcement announcement : player.getAnnouncements()) {
                    if (announcement.getType() == AnnouncementType SCORE) {
                        count++;
                    }
                }
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:04:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:89: 错误: 需要';'
        return player.getPosition() == Position FORWARD;
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:89: 错误: 不是语句
        return player.getPosition() == Position FORWARD;
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:98: 错误: 需要';'
        return player.getPosition() == Position MIDFIELD;
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:98: 错误: 不是语句
        return player.getPosition() == Position MIDFIELD;
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:107: 错误: 需要';'
        return player.getPosition() == Position GOALKEEPER;
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:107: 错误: 不是语句
        return player.getPosition() == Position GOALKEEPER;
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:116: 错误: 需要';'
        return player.getPosition() == Position STRIKER;
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:116: 错误: 不是语句
        return player.getPosition() == Position STRIKER;
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:128: 错误: 需要')'
                    if (announcement.getType() == AnnouncementType SCORE) {
                                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:128: 错误: 不是语句
                    if (announcement.getType() == AnnouncementType SCORE) {
                                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:128: 错误: 需要';'
                    if (announcement.getType() == AnnouncementType SCORE) {
                                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:177: 错误: 需要')'
                    if (announcement.getType() == AnnouncementType SAVE) {
                                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:177: 错误: 不是语句
                    if (announcement.getType() == AnnouncementType SAVE) {
                                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:177: 错误: 需要';'
                    if (announcement.getType() == AnnouncementType SAVE) {
                                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:195: 错误: 需要')'
                    if (announcement.getType() == AnnouncementType SCORE) {
                                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:195: 错误: 不是语句
                    if (announcement.getType() == AnnouncementType SCORE) {
                                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample6\src\FJC.java:195: 错误: 需要';'
                    if (announcement.getType() == AnnouncementType SCORE) {
                                                                        ^
17 个错误
=== END COMPILE LOG ===*/
