import java.util.ArrayList;
import java.util.List;

 class User {
    private String name;

public User() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

 class Paper {
    private String title;
    private boolean isResearchPaper;
    private List<Reviewer> reviewers = new ArrayList<>();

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

    public List<Reviewer> getReviewers() {
        return reviewers;
    }

    public void addReviewer(Reviewer reviewer) {
        reviewers.add(reviewer);
        reviewer.getAssignedPapers().add(this);
    }

    public void removeReviewer(Reviewer reviewer) {
        reviewers.remove(reviewer);
        reviewer.getAssignedPapers().remove(this);
    }
}

 class Reviewer extends User {
    private List<Paper> assignedPapers = new ArrayList<>();
    private List<Boolean> feedbacks = new ArrayList<>();

public Reviewer() {
    }
    public List<Paper> getAssignedPapers() {
        return assignedPapers;
    }

    public void addAssignedPaper(Paper paper) {
        assignedPapers.add(paper);
        paper.getReviewers().add(this);
    }

    public void removeAssignedPaper(Paper paper) {
        assignedPapers.remove(paper);
        paper.getReviewers().remove(this);
    }

    public List<Boolean> getFeedbacks() {
        return feedbacks;
    }

    public void addFeedback(boolean feedback) {
        feedbacks.add(feedback);
    }

    public void removeFeedback(boolean feedback) {
        feedbacks.remove(feedback);
    }

    /**
     * Calculate the number of unsubmitted reviews for a given reviewer.
     * @param reviewer The reviewer for whom to calculate unsubmitted reviews.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews(Reviewer reviewer) {
        int unsubmittedReviews = 0;
        for (Paper paper : reviewer.getAssignedPapers()) {
            if (!paper.getReviewers().contains(reviewer)) {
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
        List<Boolean> feedbacks = reviewer.getFeedbacks();
        int totalReviews = feedbacks.size();
        int totalAccepts = 0;
        for (boolean feedback : feedbacks) {
            if (feedback) {
                totalAccepts++;
            }
        }
        double averageScore = (double) totalAccepts / totalReviews;
        return Math.round(averageScore * 100.0) / 100.0;
    }
}

 class Author extends User {
    private List<Paper> submittedPapers = new ArrayList<>();

public Author() {
    }
    public List<Paper> getSubmittedPapers() {
        return submittedPapers;
    }

    public void addSubmittedPaper(Paper paper) {
        submittedPapers.add(paper);
    }

    public void removeSubmittedPaper(Paper paper) {
        submittedPapers.remove(paper);
    }

    /**
     * Count the total number of papers submitted by an author.
     * @param author The author for whom to count submitted papers.
     * @return The total number of submitted papers.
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
        List<Paper> submittedPapers = author.getSubmittedPapers();
        int totalPapers = submittedPapers.size();
        int totalAccepted = 0;
        for (Paper paper : submittedPapers) {
            if (paper.isAccepted()) {
                totalAccepted++;
            }
        }
        double acceptanceRate = (double) totalAccepted / totalPapers;
        return Math.round(acceptanceRate * 100.0) / 100.0;
    }
}

 class Chair extends User {
    private List<Paper> papersToMakeDecision = new ArrayList<>();

public Chair() {
    }
    public List<Paper> getPapersToMakeDecision() {
        return papersToMakeDecision;
    }

    public void addPaperToMakeDecision(Paper paper) {
        papersToMakeDecision.add(paper);
    }

    public void removePaperToMakeDecision(Paper paper) {
        papersToMakeDecision.remove(paper);
    }

    /**
     * Before the chair makes the final decision, check if all reviews for a paper are either exclusively Accept or exclusively Reject.
     * @param paper The paper for which to check the reviews.
     * @return A boolean value indicating if all reviews are exclusively Accept or exclusively Reject.
     */
    public boolean checkAllReviewsDecision(Paper paper) {
        List<Reviewer> reviewers = paper.getReviewers();
        boolean allAccept = true;
        boolean allReject = true;
        for (Reviewer reviewer : reviewers) {
            for (boolean feedback : reviewer.getFeedbacks()) {
                if (feedback) {
                    allReject = false;
                } else {
                    allAccept = false;
                }
            }
        }
        return allAccept || allReject;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPRS_sample8\src\FJC.java:150: 错误: 找不到符号
            if (paper.isAccepted()) {
                     ^
  符号:   方法 isAccepted()
  位置: 类型为Paper的变量 paper
1 个错误
=== END COMPILE LOG ===*/
