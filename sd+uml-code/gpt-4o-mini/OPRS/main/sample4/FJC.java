import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the system with a name.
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
 * Represents an author who can submit papers.
 */
class Author extends UserRole {
    private List<Paper> papers = new ArrayList<>();

    /**
     * Submits a paper to the author's list of papers.
     * @param paper The paper to be submitted.
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
        paper.setAuthor(this); // Maintain bidirectional relationship
    }

    /**
     * Gets the list of papers submitted by the author.
     * @return A list of submitted papers.
     */
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Counts the total number of papers submitted by the author.
     * @return The number of submitted papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of the author's papers.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int acceptedCount = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        return papers.size() > 0 ? Math.round((double) acceptedCount / papers.size() * 100.0) / 100.0 : 0.0;
    }
}

/**
 * Represents a reviewer who reviews papers.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    /**
     * Gets the list of review assignments for the reviewer.
     * @return A list of review assignments.
     */
    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculates the number of unsubmitted reviews for the reviewer.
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
     * Calculates the acceptance proportion based on historical grades.
     * @return The average acceptance score rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        int acceptedCount = 0;
        int totalCount = assignments.size();
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        return totalCount > 0 ? Math.round((double) acceptedCount / totalCount * 100.0) / 100.0 : 0.0;
    }
}

/**
 * Represents a co-chair who can make final decisions on papers.
 */
class CoChair extends UserRole {
    /**
     * Makes a final decision on a paper.
     * @param paper The paper to be decided upon.
     * @param decision The decision to be made on the paper.
     * @return An integer indicating the result of the decision-making.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        if (paper.isAllReviewsPositive()) {
            paper.setDecision(decision);
            return 1; // Decision made
        } else {
            return 0; // Decision could not be made
        }
    }
}

/**
 * Enum representing the type of papers.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

/**
 * Enum representing the grade of reviews.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}

/**
 * Represents a paper that can be reviewed.
 */
class Paper {
    private String title;
    private PaperType type;
    private Grade decision = Grade.UNDECIDED;
    private List<ReviewAssignment> reviews = new ArrayList<>();
    private Author author;

    /**
     * Adds a review to the paper.
     * @param review The review to be added.
     */
    public void addReview(ReviewAssignment review) {
        reviews.add(review);
        review.setPaper(this); // Maintain bidirectional relationship
    }

    /**
     * Gets the list of reviews for the paper.
     * @return A list of reviews.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Checks if all reviews for the paper are positive.
     * @return True if all reviews are either Accept or Reject, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        boolean allAccepted = true;
        boolean allRejected = true;
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() == Grade.ACCEPT) {
                allRejected = false;
            } else if (review.getGrade() == Grade.REJECT) {
                allAccepted = false;
            }
        }
        return allAccepted || allRejected;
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
     * Gets the decision made on the paper.
     * @return The decision of the paper.
     */
    public Grade getDecision() {
        return decision;
    }

    /**
     * Sets the author of the paper.
     * @param author The author to set.
     */
    public void setAuthor(Author author) {
        this.author = author;
    }
}

/**
 * Represents a review assignment for a paper.
 */
class ReviewAssignment {
    private String feedback;
    private Grade grade = Grade.UNDECIDED;
    private Paper paper;

    /**
     * Gets the feedback for the review assignment.
     * @return The feedback text.
     */
    public String getFeedback() {
        return feedback;
    }

    /**
     * Gets the grade for the review assignment.
     * @return The grade of the review.
     */
    public Grade getGrade() {
        return grade;
    }

    /**
     * Sets the feedback for the review assignment.
     * @param feedback The feedback text to set.
     */
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    /**
     * Sets the grade for the review assignment.
     * @param grade The grade to set.
     */
    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    /**
     * Sets the paper associated with this review assignment.
     * @param paper The paper to set.
     */
    public void setPaper(Paper paper) {
        this.paper = paper;
    }
}