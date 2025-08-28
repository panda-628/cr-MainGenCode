import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the review system. This is a base class for authors and reviewers.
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
    private List<Paper> submittedPapers = new ArrayList<>();

public Author() {
    }
    public Author(String name) {
        super(name);
    }

    /**
     * Submit a paper.
     * @param paper The paper to be submitted.
     */
    public void submitPaper(Paper paper) {
        submittedPapers.add(paper);
        paper.setAuthor(this);
    }

    /**
     * Count the total number of papers submitted by this author.
     * @return The number of submitted papers.
     */
    public int countPapersSubmitted() {
        return submittedPapers.size();
    }

    /**
     * Calculate the acceptance rate of papers for this author.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int acceptedCount = 0;
        for (Paper paper : submittedPapers) {
            if (paper.getFinalDecision() == Review.Decision.ACCEPT) {
                acceptedCount++;
            }
        }
        return submittedPapers.isEmpty() ? 0.0 : Math.round((double) acceptedCount / submittedPapers.size() * 100.0) / 100.0;
    }
}

/**
 * Represents a paper that can be reviewed.
 */
class Paper {
    private String title;
    private boolean isResearchPaper;
    private List<Review> reviews = new ArrayList<>();
    private Review.Decision finalDecision;

    public Paper(String title, boolean isResearchPaper) {
        this.title = title;
        this.isResearchPaper = isResearchPaper;
    }

    public String getTitle() {
        return title;
    }

    public boolean isResearchPaper() {
        return isResearchPaper;
    }

    public void addReview(Review review) {
        reviews.add(review);
        review.setPaper(this);
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public Review.Decision getFinalDecision() {
        return finalDecision;
    }

    public void setFinalDecision(Review.Decision finalDecision) {
        this.finalDecision = finalDecision;
    }
}

/**
 * Represents a review for a paper.
 */
class Review {
 enum Decision {
        ACCEPT, REJECT
    }

    private Paper paper;
    private Decision decision;
    private String feedback;

public Review() {
    }
    public Review(Decision decision, String feedback) {
        this.decision = decision;
        this.feedback = feedback;
    }

    public Paper getPaper() {
        return paper;
    }

    public void setPaper(Paper paper) {
        this.paper = paper;
    }

    public Decision getDecision() {
        return decision;
    }

    public String getFeedback() {
        return feedback;
    }
}

/**
 * Represents a reviewer who reviews papers.
 */
class Reviewer extends User {
    private List<Review> reviews = new ArrayList<>();

public Reviewer() {
    }
    public Reviewer(String name) {
        super(name);
    }

    /**
     * Add a review to this reviewer.
     * @param review The review to be added.
     */
    public void addReview(Review review) {
        reviews.add(review);
        review.setPaper(review.getPaper());
    }

    /**
     * Calculate the number of unsubmitted reviews for this reviewer.
     * @return The count of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        int unsubmittedCount = 0;
        for (Review review : reviews) {
            if (review.getDecision() == null) { // Assuming null means unsubmitted
                unsubmittedCount++;
            }
        }
        return unsubmittedCount;
    }

    /**
     * Calculate the average score based on historical grades.
     * @return The average score rounded to two decimal places.
     */
    public double calculateAverageScore() {
        int acceptCount = 0;
        int totalReviews = reviews.size();
        
        for (Review review : reviews) {
            if (review.getDecision() == Review.Decision.ACCEPT) {
                acceptCount++;
            }
        }
        
        return totalReviews == 0 ? 0.0 : Math.round((double) acceptCount / totalReviews * 100.0) / 100.0;
    }
}

/**
 * Represents the chair of the review process.
 */
class Chair extends User {

public Chair() {
    }
    public Chair(String name) {
        super(name);
    }

    /**
     * Check if all reviews for a paper have the same decision.
     * @param paper The paper to check reviews for.
     * @return True if all reviews are the same, otherwise false.
     */
    public boolean checkAllReviewsSameDecision(Paper paper) {
        List<Review> reviews = paper.getReviews();
        if (reviews.isEmpty()) return false;

        Review.Decision firstDecision = reviews.get(0).getDecision();
        for (Review review : reviews) {
            if (review.getDecision() != firstDecision) {
                return false;
            }
        }
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:39:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\OPRS_sample1\src\FJC.java:39: 错误: 找不到符号
        paper.setAuthor(this);
             ^
  符号:   方法 setAuthor(Author)
  位置: 类型为Paper的变量 paper
1 个错误
=== END COMPILE LOG ===*/
