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
 * Abstract class representing a user role.
 */
abstract class UserRole {
}

/**
 * Represents an author in the system.
 */
class Author extends UserRole {
    private List<Paper> papers = new ArrayList<>();

    /**
     * Submits a paper to the author's list of papers.
     * @param paper The paper to be submitted.
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
        paper.setAuthor(this); // Set back-reference to the author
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
}

/**
 * Represents a reviewer in the system.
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
     * Calculates the acceptance proportion of the reviewer's historical grades.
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
 * Represents a co-chair in the system.
 */
class CoChair extends UserRole {
   
    /**
     * Makes a final decision on a paper based on the reviews.
     * @param paper The paper to be decided upon.
     * @param decision The final decision (Accept or Reject).
     * @return 1 for Accept, -1 for Reject, 0 for undecided.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
        return decision == Grade.ACCEPT ? 1 : (decision == Grade.REJECT ? -1 : 0);
    }
}

/**
 * Represents a paper in the system.
 */
class Paper {
    private String title;
    private PaperType type;
    private Grade decision = Grade.UNDECIDED;
    private List<ReviewAssignment> reviews = new ArrayList<>();
    private Author author;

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
     * Adds a review assignment to the paper.
     * @param reviewAssignment The review assignment to be added.
     */
    public void addReview(ReviewAssignment reviewAssignment) {
        reviews.add(reviewAssignment);
    }

    /**
     * Retrieves the list of reviews for the paper.
     * @return List of reviews.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Calculates if all reviews for this paper are either Accept or Reject.
     * @return True if all reviews are Accept or all are Reject, otherwise false.
     */
    public boolean isAllReviewsPositive() {
        if (reviews.isEmpty()) {
            return false;
        }

        boolean allAccepted = true;
        boolean allRejected = true;

        for (ReviewAssignment review : reviews) {
            if (review.getGrade() == Grade.ACCEPT) {
                allRejected = false;
            } else if (review.getGrade() == Grade.REJECT) {
                allAccepted = false;
            }
        }
        return allAccepted || allRejected;
    }

    /**
     * Sets the author of the paper.
     * @param author The author to be set.
     */
    public void setAuthor(Author author) {
        this.author = author;
    }
}

/**
 * Represents a review assignment in the system.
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
 * Enumeration for paper types.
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