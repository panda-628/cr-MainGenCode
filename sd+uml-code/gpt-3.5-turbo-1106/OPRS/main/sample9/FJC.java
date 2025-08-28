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
 * Abstract class representing a user role in the system.
 */
abstract class UserRole {
}

/**
 * Represents an author in the system who can submit papers.
 */
class Author extends UserRole {
    private List<Paper> papers = new ArrayList<>();

    /**
     * Submits a paper and adds it to the author's list of papers.
     * @param paper The paper to be submitted.
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
        paper.setAuthor(this); // Set the author of the paper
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
     * @return The count of submitted papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of papers for the author.
     * @return The acceptance rate as a double rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        if (papers.isEmpty()) return 0.0;

        int acceptedCount = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        return Math.round((double) acceptedCount / papers.size() * 100.0) / 100.0;
    }

    // Additional helper methods can be added as needed.
}

/**
 * Represents a reviewer in the system who can review papers.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    /**
     * Gets the review assignments for the reviewer.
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
        int count = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.UNDECIDED) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the acceptance proportion of the reviewer's historical grades.
     * @return The acceptance proportion as a double rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        if (assignments.isEmpty()) return 0.0;

        int acceptanceCount = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                acceptanceCount++;
            }
        }
        return Math.round((double) acceptanceCount / assignments.size() * 100.0) / 100.0;
    }

    // Additional helper methods can be added as needed.
}

/**
 * Represents a co-chair in the review system who can make final decisions on papers.
 */
class CoChair extends UserRole {
    /**
     * Makes a final decision on a paper.
     * @param paper The paper to be decided upon.
     * @param decision The decision to be made (Accept or Reject).
     * @return 1 if accepted, -1 if rejected, 0 if undecided.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
        return decision == Grade.ACCEPT ? 1 : (decision == Grade.REJECT ? -1 : 0);
    }
}

/**
 * Enum representing the type of paper.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

/**
 * Enum representing the grade of a review.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}

/**
 * Represents a paper in the review system.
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
     * Adds a review to the paper and establishes the relationship.
     * @param review The review assignment to be added.
     */
    public void addReview(ReviewAssignment review) {
        reviews.add(review);
        review.setPaper(this); // Set the paper in the review assignment
    }

    /**
     * Gets the list of reviews for the paper.
     * @return A list of reviews.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Checks if all reviews for the paper are exclusively Accept or Reject.
     * @return true if all reviews are Accept or Reject; false otherwise.
     */
    public boolean isAllReviewsPositive() {
        if (reviews.isEmpty()) return false;

        Grade firstGrade = reviews.get(0).getGrade();
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() != firstGrade) {
                return false;
            }
        }
        return firstGrade == Grade.ACCEPT || firstGrade == Grade.REJECT;
    }

    /**
     * Sets the author of the paper.
     * @param author The author to be set.
     */
    public void setAuthor(Author author) {
        this.author = author;
    }

    // Additional helper methods can be added as needed.
}

/**
 * Represents a review assignment for a paper.
 */
class ReviewAssignment {
    private String feedback;
    private Grade grade = Grade.UNDECIDED;
    private Paper paper;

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

    /**
     * Sets the paper associated with this review assignment.
     * @param paper The paper to be associated.
     */
    public void setPaper(Paper paper) {
        this.paper = paper;
    }
}