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
    private List<Paper> papers;

    public Author(String name) {
        super(name);
        this.papers = new ArrayList<>();
    }

    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Adds a paper submitted by the author.
     * @param paper The paper to be added.
     */
    public void addPaper(Paper paper) {
        papers.add(paper);
        paper.setAuthor(this); // Maintain back-reference
    }

    /**
     * Counts the total number of papers submitted by the author.
     * @return The total number of papers submitted by the author.
     */
    public int countPapersSubmittedByAuthor() {
        return papers.size();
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

    /**
     * Adds a review submitted by the reviewer.
     * @param review The review to be added.
     */
    public void addReview(Review review) {
        reviews.add(review);
        review.setReviewer(this); // Maintain back-reference
    }

    /**
     * Calculates the number of unsubmitted reviews for the reviewer.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        return (int) reviews.stream().filter(r -> !r.isSubmitted()).count();
    }

    /**
     * Converts the reviewer's historical grades into a numerical average score.
     * @return The average score rounded to two decimal places.
     */
    public double calculateReviewerAverageScore() {
        if (reviews.isEmpty()) return 0.0;
        double sum = reviews.stream().mapToDouble(r -> r.getGrade() == Grade.ACCEPT ? 1 : 0).sum();
        return Math.round((sum / reviews.size()) * 100.0) / 100.0;
    }
}

/**
 * Represents a paper with a title, type, and list of reviews.
 */
class Paper {
    private String title;
    private PaperType type;
    private Author author;
    private List<Review> reviews;

public Paper() {
        this.reviews = new ArrayList<>();
    }
    public Paper(String title, PaperType type) {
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

    public PaperType getType() {
        return type;
    }

    public void setType(PaperType type) {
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

    /**
     * Adds a review to the paper.
     * @param review The review to be added.
     */
    public void addReview(Review review) {
        reviews.add(review);
        review.setPaper(this); // Maintain back-reference
    }

    /**
     * Checks if all reviews for the paper are consistent (all Accept or all Reject).
     * @return True if all reviews are consistent, false otherwise.
     */
    public boolean areAllReviewsConsistent() {
        if (reviews.isEmpty()) return false;
        Grade firstGrade = reviews.get(0).getGrade();
        return reviews.stream().allMatch(r -> r.getGrade() == firstGrade);
    }
}

/**
 * Represents a review with feedback, grade, and submission status.
 */
class Review {
    private String feedback;
    private Grade grade;
    private boolean isSubmitted;
    private Reviewer reviewer;
    private Paper paper;

public Review() {
    }
    public Review(String feedback, Grade grade, boolean isSubmitted) {
        this.feedback = feedback;
        this.grade = grade;
        this.isSubmitted = isSubmitted;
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
        return isSubmitted;
    }

    public void setSubmitted(boolean submitted) {
        isSubmitted = submitted;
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
 * Enum representing the type of a paper.
 */
enum PaperType {
    RESEARCH, EXPERIENCE_REPORT
}

/**
 * Represents the chair who makes final decisions on papers.
 */
class Chair extends User {
public Chair() {
    }
    public Chair(String name) {
        super(name);
    }

    /**
     * Calculates the acceptance rate of papers for an author.
     * @param author The author whose acceptance rate is to be calculated.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate(Author author) {
        List<Paper> papers = author.getPapers();
        if (papers.isEmpty()) return 0.0;
        long acceptedCount = papers.stream()
                .filter(p -> p.areAllReviewsConsistent() && p.getReviews().get(0).getGrade() == Grade.ACCEPT)
                .count();
        double rate = (double) acceptedCount / papers.size();
        return Math.round(rate * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:55:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
