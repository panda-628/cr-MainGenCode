import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Represents a user in the system.
 */
abstract class User {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a role in the system which can be extended by specific user roles.
 */
abstract class UserRole {
}

/**
 * Represents an author who can submit papers.
 */
class Author extends UserRole {
    private List<Paper> papers = new ArrayList<>();

    /**
     * Submits a paper and adds it to the author's list of papers.
     * @param paper The paper to submit.
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
    }

    /**
     * Gets the list of papers submitted by the author.
     * @return A list of submitted papers.
     */
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Counts the total number of papers submitted by the author.
     * @return The total number of submitted papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of the papers submitted by the author.
     * @return The acceptance rate as a double value rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        long acceptedCount = papers.stream().filter(paper -> paper.getDecision() == Grade.ACCEPT).count();
        long totalCount = papers.size();
        return totalCount == 0 ? 0.0 : roundToTwoDecimalPlaces((double) acceptedCount / totalCount);
    }

    /**
     * Rounds a double value to two decimal places.
     * @param value The value to round.
     * @return The rounded value.
     */
    private double roundToTwoDecimalPlaces(double value) {
        BigDecimal bd = new BigDecimal(value);
        return bd.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}

/**
 * Represents a reviewer who can review papers.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    /**
     * Gets the list of review assignments for the reviewer.
     * @return A list of review assignments.
     */
    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculates the number of unsubmitted reviews for the reviewer.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        return (int) assignments.stream().filter(assignment -> assignment.getGrade() == Grade.UNDECIDED).count();
    }

    /**
     * Calculates the acceptance proportion of reviews made by the reviewer.
     * @return The acceptance proportion as a double value rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        long acceptedCount = assignments.stream().filter(assignment -> assignment.getGrade() == Grade.ACCEPT).count();
        long totalCount = assignments.size();
        return totalCount == 0 ? 0.0 : roundToTwoDecimalPlaces((double) acceptedCount / totalCount);
    }

    /**
     * Rounds a double value to two decimal places.
     * @param value The value to round.
     * @return The rounded value.
     */
    private double roundToTwoDecimalPlaces(double value) {
        BigDecimal bd = new BigDecimal(value);
        return bd.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}

/**
 * Represents a co-chair who can make final decisions on papers.
 */
class CoChair extends UserRole {
    /**
     * Makes a final decision on a paper.
     * @param paper The paper to make a decision on.
     * @param decision The decision to be made (ACCEPT or REJECT).
     * @return An integer indicating the result of the operation (1 for success, 0 for failure).
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        if (paper.isAllReviewsPositive() || !paper.isAllReviewsPositive()) {
            paper.setDecision(decision);
            return 1; // Decision made successfully
        }
        return 0; // Decision cannot be made
    }
}

/**
 * Represents a paper that can be submitted by authors and reviewed by reviewers.
 */
class Paper {
    private String title;
    private PaperType type;
    private Grade decision = Grade.UNDECIDED; // Default is undecided
    private List<ReviewAssignment> reviews = new ArrayList<>();

    public String getTitle() {
        return title;
    }

    public PaperType getType() {
        return type;
    }

    public Grade getDecision() {
        return decision;
    }

    /**
     * Adds a review to the paper and maintains the back-reference to the review assignment.
     * @param reviewAssignment The review assignment to add.
     */
    public void addReview(ReviewAssignment reviewAssignment) {
        reviews.add(reviewAssignment);
    }

    /**
     * Gets the list of reviews for the paper.
     * @return A list of review assignments.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Checks if all reviews for the paper are either exclusively Accept or exclusively Reject.
     * @return True if all reviews are Accept or Reject, otherwise false.
     */
    public boolean isAllReviewsPositive() {
        return reviews.stream().allMatch(review -> review.getGrade() == Grade.ACCEPT) ||
               reviews.stream().allMatch(review -> review.getGrade() == Grade.REJECT);
    }
}

/**
 * Represents a review assignment for a paper.
 */
class ReviewAssignment {
    private String feedback;
    private Grade grade = Grade.UNDECIDED; // Default is undecided

    public String getFeedback() {
        return feedback;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }
}

/**
 * Enumeration for the type of paper.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

/**
 * Enumeration for the grading system.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}