import java.util.ArrayList;
import java.util.List;

/**
 * Represents a User in the system.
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
 * Represents an Author who can submit papers.
 */
class Author extends UserRole {
    private List<Paper> papers;

    public Author() {
        this.papers = new ArrayList<>();
    }

    /**
     * Submit a paper to the author's list of papers.
     * @param paper The paper to be submitted.
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
    }

    /**
     * Get all papers submitted by this author.
     * @return A list of submitted papers.
     */
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Count the number of papers submitted by this author.
     * @return The number of submitted papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculate the acceptance rate of papers for this author.
     * @return The acceptance rate as a double, rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int totalSubmitted = countSubmittedPapers();
        if (totalSubmitted == 0) {
            return 0.0;
        }
        int acceptedCount = (int) papers.stream().filter(p -> p.getDecision() == Grade.ACCEPT).count();
        return Math.round((double) acceptedCount / totalSubmitted * 100.0) / 100.0;
    }
}

/**
 * Represents a Reviewer who evaluates papers.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments;

    public Reviewer() {
        this.assignments = new ArrayList<>();
    }

    /**
     * Get review assignments for this reviewer.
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
        return (int) assignments.stream().filter(a -> a.getGrade() == Grade.UNDECIDED).count();
    }

    /**
     * Calculate the acceptance proportion of the reviewer's historical grades.
     * @return The average score as a double, rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        int totalReviews = assignments.size();
        if (totalReviews == 0) {
            return 0.0;
        }
        int acceptedCount = (int) assignments.stream().filter(a -> a.getGrade() == Grade.ACCEPT).count();
        return Math.round((double) acceptedCount / totalReviews * 100.0) / 100.0;
    }
}

/**
 * Represents a Co-Chair who makes final decisions on papers.
 */
class CoChair extends UserRole {
    /**
     * Make a final decision on a paper.
     * @param paper The paper to make a decision on.
     * @param decision The decision to be made (ACCEPT or REJECT).
     * @return The result of the decision-making process.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        if (paper.isAllReviewsPositive()) {
            paper.setDecision(decision);
            return 1; // Decision made successfully
        }
        return 0; // Decision could not be made
    }
}

/**
 * Enum representing the type of a paper.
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
 * Represents a Paper that authors submit for review.
 */
class Paper {
    private String title;
    private PaperType type;
    private Grade decision;
    private List<ReviewAssignment> reviews;

    public Paper(String title, PaperType type) {
        this.title = title;
        this.type = type;
        this.decision = Grade.UNDECIDED;
        this.reviews = new ArrayList<>();
    }

    /**
     * Add a review to this paper.
     * @param review The review to be added.
     */
    public void addReview(ReviewAssignment review) {
        reviews.add(review);
    }

    /**
     * Get all reviews assigned to this paper.
     * @return A list of reviews.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Check if all reviews for this paper are positive (either all ACCEPT or all REJECT).
     * @return True if all reviews are positive, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        if (reviews.isEmpty()) return false;

        Grade firstReviewGrade = reviews.get(0).getGrade();
        return reviews.stream().allMatch(r -> r.getGrade() == firstReviewGrade);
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
    private Grade grade;

    public ReviewAssignment() {
        this.feedback = "";
        this.grade = Grade.UNDECIDED;
    }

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