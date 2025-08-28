import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the system, who can be an author or reviewer.
 */
class User {
    private String name;
    private List<Paper> submittedPapers = new ArrayList<>();
    private List<Review> reviews = new ArrayList<>();

public User() {
    }
    public User(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public List<Paper> getSubmittedPapers() {
        return submittedPapers;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    /**
     * Count the total number of papers submitted by this author.
     * @return The total number of submitted papers.
     */
    public int countSubmittedPapers() {
        return submittedPapers.size();
    }

    /**
     * Calculate the acceptance rate of papers for this author.
     * @return The acceptance rate as a double rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        if (submittedPapers.isEmpty()) {
            return 0.0;
        }
        int acceptedCount = (int) submittedPapers.stream().filter(Paper::isAccepted).count();
        return Math.round((double) acceptedCount / submittedPapers.size() * 100.0) / 100.0;
    }

    public void submitPaper(Paper paper) {
        submittedPapers.add(paper);
        paper.setAuthor(this);
    }

    public void addReview(Review review) {
        reviews.add(review);
    }
}

/**
 * Represents a paper submitted by an author.
 */
class Paper {
    private String title;
    private boolean isResearchPaper;
    private User author;
    private List<Review> reviews = new ArrayList<>();

    public Paper(String title, boolean isResearchPaper) {
        this.title = title;
        this.isResearchPaper = isResearchPaper;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public boolean isResearchPaper() {
        return isResearchPaper;
    }

    public User getAuthor() {
        return author;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setAuthor(User author) {
        this.author = author;
    }

    public void addReview(Review review) {
        reviews.add(review);
        review.setPaper(this);
    }

    /**
     * Check if all reviews for this paper are either exclusively Accept or exclusively Reject.
     * @return true if all reviews are Accept or all are Reject; false otherwise.
     */
    public boolean areAllReviewsConsistent() {
        if (reviews.isEmpty()) {
            return true; // No reviews, considered consistent
        }
        boolean allAccept = reviews.stream().allMatch(review -> review.getGrade() == Review.Grade.ACCEPT);
        boolean allReject = reviews.stream().allMatch(review -> review.getGrade() == Review.Grade.REJECT);
        return allAccept || allReject;
    }
}

/**
 * Represents a review given to a paper.
 */
class Review {
 enum Grade { ACCEPT, REJECT }

    private Paper paper;
    private Grade grade;
    private String feedback;

public Review() {
    }
    public Review(Paper paper, Grade grade, String feedback) {
        this.paper = paper;
        this.grade = grade;
        this.feedback = feedback;
    }

    // Getters and Setters
    public Paper getPaper() {
        return paper;
    }

    public Grade getGrade() {
        return grade;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setPaper(Paper paper) {
        this.paper = paper;
    }
}

/**
 * Represents the chair managing the review process.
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

    /**
     * Calculate the number of unsubmitted reviews for a given reviewer.
     * @param reviewer The reviewer to check.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews(User reviewer) {
        return (int) reviewer.getReviews().stream().filter(review -> review.getGrade() == null).count();
    }

    /**
     * Make a final decision on a paper based on all reviews.
     * @param paper The paper to make a decision on.
     * @return The decision message.
     */
    public String makeFinalDecision(Paper paper) {
        if (paper.areAllReviewsConsistent()) {
            if (paper.getReviews().get(0).getGrade() == Review.Grade.ACCEPT) {
                return "The paper '" + paper.getTitle() + "' is accepted.";
            } else {
                return "The paper '" + paper.getTitle() + "' is rejected.";
            }
        }
        return "The paper '" + paper.getTitle() + "' has inconsistent reviews.";
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:39:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\OPRS_sample4\src\FJC.java:45: 错误: 方法引用无效
        int acceptedCount = (int) submittedPapers.stream().filter(Paper::isAccepted).count();
                                                                  ^
  找不到符号
    符号:   方法 isAccepted(T)
    位置: 类 Paper
  其中, T是类型变量:
    T扩展已在接口 Stream中声明的Object
1 个错误
=== END COMPILE LOG ===*/
