import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the system.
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
 * Abstract role class for users in the system.
 */
abstract class UserRole {
}

/**
 * Represents an author who can submit papers.
 */
class Author extends UserRole {
    private List<Paper> papers = new ArrayList<>();

    /**
     * Submits a paper by adding it to the author's list of papers.
     * @param paper The paper to be submitted.
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
    }

    /**
     * Returns the list of papers submitted by this author.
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
     * Calculates the acceptance rate of the papers submitted by the author.
     * @return Acceptance rate as a double.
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

    // Further methods could be added here as needed
}

/**
 * Represents a reviewer who can review papers.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    /**
     * Returns the list of review assignments for this reviewer.
     * @return List of review assignments.
     */
    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculates the number of unsubmitted reviews.
     * @return The number of unsubmitted reviews.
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
     * Calculates the acceptance proportion of the reviews.
     * @return Acceptance proportion as a double.
     */
    public double calculateAcceptanceProportion() {
        int acceptedCount = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        return assignments.isEmpty() ? 0.0 : Math.round((double) acceptedCount / assignments.size() * 100.0) / 100.0;
    }
}

/**
 * Represents a co-chair who can make final decisions on papers.
 */
class CoChair extends UserRole {
    /**
     * Makes a final decision on a paper.
     * @param paper The paper on which the decision is made.
     * @param decision The decision to be made (Accept/Reject).
     * @return The status code of the decision making process (0 for success).
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
        return 0; // Success indicator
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

    public Paper(String title, PaperType type) {
        this.title = title;
        this.type = type;
    }

    /**
     * Adds a review to the paper.
     * @param review The review to be added.
     */
    public void addReview(ReviewAssignment review) {
        reviews.add(review);
    }

    /**
     * Returns the list of reviews for this paper.
     * @return List of reviews.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Calculates the acceptance rate based on reviews.
     * @return Acceptance rate as a double.
     */
    public double calculateAcceptanceRate() {
        int acceptedCount = 0;
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        return reviews.isEmpty() ? 0.0 : Math.round((double) acceptedCount / reviews.size() * 100.0) / 100.0;
    }

    /**
     * Checks if all reviews are positive (Accept).
     * @return True if all reviews are Accept, otherwise false.
     */
    public boolean isAllReviewsPositive() {
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() == Grade.REJECT) {
                return false;
            }
        }
        return true;
    }

    public String getTitle() {
        return title;
    }

    public PaperType getType() {
        return type;
    }

    public Grade getDecision() {
        return decision;
    }

    public void setDecision(Grade decision) {
        this.decision = decision;
    }
}

/**
 * Represents a review assignment for a paper.
 */
class ReviewAssignment {
    private String feedback;
    private Grade grade = Grade.UNDECIDED;

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }
}

/**
 * Represents the type of paper.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

/**
 * Represents the possible grades for reviews.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}