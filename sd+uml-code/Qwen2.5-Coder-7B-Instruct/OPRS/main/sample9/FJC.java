import java.util.*;

 class ReviewSystem {
    public static void main(String[] args) {
        // Example usage
    }
}

/**
 * Represents a user with a name.
 */
class User {
    private String name;

    /**
     * Gets the user's name.
     * @return The user's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the user's name.
     * @param name The new name for the user.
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
     * Calculates the acceptance rate of papers for the author.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int submittedPapers = papers.size();
        int acceptedPapers = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                acceptedPapers++;
            }
        }
        return (double) acceptedPapers / submittedPapers;
    }

    /**
     * Finds authors who have received positive reviews.
     * @return The list of authors with positive reviews.
     */
    public List<Author> findAuthorsWithPositiveReviews() {
        List<Author> authorsWithPositiveReviews = new ArrayList<>();
        Set<Author> authors = new HashSet<>();
        for (Paper paper : papers) {
            for (ReviewAssignment review : paper.getReviews()) {
                if (review.getGrade() == Grade.ACCEPT) {
                    authors.add(this);
                    break;
                }
            }
        }
        return new ArrayList<>(authors);
    }
}

/**
 * Represents a reviewer who can assign reviews.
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
        int unsubmittedReviews = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.UNDECIDED) {
                unsubmittedReviews++;
            }
        }
        return unsubmittedReviews;
    }

    /**
     * Calculates the acceptance proportion based on historical grades.
     * @return The acceptance proportion rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        int totalGrades = assignments.size();
        int acceptCount = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                acceptCount++;
            }
        }
        return (double) acceptCount / totalGrades;
    }
}

/**
 * Represents a co-chair who can make final decisions.
 */
class CoChair extends UserRole {
    /**
     * Makes a final decision for a paper.
     * @param paper The paper to decide.
     * @param decision The decision to make (ACCEPT or REJECT).
     * @return The result of the decision.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
        return 0; // Assuming 0 for success
    }
}

/**
 * Represents a paper with a title, type, and decision.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}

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
     * Calculates the acceptance rate of the paper.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int totalGrades = reviews.size();
        int acceptCount = 0;
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() == Grade.ACCEPT) {
                acceptCount++;
            }
        }
        return (double) acceptCount / totalGrades;
    }

    /**
     * Checks if all reviews for the paper are exclusively Accept or exclusively Reject.
     * @return True if all reviews are either exclusively Accept or exclusively Reject, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        boolean hasAccept = false;
        boolean hasReject = false;
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() == Grade.ACCEPT) {
                hasAccept = true;
            } else if (review.getGrade() == Grade.REJECT) {
                hasReject = true;
            }
            if (hasAccept && hasReject) {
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
     * @param title The new title for the paper.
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
     * @param type The new type for the paper.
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
     * @param decision The new decision for the paper.
     */
    public void setDecision(Grade decision) {
        this.decision = decision;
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
     * @param feedback The new feedback for the review.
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
     * @param grade The new grade for the review.
     */
    public void setGrade(Grade grade) {
        this.grade = grade;
    }
}