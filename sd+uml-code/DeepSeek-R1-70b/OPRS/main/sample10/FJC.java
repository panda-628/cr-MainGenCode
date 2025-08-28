import java.util.ArrayList;
import java.util.List;

// Enum for paper types
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

// Enum for grades
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}

// User class
class User {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

// Abstract UserRole class
abstract class UserRole {
}

// Author class extending UserRole
class Author extends UserRole {
    private List<Paper> papers = new ArrayList<>();

    /**
     * Submits a paper by adding it to the author's list of papers.
     * @param paper The paper to submit.
     */
    public void submitPaper(Paper paper) {
        this.papers.add(paper);
    }

    /**
     * Retrieves all papers submitted by this author.
     * @return A list of Paper objects.
     */
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Counts the total number of papers submitted by this author.
     * @return The number of submitted papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of papers submitted by this author.
     * The rate is the ratio of accepted papers to the total submitted, rounded to two decimal places.
     * @return The acceptance rate, rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int totalPapers = papers.size();
        if (totalPapers == 0) {
            return 0.0;
        }
        int acceptedPapers = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                acceptedPapers++;
            }
        }
        double acceptanceRate = (double) acceptedPapers / totalPapers;
        return Math.round(acceptanceRate * 100.0) / 100.0;
    }
}

// Reviewer class extending UserRole
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    /**
     * Retrieves all review assignments for this reviewer.
     * @return A list of ReviewAssignment objects.
     */
    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculates the number of unsubmitted reviews for this reviewer.
     * A review is considered unsubmitted if its grade is UNDECIDED.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        int unsubmitted = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.UNDECIDED) {
                unsubmitted++;
            }
        }
        return unsubmitted;
    }

    /**
     * Calculates the acceptance proportion of this reviewer's historical grades.
     * The proportion is the ratio of Accept grades to the total number of reviews, rounded to two decimal places.
     * @return The acceptance proportion, rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        int totalReviews = assignments.size();
        if (totalReviews == 0) {
            return 0.0;
        }
        int acceptCount = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                acceptCount++;
            }
        }
        double proportion = (double) acceptCount / totalReviews;
        return Math.round(proportion * 100.0) / 100.0;
    }
}

// CoChair class extending UserRole
class CoChair extends UserRole {
    /**
     * Makes the final decision for a paper.
     * @param paper The paper to decide on.
     * @param decision The final decision (ACCEPT or REJECT).
     * @return 1 if successful, 0 otherwise.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
        return 1;
    }
}

// Paper class
class Paper {
    private String title;
    private PaperType type;
    private Grade decision;
    private List<ReviewAssignment> reviews = new ArrayList<>();

    public Paper(String title, PaperType type) {
        this.title = title;
        this.type = type;
        this.decision = Grade.UNDECIDED;
    }

    /**
     * Adds a review assignment to this paper.
     * @param review The review to add.
     */
    public void addReview(ReviewAssignment review) {
        this.reviews.add(review);
    }

    /**
     * Retrieves all review assignments for this paper.
     * @return A list of ReviewAssignment objects.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Checks if all reviews for this paper are either exclusively Accept or exclusively Reject.
     * @return True if all reviews are the same and decided, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        if (reviews.isEmpty()) {
            return false;
        }
        Grade firstGrade = reviews.get(0).getGrade();
        if (firstGrade == Grade.UNDECIDED) {
            return false;
        }
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() != firstGrade) {
                return false;
            }
        }
        return true;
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
}

// ReviewAssignment class
class ReviewAssignment {
    private String feedback;
    private Grade grade;

    public ReviewAssignment(String feedback, Grade grade) {
        this.feedback = feedback;
        this.grade = grade;
    }

    public String getFeedback() {
        return feedback;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }
}