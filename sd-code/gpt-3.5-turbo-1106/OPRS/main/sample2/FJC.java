import java.util.ArrayList;
import java.util.List;

/**
 * Class to represent a User in the review system.
 */
 class User {
    private String name;

public User() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Class to represent a Paper in the review system.
 */
 class Paper {
    private String title;
    private boolean isResearchPaper;
    private List<Review> reviews;
    private User author;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isResearchPaper() {
        return isResearchPaper;
    }

    public void setResearchPaper(boolean researchPaper) {
        isResearchPaper = researchPaper;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
        this.author = author;
    }

    /**
     * Check if all reviews for the paper are either exclusively Accept or exclusively Reject.
     * @return Boolean value indicating the result.
     */
    public boolean checkAllReviewsDecision() {
        // Implementation of logic
        return true;
    }
}

/**
 * Class to represent a Review in the review system.
 */
 class Review {
    private String feedback;
    private boolean isAccepted;
    private User reviewer;

public Review() {
    }
    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public boolean isAccepted() {
        return isAccepted;
    }

    public void setAccepted(boolean accepted) {
        isAccepted = accepted;
    }

    public User getReviewer() {
        return reviewer;
    }

    public void setReviewer(User reviewer) {
        this.reviewer = reviewer;
    }
}

/**
 * Class to manage the review system.
 */
 class ReviewSystem {
    private List<User> users;
    private List<Paper> papers;

public ReviewSystem() {
    }
    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public List<Paper> getPapers() {
        return papers;
    }

    public void setPapers(List<Paper> papers) {
        this.papers = papers;
    }

    /**
     * Calculate the number of unsubmitted reviews for a given reviewer.
     * @param reviewer The reviewer for whom the calculation is done.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews(User reviewer) {
        // Implementation of logic
        return 0;
    }

    /**
     * Count the total number of papers submitted by an author.
     * @param author The author for whom the calculation is done.
     * @return The total number of papers submitted by the author.
     */
    public int countTotalPapersSubmitted(User author) {
        // Implementation of logic
        return 0;
    }

    /**
     * Calculate the acceptance rate of papers for an author.
     * @param author The author for whom the calculation is done.
     * @return The acceptance rate of papers for the author.
     */
    public double calculateAcceptanceRate(User author) {
        // Implementation of logic
        return 0.0;
    }

    /**
     * Convert a reviewer's historical grades (Accept = 1, Reject = 0) into a numerical average score between 0.0 and 1.0.
     * @param reviewer The reviewer for whom the calculation is done.
     * @return The numerical average score.
     */
    public double convertToNumericalAverageScore(User reviewer) {
        // Implementation of logic
        return 0.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:47:50
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
