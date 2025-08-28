import java.util.ArrayList;
import java.util.List;

/**
 * Class representing a user in the system. Each user has a name.
 */
class User {
    private String name;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Abstract class representing a user role in the system. 
 * Specific roles will extend this class.
 */
abstract class UserRole {
}

/**
 * Class representing an author who can submit papers.
 */
class Author extends UserRole {
    private List<Paper> papers;

    public Author() {
        papers = new ArrayList<>();
    }

    /**
     * Submit a new paper.
     * @param paper The paper to be submitted.
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
    }

    /**
     * Get the list of papers submitted by this author.
     * @return List of submitted papers.
     */
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Count the total number of papers submitted by the author.
     * @return The number of submitted papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculate the acceptance rate of papers for the author.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int acceptedCount = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        if (papers.size() == 0) return 0.0; // Avoid division by zero
        return Math.round((double) acceptedCount / papers.size() * 100.0) / 100.0;
    }
}

/**
 * Class representing a reviewer who reviews papers.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments;

    public Reviewer() {
        assignments = new ArrayList<>();
    }

    /**
     * Get the review assignments for the reviewer.
     * @return List of review assignments.
     */
    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculate the number of unsubmitted reviews.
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
     * Calculate the acceptance proportion of reviews given by the reviewer.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        int acceptedCount = 0;
        int totalCount = assignments.size();

        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        if (totalCount == 0) return 0.0; // Avoid division by zero
        return Math.round((double) acceptedCount / totalCount * 100.0) / 100.0;
    }
}

/**
 * Class representing a co-chair who can make final decisions on papers.
 */
class CoChair extends UserRole {
    /**
     * Make a final decision on a paper.
     * @param paper The paper to be decided upon.
     * @param decision The decision to be made (ACCEPT or REJECT).
     * @return Status code indicating success or failure.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
        return 1; // Assuming success
    }
}

/**
 * Enum representing the types of papers.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

/**
 * Enum representing the grades of reviews.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}

/**
 * Class representing a paper submitted by an author.
 */
class Paper {
    private String title;
    private PaperType type;
    private Grade decision;
    private List<ReviewAssignment> reviews;

    public Paper(String title, PaperType type) {
        this.title = title;
        this.type = type;
        this.decision = Grade.UNDECIDED;
        this.reviews = new ArrayList<>();
    }

    /**
     * Add a review to the paper.
     * @param review The review to be added.
     */
    public void addReview(ReviewAssignment review) {
        reviews.add(review);
    }

    /**
     * Get the list of reviews for the paper.
     * @return List of reviews.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Check if all reviews are positive (either all ACCEPT or all REJECT).
     * @return True if all reviews are positive, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        if (reviews.isEmpty()) return false;
        boolean allAccept = reviews.stream().allMatch(r -> r.getGrade() == Grade.ACCEPT);
        boolean allReject = reviews.stream().allMatch(r -> r.getGrade() == Grade.REJECT);
        return allAccept || allReject;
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

/**
 * Class representing a review assignment for a paper.
 */
class ReviewAssignment {
    private String feedback;
    private Grade grade;

    public ReviewAssignment() {
        this.feedback = "";
        this.grade = Grade.UNDECIDED;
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