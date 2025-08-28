/**
 * Represents a User in the system.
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
 * Represents a Paper in the system.
 */
 class Paper {
    private String title;
    private boolean isResearchPaper;
    private boolean isExperienceReportPaper;
    private List<Review> reviews;
    private User author;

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

    /**
     * Get the list of reviews for the paper.
     * @return The list of reviews for the paper.
     */
    public List<Review> getReviews() {
        return reviews;
    }

    /**
     * Set the list of reviews for the paper.
     * @param reviews The list of reviews for the paper.
     */
    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    /**
     * Get the author of the paper.
     * @return The author of the paper.
     */
    public User getAuthor() {
        return author;
    }

    /**
     * Set the author of the paper.
     * @param author The author of the paper.
     */
    public void setAuthor(User author) {
        this.author = author;
    }
}

/**
 * Represents a Review in the system.
 */
 class Review {
    private String feedback;
    private boolean isAccept;
    private User reviewer;

    /**
     * Get the feedback for the review.
     * @return The feedback for the review.
     */
public Review() {
    }
    public String getFeedback() {
        return feedback;
    }

    /**
     * Set the feedback for the review.
     * @param feedback The feedback for the review.
     */
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    /**
     * Check if the review is accepted.
     * @return True if the review is accepted, false if it is rejected.
     */
    public boolean isAccept() {
        return isAccept;
    }

    /**
     * Set whether the review is accepted.
     * @param accept True if the review is accepted, false if it is rejected.
     */
    public void setAccept(boolean accept) {
        isAccept = accept;
    }

    /**
     * Get the reviewer of the review.
     * @return The reviewer of the review.
     */
    public User getReviewer() {
        return reviewer;
    }

    /**
     * Set the reviewer of the review.
     * @param reviewer The reviewer of the review.
     */
    public void setReviewer(User reviewer) {
        this.reviewer = reviewer;
    }
}

/**
 * Represents the Chair in the system.
 */
 class Chair extends User {
    // additional methods specific to chair can be added here
public Chair() {
    }
}

/**
 * Represents an Author in the system.
 */
 class Author extends User {
    private List<Paper> papersSubmitted;

    /**
     * Get the list of papers submitted by the author.
     * @return The list of papers submitted by the author.
     */
public Author() {
    }
    public List<Paper> getPapersSubmitted() {
        return papersSubmitted;
    }

    /**
     * Set the list of papers submitted by the author.
     * @param papersSubmitted The list of papers submitted by the author.
     */
    public void setPapersSubmitted(List<Paper> papersSubmitted) {
        this.papersSubmitted = papersSubmitted;
    }

    /**
     * Calculate the total number of papers submitted by the author.
     * @return The total number of papers submitted by the author.
     */
    public int calculateTotalPapersSubmitted() {
        return papersSubmitted.size();
    }

    /**
     * Calculate the acceptance rate of papers for the author.
     * @return The acceptance rate of papers for the author (rounded to two decimal places).
     */
    public double calculateAcceptanceRate() {
        int totalPapers = papersSubmitted.size();
        int acceptedPapers = 0;
        for (Paper paper : papersSubmitted) {
            // Assume there is a method isAccepted() in Paper class to check if the paper is accepted
            if (paper.isAccepted()) {
                acceptedPapers++;
            }
        }
        return (double) acceptedPapers / totalPapers;
    }
}

/**
 * Represents a Reviewer in the system.
 */
 class Reviewer extends User {
    private List<Paper> assignedPapers;

    /**
     * Get the list of papers assigned to the reviewer for review.
     * @return The list of papers assigned to the reviewer for review.
     */
public Reviewer() {
    }
    public List<Paper> getAssignedPapers() {
        return assignedPapers;
    }

    /**
     * Set the list of papers assigned to the reviewer for review.
     * @param assignedPapers The list of papers assigned to the reviewer for review.
     */
    public void setAssignedPapers(List<Paper> assignedPapers) {
        this.assignedPapers = assignedPapers;
    }

    /**
     * Calculate the number of unsubmitted reviews for the reviewer.
     * @return The number of unsubmitted reviews for the reviewer.
     */
    public int calculateUnsubmittedReviews() {
        int unsubmittedReviews = 0;
        for (Paper paper : assignedPapers) {
            for (Review review : paper.getReviews()) {
                if (review.getReviewer().equals(this) && review.getFeedback() == null) {
                    unsubmittedReviews++;
                }
            }
        }
        return unsubmittedReviews;
    }

    /**
     * Convert the reviewer's historical grades into a numerical average score.
     * @return The numerical average score of the reviewer (rounded to two decimal places).
     */
    public double convertHistoricalGradesToAverageScore() {
        int totalGrades = 0;
        int numReviews = 0;
        for (Paper paper : assignedPapers) {
            for (Review review : paper.getReviews()) {
                if (review.getReviewer().equals(this)) {
                    if (review.isAccept()) {
                        totalGrades++;
                    }
                    numReviews++;
                }
            }
        }
        if (numReviews == 0) {
            return 0.0;
        }
        return (double) totalGrades / numReviews;
    }
}

/**
 * Represents the Co-Chair in the system.
 */
 class CoChair extends User {
    // additional methods specific to co-chair can be added here
public CoChair() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample4\src\FJC.java:31: 错误: 找不到符号
    private List<Review> reviews;
            ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample4\src\FJC.java:86: 错误: 找不到符号
    public List<Review> getReviews() {
           ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample4\src\FJC.java:94: 错误: 找不到符号
    public void setReviews(List<Review> reviews) {
                           ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample4\src\FJC.java:183: 错误: 找不到符号
    private List<Paper> papersSubmitted;
            ^
  符号:   类 List
  位置: 类 Author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample4\src\FJC.java:189: 错误: 找不到符号
    public List<Paper> getPapersSubmitted() {
           ^
  符号:   类 List
  位置: 类 Author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample4\src\FJC.java:197: 错误: 找不到符号
    public void setPapersSubmitted(List<Paper> papersSubmitted) {
                                   ^
  符号:   类 List
  位置: 类 Author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample4\src\FJC.java:230: 错误: 找不到符号
    private List<Paper> assignedPapers;
            ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample4\src\FJC.java:236: 错误: 找不到符号
    public List<Paper> getAssignedPapers() {
           ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample4\src\FJC.java:244: 错误: 找不到符号
    public void setAssignedPapers(List<Paper> assignedPapers) {
                                  ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample4\src\FJC.java:218: 错误: 找不到符号
            if (paper.isAccepted()) {
                     ^
  符号:   方法 isAccepted()
  位置: 类型为Paper的变量 paper
10 个错误
=== END COMPILE LOG ===*/
