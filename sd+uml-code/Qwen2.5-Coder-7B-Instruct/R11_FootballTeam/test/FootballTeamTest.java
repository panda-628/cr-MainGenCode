import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Date;
public class FootballTeamTest {

    @Test
    public void tc1_TotalAnnouncementsForSingleForwardPlayerWithOneScore() {
        // Create a football team named "Turgutlu"
        FootballTeam team = new FootballTeam();

        // Create a forward player named "John" with number 9
        Player john = new Player();
        john.setName("John");
        john.setNumber(9);
        john.setPosition(Position.FORWARD);
        team.addPlayerToFirstEleven(john);

        // Announce a score for John
        Announcement announcement = new Announcement();
        announcement.setPlayer(john);
        announcement.setType(AnnouncementType.SCORE);
        announcement.setTime(new Date());
        team.addAnnouncement(announcement);

        // Assertions
        assertEquals("Total announcements mismatch", 1, team.calculateTotalAnnouncementsForForwardPlayers());
    }

    @Test
    public void tc2_TotalAnnouncementsForMultipleForwardPlayersWithScores() {
        // Create a football team named "Turgutlu"
        FootballTeam team = new FootballTeam();

        // Create forward players: "Alice" (number 10), "Bob" (number 11)
        Player alice = new Player();
        alice.setName("Alice");
        alice.setNumber(10);
        alice.setPosition(Position.FORWARD);
        team.addPlayerToFirstEleven(alice);

        Player bob = new Player();
        bob.setName("Bob");
        bob.setNumber(11);
        bob.setPosition(Position.FORWARD);
        team.addPlayerToFirstEleven(bob);

        // Announce a score for Alice and a score for Bob
        Announcement announcementAlice = new Announcement();
        announcementAlice.setPlayer(alice);
        announcementAlice.setType(AnnouncementType.SCORE);
        announcementAlice.setTime(new Date());
        team.addAnnouncement(announcementAlice);

        Announcement announcementBob = new Announcement();
        announcementBob.setPlayer(bob);
        announcementBob.setType(AnnouncementType.SCORE);
        announcementBob.setTime(new Date());
        team.addAnnouncement(announcementBob);

        // Assertions
        assertEquals("Total announcements mismatch", 2, team.calculateTotalAnnouncementsForForwardPlayers());
    }

    @Test
    public void tc3_TotalAnnouncementsForForwardPlayersWithSaves() {
        // Create a football team named "Turgutlu"
        FootballTeam team = new FootballTeam();

        // Create a forward player named "Tom" with number 7
        Player tom = new Player();
        tom.setName("Tom");
        tom.setNumber(7);
        tom.setPosition(Position.FORWARD);
        team.addPlayerToFirstEleven(tom);

        // Create a goalkeeper named "Mike" with number 1
        Player mike = new Player();
        mike.setName("Mike");
        mike.setNumber(1);
        mike.setPosition(Position.GOALKEEPER);
        team.addPlayerToFirstEleven(mike);

        // Announce a save for Mike
        Announcement saveAnnouncement = new Announcement();
        saveAnnouncement.setPlayer(mike);
        saveAnnouncement.setType(AnnouncementType.SAVE);
        saveAnnouncement.setTime(new Date());
        team.addAnnouncement(saveAnnouncement);

        // Assertions
        assertEquals("Total announcements mismatch", 0, team.calculateTotalAnnouncementsForForwardPlayers());
    }

    @Test
    public void tc4_TotalAnnouncementsForForwardPlayersWithScoresAndSaves() {
        // Create a football team named "Turgutlu"
        FootballTeam team = new FootballTeam();

        // Create forward players: "Emma" (number 8), "Lucas" (number 12)
        Player emma = new Player();
        emma.setName("Emma");
        emma.setNumber(8);
        emma.setPosition(Position.FORWARD);
        team.addPlayerToFirstEleven(emma);

        Player lucas = new Player();
        lucas.setName("Lucas");
        lucas.setNumber(12);
        lucas.setPosition(Position.FORWARD);
        team.addPlayerToFirstEleven(lucas);

        // Announce a score for Emma
        Announcement scoreEmma = new Announcement();
        scoreEmma.setPlayer(emma);
        scoreEmma.setType(AnnouncementType.SCORE);
        scoreEmma.setTime(new Date());
        team.addAnnouncement(scoreEmma);

        // Announce a save for Mike (goalkeeper)
        Player mike = new Player();
        mike.setName("Mike");
        mike.setNumber(1);
        mike.setPosition(Position.GOALKEEPER);
        team.addPlayerToFirstEleven(mike);

        Announcement saveMike = new Announcement();
        saveMike.setPlayer(mike);
        saveMike.setType(AnnouncementType.SAVE);
        saveMike.setTime(new Date());
        team.addAnnouncement(saveMike);

        // Assertions
        assertEquals("Total announcements mismatch", 1, team.calculateTotalAnnouncementsForForwardPlayers());
    }

    @Test
    public void tc5_TotalAnnouncementsWithNoForwardPlayers() {
        // Create a football team named "Turgutlu"
        FootballTeam team = new FootballTeam();

        // Create midfield player "Noah" (number 5) and defender "Liam" (number 4)
        Player noah = new Player();
        noah.setName("Noah");
        noah.setNumber(5);
        noah.setPosition(Position.MIDFIELD);
        team.addPlayerToSpareTeam(noah);
        
        Player liam = new Player();
        liam.setName("Liam");
        liam.setNumber(4);
        liam.setPosition(Position.DEFENSE);
        team.addPlayerToSpareTeam(liam);

        // Announce some saves and scores for others, but none for forwards
        Announcement scoreNoah = new Announcement();
        scoreNoah.setPlayer(noah);
        scoreNoah.setType(AnnouncementType.SCORE);
        scoreNoah.setTime(new Date());
        team.addAnnouncement(scoreNoah);

        Announcement saveLiam = new Announcement();
        saveLiam.setPlayer(liam);
        saveLiam.setType(AnnouncementType.SAVE);
        saveLiam.setTime(new Date());
        team.addAnnouncement(saveLiam);

        // Assertions
        assertEquals("Total announcements mismatch", 0, team.calculateTotalAnnouncementsForForwardPlayers());
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.012

OK (5 tests)


*/