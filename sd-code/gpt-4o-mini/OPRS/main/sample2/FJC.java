import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a user in the system, which can be an author or a reviewer.
 */
class User {
    private String name;
    private List<Paper> submittedPapers;
    private List<Review> reviews;

public User() {
        this.submittedPapers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }
    public User(String name) {
        this.name = name;
        this.submittedPapers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Paper> getSubmittedPapers() {
        return submittedPapers;
    }

    public void submitPaper(Paper paper) {
        submittedPapers.add(paper);
        paper.setAuthor(this);
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void addReview(Review review) {
        reviews.add(review);
    }

    /**
     * Count the total number of papers submitted by the author.
     * @return total count of submitted papers.
     */
    public int countSubmittedPapers() {
        return submittedPapers.size();
    }

    /**
     * Calculate the acceptance rate of papers for the author.
     * @return acceptance rate as a double rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int acceptedCount = 0;
        for (Paper paper : submittedPapers) {
            if (paper.isAccepted()) {
                acceptedCount++;
            }
        }
        return submittedPapers.isEmpty() ? 0.0 : Math.round((double) acceptedCount / submittedPapers.size() * 100.0) / 100.0;
    }
}

/**
 * Represents a paper in the review system.
 */
class Paper {
    private String title;
    private String type; // "research" or "experience"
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

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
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
     * Check if all reviews are either exclusively Accept or exclusively Reject.
     * @return true if all reviews are the same, false otherwise.
     */
    public boolean areAllReviewsSame() {
        if (reviews.isEmpty()) return false;
        boolean allAccept = reviews.stream().allMatch(r -> r.getGrade() == Grade.ACCEPT);
        boolean allReject = reviews.stream().allMatch(r -> r.getGrade() == Grade.REJECT);
        return allAccept || allReject;
    }

    /**
     * Check if the paper is accepted based on reviews.
     * @return true if accepted, false otherwise.
     */
    public boolean isAccepted() {
        return reviews.stream().anyMatch(r -> r.getGrade() == Grade.ACCEPT);
    }
}

/**
 * Represents a review of a paper.
 */
class Review {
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

    public Paper getPaper() {
        return paper;
    }

    public void setPaper(Paper paper) {
        this.paper = paper;
    }
}

/**
 * Enum to represent the possible grades for a review.
 */
enum Grade {
    ACCEPT, REJECT
}

/**
 * Represents the chair of the review system who makes final decisions on papers.
 */
class Chair {
    private String name;

public Chair() {
    }
    public Chair(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Check if all reviews for a paper are either exclusively Accept or exclusively Reject.
     * @param paper the paper to check reviews for.
     * @return true if all reviews are the same, false otherwise.
     */
    public boolean allReviewsSame(Paper paper) {
        return paper.areAllReviewsSame();
    }
    
    /**
     * Calculate the number of unsubmitted reviews for a given reviewer.
     * @param reviewer the reviewer to check.
     * @return the count of unsubmitted reviews.
     */
    public int countUnsubmittedReviews(User reviewer) {
        return (int) reviewer.getReviews().stream().filter(r -> r.getGrade() == null).count();
    }
    
    /**
     * Convert a reviewer's historical grades into a numerical average score.
     * @param reviewer the reviewer to calculate the score for.
     * @return the average score rounded to two decimal places.
     */
    public double calculateAverageScore(User reviewer) {
        long acceptedCount = reviewer.getReviews().stream().filter(r -> r.getGrade() == Grade.ACCEPT).count();
        long totalCount = reviewer.getReviews().size();
        return totalCount == 0 ? 0.0 : Math.round((double) acceptedCount / totalCount * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:56:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
