import java.util.*;
import java.text.DecimalFormat;

/**
 * Represents a generic user with a name.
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
 * Represents a role that a user can have.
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
     * @return The list of papers.
     */
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Counts the number of papers submitted by the author.
     * @return The number of papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of papers submitted by the author.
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
        return totalPapers == 0 ? 0 : (double) acceptedPapers / totalPapers;
    }

    /**
     * Finds authors with positive reviews.
     * @return A list of authors with positive reviews.
     */
    public List<Author> findAuthorsWithPositiveReviews() {
        List<Author> authorsWithPositiveReviews = new ArrayList<>();
        for (Paper paper : papers) {
            if (paper.isAllReviewsPositive()) {
                Author author = paper.getAuthor();
                if (!authorsWithPositiveReviews.contains(author)) {
                    authorsWithPositiveReviews.add(author);
                }
            }
        }
        return authorsWithPositiveReviews;
    }
}

/**
 * Represents a reviewer who can assign reviews to papers.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    /**
     * Gets the list of review assignments for the reviewer.
     * @return The list of review assignments.
     */
    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculates the number of unsubmitted reviews for the reviewer.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        int unsubmittedReviews = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.UNDECIDED) {
                unsubmittedReviews++;
            }
        }
        return unsubmittedReviews;
    }

    /**
     * Calculates the acceptance proportion of the reviewer.
     * @return The acceptance proportion rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        int totalReviews = assignments.size();
        int acceptedReviews = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                acceptedReviews++;
            }
        }
        return totalReviews == 0 ? 0 : (double) acceptedReviews / totalReviews;
    }
}

/**
 * Represents the co-chair who can make final decisions for papers.
 */
class CoChair extends UserRole {
    /**
     * Makes a final decision for a paper.
     * @param paper The paper to make a decision for.
     * @param decision The decision to make (ACCEPT or REJECT).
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

    /**
     * Adds a review to the paper.
     */
    public void addReview() {
        reviews.add(new ReviewAssignment());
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
        int totalReviews = reviews.size();
        int acceptedReviews = 0;
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() == Grade.ACCEPT) {
                acceptedReviews++;
            }
        }
        return totalReviews == 0 ? 0 : (double) acceptedReviews / totalReviews;
    }

    /**
     * Checks if all reviews for the paper are positive.
     * @return True if all reviews are positive, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() != Grade.ACCEPT) {
                return false;
            }
        }
        return true;
    }

    /**
     * Gets the title of the paper.
     * @return The title of the paper.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Gets the type of the paper.
     * @return The type of the paper.
     */
    public PaperType getType() {
        return type;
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

    /**
     * Represents the type of the paper.
     */
 enum PaperType {
        RESEARCH,
        EXPERIENCE
    }
}

/**
 * Represents a review assignment with feedback and grade.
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
 * Represents the grade of a review.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}