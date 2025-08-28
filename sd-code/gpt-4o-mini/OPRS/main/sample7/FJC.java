import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the review system, which can be an author, reviewer, or co-chair.
 */
class User {
    private String name;
    private List<Paper> papers;
    private List<Review> reviews;

public User() {
        this.papers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }
    public User(String name) {
        this.name = name;
        this.papers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void submitPaper(Paper paper) {
        papers.add(paper);
    }

    /**
     * Counts the number of unsubmitted reviews for this user.
     * @return The number of unsubmitted reviews.
     */
    public int getUnsubmittedReviews() {
        int count = 0;
        for (Review review : reviews) {
            if (!review.isSubmitted()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the total number of papers submitted by this user.
     * @return The number of submitted papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of papers for this user.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int acceptedCount = 0;
        for (Paper paper : papers) {
            if (paper.isAccepted()) {
                acceptedCount++;
            }
        }
        return papers.isEmpty() ? 0.0 : Math.round((double) acceptedCount / papers.size() * 100.0) / 100.0;
    }

    public void addReview(Review review) {
        reviews.add(review);
    }
}

/**
 * Represents a paper in the review system.
 */
class Paper {
    private String title;
    private String type; // "Research" or "Experience"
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

    public void addReview(Review review) {
        reviews.add(review);
    }

    /**
     * Checks if all reviews for this paper are either exclusively Accept or exclusively Reject.
     * @return true if all reviews are consistent, false otherwise.
     */
    public boolean areAllReviewsConsistent() {
        if (reviews.isEmpty()) return false;
        boolean isAccept = reviews.get(0).isAccepted();
        for (Review review : reviews) {
            if (review.isAccepted() != isAccept) {
                return false;
            }
        }
        return true;
    }

    public boolean isAccepted() {
        return reviews.stream().filter(Review::isAccepted).count() > reviews.size() / 2;
    }
}

/**
 * Represents a review for a paper.
 */
class Review {
    private String feedback;
    private boolean accepted; // true for Accept, false for Reject
    private boolean submitted;

public Review() {
    }
    public Review(String feedback, boolean accepted) {
        this.feedback = feedback;
        this.accepted = accepted;
        this.submitted = false; // Initially not submitted
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public boolean isAccepted() {
        return accepted;
    }

    public void setAccepted(boolean accepted) {
        this.accepted = accepted;
    }

    public boolean isSubmitted() {
        return submitted;
    }

    public void submit() {
        this.submitted = true;
    }
}

/**
 * Represents the chair who makes final decisions on papers.
 */
class Chair {
    /**
     * Makes a final decision on the paper based on reviews.
     * @param paper The paper to be decided upon.
     * @return A message indicating the decision made.
     */
public Chair() {
    }
    public String makeFinalDecision(Paper paper) {
        if (paper.areAllReviewsConsistent()) {
            return paper.isAccepted() ? "Paper accepted." : "Paper rejected.";
        }
        return "Decision pending. Reviews are inconsistent.";
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:55:49
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
