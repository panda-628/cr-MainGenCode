/**
 * Represents a User in the review system.
 */
 class User {
    private String name;

    // Getter and setter for name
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
 * Represents a Paper in the review system.
 */
 class Paper {
    private String title;
    private boolean isResearchPaper;
    private List<Reviewer> reviewers;
    private List<Review> reviews;

    // Getter and setter for title and isResearchPaper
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

    // Getter and setter for reviewers
    public List<Reviewer> getReviewers() {
        return reviewers;
    }

    public void setReviewers(List<Reviewer> reviewers) {
        this.reviewers = reviewers;
    }

    // Getter and setter for reviews
    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    /**
     * Check if all reviews for the paper are either exclusively Accept or exclusively Reject.
     * @return A boolean value indicating if the condition is met.
     */
    public boolean allReviewsHaveSameDecision() {
        // Implementation logic
    }
}

/**
 * Represents a Reviewer in the review system.
 */
 class Reviewer extends User {
    private List<Paper> assignedPapers;

    // Getter and setter for assignedPapers
public Reviewer() {
    }
    public List<Paper> getAssignedPapers() {
        return assignedPapers;
    }

    public void setAssignedPapers(List<Paper> assignedPapers) {
        this.assignedPapers = assignedPapers;
    }

    /**
     * Calculate the number of unsubmitted reviews for the reviewer.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        // Implementation logic
    }

    /**
     * Convert the reviewer's historical grades into a numerical average score.
     * @return The numerical average score rounded to two decimal places.
     */
    public double calculateAverageGrade() {
        // Implementation logic
    }
}

/**
 * Represents a Author in the review system.
 */
 class Author extends User {
    private List<Paper> submittedPapers;

    // Getter and setter for submittedPapers
public Author() {
    }
    public List<Paper> getSubmittedPapers() {
        return submittedPapers;
    }

    public void setSubmittedPapers(List<Paper> submittedPapers) {
        this.submittedPapers = submittedPapers;
    }

    /**
     * Count the total number of papers submitted by the author.
     * @return The total number of submitted papers.
     */
    public int countSubmittedPapers() {
        // Implementation logic
    }

    /**
     * Calculate the acceptance rate of papers for the author.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        // Implementation logic
    }
}

/**
 * Represents a Review in the review system.
 */
 class Review {
    private Reviewer reviewer;
    private Paper paper;
    private String feedback;
    private boolean isAccept;

    // Getter and setter for reviewer, paper, feedback, and isAccept
public Review() {
    }
    public Reviewer getReviewer() {
        return reviewer;
    }

    public void setReviewer(Reviewer reviewer) {
        this.reviewer = reviewer;
    }

    public Paper getPaper() {
        return paper;
    }

    public void setPaper(Paper paper) {
        this.paper = paper;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public boolean isAccept() {
        return isAccept;
    }

    public void setAccept(boolean accept) {
        isAccept = accept;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:09
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample5\src\FJC.java:23: 错误: 找不到符号
    private List<Reviewer> reviewers;
            ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample5\src\FJC.java:24: 错误: 找不到符号
    private List<Review> reviews;
            ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample5\src\FJC.java:44: 错误: 找不到符号
    public List<Reviewer> getReviewers() {
           ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample5\src\FJC.java:48: 错误: 找不到符号
    public void setReviewers(List<Reviewer> reviewers) {
                             ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample5\src\FJC.java:53: 错误: 找不到符号
    public List<Review> getReviews() {
           ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample5\src\FJC.java:57: 错误: 找不到符号
    public void setReviews(List<Review> reviews) {
                           ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample5\src\FJC.java:74: 错误: 找不到符号
    private List<Paper> assignedPapers;
            ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample5\src\FJC.java:77: 错误: 找不到符号
    public List<Paper> getAssignedPapers() {
           ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample5\src\FJC.java:81: 错误: 找不到符号
    public void setAssignedPapers(List<Paper> assignedPapers) {
                                  ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample5\src\FJC.java:106: 错误: 找不到符号
    private List<Paper> submittedPapers;
            ^
  符号:   类 List
  位置: 类 Author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample5\src\FJC.java:109: 错误: 找不到符号
    public List<Paper> getSubmittedPapers() {
           ^
  符号:   类 List
  位置: 类 Author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample5\src\FJC.java:113: 错误: 找不到符号
    public void setSubmittedPapers(List<Paper> submittedPapers) {
                                   ^
  符号:   类 List
  位置: 类 Author
12 个错误
=== END COMPILE LOG ===*/
