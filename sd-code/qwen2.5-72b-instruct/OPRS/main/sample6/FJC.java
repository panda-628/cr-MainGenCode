import java.util.ArrayList;
import java.util.List;

/**
 * Base class for all users in the system.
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

    public List<Paper> getSubmittedPapers() {
        return submittedPapers;
    }

    /**
     * Submits a paper for the author.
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
     * Calculates the acceptance rate of the author's papers.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int totalPapers = submittedPapers.size();
        if (totalPapers == 0) return 0.0;

        long acceptedPapers = submittedPapers.stream()
                .filter(Paper::isAccepted)
                .count();

        return Math.round((double) acceptedPapers / totalPapers * 100.0) / 100.0;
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

    public List<Paper> getAssignedPapers() {
        return assignedPapers;
    }

    public List<Review> getSubmittedReviews() {
        return submittedReviews;
    }

    /**
     * Assigns a paper to the reviewer.
     * @param paper The paper to be assigned.
     */
    public void assignPaper(Paper paper) {
        assignedPapers.add(paper);
        paper.addReviewer(this);
    }

    /**
     * Submits a review for a paper.
     * @param paper The paper being reviewed.
     * @param feedback The feedback provided by the reviewer.
     * @param grade The grade (Accept/Reject) given by the reviewer.
     */
    public void submitReview(Paper paper, String feedback, String grade) {
        Review review = new Review(this, feedback, grade);
        submittedReviews.add(review);
        paper.addReview(review);
    }

    /**
     * Calculates the number of unsubmitted reviews for the reviewer.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        return (int) assignedPapers.stream()
                .filter(paper -> paper.getReviews().stream()
                        .noneMatch(review -> review.getReviewer().equals(this)))
                .count();
    }

    /**
     * Converts the reviewer's historical grades into a numerical average score.
     * @return The average score rounded to two decimal places.
     */
    public double calculateGradeAverage() {
        long acceptCount = submittedReviews.stream()
                .filter(review -> review.getGrade().equals("Accept"))
                .count();

        int totalReviews = submittedReviews.size();
        if (totalReviews == 0) return 0.0;

        double average = (double) acceptCount / totalReviews;
        return Math.round(average * 100.0) / 100.0;
    }
}

/**
 * Represents a paper with a title, type, and reviews.
 */
class Paper {
    private String title;
    private String type; // "Research" or "Experience Report"
    private Author author;
    private List<Reviewer> reviewers;
    private List<Review> reviews;

public Paper() {
        this.reviewers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }
    public Paper(String title, String type) {
        this.title = title;
        this.type = type;
        this.reviewers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public List<Reviewer> getReviewers() {
        return reviewers;
    }

    public List<Review> getReviews() {
        return reviews;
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
     * Checks if the paper has been accepted based on reviews.
     * @return True if all reviews are "Accept", false otherwise.
     */
    public boolean isAccepted() {
        return reviews.stream().allMatch(review -> review.getGrade().equals("Accept"));
    }

    /**
     * Checks if all reviews for the paper are exclusively Accept or Reject.
     * @return True if all reviews are consistent, false otherwise.
     */
    public boolean areReviewsConsistent() {
        long acceptCount = reviews.stream()
                .filter(review -> review.getGrade().equals("Accept"))
                .count();

        return acceptCount == 0 || acceptCount == reviews.size();
    }
}

/**
 * Represents a review with feedback and grade.
 */
class Review {
    private Reviewer reviewer;
    private String feedback;
    private String grade;

public Review() {
    }
    public Review(Reviewer reviewer, String feedback, String grade) {
        this.reviewer = reviewer;
        this.feedback = feedback;
        this.grade = grade;
    }

    public Reviewer getReviewer() {
        return reviewer;
    }

    public String getFeedback() {
        return feedback;
    }

    public String getGrade() {
        return grade;
    }
}

/**
 * Represents the chair who makes final decisions.
 */
class Chair extends User {
public Chair() {
    }
    public Chair(String name) {
        super(name);
    }

    /**
     * Makes a final decision on a paper.
     * @param paper The paper to decide on.
     * @return A message indicating the decision.
     */
    public String makeFinalDecision(Paper paper) {
        if (!paper.areReviewsConsistent()) {
            return "Decision cannot be made: Reviews are inconsistent.";
        }
        return paper.isAccepted() ? "Paper accepted." : "Paper rejected.";
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:46:49
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
