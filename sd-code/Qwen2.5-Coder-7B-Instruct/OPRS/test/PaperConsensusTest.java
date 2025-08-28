
import static org.junit.Assert.*;
import java.util.ArrayList;
// Other required imports
public class PaperConsensusTest {
    // Do not generate @Before public void setUp() {...}

    @org.junit.Test
    public void tc1_UnanimousAcceptFromThreeReviews() {
        // Create Paper P14
        Paper paperP14 = new Paper("P14", PaperType.RESEARCH);
        // Create 3 reviewers and their reviews for the paper
        ReviewAssignment review1 = new ReviewAssignment();
        review1.setGrade(Grade.ACCEPT);
        review1.setFeedback("revise");

        ReviewAssignment review2 = new ReviewAssignment();
        review2.setGrade(Grade.ACCEPT);
        review2.setFeedback("revise");

        ReviewAssignment review3 = new ReviewAssignment();
        review3.setGrade(Grade.ACCEPT);
        review3.setFeedback("revise");

        // Assign reviews to the paper
        paperP14.addReview(review1);
        paperP14.addReview(review2);
        paperP14.addReview(review3);

        // Assertions
        assertTrue("Consensus should be true for unanimous accept", paperP14.isAllReviewsPositive());
    }

    @org.junit.Test
    public void tc2_SplitDecisionTwoOne() {
        // Create Paper P15
        Paper paperP15 = new Paper("P15", PaperType.RESEARCH);

        // Create 2 reviewers and their reviews for the paper
        ReviewAssignment review1 = new ReviewAssignment();
        review1.setGrade(Grade.ACCEPT);

        ReviewAssignment review2 = new ReviewAssignment();
        review2.setGrade(Grade.REJECT);

        // Assign reviews to the paper
        paperP15.addReview(review1);
        paperP15.addReview(review2);

        // Assertions
        assertFalse("Consensus should be false for split decision", paperP15.isAllReviewsPositive());
    }

    @org.junit.Test
    public void tc3_AllRejectWithFourReviews() {
        // Create Paper P16
        Paper paperP16 = new Paper("P16", PaperType.RESEARCH);

        // Create 4 reviewers and their reviews for the paper
        ReviewAssignment review1 = new ReviewAssignment();
        review1.setGrade(Grade.REJECT);

        ReviewAssignment review2 = new ReviewAssignment();
        review2.setGrade(Grade.REJECT);

        ReviewAssignment review3 = new ReviewAssignment();
        review3.setGrade(Grade.REJECT);

        ReviewAssignment review4 = new ReviewAssignment();
        review4.setGrade(Grade.REJECT);

        // Assign reviews to the paper
        paperP16.addReview(review1);
        paperP16.addReview(review2);
        paperP16.addReview(review3);
        paperP16.addReview(review4);

        // Assertions
        assertTrue("Consensus should be true for all reject reviews", paperP16.isAllReviewsPositive());
    }

    @org.junit.Test
    public void tc4_MixedGradesWithThreeReviews() {
        // Create Paper P17
        Paper paperP17 = new Paper("P17", PaperType.RESEARCH);

        // Create 3 reviewers and their reviews for the paper
        ReviewAssignment review1 = new ReviewAssignment();
        review1.setGrade(Grade.ACCEPT);

        ReviewAssignment review2 = new ReviewAssignment();
        review2.setGrade(Grade.REJECT);

        ReviewAssignment review3 = new ReviewAssignment();
        review3.setGrade(Grade.UNDECIDED); // No feedback given

        // Assign reviews to the paper
        paperP17.addReview(review1);
        paperP17.addReview(review2);
        paperP17.addReview(review3);

        // Assertions
        assertFalse("Consensus should be false for mixed grades", paperP17.isAllReviewsPositive());
    }

    @org.junit.Test
    public void tc5_EdgeCaseExactlyFiftyPercentAcceptance() {
        // Create Paper P18
        Paper paperP18 = new Paper("P18", PaperType.RESEARCH);

        // Create 4 reviewers and their reviews for the paper
        ReviewAssignment review1 = new ReviewAssignment();
        review1.setGrade(Grade.ACCEPT);

        ReviewAssignment review2 = new ReviewAssignment();
        review2.setGrade(Grade.ACCEPT);

        ReviewAssignment review3 = new ReviewAssignment();
        review3.setGrade(Grade.REJECT);

        ReviewAssignment review4 = new ReviewAssignment();
        review4.setGrade(Grade.REJECT);

        // Assign reviews to the paper
        paperP18.addReview(review1);
        paperP18.addReview(review2);
        paperP18.addReview(review3);
        paperP18.addReview(review4);

        // Assertions
        assertFalse("Consensus should be false for exactly 50% acceptance", paperP18.isAllReviewsPositive());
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
 * Time: 0.012
 * 
 * OK (5 tests)
 * 
 * 
 */