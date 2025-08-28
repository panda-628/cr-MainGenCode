import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a user of the system with multiple roles.
 */
 class User {
    private String name;
    private List<UserRole> roles = new ArrayList<>();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<UserRole> getRoles() {
        return roles;
    }

    public void addRole(UserRole role) {
        roles.add(role);
    }
}

/**
 * Base class for different user roles in the system.
 */
abstract class UserRole {
    // Common role properties/methods would go here
}

/**
 * Represents an author role that can submit papers.
 */
class Author extends UserRole {
    private List<Paper> papers = new ArrayList<>();

    /**
     * Submits a new paper to the system.
     * @param paper The paper to be submitted
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
    }

    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Counts the total number of papers submitted by this author.
     * @return The number of submitted papers
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of papers for this author.
     * @return Acceptance rate rounded to two decimal places (0.00 to 1.00)
     */
    public double calculateAcceptanceRate() {
        if (papers.isEmpty()) return 0.0;
        
        long acceptedCount = papers.stream()
            .filter(p -> p.getDecision() == Grade.ACCEPT)
            .count();
        
        double rate = (double) acceptedCount / papers.size();
        return Math.round(rate * 100.0) / 100.0;
    }

    /**
     * Finds authors with at least one accepted paper (not implemented).
     * @return Empty list (requires external author repository)
     */
    public List<Author> findAuthorsWithPositiveReviews() {
        return List.of(); // Requires external author repository
    }
}

/**
 * Represents a reviewer role that can review assigned papers.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Adds a new review assignment to this reviewer.
     * @param assignment The review assignment to add
     */
    public void addAssignment(ReviewAssignment assignment) {
        assignments.add(assignment);
    }

    /**
     * Calculates the number of unsubmitted reviews for this reviewer.
     * @return Count of unsubmitted reviews
     */
    public int calculateUnsubmittedReviews() {
        return (int) assignments.stream()
            .filter(ra -> !ra.isSubmitted())
            .count();
    }

    /**
     * Calculates the historical acceptance proportion of this reviewer's grades.
     * @return Acceptance proportion (0.00 to 1.00) rounded to two decimal places
     */
    public double calculateAcceptanceProportion() {
        int totalReviews = 0;
        int acceptCount = 0;

        for (ReviewAssignment ra : assignments) {
            if (ra.isSubmitted()) {
                totalReviews++;
                if (ra.getGrade() == Grade.ACCEPT) {
                    acceptCount++;
                }
            }
        }

        if (totalReviews == 0) return 0.0;
        double proportion = (double) acceptCount / totalReviews;
        return Math.round(proportion * 100.0) / 100.0;
    }
}

/**
 * Represents a co-chair role that can make final decisions on papers.
 */
class CoChair extends UserRole {
    /**
     * Makes a final decision on a paper.
     * @param paper The paper to decide on
     * @param decision Final decision (ACCEPT or REJECT)
     * @return 0 indicating success (model requirement)
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        if (decision != Grade.ACCEPT && decision != Grade.REJECT) {
            throw new IllegalArgumentException("Decision must be ACCEPT or REJECT");
        }
        paper.setDecision(decision);
        return 0;
    }
}

/**
 * Represents a research paper in the system.
 */
class Paper {
    private String title;
    private PaperType type;
    private Grade decision = Grade.UNDECIDED;
    private final List<ReviewAssignment> reviews = new ArrayList<>();

    public Paper(String title, PaperType type) {
        this.title = title;
        this.type = type;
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

    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Adds a review assignment to this paper.
     * @param reviewAssignment The review assignment to add
     */
    public void addReviewAssignment(ReviewAssignment reviewAssignment) {
        reviews.add(reviewAssignment);
    }

    /**
     * Checks if all submitted reviews for this paper are unanimous.
     * @return true if all submitted reviews are either ACCEPT or REJECT (exclusively)
     */
    public boolean areReviewsUnanimous() {
        Grade firstSubmittedGrade = null;
        boolean foundSubmitted = false;

        for (ReviewAssignment ra : reviews) {
            if (ra.isSubmitted()) {
                if (firstSubmittedGrade == null) {
                    firstSubmittedGrade = ra.getGrade();
                } else if (ra.getGrade() != firstSubmittedGrade) {
                    return false;
                }
                foundSubmitted = true;
            }
        }
        return foundSubmitted;
    }

    /**
     * Calculates acceptance rate for a single paper (not meaningful).
     * @return 1.0 if accepted, 0.0 otherwise
     */
    public double calculateAcceptanceRate() {
        return decision == Grade.ACCEPT ? 1.0 : 0.0;
    }

    /**
     * Checks if all submitted reviews for this paper are positive (ACCEPT).
     * @return true if all submitted reviews are ACCEPT (and at least one exists)
     */
    public boolean isAllReviewsPositive() {
        boolean foundSubmitted = false;
        for (ReviewAssignment ra : reviews) {
            if (ra.isSubmitted()) {
                foundSubmitted = true;
                if (ra.getGrade() != Grade.ACCEPT) {
                    return false;
                }
            }
        }
        return foundSubmitted;
    }
}

/**
 * Represents a review assignment linking a paper and reviewer.
 */
class ReviewAssignment {
    private String feedback;
    private Grade grade = Grade.UNDECIDED;
    private final Reviewer reviewer;
    private final Paper paper;

    public ReviewAssignment(Reviewer reviewer, Paper paper) {
        this.reviewer = reviewer;
        this.paper = paper;
        reviewer.addAssignment(this);
        paper.addReviewAssignment(this);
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

    /**
     * Checks if this review has been submitted.
     * @return true if grade is set to ACCEPT or REJECT
     */
    public boolean isSubmitted() {
        return grade == Grade.ACCEPT || grade == Grade.REJECT;
    }
}

/**
 * Enumerates paper types in the system.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

/**
 * Enumerates possible grades/decisions for papers.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}