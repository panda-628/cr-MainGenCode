import java.util.*;
import java.text.DecimalFormat;

/**
 * Represents a user in the system.
 */
 class User {
    private String name;

    /**
     * Gets the name of the user.
     * @return The name of the user.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the user.
     * @param name The name of the user.
     */
    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a user role in the system.
 */
abstract class UserRole {
}

/**
 * Represents an author who can submit papers.
 */
 class Author extends UserRole {
    private List<Paper> papers = new ArrayList<>();

    /**
     * Submits a paper.
     * @param paper The paper to submit.
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
    }

    /**
     * Gets the list of papers submitted by the author.
     * @return The list of papers submitted by the author.
     */
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Counts the number of papers submitted by the author.
     * @return The number of papers submitted by the author.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of papers for the author.
     * @return The acceptance rate of papers for the author, rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        double acceptedCount = papers.stream()
                .filter(paper -> paper.getDecision() == Grade.ACCEPT)
                .count();
        DecimalFormat df = new DecimalFormat("#.00");
        return Double.parseDouble(df.format(acceptedCount / papers.size()));
    }

    /**
     * Finds authors with at least one positive review.
     * @return The list of authors with at least one positive review.
     */
    public List<Author> findAuthorsWithPositiveReviews() {
        List<Author> authorsWithPositiveReviews = new ArrayList<>();
        for (Paper paper : papers) {
            for (ReviewAssignment assignment : paper.getReviews()) {
                if (assignment.getGrade() == Grade.ACCEPT) {
                    authorsWithPositiveReviews.add(this);
                    break;
                }
            }
        }
        return authorsWithPositiveReviews;
    }
}

/**
 * Represents a reviewer who can assign and review papers.
 */
 class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    /**
     * Gets the list of review assignments.
     * @return The list of review assignments.
     */
    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculates the number of unsubmitted reviews for the reviewer.
     * @return The number of unsubmitted reviews for the reviewer.
     */
    public int calculateUnsubmittedReviews() {
        return (int) assignments.stream()
                .filter(assignment -> assignment.getGrade() == Grade.UNDECIDED)
                .count();
    }

    /**
     * Calculates the acceptance proportion of reviews for the reviewer.
     * @return The acceptance proportion of reviews for the reviewer, rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        long totalReviews = assignments.size();
        long acceptedReviews = assignments.stream()
                .filter(assignment -> assignment.getGrade() == Grade.ACCEPT)
                .count();
        DecimalFormat df = new DecimalFormat("#.00");
        return totalReviews == 0 ? 0 : Double.parseDouble(df.format(acceptedReviews / (double) totalReviews));
    }
}

/**
 * Represents a co-chair who can make final decisions for papers.
 */
 class CoChair extends UserRole {
    /**
     * Makes a final decision for a paper.
     * @param paper The paper to make a decision for.
     * @param decision The decision to make (Accept or Reject).
     * @return The result of the decision.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
        return 0; // Assuming the decision is successful
    }
}

/**
 * Represents a paper with a title, type, and a list of reviews.
 */
 class Paper {
    private String title;
    private PaperType type;
    private Grade decision = Grade.UNDECIDED;
    private List<ReviewAssignment> reviews = new ArrayList<>();

    /**
     * Adds a review to the paper.
     */
    public void addReview() {
        ReviewAssignment assignment = new ReviewAssignment();
        reviews.add(assignment);
    }

    /**
     * Gets the list of reviews for the paper.
     * @return The list of reviews for the paper.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Checks if all reviews for a paper are either exclusively Accept or exclusively Reject.
     * @return True if all reviews are either exclusively Accept or exclusively Reject, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        long acceptCount = reviews.stream()
                .filter(assignment -> assignment.getGrade() == Grade.ACCEPT)
                .count();
        long rejectCount = reviews.stream()
                .filter(assignment -> assignment.getGrade() == Grade.REJECT)
                .count();
        return acceptCount == reviews.size() || rejectCount == reviews.size();
    }

    /**
     * Gets the title of the paper.
     * @return The title of the paper.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the paper.
     * @param title The title of the paper.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the type of the paper.
     * @return The type of the paper.
     */
    public PaperType getType() {
        return type;
    }

    /**
     * Sets the type of the paper.
     * @param type The type of the paper.
     */
    public void setType(PaperType type) {
        this.type = type;
    }

    /**
     * Gets the decision for the paper.
     * @return The decision for the paper.
     */
    public Grade getDecision() {
        return decision;
    }

    /**
     * Sets the decision for the paper.
     * @param decision The decision for the paper.
     */
    public void setDecision(Grade decision) {
        this.decision = decision;
    }
}

/**
 * Represents a review assignment with feedback and a grade.
 */
 class ReviewAssignment {
    private String feedback;
    private Grade grade = Grade.UNDECIDED;

    /**
     * Gets the feedback for the review.
     * @return The feedback for the review.
     */
    public String getFeedback() {
        return feedback;
    }

    /**
     * Sets the feedback for the review.
     * @param feedback The feedback for the review.
     */
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    /**
     * Gets the grade for the review.
     * @return The grade for the review.
     */
    public Grade getGrade() {
        return grade;
    }

    /**
     * Sets the grade for the review.
     * @param grade The grade for the review.
     */
    public void setGrade(Grade grade) {
        this.grade = grade;
    }
}

/**
 * Represents the type of a paper.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

/**
 * Represents the grade for a review.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}