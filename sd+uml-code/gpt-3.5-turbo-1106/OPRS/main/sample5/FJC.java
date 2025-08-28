import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the system, identified by a name.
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
 * Represents a generic role for a user in the system.
 */
abstract class UserRole {
}

/**
 * Represents an author who can submit papers.
 */
class Author extends UserRole {
    private List<Paper> papers;

    public Author() {
        this.papers = new ArrayList<>();
    }

    /**
     * Submit a paper to the author's list of papers.
     * @param paper The paper to submit.
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
        paper.setAuthor(this); // Set back-reference
    }

    /**
     * Get the list of papers submitted by the author.
     * @return A list of papers submitted by the author.
     */
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Count the total number of papers submitted by the author.
     * @return The count of submitted papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculate the acceptance rate of the papers submitted by the author.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int totalPapers = papers.size();
        int acceptedPapers = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                acceptedPapers++;
            }
        }
        return totalPapers == 0 ? 0.0 : Math.round((double) acceptedPapers / totalPapers * 100.0) / 100.0;
    }
}

/**
 * Represents a reviewer who can review papers.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments;

    public Reviewer() {
        this.assignments = new ArrayList<>();
    }

    /**
     * Get the list of review assignments for the reviewer.
     * @return A list of review assignments.
     */
    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculate the number of unsubmitted reviews for this reviewer.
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
     * Calculate the acceptance proportion based on historical grades.
     * @return The average score between 0.0 and 1.0 rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        int totalReviews = assignments.size();
        int acceptedCount = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        return totalReviews == 0 ? 0.0 : Math.round((double) acceptedCount / totalReviews * 100.0) / 100.0;
    }
}

/**
 * Represents a co-chair who can make final decisions on papers.
 */
class CoChair extends UserRole {

    /**
     * Make a final decision on a paper.
     * @param paper The paper to make a decision on.
     * @param decision The decision to make.
     * @return 1 if the decision is accepted, -1 if rejected, 0 if undecided.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
        return decision == Grade.ACCEPT ? 1 : (decision == Grade.REJECT ? -1 : 0);
    }
}

/**
 * Represents a paper that can be reviewed.
 */
class Paper {
    private String title;
    private PaperType type;
    private Grade decision;
    private List<ReviewAssignment> reviews;
    private Author author;

    public Paper(String title, PaperType type) {
        this.title = title;
        this.type = type;
        this.decision = Grade.UNDECIDED;
        this.reviews = new ArrayList<>();
    }

    /**
     * Add a review to the paper.
     * @param review The review to add.
     */
    public void addReview(ReviewAssignment review) {
        reviews.add(review);
        review.setPaper(this); // Set back-reference
    }

    /**
     * Get the list of reviews associated with the paper.
     * @return A list of reviews.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Check if all reviews for the paper are either exclusively accept or exclusively reject.
     * @return true if all reviews are of the same grade, false otherwise.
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
     * Get the title of the paper.
     * @return The title of the paper.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Get the type of the paper.
     * @return The type of the paper.
     */
    public PaperType getType() {
        return type;
    }

    /**
     * Get the decision made on the paper.
     * @return The decision for the paper.
     */
    public Grade getDecision() {
        return decision;
    }

    /**
     * Set the author of the paper.
     * @param author The author to set.
     */
    public void setAuthor(Author author) {
        this.author = author;
    }

    /**
     * Set the decision for the paper.
     * @param decision The decision to set.
     */
    public void setDecision(Grade decision) {
        this.decision = decision;
    }
}

/**
 * Represents a review assignment for a paper.
 */
class ReviewAssignment {
    private String feedback;
    private Grade grade;
    private Paper paper;

    public ReviewAssignment(String feedback, Grade grade) {
        this.feedback = feedback;
        this.grade = grade;
    }

    /**
     * Get the feedback for the review assignment.
     * @return The feedback text.
     */
    public String getFeedback() {
        return feedback;
    }

    /**
     * Get the grade for the review assignment.
     * @return The grade assigned to the review.
     */
    public Grade getGrade() {
        return grade;
    }

    /**
     * Set the feedback for the review assignment.
     * @param feedback The feedback to set.
     */
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    /**
     * Set the grade for the review assignment.
     * @param grade The grade to set.
     */
    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    /**
     * Set the paper associated with this review assignment.
     * @param paper The paper to associate.
     */
    public void setPaper(Paper paper) {
        this.paper = paper;
    }
}

/**
 * Enum representing the types of papers.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

/**
 * Enum representing the grading system.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}