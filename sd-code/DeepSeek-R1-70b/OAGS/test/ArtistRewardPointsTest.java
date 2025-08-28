import static org.junit.Assert.*;
import java.util.Date;
import java.text.SimpleDateFormat;
public class ArtistRewardPointsTest {    
    // Do not generate @Before public void setUp() {...}

    @org.junit.Test
    public void tc1_ValidIndividualMembershipRewardPointsCalculation() throws Exception {
        // Test logic
        Artist artist = new Artist("Alice", "123456789", "A001", "alice@example.com", "123 Art St", Gender.FEMALE);
        Membership membership = new Membership("M001", new SimpleDateFormat("yyyy-MM-dd").parse("2022-01-01"), 
                                                 new SimpleDateFormat("yyyy-MM-dd").parse("2024-01-01"), 100, MembershipType.INDIVIDUAL);
        artist.setMembership(membership);
        
        Date startDate = new SimpleDateFormat("yyyy-MM-dd").parse("2023-01-01");
        Date endDate = new SimpleDateFormat("yyyy-MM-dd").parse("2023-12-31");
        
        // Assertions
        assertEquals("Reward points should be 100", 100, artist.getRewardPoints(startDate, endDate));
    }
    
    @org.junit.Test
    public void tc2_InvalidMembershipPeriodCalculation() throws Exception {
        // Test logic
        Artist artist = new Artist("Bob", "987654321", "A002", "bob@example.com", "456 Art Ave", Gender.MALE);
        Membership membership = new Membership("M002", new SimpleDateFormat("yyyy-MM-dd").parse("2022-03-01"), 
                                                 new SimpleDateFormat("yyyy-MM-dd").parse("2022-09-01"), 200, MembershipType.AGENCY);
        artist.setMembership(membership);
        
        Date startDate = new SimpleDateFormat("yyyy-MM-dd").parse("2023-06-01");
        Date endDate = new SimpleDateFormat("yyyy-MM-dd").parse("2023-07-01");
        
        // Assertions
        assertEquals("Reward points should be 0 due to invalid period", 0, artist.getRewardPoints(startDate, endDate));
    }
    
    @org.junit.Test
    public void tc3_AgencyMembershipRewardPointsCalculation() throws Exception {
        // Test logic
        Artist artist = new Artist("Catherine", "135792468", "A003", "catherine@example.com", "789 Art Blvd", Gender.FEMALE);
        Membership membership = new Membership("M003", new SimpleDateFormat("yyyy-MM-dd").parse("2023-01-01"), 
                                                 new SimpleDateFormat("yyyy-MM-dd").parse("2024-01-01"), 300, MembershipType.AGENCY);
        artist.setMembership(membership);
        
        Date startDate = new SimpleDateFormat("yyyy-MM-dd").parse("2023-05-01");
        Date endDate = new SimpleDateFormat("yyyy-MM-dd").parse("2023-10-01");
        
        // Assertions
        assertEquals("Reward points should be 300", 300, artist.getRewardPoints(startDate, endDate));
    }
    
    @org.junit.Test
    public void tc4_MultipleMembershipsConsideration() throws Exception {
        // Test logic
        Artist artist = new Artist("David", "246813579", "A004", "david@example.com", "321 Art Rd", Gender.MALE);
        Membership individualMembership = new Membership("M004", new SimpleDateFormat("yyyy-MM-dd").parse("2023-01-05"), 
                                                           new SimpleDateFormat("yyyy-MM-dd").parse("2023-06-01"), 150, MembershipType.INDIVIDUAL);
        artist.setMembership(individualMembership);
        
        Membership agencyAffiliateMembership = new Membership("M005", new SimpleDateFormat("yyyy-MM-dd").parse("2023-02-01"), 
                                                               new SimpleDateFormat("yyyy-MM-dd").parse("2024-02-01"), 100, MembershipType.AGENCY_AFFILIATE);
        artist.setMembership(individualMembership);
        
        Date startDate = new SimpleDateFormat("yyyy-MM-dd").parse("2023-01-06");
        Date endDate = new SimpleDateFormat("yyyy-MM-dd").parse("2023-01-21");
        
        // Assertions
        assertEquals("Reward points should be 150 from individual membership", 150, artist.getRewardPoints(startDate, endDate));
    }
    
    @org.junit.Test
    public void tc5_BoundaryConditionMembershipExpiration() throws Exception {
        // Test logic
        Artist artist = new Artist("Eva", "864209753", "A005", "eva@example.com", "654 Art Pl", Gender.FEMALE);
        Membership membership = new Membership("M006", new SimpleDateFormat("yyyy-MM-dd").parse("2022-01-01"), 
                                                 new SimpleDateFormat("yyyy-MM-dd").parse("2023-01-01"), 250, MembershipType.AGENCY);
        artist.setMembership(membership);
        
        Date queryDate = new SimpleDateFormat("yyyy-MM-dd").parse("2023-01-02");
        
        // Assertions
        assertEquals("Reward points should be 0 as the membership is expired", 0, artist.getRewardPoints(queryDate, queryDate));
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.047

OK (5 tests)


*/
