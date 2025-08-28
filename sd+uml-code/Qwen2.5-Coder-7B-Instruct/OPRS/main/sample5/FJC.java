import java.util.*;
import java.text.DecimalFormat;

/**
 * Represents a user.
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
 * Abstract class representing different user roles.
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
     * @return The number of submitted papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of papers submitted by the author.
     * @return The acceptance rate as a double.
     */
    public double calculateAcceptanceRate() {
        int submittedCount = papers.size();
        int acceptedCount = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        if (submittedCount == 0) {
            return 0.0;
        }
        return (double) acceptedCount / submittedCount;
    }

    /**
     * Finds authors with positive reviews.
     * @return A list of authors with positive reviews.
     */
    public List<Author> findAuthorsWithPositiveReviews() {
        List<Author> authorsWithPositiveReviews = new ArrayList<>();
        for (Paper paper : papers) {
            if (paper.isAllReviewsPositive()) {
                authorsWithPositiveReviews.add(this);
                break;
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
     * Calculates the number of unsubmitted reviews.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        return assignments.stream().filter(assignment -> assignment.getGrade() == Grade.UNDECIDED).count();
    }

    /**
     * Calculates the acceptance proportion of the reviewer.
     * @return The acceptance proportion as a double.
     */
    public double calculateAcceptanceProportion() {
        int totalReviews = assignments.size();
        int acceptedReviews = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                acceptedReviews++;
            }
        }
        if (totalReviews == 0) {
            return 0.0;
        }
        return (double) acceptedReviews / totalReviews;
    }
}

/**
 * Represents the chair who can make the final decision for papers.
 */
 class CoChair extends UserRole {
    /**
     * Makes the final decision for a paper.
     * @param paper The paper to be decided.
     * @param decision The decision to be made (ACCEPT or REJECT).
     * @return 1 if the decision is made successfully, 0 otherwise.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
        return 1;
    }
}

/**
 * Represents a paper.
 */
 class Paper {
    private String title;
    private PaperType type;
    private Grade decision;
    private List<ReviewAssignment> reviews = new ArrayList<>();

    /**
     * Adds a review assignment.
     * @param reviewAssignment The review assignment to be added.
     */
    public void addReview(ReviewAssignment reviewAssignment) {
        reviews.add(reviewAssignment);
    }

    /**
     * Gets the list of review assignments.
     * @return The list of review assignments.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Calculates the acceptance rate of the paper.
     * @return The acceptance rate as a double.
     */
    public double calculateAcceptanceRate() {
        int positiveReviews = (int) reviews.stream().filter(review -> review.getGrade() == Grade.ACCEPT).count();
        return (double) positiveReviews / reviews.size();
    }

    /**
     * Checks if all reviews for the paper are positive.
     * @return true if all reviews are positive, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() == Grade.REJECT) {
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
}

/**
 * Represents a review assignment.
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