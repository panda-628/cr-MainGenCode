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
 * Abstract class representing a user role in the review system.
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
        paper.addAuthor(this);  // Maintain bidirectional relationship
    }

    /**
     * Returns the list of papers submitted by this author.
     * @return A list of submitted papers.
     */
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Counts the total number of papers submitted by this author.
     * @return The number of submitted papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of this author's papers.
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

    // Additional methods could be added here.
}

/**
 * Represents a reviewer who can review papers.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    /**
     * Returns the list of reviews assigned to this reviewer.
     * @return A list of review assignments.
     */
    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculates the number of unsubmitted reviews by this reviewer.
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

    // Additional methods could be added here.
}

/**
 * Represents a co-chair who can make final decisions on papers.
 */
class CoChair extends UserRole {
    /**
     * Makes a final decision on a paper.
     * @param paper The paper to decide upon.
     * @param decision The decision to be made (Accept or Reject).
     * @return 1 if the decision is accepted, 0 if rejected.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
        return decision == Grade.ACCEPT ? 1 : 0;
    }
}

/**
 * Represents a paper which can be reviewed.
 */
class Paper {
    private String title;
    private PaperType type;
    private Grade decision = Grade.UNDECIDED;
    private List<ReviewAssignment> reviews = new ArrayList<>();
    private List<Author> authors = new ArrayList<>();

    /**
     * Adds a review to this paper.
     * @param review The review to be added.
     */
    public void addReview(ReviewAssignment review) {
        reviews.add(review);
        review.setPaper(this); // Maintain bidirectional relationship
    }

    /**
     * Returns the list of reviews for this paper.
     * @return A list of review assignments.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Checks if all reviews for this paper are either ACCEPT or REJECT.
     * @return True if all reviews are either ACCEPT or REJECT, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        if (reviews.isEmpty()) return false;
        Grade firstGrade = reviews.get(0).getGrade();
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() != firstGrade) {
                return false;
            }
        }
        return true;
    }

    /**
     * Returns the title of the paper.
     * @return The title of the paper.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the type of the paper.
     * @return The type of the paper.
     */
    public PaperType getType() {
        return type;
    }

    /**
     * Returns the current decision on the paper.
     * @return The decision made on the paper.
     */
    public Grade getDecision() {
        return decision;
    }

    /**
     * Sets the decision for the paper.
     * @param decision The decision to be set.
     */
    public void setDecision(Grade decision) {
        this.decision = decision;
    }

    /**
     * Adds an author to this paper.
     * @param author The author to be added.
     */
    public void addAuthor(Author author) {
        authors.add(author);
    }
}

/**
 * Represents a review assignment for a paper.
 */
class ReviewAssignment {
    private String feedback;
    private Grade grade = Grade.UNDECIDED;
    private Paper paper;

    /**
     * Returns the feedback for this review.
     * @return The feedback string.
     */
    public String getFeedback() {
        return feedback;
    }

    /**
     * Sets the feedback for this review.
     * @param feedback The feedback to be set.
     */
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    /**
     * Returns the grade for this review.
     * @return The grade assigned to the review.
     */
    public Grade getGrade() {
        return grade;
    }

    /**
     * Sets the grade for this review.
     * @param grade The grade to be set.
     */
    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    /**
     * Sets the paper for which this review is assigned.
     * @param paper The paper to be set.
     */
    public void setPaper(Paper paper) {
        this.paper = paper;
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
 * Enumeration for review grades.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}