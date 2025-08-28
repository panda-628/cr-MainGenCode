/**
 * Represents a user who can be an author, reviewer, or co-chair.
 */
public abstract class User {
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
 * Represents a role that a user can have, such as author, reviewer, or co-chair.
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
     * Gets the list of papers submitted by this author.
     * @return The list of papers.
     */
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Counts the number of papers submitted by this author.
     * @return The number of papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of papers for this author.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int totalPapers = countSubmittedPapers();
        int acceptedPapers = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                acceptedPapers++;
            }
        }
        return Math.round((double) acceptedPapers / totalPapers * 100.0) / 100.0;
    }

    /**
     * Finds authors with positive reviews.
     * @return The list of authors.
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
 * Represents a reviewer who can assign and complete reviews.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    /**
     * Gets the list of review assignments for this reviewer.
     * @return The list of review assignments.
     */
    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculates the number of unsubmitted reviews for this reviewer.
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
     * Calculates the acceptance proportion of reviews for this reviewer.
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
        return Math.round((double) acceptedReviews / totalReviews * 100.0) / 100.0;
    }
}

/**
 * Represents a co-chair who can make final decisions on papers.
 */
class CoChair extends UserRole {
    /**
     * Makes a final decision on a paper.
     * @param paper The paper to make a decision on.
     * @param decision The decision to make (ACCEPT, REJECT).
     * @return The final decision.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
        return decision == Grade.ACCEPT ? 1 : 0;
    }
}

/**
 * Represents a paper that can be reviewed and submitted.
 */
class Paper {
    private String title;
    private PaperType type;
    private Grade decision = Grade.UNDECIDED;
    private List<ReviewAssignment> reviews = new ArrayList<>();

    /**
     * Adds a review assignment to this paper.
     */
    public void addReview() {
        reviews.add(new ReviewAssignment());
    }

    /**
     * Gets the list of review assignments for this paper.
     * @return The list of review assignments.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Calculates the acceptance rate of reviews for this paper.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int totalReviews = reviews.size();
        int acceptedReviews = 0;
        for (ReviewAssignment assignment : reviews) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                acceptedReviews++;
            }
        }
        return Math.round((double) acceptedReviews / totalReviews * 100.0) / 100.0;
    }

    /**
     * Checks if all reviews for this paper are either exclusively Accept or exclusively Reject.
     * @return True if all reviews are either exclusively Accept or exclusively Reject, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        boolean hasAccept = false;
        boolean hasReject = false;
        for (ReviewAssignment assignment : reviews) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                hasAccept = true;
            } else if (assignment.getGrade() == Grade.REJECT) {
                hasReject = true;
            }
        }
        return (!hasAccept || !hasReject);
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
     * Gets the decision made on this paper.
     * @return The decision made on this paper.
     */
    public Grade getDecision() {
        return decision;
    }

    /**
     * Sets the decision made on this paper.
     * @param decision The decision to make (ACCEPT, REJECT).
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
    private Grade grade = Grade.UNDECIDED;

    /**
     * Gets the feedback for this review assignment.
     * @return The feedback for this review assignment.
     */
    public String getFeedback() {
        return feedback;
    }

    /**
     * Sets the feedback for this review assignment.
     * @param feedback The feedback for this review assignment.
     */
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    /**
     * Gets the grade for this review assignment.
     * @return The grade for this review assignment.
     */
    public Grade getGrade() {
        return grade;
    }

    /**
     * Sets the grade for this review assignment.
     * @param grade The grade to set (ACCEPT, REJECT).
     */
    public void setGrade(Grade grade) {
        this.grade = grade;
    }
}

/**
 * Represents the type of a paper, either research or experience report.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

/**
 * Represents the grade of a review, either UNDECIDED, ACCEPT, or REJECT.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}