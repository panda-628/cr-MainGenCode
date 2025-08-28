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
     * Submits a new paper.
     * @param paper The paper to be submitted.
     */
    public void submitPaper(Paper paper) {
        submittedPapers.add(paper);
        paper.addAuthor(this);
    }

    /**
     * Counts the total number of papers submitted by the author.
     * @return Total number of submitted papers.
     */
    public int countSubmittedPapers() {
        return submittedPapers.size();
    }

    /**
     * Calculates the acceptance rate of papers for the author.
     * @return Acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int totalPapers = submittedPapers.size();
        if (totalPapers == 0) return 0.0;

        int acceptedPapers = 0;
        for (Paper paper : submittedPapers) {
            if (paper.getFinalDecision() == Paper.Grade.ACCEPT) {
                acceptedPapers++;
            }
        }
        return Math.round((double) acceptedPapers / totalPapers * 100.0) / 100.0;
    }
}

/**
 * Represents a reviewer who reviews papers.
 */
class Reviewer extends User {
    private List<Paper> assignedPapers;
    private List<Review> reviews;

public Reviewer() {
        this.assignedPapers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }
    public Reviewer(String name) {
        super(name);
        this.assignedPapers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }

    public List<Paper> getAssignedPapers() {
        return assignedPapers;
    }

    public List<Review> getReviews() {
        return reviews;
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
     * @param feedback Feedback text.
     * @param grade Grade (Accept/Reject).
     */
    public void submitReview(Paper paper, String feedback, Paper.Grade grade) {
        Review review = new Review(feedback, grade);
        reviews.add(review);
        paper.addReview(review);
    }

    /**
     * Calculates the number of unsubmitted reviews for the reviewer.
     * @return Number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        int unsubmitted = 0;
        for (Paper paper : assignedPapers) {
            if (paper.getReviews().size() < 3) {
                unsubmitted++;
            }
        }
        return unsubmitted;
    }

    /**
     * Converts the reviewer's historical grades into a numerical average score.
     * @return Numerical average score rounded to two decimal places.
     */
    public double calculateAverageScore() {
        if (reviews.isEmpty()) return 0.0;

        int totalGrades = 0;
        for (Review review : reviews) {
            if (review.getGrade() == Paper.Grade.ACCEPT) {
                totalGrades += 1;
            } else {
                totalGrades += 0;
            }
        }
        return Math.round((double) totalGrades / reviews.size() * 100.0) / 100.0;
    }
}

/**
 * Represents a paper with title, type, and reviews.
 */
class Paper {
 enum Grade {
        ACCEPT, REJECT
    }

    private String title;
    private String type; // "Research" or "Experience Report"
    private List<Author> authors;
    private List<Reviewer> reviewers;
    private List<Review> reviews;
    private Grade finalDecision;

public Paper() {
        this.authors = new ArrayList<>();
        this.reviewers = new ArrayList<>();
        this.reviews = new ArrayList<>();
        this.finalDecision = null;
    }
    public Paper(String title, String type) {
        this.title = title;
        this.type = type;
        this.authors = new ArrayList<>();
        this.reviewers = new ArrayList<>();
        this.reviews = new ArrayList<>();
        this.finalDecision = null;
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public List<Author> getAuthors() {
        return authors;
    }

    public List<Reviewer> getReviewers() {
        return reviewers;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public Grade getFinalDecision() {
        return finalDecision;
    }

    /**
     * Adds an author to the paper.
     * @param author The author to be added.
     */
    public void addAuthor(Author author) {
        authors.add(author);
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
     * Checks if all reviews for the paper are either exclusively Accept or Reject.
     * @return True if all reviews are consistent, false otherwise.
     */
    public boolean areReviewsConsistent() {
        if (reviews.isEmpty()) return false;

        Grade firstGrade = reviews.get(0).getGrade();
        for (Review review : reviews) {
            if (review.getGrade() != firstGrade) {
                return false;
            }
        }
        return true;
    }

    /**
     * Sets the final decision for the paper.
     * @param decision The final decision (Accept/Reject).
     */
    public void setFinalDecision(Grade decision) {
        this.finalDecision = decision;
    }
}

/**
 * Represents a review with feedback and grade.
 */
class Review {
    private String feedback;
    private Paper.Grade grade;

public Review() {
    }
    public Review(String feedback, Paper.Grade grade) {
        this.feedback = feedback;
        this.grade = grade;
    }

    public String getFeedback() {
        return feedback;
    }

    public Paper.Grade getGrade() {
        return grade;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:51:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
