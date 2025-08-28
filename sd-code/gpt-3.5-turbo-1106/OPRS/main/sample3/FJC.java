/**
 * Represents a User in the system.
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
 * Represents a Paper in the system.
 */
 class Paper {
    private String title;
    private boolean isResearchPaper;
    private boolean isExperienceReportPaper;
    private List<Reviewer> assignedReviewers;

    // Getter and setter for title, isResearchPaper, isExperienceReportPaper
    // Additional methods for adding/removing assignedReviewers

    /**
     * Calculate the number of unsubmitted reviews for a given reviewer.
     * @param reviewer The reviewer for whom to calculate unsubmitted reviews
     * @return The number of unsubmitted reviews
     */
public Paper() {
    }
    public int calculateUnsubmittedReviews(Reviewer reviewer) {
        // Method implementation
    }

    /**
     * Check if all reviews for a paper are either exclusively Accept or exclusively Reject.
     * @return True if all reviews are exclusively Accept or exclusively Reject, false otherwise
     */
    public boolean checkAllReviewsDecision() {
        // Method implementation
    }
}

/**
 * Represents a Reviewer in the system.
 */
 class Reviewer extends User {
    private List<Paper> assignedPapers;
    private List<Integer> historicalGrades;

    // Getter and setter for assignedPapers, historicalGrades
    // Additional methods for adding/removing assignedPapers, calculating acceptance rate, converting historical grades to average score

    /**
     * Calculate the acceptance rate of papers for a reviewer.
     * @return The acceptance rate of papers for the reviewer
     */
public Reviewer() {
    }
    public double calculateAcceptanceRate() {
        // Method implementation
    }

    /**
     * Convert a reviewer's historical grades (Accept = 1, Reject = 0) into a numerical average score between 0.0 and 1.0.
     * @return The numerical average score
     */
    public double convertHistoricalGradesToAverageScore() {
        // Method implementation
    }
}

/**
 * Represents an Author in the system.
 */
 class Author extends User {
    private List<Paper> submittedPapers;

    // Getter and setter for submittedPapers
    // Additional methods for adding/removing submittedPapers, counting total number of submitted papers
    // Calculate the total number of papers submitted by an author

    /**
     * Count the total number of papers submitted by the author.
     * @return The total number of submitted papers
     */
public Author() {
    }
    public int countSubmittedPapers() {
        // Method implementation
    }

    /**
     * Calculate the acceptance rate of papers for an author.
     * @return The acceptance rate of papers for the author
     */
    public double calculateAcceptanceRate() {
        // Method implementation
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:07
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample3\src\FJC.java:24: 错误: 找不到符号
    private List<Reviewer> assignedReviewers;
            ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample3\src\FJC.java:51: 错误: 找不到符号
    private List<Paper> assignedPapers;
            ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample3\src\FJC.java:52: 错误: 找不到符号
    private List<Integer> historicalGrades;
            ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample3\src\FJC.java:78: 错误: 找不到符号
    private List<Paper> submittedPapers;
            ^
  符号:   类 List
  位置: 类 Author
4 个错误
=== END COMPILE LOG ===*/
