import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

/**
 * Enum representing the type of paper.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

/**
 * Enum representing the possible grades for reviews and decisions.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}

/**
 * Represents a review assignment for a paper by a reviewer.
 */
class ReviewAssignment {
    private String feedback;
    private Grade grade;
    private Paper paper;
    private Reviewer reviewer;

    public ReviewAssignment() {
        this.grade = Grade.UNDECIDED;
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

    public Paper getPaper() {
        return paper;
    }

    public void setPaper(Paper paper) {
        this.paper = paper;
    }

    public Reviewer getReviewer() {
        return reviewer;
    }

    public void setReviewer(Reviewer reviewer) {
        this.reviewer = reviewer;
    }
}

/**
 * Represents a paper submitted to the system.
 */
class Paper {
    private String title;
    private PaperType type;
    private Grade decision;
    private List<ReviewAssignment> reviews;
    private Author author; // Back reference to author

    public Paper() {
        this.reviews = new ArrayList<>();
        this.decision = Grade.UNDECIDED;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public PaperType getType() {
        return type;
    }

    public void setType(PaperType type) {
        this.type = type;
    }

    public Grade getDecision() {
        return decision;
    }

    public void setDecision(Grade decision) {
        this.decision = decision;
    }

    public List<ReviewAssignment> getReviews() {
        return Collections.unmodifiableList(reviews);
    }

    public void addReview(ReviewAssignment review) {
        if (!reviews.contains(review)) {
            reviews.add(review);
            review.setPaper(this);
        }
    }

    public void removeReview(ReviewAssignment review) {
        if (reviews.remove(review)) {
            review.setPaper(null);
        }
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    /**
     * Check if all submitted reviews for this paper are either all Accept or all Reject.
     * Only reviews that have been submitted (grade either ACCEPT or REJECT) are considered.
     * If there are no submitted reviews, returns false.
     * 
     * @return true if all submitted reviews are either all Accept or all Reject, false otherwise.
     */
    public boolean areReviewsUnanimous() {
        List<Grade> submittedGrades = new ArrayList<>();
        for (ReviewAssignment review : reviews) {
            Grade grade = review.getGrade();
            if (grade == Grade.ACCEPT || grade == Grade.REJECT) {
                submittedGrades.add(grade);
            }
        }

        if (submittedGrades.isEmpty()) {
            return false;
        }

        boolean allAccept = true;
        for (Grade g : submittedGrades) {
            if (g != Grade.ACCEPT) {
                allAccept = false;
                break;
            }
        }
        if (allAccept) {
            return true;
        }

        boolean allReject = true;
        for (Grade g : submittedGrades) {
            if (g != Grade.REJECT) {
                allReject = false;
                break;
            }
        }
        return allReject;
    }
}

/**
 * Abstract class representing a user role in the system.
 */
abstract class UserRole {
    // Common role properties/methods would go here
}

/**
 * Represents an author role in the system.
 */
class Author extends UserRole {
    private static List<Author> allAuthors = new ArrayList<>();
    private List<Paper> papers;

    public Author() {
        this.papers = new ArrayList<>();
        allAuthors.add(this);
    }

    public List<Paper> getPapers() {
        return Collections.unmodifiableList(papers);
    }

    /**
     * Submit a paper and establish bidirectional relationship.
     * 
     * @param paper The paper to be submitted
     */
    public void submitPaper(Paper paper) {
        if (!papers.contains(paper)) {
            papers.add(paper);
            paper.setAuthor(this);
        }
    }

    /**
     * Count the number of papers submitted by this author.
     * 
     * @return the number of papers submitted.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculate the acceptance rate of this author's papers.
     * The acceptance rate is the ratio of accepted papers to the total submitted papers.
     * Rounded to two decimal places.
     * 
     * @return the acceptance rate as a double between 0.00 and 1.00, or 0.0 if there are no papers.
     */
    public double calculateAcceptanceRate() {
        if (papers.isEmpty()) {
            return 0.0;
        }
        int acceptedCount = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        double rate = (double) acceptedCount / papers.size();
        return Math.round(rate * 100.0) / 100.0;
    }

    /**
     * Find all authors with at least one accepted paper.
     * 
     * @return list of authors with positive reviews (accepted papers)
     */
    public List<Author> findAuthorsWithPositiveReviews() {
        List<Author> result = new ArrayList<>();
        for (Author author : allAuthors) {
            for (Paper paper : author.getPapers()) {
                if (paper.getDecision() == Grade.ACCEPT) {
                    result.add(author);
                    break;
                }
            }
        }
        return result;
    }
}

/**
 * Represents a reviewer role in the system.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments;

    public Reviewer() {
        this.assignments = new ArrayList<>();
    }

    public List<ReviewAssignment> getReviewAssignments() {
        return Collections.unmodifiableList(assignments);
    }

    /**
     * Add a review assignment and establish bidirectional relationship.
     * 
     * @param assignment The review assignment to add
     */
    public void addAssignment(ReviewAssignment assignment) {
        if (!assignments.contains(assignment)) {
            assignments.add(assignment);
            assignment.setReviewer(this);
        }
    }

    /**
     * Calculate the number of unsubmitted reviews for this reviewer.
     * A review is considered unsubmitted if the grade is UNDECIDED.
     * 
     * @return the number of unsubmitted reviews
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
     * Calculate the average score of the reviewer's historical grades.
     * Only reviews that have been submitted (grade either ACCEPT or REJECT) are considered.
     * For each review: ACCEPT = 1, REJECT = 0.
     * The result is rounded to two decimal places.
     * 
     * @return the average score between 0.0 and 1.0, or 0.0 if there are no submitted reviews.
     */
    public double calculateAcceptanceProportion() {
        int count = 0;
        int totalScore = 0;
        for (ReviewAssignment assignment : assignments) {
            Grade grade = assignment.getGrade();
            if (grade == Grade.ACCEPT) {
                totalScore++;
                count++;
            } else if (grade == Grade.REJECT) {
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        double average = (double) totalScore / count;
        return Math.round(average * 100.0) / 100.0;
    }
}

/**
 * Represents a co-chair role in the system.
 */
class CoChair extends UserRole {
    /**
     * Make the final decision for a paper.
     * 
     * @param paper The paper to decide
     * @param decision The final decision (ACCEPT or REJECT)
     * @return 1 if decision was set successfully
     * @throws IllegalArgumentException if decision is UNDECIDED
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        if (decision == Grade.UNDECIDED) {
            throw new IllegalArgumentException("Decision must be ACCEPT or REJECT");
        }
        paper.setDecision(decision);
        return 1;
    }
}

/**
 * Represents a user in the system.
 */
class User {
    private String name;
    private List<UserRole> roles;

    public User() {
        this.roles = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<UserRole> getRoles() {
        return Collections.unmodifiableList(roles);
    }

    public void addRole(UserRole role) {
        if (!roles.contains(role)) {
            roles.add(role);
        }
    }

    public void removeRole(UserRole role) {
        roles.remove(role);
    }
}