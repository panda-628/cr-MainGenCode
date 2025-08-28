import java.util.ArrayList;
import java.util.List;

// Enums
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}

// User class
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

// Abstract UserRole class
abstract class UserRole {
}

// Author class
class Author extends UserRole {
    private List<Paper> papers = new ArrayList<>();

    public void submitPaper(Paper paper) {
        this.papers.add(paper);
        paper.setSubmitter(this);
    }

    public List<Paper> getPapers() {
        return new ArrayList<>(papers); // Return a copy to avoid external modification
    }

    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculate the acceptance rate of papers submitted by this author.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int accepted = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                accepted++;
            }
        }
        if (papers.isEmpty()) {
            return 0.0;
        }
        double rate = (double) accepted / papers.size();
        return Math.round(rate * 100.0) / 100.0;
    }

    // Other methods can be added as needed
}

// Reviewer class
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    public List<ReviewAssignment> getReviewAssignments() {
        return new ArrayList<>(assignments); // Return a copy
    }

    /**
     * Calculate the number of unsubmitted reviews for this reviewer.
     * @return The count of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        int count = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == null || assignment.getGrade() == Grade.UNDECIDED) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate the proportion of accepted papers in this reviewer's history.
     * @return The acceptance proportion rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        double sum = 0.0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                sum += 1.0;
            }
        }
        if (assignments.isEmpty()) {
            return 0.0;
        }
        double average = sum / assignments.size();
        return Math.round(average * 100.0) / 100.0;
    }

    public void addAssignment(ReviewAssignment review) {
        this.assignments.add(review);
        review.setReviewer(this);
    }
}

// CoChair class
class CoChair extends UserRole {
    /**
     * Make the final decision for a paper.
     * @param paper The paper to decide on.
     * @param decision The final decision (ACCEPT/REJECT).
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
    private Author submitter;
    private List<ReviewAssignment> reviews = new ArrayList<>();

    public Paper(String title, PaperType type) {
        this.title = title;
        this.type = type;
        this.decision = Grade.UNDECIDED;
    }

    public void addReview(ReviewAssignment review) {
        this.reviews.add(review);
        review.setPaper(this);
    }

    public List<ReviewAssignment> getReviews() {
        return new ArrayList<>(reviews); // Return a copy
    }

    /**
     * Check if all reviews for this paper are positive (ACCEPT).
     * @return True if all reviews are ACCEPT, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() != Grade.ACCEPT) {
                return false;
            }
        }
        return true;
    }

    // Getters and Setters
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

    public Author getSubmitter() {
        return submitter;
    }

    public void setSubmitter(Author submitter) {
        this.submitter = submitter;
    }
}

// ReviewAssignment class
class ReviewAssignment {
    private String feedback;
    private Grade grade;
    private Reviewer reviewer;
    private Paper paper;

    public ReviewAssignment(Reviewer reviewer, Paper paper) {
        this.reviewer = reviewer;
        this.paper = paper;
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