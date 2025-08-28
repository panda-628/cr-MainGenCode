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
 * Represents a paper submitted by an author.
 */
class Paper {
    private String title;
    private String type; // "Research" or "Experience Report"
    private List<Review> reviews = new ArrayList<>();
    private boolean finalDecisionMade = false;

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

    public void addReview(Review review) {
        reviews.add(review);
    }

    public boolean isFinalDecisionMade() {
        return finalDecisionMade;
    }

    public void setFinalDecisionMade(boolean finalDecisionMade) {
        this.finalDecisionMade = finalDecisionMade;
    }

    /**
     * Checks if all reviews for this paper are either exclusively Accept or Reject.
     * @return true if all reviews are consistent, false otherwise.
     */
    public boolean areReviewsConsistent() {
        if (reviews.isEmpty()) {
            return false;
        }
        boolean firstGrade = reviews.get(0).isAccepted();
        for (Review review : reviews) {
            if (review.isAccepted() != firstGrade) {
                return false;
            }
        }
        return true;
    }
}

/**
 * Represents a review submitted by a reviewer for a paper.
 */
class Review {
    private String feedback;
    private boolean accepted; // true for Accept, false for Reject

public Review() {
    }
    public Review(String feedback, boolean accepted) {
        this.feedback = feedback;
        this.accepted = accepted;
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
}

/**
 * Represents an author who submits papers.
 */
class Author extends User {
    private List<Paper> submittedPapers = new ArrayList<>();

public Author() {
    }
    public Author(String name) {
        super(name);
    }

    public List<Paper> getSubmittedPapers() {
        return submittedPapers;
    }

    public void addPaper(Paper paper) {
        submittedPapers.add(paper);
    }

    /**
     * Counts the total number of papers submitted by this author.
     * @return the total number of submitted papers.
     */
    public int countSubmittedPapers() {
        return submittedPapers.size();
    }

    /**
     * Calculates the acceptance rate of papers for this author.
     * @return the acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int acceptedCount = 0;
        for (Paper paper : submittedPapers) {
            if (paper.isFinalDecisionMade() && paper.areReviewsConsistent() && paper.getReviews().get(0).isAccepted()) {
                acceptedCount++;
            }
        }
        return Math.round((double) acceptedCount / submittedPapers.size() * 100.0) / 100.0;
    }
}

/**
 * Represents a reviewer who reviews papers.
 */
class Reviewer extends User {
    private List<Paper> assignedPapers = new ArrayList<>();
    private List<Review> submittedReviews = new ArrayList<>();

public Reviewer() {
    }
    public Reviewer(String name) {
        super(name);
    }

    public List<Paper> getAssignedPapers() {
        return assignedPapers;
    }

    public void assignPaper(Paper paper) {
        assignedPapers.add(paper);
    }

    public List<Review> getSubmittedReviews() {
        return submittedReviews;
    }

    public void submitReview(Review review) {
        submittedReviews.add(review);
    }

    /**
     * Calculates the number of unsubmitted reviews for this reviewer.
     * @return the count of unsubmitted reviews.
     */
    public int countUnsubmittedReviews() {
        return assignedPapers.size() - submittedReviews.size();
    }

    /**
     * Converts the reviewer's historical grades into a numerical average score.
     * @return the average score rounded to two decimal places.
     */
    public double calculateReviewerGradeAverage() {
        if (submittedReviews.isEmpty()) {
            return 0.0;
        }
        int totalScore = 0;
        for (Review review : submittedReviews) {
            totalScore += review.isAccepted() ? 1 : 0;
        }
        return Math.round((double) totalScore / submittedReviews.size() * 100.0) / 100.0;
    }
}

/**
 * Represents the program chair who makes final decisions on papers.
 */
class Chair extends User {
public Chair() {
    }
    public Chair(String name) {
        super(name);
    }

    /**
     * Makes the final decision for a paper based on reviews.
     * @param paper the paper to decide on.
     * @return a message indicating the decision made.
     */
    public String makeFinalDecision(Paper paper) {
        if (paper.areReviewsConsistent()) {
            paper.setFinalDecisionMade(true);
            return "Final decision made: " + (paper.getReviews().get(0).isAccepted() ? "Accept" : "Reject");
        } else {
            return "Cannot make final decision: Reviews are inconsistent.";
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:44:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
