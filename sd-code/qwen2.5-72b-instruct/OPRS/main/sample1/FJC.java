import java.util.*;

/**
 * Represents a user in the system.
 */
class User {
    private String name;

public User() {
    }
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
 * Represents an author who can submit papers.
 */
class Author extends User {
    private List<Paper> submittedPapers;

public Author() {
        this.submittedPapers = new ArrayList<>();
    }
    public Author(String name) {
        super(name);
        this.submittedPapers = new ArrayList<>();
    }

    /**
     * Submits a paper for review.
     * @param paper The paper to be submitted.
     */
    public void submitPaper(Paper paper) {
        submittedPapers.add(paper);
        paper.setAuthor(this);
    }

    /**
     * Counts the total number of papers submitted by the author.
     * @return The total number of submitted papers.
     */
    public int countSubmittedPapers() {
        return submittedPapers.size();
    }

    /**
     * Calculates the acceptance rate of papers for the author.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        long acceptedCount = submittedPapers.stream()
                .filter(Paper::isAccepted)
                .count();
        return Math.round((acceptedCount / (double) submittedPapers.size()) * 100.0) / 100.0;
    }

    public List<Paper> getSubmittedPapers() {
        return submittedPapers;
    }
}

/**
 * Represents a reviewer who can review papers.
 */
class Reviewer extends User {
    private List<Paper> assignedPapers;
    private List<Review> submittedReviews;

public Reviewer() {
        this.assignedPapers = new ArrayList<>();
        this.submittedReviews = new ArrayList<>();
    }
    public Reviewer(String name) {
        super(name);
        this.assignedPapers = new ArrayList<>();
        this.submittedReviews = new ArrayList<>();
    }

    /**
     * Assigns a paper to the reviewer for review.
     * @param paper The paper to be assigned.
     */
    public void assignPaper(Paper paper) {
        assignedPapers.add(paper);
        paper.addReviewer(this);
    }

    /**
     * Submits a review for a paper.
     * @param paper The paper being reviewed.
     * @param feedback The feedback provided.
     * @param grade The grade (Accept/Reject).
     */
    public void submitReview(Paper paper, String feedback, Grade grade) {
        Review review = new Review(feedback, grade, this);
        submittedReviews.add(review);
        paper.addReview(review);
    }

    /**
     * Calculates the number of unsubmitted reviews for the reviewer.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        return assignedPapers.size() - submittedReviews.size();
    }

    /**
     * Converts the reviewer's historical grades into a numerical average score.
     * @return The average score rounded to two decimal places.
     */
    public double calculateAverageScore() {
        long acceptCount = submittedReviews.stream()
                .filter(review -> review.getGrade() == Grade.ACCEPT)
                .count();
        return Math.round((acceptCount / (double) submittedReviews.size()) * 100.0) / 100.0;
    }

    public List<Paper> getAssignedPapers() {
        return assignedPapers;
    }

    public List<Review> getSubmittedReviews() {
        return submittedReviews;
    }
}

/**
 * Represents a paper with a title, type, and reviews.
 */
class Paper {
    private String title;
    private PaperType type;
    private Author author;
    private List<Reviewer> reviewers;
    private List<Review> reviews;

public Paper() {
        this.reviewers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }
    public Paper(String title, PaperType type) {
        this.title = title;
        this.type = type;
        this.reviewers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }

    /**
     * Adds a reviewer to the paper.
     * @param reviewer The reviewer to be added.
     */
    public void addReviewer(Reviewer reviewer) {
        reviewers.add(reviewer);
    }

    /**
     * Adds a review to the paper.
     * @param review The review to be added.
     */
    public void addReview(Review review) {
        reviews.add(review);
    }

    /**
     * Checks if all reviews for the paper are either exclusively Accept or exclusively Reject.
     * @return True if consensus is reached, false otherwise.
     */
    public boolean checkConsensus() {
        if (reviews.isEmpty()) {
            return false;
        }
        Grade firstGrade = reviews.get(0).getGrade();
        return reviews.stream().allMatch(review -> review.getGrade() == firstGrade);
    }

    /**
     * Determines if the paper is accepted based on reviews.
     * @return True if the paper is accepted, false otherwise.
     */
    public boolean isAccepted() {
        return !reviews.isEmpty() && reviews.stream().allMatch(review -> review.getGrade() == Grade.ACCEPT);
    }

    public String getTitle() {
        return title;
    }

    public PaperType getType() {
        return type;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public List<Review> getReviews() {
        return reviews;
    }
}

/**
 * Represents a review with feedback and grade.
 */
class Review {
    private String feedback;
    private Grade grade;
    private Reviewer reviewer;

public Review() {
    }
    public Review(String feedback, Grade grade, Reviewer reviewer) {
        this.feedback = feedback;
        this.grade = grade;
        this.reviewer = reviewer;
    }

    public String getFeedback() {
        return feedback;
    }

    public Grade getGrade() {
        return grade;
    }

    public Reviewer getReviewer() {
        return reviewer;
    }
}

/**
 * Enum for paper types.
 */
enum PaperType {
    RESEARCH, EXPERIENCE_REPORT
}

/**
 * Enum for review grades.
 */
enum Grade {
    ACCEPT, REJECT
}

/**
 * Represents the chair responsible for making final decisions.
 */
class Chair {
    /**
     * Makes the final decision for a paper.
     * @param paper The paper to decide on.
     * @return A message indicating the decision.
     */
public Chair() {
    }
    public String makeFinalDecision(Paper paper) {
        if (paper.checkConsensus()) {
            return "Final decision made: " + (paper.isAccepted() ? "Accepted" : "Rejected");
        } else {
            return "Cannot make a final decision. Reviews are inconsistent.";
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:46:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
