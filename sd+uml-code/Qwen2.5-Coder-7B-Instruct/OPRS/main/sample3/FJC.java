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
 * Represents a role in the system.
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
        int totalPapers = papers.size();
        int acceptedPapers = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                acceptedPapers++;
            }
        }
        return totalPapers > 0 ? Math.round((double) acceptedPapers / totalPapers * 100.0) / 100.0 : 0.0;
    }

    /**
     * Finds authors with positive reviews.
     * @return The list of authors with positive reviews.
     */
    public List<Author> findAuthorsWithPositiveReviews() {
        // This method can be implemented based on the requirements
        return new ArrayList<>();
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
        int unsubmittedReviews = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.UNDECIDED) {
                unsubmittedReviews++;
            }
        }
        return unsubmittedReviews;
    }

    /**
     * Calculates the acceptance proportion.
     * @return The acceptance proportion rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        int totalReviews = assignments.size();
        int acceptReviews = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                acceptReviews++;
            }
        }
        return totalReviews > 0 ? Math.round((double) acceptReviews / totalReviews * 100.0) / 100.0 : 0.0;
    }
}

/**
 * Represents a co-chair in the system.
 */
 class CoChair extends UserRole {
    /**
     * Makes a final decision for a paper.
     * @param paper The paper to decide.
     * @param decision The decision (ACCEPT or REJECT).
     * @return The result of the decision.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        // This method can be implemented based on the requirements
        return 0;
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
     * Adds a review assignment.
     * @param assignment The review assignment to add.
     */
    public void addReview(ReviewAssignment assignment) {
        reviews.add(assignment);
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
        return totalReviews > 0 ? Math.round((double) acceptedReviews / totalReviews * 100.0) / 100.0 : 0.0;
    }

    /**
     * Checks if all reviews are positive.
     * @return True if all reviews are positive, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        for (ReviewAssignment assignment : reviews) {
            if (assignment.getGrade() != Grade.ACCEPT) {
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
 * Represents a review assignment in the system.
 */
 class ReviewAssignment {
    private String feedback;
    private Grade grade = Grade.UNDECIDED;

    /**
     * Gets the feedback of the review assignment.
     * @return The feedback of the review assignment.
     */
    public String getFeedback() {
        return feedback;
    }

    /**
     * Sets the feedback of the review assignment.
     * @param feedback The feedback of the review assignment.
     */
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    /**
     * Gets the grade of the review assignment.
     * @return The grade of the review assignment.
     */
    public Grade getGrade() {
        return grade;
    }

    /**
     * Sets the grade of the review assignment.
     * @param grade The grade of the review assignment.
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