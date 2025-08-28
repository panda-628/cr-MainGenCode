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
    private List<Reviewer> assignedReviewers;

    // Getter and setter for title
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // Getter and setter for isResearchPaper
    public boolean isResearchPaper() {
        return isResearchPaper;
    }

    public void setResearchPaper(boolean researchPaper) {
        isResearchPaper = researchPaper;
    }

    // Getter and setter for assignedReviewers
    public List<Reviewer> getAssignedReviewers() {
        return assignedReviewers;
    }

    public void setAssignedReviewers(List<Reviewer> assignedReviewers) {
        this.assignedReviewers = assignedReviewers;
    }
}

/**
 * Represents a Reviewer in the review system.
 */
 class Reviewer extends User {
    private List<Paper> assignedPapers;
    private List<Review> submittedReviews;

    // Getter and setter for assignedPapers
public Reviewer() {
    }
    public List<Paper> getAssignedPapers() {
        return assignedPapers;
    }

    public void setAssignedPapers(List<Paper> assignedPapers) {
        this.assignedPapers = assignedPapers;
    }

    // Getter and setter for submittedReviews
    public List<Review> getSubmittedReviews() {
        return submittedReviews;
    }

    public void setSubmittedReviews(List<Review> submittedReviews) {
        this.submittedReviews = submittedReviews;
    }

    /**
     * Calculate the number of unsubmitted reviews for a given reviewer.
     * @param reviewer The reviewer for whom to calculate the number of unsubmitted reviews.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews(Reviewer reviewer) {
        int unsubmittedReviews = 0;
        for (Paper paper : reviewer.getAssignedPapers()) {
            if (paper.getAssignedReviewers().contains(reviewer)) {
                for (Review review : reviewer.getSubmittedReviews()) {
                    if (review.getPaper().equals(paper)) {
                        unsubmittedReviews--;
                    }
                }
                unsubmittedReviews++;
            }
        }
        return unsubmittedReviews;
    }

    /**
     * Convert a reviewer's historical grades (Accept = 1, Reject = 0) into a numerical average score between 0.0 and 1.0.
     * @param reviewer The reviewer for whom to calculate the average score.
     * @return The numerical average score rounded to two decimal places.
     */
    public double calculateAverageScore(Reviewer reviewer) {
        int totalReviews = reviewer.getSubmittedReviews().size();
        int acceptCount = 0;
        for (Review review : reviewer.getSubmittedReviews()) {
            if (review.getGrade().equals("Accept")) {
                acceptCount++;
            }
        }
        double averageScore = (double) acceptCount / totalReviews;
        return Math.round(averageScore * 100.0) / 100.0;
    }
}

/**
 * Represents a Review in the review system.
 */
 class Review {
    private Reviewer reviewer;
    private Paper paper;
    private String feedback;
    private String grade;

    // Getter and setter for reviewer
public Review() {
    }
    public Reviewer getReviewer() {
        return reviewer;
    }

    public void setReviewer(Reviewer reviewer) {
        this.reviewer = reviewer;
    }

    // Getter and setter for paper
    public Paper getPaper() {
        return paper;
    }

    public void setPaper(Paper paper) {
        this.paper = paper;
    }

    // Getter and setter for feedback
    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    // Getter and setter for grade
    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}

