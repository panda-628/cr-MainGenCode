import java.util.*;

/**
 * Represents a User in the system, which can be an author, reviewer, or co-chair.
 */
 class User {
    private String name;
    private List<Paper> papers = new ArrayList<>();

    // Getter and Setter for name
public User() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for papers
    public List<Paper> getPapers() {
        return papers;
    }

    public void addPaper(Paper paper) {
        papers.add(paper);
    }

    public void removePaper(Paper paper) {
        papers.remove(paper);
    }
}

/**
 * Represents a Paper in the system.
 */
 class Paper {
    private String title;
    private PaperType type;
    private List<Review> reviews = new ArrayList<>();

    // Getter and Setter for title
public Paper() {
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // Getter and Setter for type
    public PaperType getType() {
        return type;
    }

    public void setType(PaperType type) {
        this.type = type;
    }

    // Getter and Setter for reviews
    public List<Review> getReviews() {
        return reviews;
    }

    public void addReview(Review review) {
        reviews.add(review);
    }

    public void removeReview(Review review) {
        reviews.remove(review);
    }

    /**
     * Checks if all reviews for the paper are submitted.
     * @return true if all reviews are submitted, false otherwise
     */
    public boolean isAllReviewsSubmitted() {
        return reviews.stream().allMatch(Review::isSubmitted);
    }

    /**
     * Checks if all reviews for the paper are either exclusively Accept or exclusively Reject.
     * @return true if all reviews are either exclusively Accept or exclusively Reject, false otherwise
     */
    public boolean isAllReviewsAcceptOrReject() {
        int acceptCount = (int) reviews.stream().filter(review -> "Accept".equals(review.getGrade())).count();
        int rejectCount = (int) reviews.stream().filter(review -> "Reject".equals(review.getGrade())).count();
        return (acceptCount == reviews.size() || rejectCount == reviews.size());
    }

    /**
     * Calculates the number of unsubmitted reviews for a given reviewer.
     * @param reviewer the reviewer to check
     * @return the number of unsubmitted reviews for the reviewer
     */
    public int getNumberOfUnsubmittedReviews(Reviewer reviewer) {
        return (int) reviews.stream().filter(review -> !review.isSubmitted() && review.getReviewer().equals(reviewer)).count();
    }

    /**
     * Calculates the acceptance rate of papers for the author.
     * @return the acceptance rate rounded to two decimal places
     */
    public double getAcceptanceRate() {
        int totalPapers = reviews.size();
        int acceptedPapers = (int) reviews.stream().filter(review -> "Accept".equals(review.getGrade())).count();
        return totalPapers > 0 ? Math.round((double) acceptedPapers / totalPapers * 100.0) / 100.0 : 0.0;
    }
}

/**
 * Enum representing the type of paper.
 */
 enum PaperType {
    RESEARCH,
    EXPERIENCE_REPORT
}

/**
 * Represents a Review in the system.
 */
 class Review {
    private Reviewer reviewer;
    private String grade;
    private String feedback;
    private boolean submitted = false;

    // Getter and Setter for reviewer
public Review() {
    }
    public Reviewer getReviewer() {
        return reviewer;
    }

    public void setReviewer(Reviewer reviewer) {
        this.reviewer = reviewer;
    }

    // Getter and Setter for grade
    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    // Getter and Setter for feedback
    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    // Getter and Setter for submitted
    public boolean isSubmitted() {
        return submitted;
    }

    public void setSubmitted(boolean submitted) {
        this.submitted = submitted;
    }
}

/**
 * Represents a Reviewer in the system.
 */
 class Reviewer {
    private String name;
    private List<Review> reviews = new ArrayList<>();

    // Getter and Setter for name
public Reviewer() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for reviews
    public List<Review> getReviews() {
        return reviews;
    }

    public void addReview(Review review) {
        reviews.add(review);
    }

    public void removeReview(Review review) {
        reviews.remove(review);
    }
}

/**
 * Represents a Chair in the system.
 */
 class Chair {
    private List<Paper> papers = new ArrayList<>();

    // Getter and Setter for papers
public Chair() {
    }
    public List<Paper> getPapers() {
        return papers;
    }

    public void addPaper(Paper paper) {
        papers.add(paper);
    }

    public void removePaper(Paper paper) {
        papers.remove(paper);
    }

    /**
     * Makes the final decision for a paper based on the reviews.
     * @param paper the paper to make a decision for
     * @return a string message indicating the final decision
     */
    public String makeFinalDecision(Paper paper) {
        if (paper.isAllReviewsAcceptOrReject()) {
            return paper.getReviews().stream()
                    .filter(review -> "Accept".equals(review.getGrade()))
                    .count() > 0 ? "Accept" : "Reject";
        }
        return "Decision not possible yet";
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:10:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
