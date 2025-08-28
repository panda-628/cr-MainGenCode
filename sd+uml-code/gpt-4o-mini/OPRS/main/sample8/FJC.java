import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user with a name.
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
     * Submit a paper to the author’s list of papers.
     * @param paper The paper to be submitted.
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
        paper.setAuthor(this); // Set back reference
    }

    /**
     * Get the list of papers submitted by the author.
     * @return A list of submitted papers.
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
     * Calculate the acceptance rate of the author's papers.
     * @return The acceptance rate rounded to two decimal places.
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
 * Represents a reviewer who can review papers.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments;

    public Reviewer() {
        this.assignments = new ArrayList<>();
    }

    /**
     * Get the list of review assignments for the reviewer.
     * @return A list of review assignments.
     */
    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculate the number of unsubmitted reviews for the reviewer.
     * @return The number of unsubmitted reviews.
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
     * Calculate the acceptance proportion of the reviews assigned to this reviewer.
     * @return The acceptance proportion rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        int acceptedCount = 0;
        int totalCount = assignments.size();

        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        return totalCount == 0 ? 0.0 : Math.round((double) acceptedCount / totalCount * 100.0) / 100.0;
    }
}

/**
 * Represents a co-chair who can make final decisions on papers.
 */
class CoChair extends UserRole {
    /**
     * Make a final decision on a paper.
     * @param paper The paper to make a decision on.
     * @param decision The decision to make (ACCEPT or REJECT).
     * @return 1 if the decision is made successfully, otherwise 0.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        if (paper.isAllReviewsPositive()) {
            paper.setDecision(decision);
            return 1;
        }
        return 0;
    }
}

/**
 * Represents a paper submitted by an author.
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
     * Add a review to this paper.
     * @param review The review to be added.
     */
    public void addReview(ReviewAssignment review) {
        reviews.add(review);
        review.setPaper(this); // Set back reference
    }

    /**
     * Get the list of reviews for this paper.
     * @return A list of reviews.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Get the title of the paper.
     * @return The title of the paper.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Get the type of the paper.
     * @return The type of the paper.
     */
    public PaperType getType() {
        return type;
    }

    /**
     * Get the current decision of the paper.
     * @return The decision of the paper.
     */
    public Grade getDecision() {
        return decision;
    }

    /**
     * Set the decision of the paper.
     * @param decision The decision to set.
     */
    public void setDecision(Grade decision) {
        this.decision = decision;
    }

    /**
     * Check if all reviews are positive (either all accept or all reject).
     * @return True if all reviews are positive, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        if (reviews.isEmpty()) return false;
        
        Grade firstGrade = reviews.get(0).getGrade();
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() != firstGrade) {
                return false;
            }
        }
        return true;
    }

    /**
     * Set the author of this paper.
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
    private Grade grade;
    private Paper paper;

    public ReviewAssignment() {
        this.grade = Grade.UNDECIDED; // Default to undecided
    }

    /**
     * Get the feedback for this review.
     * @return The feedback provided.
     */
    public String getFeedback() {
        return feedback;
    }

    /**
     * Get the grade for this review.
     * @return The grade assigned.
     */
    public Grade getGrade() {
        return grade;
    }

    /**
     * Set the feedback for this review.
     * @param feedback The feedback to set.
     */
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    /**
     * Set the grade for this review.
     * @param grade The grade to set.
     */
    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    /**
     * Set the paper associated with this review.
     * @param paper The paper to associate.
     */
    public void setPaper(Paper paper) {
        this.paper = paper;
    }
}

/**
 * Enumeration for the types of papers.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

/**
 * Enumeration for the possible grades of a review.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}