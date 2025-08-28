import static org.junit.Assert.*;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
public class FootballTeamAnnouncementsTest {

    private FootballTeam team;
    private Player player;
    private Announcement announcement;

    @Test
    public void testAllStrikersWithGoals() {
        team = new FootballTeam();

        // Set up 11 players: 4 Strikers scored 2 goals each, 7 players no goals
        for (int i = 0; i < 4; i++) {
            player = createPlayer("Striker" + i, 25, i, Position.FORWARD);
            team.addPlayerToFirstEleven(player);
            for (int j = 0; j < 2; j++) {
                announcement = createAnnouncement(new Date(), AnnouncementType.SCORE, player);
                team.addAnnouncement(announcement);
            }
        }

        for (int i = 4; i < 11; i++) {
            player = createPlayer("Player" + i, 25, i, Position.DEFENSE);
            team.addPlayerToFirstEleven(player);
        }

        int result = team.calculateTotalGoalScoringAnnouncementsForFirstEleven();
        assertEquals("Total announcements mismatch", 8, result);
    }

    @Test
    public void testMixedPlayersScoring() {
        team = new FootballTeam();

        // Set up 11 players: 2 Strikers scored 3 goals, 2 Midfielders scored 1 goal, 7
        // players no goals
        for (int i = 0; i < 2; i++) {
            player = createPlayer("Striker" + i, 25, i, Position.FORWARD);
            team.addPlayerToFirstEleven(player);
            for (int j = 0; j < 3; j++) {
                announcement = createAnnouncement(new Date(), AnnouncementType.SCORE, player);
                team.addAnnouncement(announcement);
            }
        }

        for (int i = 2; i < 4; i++) {
            player = createPlayer("Midfielder" + i, 25, i, Position.MIDFIELD);
            team.addPlayerToFirstEleven(player);
        }

        for (int i = 4; i < 11; i++) {
            player = createPlayer("Player" + i, 25, i, Position.DEFENSE);
            team.addPlayerToFirstEleven(player);
        }

        int result = team.calculateTotalGoalScoringAnnouncementsForFirstEleven();
        assertEquals("Total announcements mismatch", 6, result);
    }

    @Test
    public void testFirstElevenWithNoGoals() {
        team = new FootballTeam();

        // Set up 11 players with no goals
        for (int i = 0; i < 11; i++) {
            player = createPlayer("Player" + i, 25, i, Position.FORWARD);
            team.addPlayerToFirstEleven(player);
        }

        int result = team.calculateTotalGoalScoringAnnouncementsForFirstEleven();
        assertEquals("Total announcements mismatch", 0, result);
    }

    @Test
    public void testOnlyGoalkeeperWithSaveAnnouncements() {
        team = new FootballTeam();

        // Set up 11 players, including 1 Goalkeeper who saved 2 goals
        for (int i = 0; i < 10; i++) {
            player = createPlayer("Player" + i, 25, i, Position.FORWARD);
            team.addPlayerToFirstEleven(player);
        }

        player = createPlayer("Goalkeeper", 30, 10, Position.GOALKEEPER);
        team.addPlayerToFirstEleven(player);
        for (int i = 0; i < 2; i++) {
            announcement = createAnnouncement(new Date(), AnnouncementType.SAVE, player);
            team.addAnnouncement(announcement);
        }

        int result = team.calculateTotalGoalScoringAnnouncementsForFirstEleven();
        assertEquals("Total announcements mismatch", 0, result);
    }

    @Test
    public void testNoPlayersInFirstEleven() {
        team = new FootballTeam();

        int result = team.calculateTotalGoalScoringAnnouncementsForFirstEleven();
        assertEquals("Total announcements mismatch", 0, result);
    }

    private Player createPlayer(String name, int age, int number, Position position) {
        Player player = new Player();
        player.setName(name);
        player.setAge(age);
        player.setNumber(number);
        player.setPosition(position);
        return player;
    }

    private Announcement createAnnouncement(Date time, AnnouncementType type, Player player) {
        Announcement announcement = new Announcement();
        announcement.setTime(time);
        announcement.setType(type);
        announcement.setPlayer(player);
        return announcement;
    }
}

/*
 * compile_result:
 * 
 * 
 * 
 * run_result:
 * JUnit version 4.13.2
 * .....
 * Time: 0.014
 * 
 * OK (5 tests)
 * 
 * 
 */