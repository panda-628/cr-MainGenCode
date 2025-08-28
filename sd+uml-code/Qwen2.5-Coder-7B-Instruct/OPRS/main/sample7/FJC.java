import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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
 * Represents an author in the system.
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
     * Gets the list of papers.
     * @return The list of papers.
     */
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Counts the number of submitted papers.
     * @return The number of submitted papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of papers.
     * @return The acceptance rate of papers rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        long acceptedPapers = papers.stream()
                .filter(paper -> paper.getDecision() == Grade.ACCEPT)
                .count();
        return Math.round((double) acceptedPapers / papers.size() * 100.0) / 100.0;
    }

    /**
     * Finds authors with positive reviews.
     * @return The list of authors with positive reviews.
     */
    public List<Author> findAuthorsWithPositiveReviews() {
        return papers.stream()
                .filter(paper -> paper.getDecision() == Grade.ACCEPT)
                .map(Paper::getAuthor)
                .distinct()
                .collect(Collectors.toList());
    }
}

/**
 * Represents a reviewer in the system.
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
     * Calculates the number of unsubmitted reviews.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        return assignments.stream()
                .filter(assignment -> assignment.getGrade() == Grade.UNDECIDED)
                .mapToInt(assignment -> 1)
                .sum();
    }

    /**
     * Calculates the acceptance proportion.
     * @return The acceptance proportion rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        long totalReviews = assignments.size();
        if (totalReviews == 0) return 0.0;
        long acceptedReviews = assignments.stream()
                .filter(assignment -> assignment.getGrade() == Grade.ACCEPT)
                .mapToInt(assignment -> 1)
                .sum();
        return Math.round((double) acceptedReviews / totalReviews * 100.0) / 100.0;
    }
}

/**
 * Represents a co-chair in the system.
 */
class CoChair extends UserRole {
    /**
     * Makes a final decision for a paper.
     * @param paper The paper for which to make the decision.
     * @param decision The final decision (Accept or Reject).
     * @return 1 if the decision is made successfully, 0 otherwise.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
        return 1;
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

    /**
     * Adds a review to the paper.
     */
    public void addReview() {
        reviews.add(new ReviewAssignment());
    }

    /**
     * Gets the list of reviews.
     * @return The list of reviews.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Calculates the acceptance rate of reviews.
     * @return The acceptance rate of reviews rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        long acceptedReviews = reviews.stream()
                .filter(review -> review.getGrade() == Grade.ACCEPT)
                .count();
        return Math.round((double) acceptedReviews / reviews.size() * 100.0) / 100.0;
    }

    /**
     * Checks if all reviews are positive.
     * @return true if all reviews are positive, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        return reviews.stream()
                .allMatch(review -> review.getGrade() == Grade.ACCEPT);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public PaperType getType() {
        return type;
    }

    public void setType(PaperType type) {
        this.type = type;
    }

    public Grade getDecision() {
        return decision;
    }

    public void setDecision(Grade decision) {
        this.decision = decision;
    }

    public Author getAuthor() {
        return reviews.get(0).getPaper().getAuthor();
    }
}

/**
 * Represents a review assignment in the system.
 */
class ReviewAssignment {
    private String feedback;
    private Grade grade = Grade.UNDECIDED;

    /**
     * Gets the feedback.
     * @return The feedback.
     */
    public String getFeedback() {
        return feedback;
    }

    /**
     * Sets the feedback.
     * @param feedback The feedback.
     */
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    /**
     * Gets the grade.
     * @return The grade.
     */
    public Grade getGrade() {
        return grade;
    }

    /**
     * Sets the grade.
     * @param grade The grade.
     */
    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    public Paper getPaper() {
        return null; // This should be properly linked to the paper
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
 * Represents the grade of a review.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}