/**
 * Represents an Author in the review system.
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
     * Count the total number of papers submitted by an author.
     * @param author The author for whom to count the submitted papers.
     * @return The total number of submitted papers by the author.
     */
    public int countSubmittedPapers(Author author) {
        return author.getSubmittedPapers().size();
    }

    /**
     * Calculate the acceptance rate of papers for an author.
     * @param author The author for whom to calculate the acceptance rate.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate(Author author) {
        int totalPapers = author.getSubmittedPapers().size();
        int acceptedPapers = 0;
        for (Paper paper : author.getSubmittedPapers()) {
            // Assuming the paper has a decision attribute indicating Accept or Reject
            if (paper.getDecision().equals("Accept")) {
                acceptedPapers++;
            }
        }
        double acceptanceRate = (double) acceptedPapers / totalPapers;
        return Math.round(acceptanceRate * 100.0) / 100.0;
    }
}

/**
 * Represents a Chair in the review system.
 */
 class Chair extends User {
    private List<Paper> assignedPapers;

    // Getter and setter for assignedPapers
public Chair() {
    }
    public List<Paper> getAssignedPapers() {
        return assignedPapers;
    }

    public void setAssignedPapers(List<Paper> assignedPapers) {
        this.assignedPapers = assignedPapers;
    }

    /**
     * Before the chair makes the final decision, check if all reviews for a paper are either exclusively Accept or exclusively Reject.
     * @param paper The paper for which to check the reviews.
     * @return A boolean value indicating if all reviews are exclusively Accept or exclusively Reject.
     */
    public boolean checkAllReviewsDecision(Paper paper) {
        int acceptCount = 0;
        int rejectCount = 0;
        for (Review review : paper.getReviews()) {
            if (review.getGrade().equals("Accept")) {
                acceptCount++;
            } else if (review.getGrade().equals("Reject")) {
                rejectCount++;
            }
        }
        return acceptCount == 0 || rejectCount == 0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample6\src\FJC.java:23: 错误: 找不到符号
    private List<Reviewer> assignedReviewers;
            ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample6\src\FJC.java:44: 错误: 找不到符号
    public List<Reviewer> getAssignedReviewers() {
           ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample6\src\FJC.java:48: 错误: 找不到符号
    public void setAssignedReviewers(List<Reviewer> assignedReviewers) {
                                     ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample6\src\FJC.java:57: 错误: 找不到符号
    private List<Paper> assignedPapers;
            ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample6\src\FJC.java:58: 错误: 找不到符号
    private List<Review> submittedReviews;
            ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample6\src\FJC.java:61: 错误: 找不到符号
    public List<Paper> getAssignedPapers() {
           ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample6\src\FJC.java:65: 错误: 找不到符号
    public void setAssignedPapers(List<Paper> assignedPapers) {
                                  ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample6\src\FJC.java:70: 错误: 找不到符号
    public List<Review> getSubmittedReviews() {
           ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample6\src\FJC.java:74: 错误: 找不到符号
    public void setSubmittedReviews(List<Review> submittedReviews) {
                                    ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample6\src\FJC.java:166: 错误: 找不到符号
    private List<Paper> submittedPapers;
            ^
  符号:   类 List
  位置: 类 Author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample6\src\FJC.java:169: 错误: 找不到符号
    public List<Paper> getSubmittedPapers() {
           ^
  符号:   类 List
  位置: 类 Author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample6\src\FJC.java:173: 错误: 找不到符号
    public void setSubmittedPapers(List<Paper> submittedPapers) {
                                   ^
  符号:   类 List
  位置: 类 Author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample6\src\FJC.java:209: 错误: 找不到符号
    private List<Paper> assignedPapers;
            ^
  符号:   类 List
  位置: 类 Chair
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample6\src\FJC.java:212: 错误: 找不到符号
    public List<Paper> getAssignedPapers() {
           ^
  符号:   类 List
  位置: 类 Chair
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample6\src\FJC.java:216: 错误: 找不到符号
    public void setAssignedPapers(List<Paper> assignedPapers) {
                                  ^
  符号:   类 List
  位置: 类 Chair
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample6\src\FJC.java:196: 错误: 找不到符号
            if (paper.getDecision().equals("Accept")) {
                     ^
  符号:   方法 getDecision()
  位置: 类型为Paper的变量 paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample6\src\FJC.java:228: 错误: 找不到符号
        for (Review review : paper.getReviews()) {
                                  ^
  符号:   方法 getReviews()
  位置: 类型为Paper的变量 paper
17 个错误
=== END COMPILE LOG ===*/
