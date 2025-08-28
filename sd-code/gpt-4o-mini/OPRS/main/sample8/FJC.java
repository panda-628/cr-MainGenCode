import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the review system.
 */
class User {
    private String name;
    private List<Paper> papersSubmitted = new ArrayList<>();
    private List<Review> reviews = new ArrayList<>();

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

    public List<Paper> getPapersSubmitted() {
        return papersSubmitted;
    }

    public void setPapersSubmitted(List<Paper> papersSubmitted) {
        this.papersSubmitted = papersSubmitted;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    /**
     * Counts the total number of papers submitted by the user.
     * @return The total number of papers submitted.
     */
    public int countSubmittedPapers() {
        return papersSubmitted.size();
    }
}

/**
 * Represents a paper in the review system.
 */
class Paper {
    private String title;
    private String type; // Can be "Research" or "Experience Report"
    private List<Review> reviews = new ArrayList<>();

public Paper() {
    }
    public Paper(String title, String type) {
        this.title = title;
        this.type = type;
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

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    /**
     * Checks if all reviews for this paper are either exclusively Accept or exclusively Reject.
     * @return true if all reviews are the same, otherwise false.
     */
    public boolean areAllReviewsSame() {
        if (reviews.isEmpty()) return false;

        boolean allAccept = reviews.stream().allMatch(r -> r.getGrade() == Review.Grade.ACCEPT);
        boolean allReject = reviews.stream().allMatch(r -> r.getGrade() == Review.Grade.REJECT);
        return allAccept || allReject;
    }
}

/**
 * Represents a review submitted for a paper.
 */
class Review {
 enum Grade {
        ACCEPT, REJECT
    }

    private String feedback;
    private Grade grade;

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
}

/**
 * Manages the review system functionalities.
 */
class ReviewSystem {
    private List<User> users = new ArrayList<>();
    private List<Paper> papers = new ArrayList<>();

public ReviewSystem() {
    }
    public void addUser(User user) {
        users.add(user);
    }

    public void submitPaper(User author, Paper paper) {
        author.getPapersSubmitted().add(paper);
        papers.add(paper);
    }

    public void assignReview(User reviewer, Paper paper, Review review) {
        paper.getReviews().add(review);
        reviewer.getReviews().add(review);
    }

    /**
     * Calculates the number of unsubmitted reviews for a given reviewer.
     * @param reviewer The reviewer whose unsubmitted reviews are counted.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews(User reviewer) {
        long count = reviewer.getReviews().stream().filter(review -> review.getFeedback() == null).count();
        return (int) count;
    }

    /**
     * Calculates the acceptance rate of papers for the specified author.
     * @param author The author whose acceptance rate is calculated.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate(User author) {
        int totalPapers = author.countSubmittedPapers();
        if (totalPapers == 0) return 0.0;

        long acceptedCount = author.getPapersSubmitted().stream()
            .flatMap(paper -> paper.getReviews().stream())
            .filter(review -> review.getGrade() == Review.Grade.ACCEPT).count();

        double acceptanceRate = (double) acceptedCount / totalPapers;
        return Math.round(acceptanceRate * 100.0) / 100.0; // Round to two decimal places
    }

    /**
     * Converts a reviewer's historical grades into a numerical average score.
     * @param reviewer The reviewer whose grades are averaged.
     * @return The average score rounded to two decimal places.
     */
    public double calculateAverageScore(User reviewer) {
        int totalReviews = reviewer.getReviews().size();
        if (totalReviews == 0) return 0.0;

        double score = reviewer.getReviews().stream().mapToDouble(review -> {
            return review.getGrade() == Review.Grade.ACCEPT ? 1.0 : 0.0;
        }).average().orElse(0.0);

        return Math.round(score * 100.0) / 100.0; // Round to two decimal places
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:58:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
