import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the review system.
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
 * Represents an author who can submit papers.
 */
class Author extends UserRole {
    private List<Paper> papers = new ArrayList<>();

    /**
     * Submits a paper to the system.
     * @param paper The paper to be submitted.
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
        paper.setAuthor(this);
    }

    /**
     * Retrieves the list of submitted papers.
     * @return A list of papers submitted by the author.
     */
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Counts the total number of papers submitted by the author.
     * @return The total count of submitted papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of papers for the author.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int acceptedCount = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        return papers.isEmpty() ? 0.0 : Math.round((double) acceptedCount / papers.size() * 100.0) / 100.0;
    }

    // Additional method to find authors with positive reviews can be added.
}

/**
 * Represents a reviewer who can review papers.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    /**
     * Retrieves the list of review assignments for the reviewer.
     * @return A list of review assignments.
     */
    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculates the number of unsubmitted reviews for the reviewer.
     * @return The count of unsubmitted reviews.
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
     * Calculates the acceptance proportion of reviews submitted by the reviewer.
     * @return The acceptance proportion rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        int acceptedCount = 0;
        int totalCount = assignments.size();
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        return totalCount == 0 ? 0.0 : Math.round((double) acceptedCount / totalCount * 100.0) / 100.0;
    }
}

/**
 * Represents a co-chair who can make final decisions on papers.
 */
class CoChair extends UserRole {
    /**
     * Makes the final decision on a paper.
     * @param paper The paper to make a decision on.
     * @param decision The decision to be made on the paper.
     * @return Integer representing the decision outcome.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        if (paper.isAllReviewsPositive() || paper.isAllReviewsNegative()) {
            paper.setDecision(decision);
            return 1; // Decision made
        }
        return 0; // Decision not made due to mixed reviews
    }
}

/**
 * Represents a paper to be reviewed.
 */
class Paper {
    private String title;
    private PaperType type;
    private Grade decision;
    private List<ReviewAssignment> reviews = new ArrayList<>();
    private Author author; // Association to Author

    public String getTitle() {
        return title;
    }
    
    public PaperType getType() {
        return type;
    }
    
    public Grade getDecision() {
        return decision;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    /**
     * Adds a review assignment to the paper.
     * @param reviewAssignment The review assignment to add.
     */
    public void addReview(ReviewAssignment reviewAssignment) {
        reviews.add(reviewAssignment);
        reviewAssignment.setPaper(this); // Back-reference
    }

    /**
     * Retrieves the list of reviews for the paper.
     * @return A list of ReviewAssignments associated with the paper.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Checks if all reviews are positive (Accepted).
     * @return True if all reviews are positive, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        return reviews.stream().allMatch(review -> review.getGrade() == Grade.ACCEPT);
    }

    /**
     * Checks if all reviews are negative (Rejected).
     * @return True if all reviews are negative, false otherwise.
     */
    public boolean isAllReviewsNegative() {
        return reviews.stream().allMatch(review -> review.getGrade() == Grade.REJECT);
    }
}

/**
 * Represents a review assignment for a paper.
 */
class ReviewAssignment {
    private String feedback;
    private Grade grade;
    private Paper paper; // Back-reference to Paper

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

    public void setPaper(Paper paper) {
        this.paper = paper;
    }
}

/**
 * Enumeration for different types of papers.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

/**
 * Enumeration for grades given in reviews.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}