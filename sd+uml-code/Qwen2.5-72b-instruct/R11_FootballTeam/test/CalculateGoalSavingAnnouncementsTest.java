import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Date;
public class CalculateGoalSavingAnnouncementsTest {

    @Test
    public void tc1_CalculateGoalSavingAnnouncementsForGoalkeeperWithNoSaves() {
        // Setup: Create football team and add goalkeeper
        FootballTeam team = new FootballTeam();
        Player goalkeeper = new Player();
        goalkeeper.setName("John Doe");
        goalkeeper.setAge(30);
        goalkeeper.setNumber(1);
        goalkeeper.setPosition(Position.GOALKEEPER);
        team.addPlayerToFirstEleven(goalkeeper);

        // Assertions
        assertEquals("Total goal-saving announcements mismatch", 0, team.calculateGoalSavingAnnouncementsByGoalkeeper());
    }

    @Test
    public void tc2_CalculateGoalSavingAnnouncementsForGoalkeeperWithOneSave() {
        // Setup: Create football team and add goalkeeper
        FootballTeam team = new FootballTeam();
        Player goalkeeper = new Player();
        goalkeeper.setName("Jane Smith");
        goalkeeper.setAge(28);
        goalkeeper.setNumber(12);
        goalkeeper.setPosition(Position.GOALKEEPER);
        team.addPlayerToFirstEleven(goalkeeper);

        // Create announcement for goalkeeper save
        Announcement saveAnnouncement = new Announcement();
        saveAnnouncement.setTime(new Date()); // Current time
        saveAnnouncement.setType(AnnouncementType.SAVE);
        saveAnnouncement.setPlayer(goalkeeper);
        team.addAnnouncement(saveAnnouncement);

        // Assertions
        assertEquals("Total goal-saving announcements mismatch", 1, team.calculateGoalSavingAnnouncementsByGoalkeeper());
    }

    @Test
    public void tc3_CalculateGoalSavingAnnouncementsForGoalkeeperWithMultipleSaves() {
        // Setup: Create football team and add goalkeeper
        FootballTeam team = new FootballTeam();
        Player goalkeeper = new Player();
        goalkeeper.setName("Mark Johnson");
        goalkeeper.setAge(32);
        goalkeeper.setNumber(5);
        goalkeeper.setPosition(Position.GOALKEEPER);
        team.addPlayerToFirstEleven(goalkeeper);

        // Create multiple save announcements
        for (int i = 0; i < 3; i++) {
            Announcement saveAnnouncement = new Announcement();
            saveAnnouncement.setTime(new Date()); // Current time
            saveAnnouncement.setType(AnnouncementType.SAVE);
            saveAnnouncement.setPlayer(goalkeeper);
            team.addAnnouncement(saveAnnouncement);
        }

        // Assertions
        assertEquals("Total goal-saving announcements mismatch", 3, team.calculateGoalSavingAnnouncementsByGoalkeeper());
    }

    @Test
    public void tc4_CalculateGoalSavingAnnouncementsForGoalkeeperWithConsecutiveSaves() {
        // Setup: Create football team and add goalkeeper
        FootballTeam team = new FootballTeam();
        Player goalkeeper = new Player();
        goalkeeper.setName("Emily Davis");
        goalkeeper.setAge(26);
        goalkeeper.setNumber(22);
        goalkeeper.setPosition(Position.GOALKEEPER);
        team.addPlayerToFirstEleven(goalkeeper);

        // Create consecutive save announcements
        for (int i = 0; i < 5; i++) {
            Announcement saveAnnouncement = new Announcement();
            saveAnnouncement.setTime(new Date()); // Current time
            saveAnnouncement.setType(AnnouncementType.SAVE);
            saveAnnouncement.setPlayer(goalkeeper);
            team.addAnnouncement(saveAnnouncement);
        }

        // Assertions
        assertEquals("Total goal-saving announcements mismatch", 5, team.calculateGoalSavingAnnouncementsByGoalkeeper());
    }

    @Test
    public void tc5_CalculateGoalSavingAnnouncementsForGoalkeeperWithInvalidEntries() {
        // Setup: Create football team and add goalkeeper
        FootballTeam team = new FootballTeam();
        Player goalkeeper = new Player();
        goalkeeper.setName("Chris Brown");
        goalkeeper.setAge(31);
        goalkeeper.setNumber(10);
        goalkeeper.setPosition(Position.GOALKEEPER);
        team.addPlayerToFirstEleven(goalkeeper);

        // Create valid save announcements and one invalid announcement
        Announcement validSave1 = new Announcement();
        validSave1.setTime(new Date());
        validSave1.setType(AnnouncementType.SAVE);
        validSave1.setPlayer(goalkeeper);
        team.addAnnouncement(validSave1);

        Announcement validSave2 = new Announcement();
        validSave2.setTime(new Date());
        validSave2.setType(AnnouncementType.SAVE);
        validSave2.setPlayer(goalkeeper);
        team.addAnnouncement(validSave2);

        Announcement invalidGoal = new Announcement();
        invalidGoal.setTime(new Date());
        invalidGoal.setType(AnnouncementType.SCORE); // Invalid type for goalkeeper
        invalidGoal.setPlayer(goalkeeper);
        team.addAnnouncement(invalidGoal);

        // Assertions
        assertEquals("Total goal-saving announcements mismatch due to invalid entries", 2, team.calculateGoalSavingAnnouncementsByGoalkeeper());
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.013

OK (5 tests)


*/