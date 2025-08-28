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

    public void addPaper(Paper paper) {
        submittedPapers.add(paper);
        paper.setAuthor(this);
    }
}

/**
 * Represents a reviewer who can review papers.
 */
class Reviewer extends User {
    private List<Review> reviews;

public Reviewer() {
        this.reviews = new ArrayList<>();
    }
    public Reviewer(String name) {
        super(name);
        this.reviews = new ArrayList<>();
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void addReview(Review review) {
        reviews.add(review);
        review.setReviewer(this);
    }

    /**
     * Calculate the number of unsubmitted reviews for this reviewer.
     * @return The count of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        return (int) reviews.stream().filter(review -> !review.isSubmitted()).count();
    }

    /**
     * Convert this reviewer's historical grades into a numerical average score.
     * @return The average score rounded to two decimal places.
     */
    public double calculateReviewerAverageScore() {
        if (reviews.isEmpty()) return 0.0;
        double total = reviews.stream().mapToDouble(review -> review.getGrade() == Grade.ACCEPT ? 1 : 0).sum();
        return Math.round((total / reviews.size()) * 100.0) / 100.0;
    }
}

/**
 * Represents a paper with a title, type, and list of reviews.
 */
class Paper {
    private String title;
    private String type; // "Research" or "Experience Report"
    private Author author;
    private List<Review> reviews;

public Paper() {
        this.reviews = new ArrayList<>();
    }
    public Paper(String title, String type) {
        this.title = title;
        this.type = type;
        this.reviews = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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

    public void addReview(Review review) {
        reviews.add(review);
        review.setPaper(this);
    }

    /**
     * Check if all reviews for this paper are either exclusively Accept or exclusively Reject.
     * @return True if all reviews are consistent, false otherwise.
     */
    public boolean areAllReviewsConsistent() {
        if (reviews.isEmpty()) return false;
        Grade firstGrade = reviews.get(0).getGrade();
        return reviews.stream().allMatch(review -> review.getGrade() == firstGrade);
    }
}

/**
 * Represents a review with feedback and grade.
 */
class Review {
    private String feedback;
    private Grade grade;
    private boolean submitted;
    private Reviewer reviewer;
    private Paper paper;

public Review() {
        this.submitted = false;
    }
    public Review(String feedback, Grade grade) {
        this.feedback = feedback;
        this.grade = grade;
        this.submitted = false;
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

    public boolean isSubmitted() {
        return submitted;
    }

    public void setSubmitted(boolean submitted) {
        this.submitted = submitted;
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
 * Enum representing the grade of a review.
 */
enum Grade {
    ACCEPT, REJECT
}

/**
 * Represents the program chair who makes final decisions on papers.
 */
class Chair {
    /**
     * Calculate the acceptance rate of papers for an author.
     * @param author The author whose acceptance rate is to be calculated.
     * @return The acceptance rate rounded to two decimal places.
     */
public Chair() {
    }
    public double calculateAcceptanceRate(Author author) {
        List<Paper> papers = author.getSubmittedPapers();
        if (papers.isEmpty()) return 0.0;
        long acceptedCount = papers.stream()
                .filter(paper -> paper.areAllReviewsConsistent() && paper.getReviews().get(0).getGrade() == Grade.ACCEPT)
                .count();
        return Math.round((acceptedCount / (double) papers.size()) * 100.0) / 100.0;
    }

    /**
     * Count the total number of papers submitted by an author.
     * @param author The author whose papers are to be counted.
     * @return The count of papers.
     */
    public int countPapersSubmittedByAuthor(Author author) {
        return author.getSubmittedPapers().size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:46:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
