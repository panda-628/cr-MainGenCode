/**
 * The User class represents the users of the computer-assisted review system.
 */
 class User {
    private String name;

    /**
     * Get the name of the user.
     * @return The name of the user.
     */
public User() {
    }
    public String getName() {
        return name;
    }

    /**
     * Set the name of the user.
     * @param name The name of the user.
     */
    public void setName(String name) {
        this.name = name;
    }
}

/**
 * The Paper class represents the papers submitted to the review system.
 */
 class Paper {
    private String title;
    private boolean isResearchPaper;
    private boolean isExperienceReportPaper;

    /**
     * Get the title of the paper.
     * @return The title of the paper.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Set the title of the paper.
     * @param title The title of the paper.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Check if the paper is a research paper.
     * @return True if the paper is a research paper, false otherwise.
     */
    public boolean isResearchPaper() {
        return isResearchPaper;
    }

    /**
     * Set whether the paper is a research paper.
     * @param researchPaper True if the paper is a research paper, false otherwise.
     */
    public void setResearchPaper(boolean researchPaper) {
        isResearchPaper = researchPaper;
    }

    /**
     * Check if the paper is an experience report paper.
     * @return True if the paper is an experience report paper, false otherwise.
     */
    public boolean isExperienceReportPaper() {
        return isExperienceReportPaper;
    }

    /**
     * Set whether the paper is an experience report paper.
     * @param experienceReportPaper True if the paper is an experience report paper, false otherwise.
     */
    public void setExperienceReportPaper(boolean experienceReportPaper) {
        isExperienceReportPaper = experienceReportPaper;
    }
}

/**
 * The Reviewer class represents the reviewers in the review system.
 */
 class Reviewer extends User {
    private List<Paper> assignedPapers;

    // Constructor
public Reviewer() {
        this.assignedPapers = new ArrayList<>();
    }
    public Reviewer(String name) {
        super.setName(name);
        this.assignedPapers = new ArrayList<>();
    }

    /**
     * Get the list of papers assigned to the reviewer for review.
     * @return The list of papers assigned to the reviewer.
     */
    public List<Paper> getAssignedPapers() {
        return assignedPapers;
    }

    /**
     * Set the list of papers assigned to the reviewer for review.
     * @param assignedPapers The list of papers assigned to the reviewer.
     */
    public void setAssignedPapers(List<Paper> assignedPapers) {
        this.assignedPapers = assignedPapers;
    }

    /**
     * Calculate the number of unsubmitted reviews for the reviewer.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        // Method implementation
    }

    /**
     * Submit a review for a paper.
     * @param paper The paper to submit the review for.
     * @param feedback The feedback for the paper.
     * @param grade The grade for the paper (Accept or Reject).
     */
    public void submitReview(Paper paper, String feedback, String grade) {
        // Method implementation
    }

    /**
     * Calculate the numerical average score of the reviewer's historical grades.
     * @return The numerical average score.
     */
    public double calculateAverageScore() {
        // Method implementation
    }
}

/**
 * The Author class represents the authors in the review system.
 */
 class Author extends User {
    private List<Paper> submittedPapers;

    // Constructor
public Author() {
        this.submittedPapers = new ArrayList<>();
    }
    public Author(String name) {
        super.setName(name);
        this.submittedPapers = new ArrayList<>();
    }

    /**
     * Get the list of papers submitted by the author.
     * @return The list of papers submitted by the author.
     */
    public List<Paper> getSubmittedPapers() {
        return submittedPapers;
    }

    /**
     * Set the list of papers submitted by the author.
     * @param submittedPapers The list of papers submitted by the author.
     */
    public void setSubmittedPapers(List<Paper> submittedPapers) {
        this.submittedPapers = submittedPapers;
    }

    /**
     * Count the total number of papers submitted by the author.
     * @return The total number of papers submitted by the author.
     */
    public int countSubmittedPapers() {
        // Method implementation
    }

    /**
     * Calculate the acceptance rate of papers for the author.
     * @return The acceptance rate of papers for the author.
     */
    public double calculateAcceptanceRate() {
        // Method implementation
    }
}

/**
 * The Chair class represents the chair in the review system.
 */
 class Chair extends User {
    private List<Paper> papersToMakeDecision;

    // Constructor
public Chair() {
        this.papersToMakeDecision = new ArrayList<>();
    }
    public Chair(String name) {
        super.setName(name);
        this.papersToMakeDecision = new ArrayList<>();
    }

    /**
     * Get the list of papers for which the chair needs to make a decision.
     * @return The list of papers for which the chair needs to make a decision.
     */
    public List<Paper> getPapersToMakeDecision() {
        return papersToMakeDecision;
    }

    /**
     * Set the list of papers for which the chair needs to make a decision.
     * @param papersToMakeDecision The list of papers for which the chair needs to make a decision.
     */
    public void setPapersToMakeDecision(List<Paper> papersToMakeDecision) {
        this.papersToMakeDecision = papersToMakeDecision;
    }

    /**
     * Check if all reviews for a paper are either exclusively Accept or exclusively Reject.
     * @param paper The paper to check.
     * @return True if all reviews are either exclusively Accept or exclusively Reject, false otherwise.
     */
    public boolean checkReviewsDecision(Paper paper) {
        // Method implementation
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:12
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample1\src\FJC.java:85: 错误: 找不到符号
    private List<Paper> assignedPapers;
            ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample1\src\FJC.java:97: 错误: 找不到符号
    public List<Paper> getAssignedPapers() {
           ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample1\src\FJC.java:105: 错误: 找不到符号
    public void setAssignedPapers(List<Paper> assignedPapers) {
                                  ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample1\src\FJC.java:140: 错误: 找不到符号
    private List<Paper> submittedPapers;
            ^
  符号:   类 List
  位置: 类 Author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample1\src\FJC.java:152: 错误: 找不到符号
    public List<Paper> getSubmittedPapers() {
           ^
  符号:   类 List
  位置: 类 Author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample1\src\FJC.java:160: 错误: 找不到符号
    public void setSubmittedPapers(List<Paper> submittedPapers) {
                                   ^
  符号:   类 List
  位置: 类 Author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample1\src\FJC.java:185: 错误: 找不到符号
    private List<Paper> papersToMakeDecision;
            ^
  符号:   类 List
  位置: 类 Chair
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample1\src\FJC.java:197: 错误: 找不到符号
    public List<Paper> getPapersToMakeDecision() {
           ^
  符号:   类 List
  位置: 类 Chair
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample1\src\FJC.java:205: 错误: 找不到符号
    public void setPapersToMakeDecision(List<Paper> papersToMakeDecision) {
                                        ^
  符号:   类 List
  位置: 类 Chair
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample1\src\FJC.java:90: 错误: 找不到符号
        this.assignedPapers = new ArrayList<>();
                                  ^
  符号:   类 ArrayList
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample1\src\FJC.java:145: 错误: 找不到符号
        this.submittedPapers = new ArrayList<>();
                                   ^
  符号:   类 ArrayList
  位置: 类 Author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample1\src\FJC.java:190: 错误: 找不到符号
        this.papersToMakeDecision = new ArrayList<>();
                                        ^
  符号:   类 ArrayList
  位置: 类 Chair
12 个错误
=== END COMPILE LOG ===*/
