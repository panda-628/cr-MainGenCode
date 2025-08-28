import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;

/**
 * Represents a user in the review system (either an author or a reviewer).
 */
class User {
    private String name;
    private List<Paper> submittedPapers;

public User() {
        this.submittedPapers = new ArrayList<>();
    }
    public User(String name) {
        this.name = name;
        this.submittedPapers = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void submitPaper(Paper paper) {
        submittedPapers.add(paper);
        paper.setAuthor(this);
    }

    public int countSubmittedPapers() {
        return submittedPapers.size();
    }

    public List<Paper> getSubmittedPapers() {
        return new ArrayList<>(submittedPapers);
    }
}

/**
 * Represents a paper submitted for review.
 */
class Paper {
    private String title;
    private String type; // e.g., "Research" or "Experience Report"
    private User author;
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

    public void setAuthor(User author) {
        this.author = author;
    }

    public void addReview(Review review) {
        reviews.add(review);
        review.setPaper(this);
    }

    public List<Review> getReviews() {
        return new ArrayList<>(reviews);
    }

    public boolean areReviewsConsistent() {
        if (reviews.isEmpty()) return false;

        boolean allAccept = reviews.stream().allMatch(r -> r.getGrade() == Review.Grade.ACCEPT);
        boolean allReject = reviews.stream().allMatch(r -> r.getGrade() == Review.Grade.REJECT);
        return allAccept || allReject;
    }
}

/**
 * Represents a review for a paper.
 */
class Review {
 enum Grade { ACCEPT, REJECT }

    private String feedback;
    private Grade grade;
    private Paper paper;

public Review() {
    }
    public Review(String feedback, Grade grade) {
        this.feedback = feedback;
        this.grade = grade;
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

    public void setPaper(Paper paper) {
        this.paper = paper;
    }
}

/**
 * Represents the chairperson managing final decisions on papers.
 */
class Chair {
public Chair() {
    }
    public String makeFinalDecision(Paper paper) {
        if (paper.areReviewsConsistent()) {
            return "Final decision can be made.";
        } else {
            return "Cannot make final decision, reviews are inconsistent.";
        }
    }
}

/**
 * Utility methods for reviews and authors.
 */
class ReviewSystemUtils {

    /**
     * Calculate the number of unsubmitted reviews for a given reviewer.
     * @param reviewer The user who is reviewing papers.
     * @return The number of unsubmitted reviews.
     */
public ReviewSystemUtils() {
    }
    public static int calculateUnsubmittedReviews(User reviewer) {
        return (int) reviewer.getSubmittedPapers().stream()
                .flatMap(paper -> paper.getReviews().stream())
                .filter(review -> review.getGrade() == null)
                .count();
    }

    /**
     * Calculate the acceptance rate of papers for an author.
     * @param author The author whose acceptance rate is to be calculated.
     * @return The acceptance rate rounded to two decimal places.
     */
    public static double calculateAcceptanceRate(User author) {
        int totalPapers = author.countSubmittedPapers();
        if (totalPapers == 0) return 0.0;

        long acceptedPapers = author.getSubmittedPapers().stream()
                .flatMap(paper -> paper.getReviews().stream())
                .filter(review -> review.getGrade() == Review.Grade.ACCEPT)
                .count();

        return Math.round((double) acceptedPapers / totalPapers * 100.0) / 100.0;
    }

    /**
     * Convert a reviewer's historical grades into a numerical average score.
     * @param reviewer The user whose reviews are to be averaged.
     * @return The average score rounded to two decimal places.
     */
    public static double convertGradesToAverageScore(User reviewer) {
        List<Review> allReviews = reviewer.getSubmittedPapers().stream()
                .flatMap(paper -> paper.getReviews().stream())
                .toList();

        if (allReviews.isEmpty()) return 0.0;

        OptionalDouble average = allReviews.stream()
                .mapToInt(review -> review.getGrade() == Review.Grade.ACCEPT ? 1 : 0)
                .average();

        return Math.round(average.orElse(0.0) * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:57:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
