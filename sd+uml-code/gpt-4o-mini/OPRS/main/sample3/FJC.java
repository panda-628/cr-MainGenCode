import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the system with a name.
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
 * Abstract class representing a user role in the review system.
 */
abstract class UserRole {
}

/**
 * Represents an author who can submit papers for review.
 */
class Author extends UserRole {
    private List<Paper> papers = new ArrayList<>();

    /**
     * Submit a new paper.
     * @param paper The paper to be submitted.
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
    }

    /**
     * Get all papers submitted by the author.
     * @return A list of submitted papers.
     */
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Count the total number of papers submitted by the author.
     * @return The number of submitted papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculate the acceptance rate of the author's papers.
     * @return The acceptance rate as a double.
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

    /**
     * Find authors with positive reviews.
     * @return A list of authors with positive reviews.
     */
    public List<Author> findAuthorsWithPositiveReviews() {
        // Logic to find authors with positive reviews can be implemented here.
        return new ArrayList<>(); // Placeholder for demonstration.
    }
}

/**
 * Represents a reviewer who can review papers.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    /**
     * Get all review assignments for the reviewer.
     * @return A list of review assignments.
     */
    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculate the number of unsubmitted reviews for the reviewer.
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
     * Calculate the acceptance proportion of reviews given by the reviewer.
     * @return The acceptance proportion as a double.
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
     * Make a final decision on the paper based on the reviews.
     * @param paper The paper to decide on.
     * @param decision The decision to be made (Accept or Reject).
     * @return 0 for successful decision, -1 for invalid decision.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        if (paper.isAllReviewsPositive()) {
            paper.decision = decision;
            return 0; // Decision made successfully.
        }
        return -1; // Invalid decision.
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
     * Add a review to the paper.
     * @param review The review to be added.
     */
    public void addReview(ReviewAssignment review) {
        reviews.add(review);
    }

    /**
     * Get all reviews for the paper.
     * @return A list of review assignments.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Check if all reviews for the paper are positive.
     * @return True if all reviews are Accept, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() == Grade.REJECT) {
                return false;
            }
        }
        return true;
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
 * Enumeration for the type of papers.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

/**
 * Enumeration for the grades of reviews and decisions.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}