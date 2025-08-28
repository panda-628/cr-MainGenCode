import java.util.ArrayList;
import java.util.List;

// Enum for paper types
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

// Enum for review grades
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
     * Retrieves the list of papers submitted by the author.
     * @return List of Paper objects.
     */
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Counts the total number of papers submitted by the author.
     * @return The number of submitted papers.
     */
    public int countSubmittedPapers() {
        return this.papers.size();
    }

    /**
     * Calculates the acceptance rate of the author's submitted papers.
     * @return Acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int accepted = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                accepted++;
            }
        }
        int total = papers.size();
        if (total == 0) {
            return 0.0;
        }
        double rate = (double) accepted / total;
        return Math.round(rate * 100.0) / 100.0;
    }
}

// Reviewer class extending UserRole
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    /**
     * Retrieves the list of review assignments for this reviewer.
     * @return List of ReviewAssignment objects.
     */
    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Adds a review assignment to this reviewer's list.
     * @param assignment The review assignment to add.
     */
    public void addReviewAssignment(ReviewAssignment assignment) {
        this.assignments.add(assignment);
    }

    /**
     * Calculates the number of unsubmitted reviews for this reviewer.
     * @return The count of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        int count = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.UNDECIDED) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the acceptance proportion of this reviewer's historical grades.
     * @return The proportion rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        int total = 0;
        int acceptCount = 0;
        for (ReviewAssignment assignment : assignments) {
            Grade grade = assignment.getGrade();
            if (grade != Grade.UNDECIDED) {
                total++;
                if (grade == Grade.ACCEPT) {
                    acceptCount++;
                }
            }
        }
        if (total == 0) {
            return 0.0;
        }
        double proportion = (double) acceptCount / total;
        return Math.round(proportion * 100.0) / 100.0;
    }
}

// CoChair class extending UserRole
class CoChair extends UserRole {
    /**
     * Makes the final decision for a paper.
     * @param paper The paper to decide on.
     * @param decision The final decision (ACCEPT or REJECT).
     */
    public void makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
    }
}

// Paper class
class Paper {
    private String title;
    private PaperType type;
    private Grade decision;
    private List<ReviewAssignment> reviews = new ArrayList<>();

    /**
     * Constructs a new Paper with the given title and type.
     * @param title The title of the paper.
     * @param type The type of the paper.
     */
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
     * Retrieves the list of reviews for this paper.
     * @return List of ReviewAssignment objects.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Checks if all reviews for this paper are either all ACCEPT or all REJECT.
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

    /**
     * Retrieves the title of the paper.
     * @return The title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Retrieves the type of the paper.
     * @return The paper type.
     */
    public PaperType getType() {
        return type;
    }

    /**
     * Retrieves the current decision of the paper.
     * @return The decision grade.
     */
    public Grade getDecision() {
        return decision;
    }

    /**
     * Sets the final decision for the paper.
     * @param decision The decision to set.
     */
    public void setDecision(Grade decision) {
        this.decision = decision;
    }
}

// ReviewAssignment class
class ReviewAssignment {
    private String feedback;
    private Grade grade = Grade.UNDECIDED;

    /**
     * Retrieves the feedback for this review.
     * @return The feedback string.
     */
    public String getFeedback() {
        return feedback;
    }

    /**
     * Retrieves the grade for this review.
     * @return The grade (ACCEPT, REJECT, or UNDECIDED).
     */
    public Grade getGrade() {
        return grade;
    }

    /**
     * Sets the feedback for this review.
     * @param feedback The feedback to set.
     */
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    /**
     * Sets the grade for this review.
     * @param grade The grade to set.
     */
    public void setGrade(Grade grade) {
        this.grade = grade;
    }
}