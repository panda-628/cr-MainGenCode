import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a user with a name.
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
 * Represents a role that can be played by a user.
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
     * @param paper The paper to be submitted.
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
    }

    /**
     * Gets the list of papers submitted by the author.
     * @return The list of papers.
     */
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Counts the number of papers submitted by the author.
     * @return The number of papers submitted.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of papers for the author.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        long totalPapers = papers.size();
        long acceptedPapers = papers.stream()
                .filter(paper -> paper.getDecision() == Grade.ACCEPT)
                .count();
        return totalPapers == 0 ? 0.0 : Math.round((double) acceptedPapers / totalPapers * 100.0) / 100.0;
    }

    /**
     * Finds authors with positive reviews.
     * @return The list of authors with positive reviews.
     */
    public List<Author> findAuthorsWithPositiveReviews() {
        return papers.stream()
                .filter(paper -> paper.isAllReviewsPositive())
                .map(Paper::getAuthor)
                .collect(Collectors.toList());
    }
}

/**
 * Represents a reviewer who can assign reviews to papers.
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
        return (int) assignments.stream()
                .filter(assignment -> assignment.getGrade() == Grade.UNDECIDED)
                .count();
    }

    /**
     * Calculates the acceptance proportion of reviews.
     * @return The acceptance proportion.
     */
    public double calculateAcceptanceProportion() {
        long totalReviews = assignments.size();
        long acceptedReviews = assignments.stream()
                .filter(assignment -> assignment.getGrade() == Grade.ACCEPT)
                .count();
        return totalReviews == 0 ? 0.0 : (double) acceptedReviews / totalReviews;
    }
}

/**
 * Represents a co-chair who can make final decisions for papers.
 */
class CoChair extends UserRole {
    /**
     * Makes the final decision for a paper.
     * @param paper The paper to make a decision for.
     * @param decision The final decision (ACCEPT or REJECT).
     * @return The final decision.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
        return decision == Grade.ACCEPT ? 1 : 0;
    }
}

/**
 * Represents a paper with a title, type, decision, and reviews.
 */
class Paper {
    private String title;
    private PaperType type;
    private Grade decision = Grade.UNDECIDED;
    private List<ReviewAssignment> reviews = new ArrayList<>();
    private Author author;

    /**
     * Adds a review to the paper.
     * @param reviewer The reviewer of the paper.
     * @param feedback The feedback of the review.
     * @param grade The grade of the review.
     */
    public void addReview(Reviewer reviewer, String feedback, Grade grade) {
        ReviewAssignment assignment = new ReviewAssignment();
        assignment.setFeedback(feedback);
        assignment.setGrade(grade);
        reviews.add(assignment);
    }

    /**
     * Gets the list of reviews for the paper.
     * @return The list of reviews.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Calculates the acceptance rate of the paper.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        long totalReviews = reviews.size();
        long acceptedReviews = reviews.stream()
                .filter(assignment -> assignment.getGrade() == Grade.ACCEPT)
                .count();
        return totalReviews == 0 ? 0.0 : Math.round((double) acceptedReviews / totalReviews * 100.0) / 100.0;
    }

    /**
     * Checks if all reviews for the paper are positive.
     * @return True if all reviews are positive, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        return reviews.stream()
                .allMatch(assignment -> assignment.getGrade() == Grade.ACCEPT);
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
     * Gets the decision of the paper.
     * @return The decision of the paper.
     */
    public Grade getDecision() {
        return decision;
    }

    /**
     * Sets the decision of the paper.
     * @param decision The decision of the paper.
     */
    public void setDecision(Grade decision) {
        this.decision = decision;
    }

    /**
     * Gets the author of the paper.
     * @return The author of the paper.
     */
    public Author getAuthor() {
        return author;
    }

    /**
     * Sets the author of the paper.
     * @param author The author of the paper.
     */
    public void setAuthor(Author author) {
        this.author = author;
    }
}

/**
 * Represents a review assignment with feedback and grade.
 */
class ReviewAssignment {
    private String feedback;
    private Grade grade = Grade.UNDECIDED;

    /**
     * Gets the feedback of the review.
     * @return The feedback of the review.
     */
    public String getFeedback() {
        return feedback;
    }

    /**
     * Sets the feedback of the review.
     * @param feedback The feedback of the review.
     */
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    /**
     * Gets the grade of the review.
     * @return The grade of the review.
     */
    public Grade getGrade() {
        return grade;
    }

    /**
     * Sets the grade of the review.
     * @param grade The grade of the review.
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
 * Represents the grade of a review.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}