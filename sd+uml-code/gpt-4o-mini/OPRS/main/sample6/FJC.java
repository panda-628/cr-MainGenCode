import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the system.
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
 * Abstract class representing a user role.
 */
abstract class UserRole {
}

/**
 * Represents an author who can submit papers.
 */
class Author extends UserRole {
    private List<Paper> papers;

    public Author() {
        this.papers = new ArrayList<>();
    }

    /**
     * Submits a paper to the author's list of papers.
     * @param paper The paper to be submitted.
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
        paper.setAuthor(this); // Bidirectional relationship
    }

    /**
     * Gets the list of papers submitted by the author.
     * @return A list of papers.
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
     * Calculates the acceptance rate of the papers submitted by the author.
     * @return The acceptance rate as a double rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int acceptedCount = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        return papers.isEmpty() ? 0.0 : Math.round((double) acceptedCount / papers.size() * 100.0) / 100.0;
    }
}

/**
 * Represents a reviewer responsible for reviewing papers.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments;

    public Reviewer() {
        this.assignments = new ArrayList<>();
    }

    /**
     * Gets the list of review assignments for this reviewer.
     * @return A list of review assignments.
     */
    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculates the number of unsubmitted reviews.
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
     * Calculates the acceptance proportion of reviews given by the reviewer.
     * @return The acceptance proportion as a double rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        int totalReviews = assignments.size();
        int acceptedCount = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        return totalReviews == 0 ? 0.0 : Math.round((double) acceptedCount / totalReviews * 100.0) / 100.0;
    }
}

/**
 * Represents a co-chair who can make final decisions on papers.
 */
class CoChair extends UserRole {
    /**
     * Makes a final decision on a paper.
     * @param paper The paper on which the decision is to be made.
     * @param decision The decision to be made (ACCEPT or REJECT).
     * @return 1 if the decision was made, -1 if the decision could not be made.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        if (paper.isAllReviewsPositive() || paper.isAllReviewsNegative()) {
            paper.setDecision(decision);
            return 1; // Decision made successfully
        }
        return -1; // Decision cannot be made
    }
}

/**
 * Enumeration representing the types of papers.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

/**
 * Enumeration representing the grade of a review.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}

/**
 * Represents a paper to be reviewed.
 */
class Paper {
    private String title;
    private PaperType type;
    private Grade decision;
    private List<ReviewAssignment> reviews;
    private Author author;

    public Paper(String title, PaperType type) {
        this.title = title;
        this.type = type;
        this.decision = Grade.UNDECIDED;
        this.reviews = new ArrayList<>();
    }

    /**
     * Adds a review to the paper.
     * @param review The review to be added.
     */
    public void addReview(ReviewAssignment review) {
        reviews.add(review);
        review.setPaper(this); // Bidirectional relationship
    }

    /**
     * Gets the list of reviews for this paper.
     * @return A list of reviews.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Checks if all reviews are positive (ACCEPT).
     * @return true if all reviews are ACCEPT, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        return reviews.stream().allMatch(review -> review.getGrade() == Grade.ACCEPT);
    }

    /**
     * Checks if all reviews are negative (REJECT).
     * @return true if all reviews are REJECT, false otherwise.
     */
    public boolean isAllReviewsNegative() {
        return reviews.stream().allMatch(review -> review.getGrade() == Grade.REJECT);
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

    public void setAuthor(Author author) {
        this.author = author;
    }
}

/**
 * Represents a review assignment for a paper.
 */
class ReviewAssignment {
    private String feedback;
    private Grade grade;
    private Paper paper;

    public ReviewAssignment() {
        this.grade = Grade.UNDECIDED; // Default grade
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    public void setPaper(Paper paper) {
        this.paper = paper; // Bidirectional relationship
    }
}