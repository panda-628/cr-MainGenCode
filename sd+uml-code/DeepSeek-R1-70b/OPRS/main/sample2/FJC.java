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
 * Enumerates the possible grades for a review or paper decision.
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

    public void addReview(ReviewAssignment review) {
        this.reviews.add(review);
        review.setPaper(this);
    }

    /**
     * Checks if all reviews for this paper are either all Accept or all Reject.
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
}

/**
 * Represents a review assignment for a paper.
 */
class ReviewAssignment {
    private String feedback;
    private Grade grade;
    private Reviewer reviewer;
    private Paper paper;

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

    public Reviewer getReviewer() {
        return reviewer;
    }

    public void setReviewer(Reviewer reviewer) {
        this.reviewer = reviewer;
    }

    public Paper getPaper() {
        return paper;
    }

    public void setPaper(Paper paper) {
        this.paper = paper;
    }
}

/**
 * Represents an author who can submit papers.
 */
class Author extends User {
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
     * @return The number of submitted papers.
     */
    public int countSubmittedPapers() {
        return this.papers.size();
    }

    /**
     * Calculates the acceptance rate of papers submitted by this author.
     * @return The acceptance rate, rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int accepted = 0;
        for (Paper paper : this.papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                accepted++;
            }
        }
        if (this.papers.isEmpty()) {
            return 0.0;
        }
        double rate = (double) accepted / this.papers.size();
        return Math.round(rate * 100.0) / 100.0;
    }
}

/**
 * Represents a reviewer who can be assigned to review papers.
 */
class Reviewer extends User {
    private List<ReviewAssignment> assignments;

    public Reviewer() {
        this.assignments = new ArrayList<>();
    }

    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculates the number of unsubmitted reviews for this reviewer.
     * @return The count of reviews not yet submitted.
     */
    public int calculateUnsubmittedReviews() {
        int count = 0;
        for (ReviewAssignment assignment : this.assignments) {
            if (assignment.getGrade() == Grade.UNDECIDED) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the acceptance proportion based on this reviewer's historical grades.
     * @return The average score rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        double sum = 0.0;
        for (ReviewAssignment assignment : this.assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                sum += 1.0;
            }
        }
        if (this.assignments.isEmpty()) {
            return 0.0;
        }
        double average = sum / this.assignments.size();
        return Math.round(average * 100.0) / 100.0;
    }
}

/**
 * Represents a co-chair who makes final decisions on papers.
 */
class CoChair extends User {
    /**
     * Makes the final decision for a paper.
     * @param paper The paper to decide on.
     * @param decision The final decision (ACCEPT or REJECT).
     */
    public void makeFinalDecision(Paper paper, Grade decision) {
        if (decision != Grade.ACCEPT && decision != Grade.REJECT) {
            throw new IllegalArgumentException("Decision must be either ACCEPT or REJECT");
        }
        paper.setDecision(decision);
    }
}