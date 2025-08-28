import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the review system, which can be an author, reviewer, or chair.
 */
class User {
    private String name;
    private List<Paper> papersSubmitted;
    private List<Review> reviewsAssigned;

public User() {
        this.papersSubmitted = new ArrayList<>();
        this.reviewsAssigned = new ArrayList<>();
    }
    public User(String name) {
        this.name = name;
        this.papersSubmitted = new ArrayList<>();
        this.reviewsAssigned = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Paper> getPapersSubmitted() {
        return papersSubmitted;
    }

    public List<Review> getReviewsAssigned() {
        return reviewsAssigned;
    }

    public void submitPaper(Paper paper) {
        papersSubmitted.add(paper);
        paper.addAuthor(this);
    }

    public void assignReview(Review review) {
        reviewsAssigned.add(review);
        review.setReviewer(this);
    }

    /**
     * Counts the total number of papers submitted by this author.
     * @return The total number of papers submitted by the author.
     */
    public int countSubmittedPapers() {
        return papersSubmitted.size();
    }

    /**
     * Calculates the acceptance rate of papers for this author.
     * @return The acceptance rate as a double rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int acceptedCount = 0;
        for (Paper paper : papersSubmitted) {
            if (paper.isAccepted()) {
                acceptedCount++;
            }
        }
        return papersSubmitted.isEmpty() ? 0.0 
                : Math.round((double) acceptedCount / papersSubmitted.size() * 100.0) / 100.0;
    }
}

/**
 * Represents a paper that can be submitted for review.
 */
class Paper {
    private String title;
    private boolean isResearchPaper;
    private List<Review> reviews;
    private boolean isAccepted;

    public Paper(String title, boolean isResearchPaper) {
        this.title = title;
        this.isResearchPaper = isResearchPaper;
        this.reviews = new ArrayList<>();
        this.isAccepted = false;
    }

    public String getTitle() {
        return title;
    }

    public boolean isResearchPaper() {
        return isResearchPaper;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public boolean isAccepted() {
        return isAccepted;
    }

    public void addReview(Review review) {
        reviews.add(review);
    }

    public void setDecision(boolean isAccepted) {
        this.isAccepted = isAccepted;
    }

    /**
     * Checks if all reviews for this paper are either exclusively Accept or exclusively Reject.
     * @return true if all reviews are Accept or all are Reject, false otherwise.
     */
    public boolean areAllReviewsFinalized() {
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

    private User reviewer;
    private Paper paper;
    private String feedback;
    private Grade grade;

public Review() {
    }
    public Review(Paper paper, String feedback) {
        this.paper = paper;
        this.feedback = feedback;
        this.grade = null; // Not yet graded
    }

    public User getReviewer() {
        return reviewer;
    }

    public void setReviewer(User reviewer) {
        this.reviewer = reviewer;
        reviewer.assignReview(this);
    }

    public String getFeedback() {
        return feedback;
    }

    public Grade getGrade() {
        return grade;
    }

    public void submitReview(Grade grade) {
        this.grade = grade;
        paper.addReview(this);
    }
}

/**
 * Represents the chair of the review process.
 */
class Chair {
    /**
     * Calculates the number of unsubmitted reviews for a given reviewer.
     * @param reviewer The reviewer for whom to calculate unsubmitted reviews.
     * @return The number of unsubmitted reviews.
     */
public Chair() {
    }
    public int calculateUnsubmittedReviews(User reviewer) {
        int count = 0;
        for (Review review : reviewer.getReviewsAssigned()) {
            if (review.getGrade() == null) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:39:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\OPRS_sample3\src\FJC.java:32: 错误: 找不到符号
        paper.addAuthor(this);
             ^
  符号:   方法 addAuthor(User)
  位置: 类型为Paper的变量 paper
1 个错误
=== END COMPILE LOG ===*/
