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
 * Enumerates the possible types of papers.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

/**
 * Enumerates the possible grades for a paper review.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}

/**
 * Represents a paper submitted by an author.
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

    public void addReview(ReviewAssignment review) {
        this.reviews.add(review);
    }

    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Checks if all reviews for this paper are either exclusively Accept or exclusively Reject.
     * This method is used to determine if a paper can have a final decision made.
     * @return True if all reviews are the same and not UNDECIDED, false otherwise.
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

/**
 * Represents an assignment of a paper to a reviewer along with their feedback and grade.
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

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }
}

/**
 * Abstract class representing different roles a user can have.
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

    public void submitPaper(Paper paper) {
        this.papers.add(paper);
    }

    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Counts the total number of papers submitted by this author.
     * @return The number of papers submitted.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of papers submitted by this author.
     * The acceptance rate is the ratio of accepted papers to the total submitted papers,
     * rounded to two decimal places.
     * @return The acceptance rate, rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        if (papers.isEmpty()) {
            return 0.0;
        }
        int accepted = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                accepted++;
            }
        }
        double rate = (double) accepted / papers.size();
        return Math.round(rate * 100.0) / 100.0;
    }
}

/**
 * Represents a reviewer who can be assigned papers to review.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments;

    public Reviewer() {
        this.assignments = new ArrayList<>();
    }

    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculates the number of unsubmitted reviews assigned to this reviewer.
     * A review is considered unsubmitted if its grade is not yet set (UNDECIDED).
     * @return The number of unsubmitted reviews. Returns 0 if all reviews are submitted.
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
     * Calculates the proportion of accepted papers in this reviewer's historical grades.
     * The proportion is the ratio of Accept grades to the total number of reviews,
     * rounded to two decimal places.
     * @return The acceptance proportion, rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        if (assignments.isEmpty()) {
            return 0.0;
        }
        int total = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                total++;
            }
        }
        double proportion = (double) total / assignments.size();
        return Math.round(proportion * 100.0) / 100.0;
    }
}

/**
 * Represents a co-chair who can make final decisions on papers.
 */
class CoChair extends UserRole {
    /**
     * Makes the final decision for a paper.
     * @param paper The paper to decide on.
     * @param decision The final decision (Accept or Reject).
     */
    public void makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
    }
}