import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the review system with a name.
 */
class User {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Abstract class representing a user role in the system.
 */
abstract class UserRole {
}

/**
 * Represents an author who can submit papers for review.
 */
class Author extends UserRole {
    private List<Paper> papers = new ArrayList<>();

    /**
     * Submits a paper to the author's list of papers.
     * @param paper The paper to be submitted.
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
    }

    /**
     * Retrieves the list of papers submitted by the author.
     * @return List of submitted papers.
     */
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Counts the total number of papers submitted by the author.
     * @return The count of submitted papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of papers submitted by the author.
     * @return The acceptance rate as a double rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int acceptedCount = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        return papers.size() > 0 ? Math.round((double) acceptedCount / papers.size() * 100.0) / 100.0 : 0.0;
    }

    // Additional helper methods like findAuthorsWithPositiveReviews can be added here.
}

/**
 * Represents a reviewer who can review papers.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    /**
     * Retrieves the list of review assignments for the reviewer.
     * @return List of review assignments.
     */
    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculates the number of unsubmitted reviews for the reviewer.
     * @return Number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        int unsubmittedCount = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.UNDECIDED) {
                unsubmittedCount++;
            }
        }
        return unsubmittedCount;
    }

    /**
     * Calculates the acceptance proportion of the reviewer's grades.
     * @return The acceptance proportion as a double rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        int acceptedCount = 0;
        int totalCount = assignments.size();
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        return totalCount > 0 ? Math.round((double) acceptedCount / totalCount * 100.0) / 100.0 : 0.0;
    }
}

/**
 * Represents a co-chair who can make final decisions on papers.
 */
class CoChair extends UserRole {
    /**
     * Makes the final decision on a paper.
     * @param paper The paper for which the decision is made.
     * @param decision The decision to be made (Accept or Reject).
     * @return 0 if successful, -1 if the decision is invalid.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        if (decision != Grade.ACCEPT && decision != Grade.REJECT) {
            return -1; // Invalid decision
        }
        paper.setDecision(decision);
        return 0; // Success
    }
}

/**
 * Represents a paper that can be reviewed.
 */
class Paper {
    private String title;
    private PaperType type;
    private Grade decision = Grade.UNDECIDED;
    private List<ReviewAssignment> reviews = new ArrayList<>();

    /**
     * Adds a review to the paper.
     * @param review The review to be added.
     */
    public void addReview(ReviewAssignment review) {
        reviews.add(review);
    }

    /**
     * Retrieves the list of reviews for the paper.
     * @return List of reviews.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Checks if all reviews for the paper are either exclusively Accept or exclusively Reject.
     * @return True if all reviews are Accept or all are Reject, otherwise false.
     */
    public boolean isAllReviewsPositive() {
        if (reviews.isEmpty()) return false;
        boolean allAccept = reviews.stream().allMatch(r -> r.getGrade() == Grade.ACCEPT);
        boolean allReject = reviews.stream().allMatch(r -> r.getGrade() == Grade.REJECT);
        return allAccept || allReject;
    }

    /**
     * Calculates the acceptance rate of the reviews for the paper.
     * @return The acceptance rate as a double rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int acceptedCount = 0;
        int totalCount = reviews.size();
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        return totalCount > 0 ? Math.round((double) acceptedCount / totalCount * 100.0) / 100.0 : 0.0;
    }

    // Getters for title, type, and decision
    public String getTitle() {
        return title;
    }

    public PaperType getType() {
        return type;
    }

    public Grade getDecision() {
        return decision;
    }

    // Setter for decision
    public void setDecision(Grade decision) {
        this.decision = decision;
    }
}

/**
 * Represents an assignment for reviewing a paper.
 */
class ReviewAssignment {
    private String feedback;
    private Grade grade = Grade.UNDECIDED;

    /**
     * Retrieves the feedback for the review assignment.
     * @return The feedback string.
     */
    public String getFeedback() {
        return feedback;
    }

    /**
     * Retrieves the grade of the review assignment.
     * @return The grade.
     */
    public Grade getGrade() {
        return grade;
    }

    /**
     * Sets the feedback for the review assignment.
     * @param feedback The feedback to set.
     */
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    /**
     * Sets the grade for the review assignment.
     * @param grade The grade to set.
     */
    public void setGrade(Grade grade) {
        this.grade = grade;
    }
}

/**
 * Enum representing the types of papers that can be submitted.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

/**
 * Enum representing the grading status for reviews.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}