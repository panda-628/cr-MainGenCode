import java.util.ArrayList;
import java.util.List;

/**
 * Manages reviewers and their reviews.
 */
 class Reviewer {
    private String name;
    private List<Review> reviews;

public Reviewer() {
        this.reviews = new ArrayList<>();
    }
    public Reviewer(String name) {
        this.name = name;
        this.reviews = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    /**
     * Adds a review for a paper.
     * @param paper the paper being reviewed
     * @param reviewer the reviewer adding the review
     */
    public void addReview(Paper paper, Reviewer reviewer) {
        Review review = new Review(1, "", paper, reviewer);
        paper.addReview(review);
        review.setGrade(1);
        review.setSubmitted();
    }

    /**
     * Retrieves the list of reviews for the author.
     * @return the list of reviews
     */
    public List<Review> getReviews() {
        return reviews;
    }

    /**
     * Sets the reviews for the author.
     * @param reviews the new list of reviews
     */
    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    /**
     * Checks if any review is not submitted.
     * @return true if there are unsubmitted reviews
     */
    public boolean isSubmitted() {
        return reviews.isEmpty();
    }

    /**
     * Retrieves the number of unsubmitted reviews.
     * @return the count of unsubmitted reviews
     */
    public int getUnsubmittedCount() {
        int count = 0;
        for (Review review : reviews) {
            if (!review.isSubmitted()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Marks all reviews as submitted.
     * @return void
     */
    public void markAllSubmitted() {
        for (Review review : reviews) {
            review.setSubmitted();
        }
    }
}

/**
 * Represents a review written by a reviewer for a paper.
 */
 class Review {
    private int grade;
    private String feedback;
    private Paper paper;
    private Reviewer reviewer;

    public Review(int grade, String feedback, Paper paper, Reviewer reviewer) {
        this.grade = grade;
        this.feedback = feedback;
        this.paper = paper;
        this.reviewer = reviewer;
    }

    public Review() {
        this.grade = 0;
        this.feedback = "";
        this paper = null;
        this reviewer = null;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public Paper getPaper() {
        return paper;
    }

    public void setPaper(Paper paper) {
        this.paper = paper;
    }

    public Reviewer getReviewer() {
        return reviewer;
    }

    public void setReviewer(Reviewers reviewer) {
        this.reviewer = reviewer;
    }

    /**
     * Indicates if the review has been submitted.
     * @return true if the review is submitted, false otherwise
     */
    public boolean isSubmitted() {
        return this.grade != 0;
    }

    /**
     * Marks the review as submitted.
     * @return void
     */
    public void markAsSubmitted() {
        this.isSubmitted = true;
    }
}

/**
 * Manages papers and their reviews.
 */
 class Paper {
    private String title;
    private String type;
    private List<Review> reviews;

public Paper() {
        this.reviews = new ArrayList<>();
    }
    public Paper(String title, String type) {
        this.title = title;
        this.type = type;
        this.reviews = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public void addReview(Review review) {
        reviews.add(review);
    }

    public List<Review> getReviews() {
        return reviews;
    }

    /**
     * Checks if all reviews are either all Accept or all Reject.
     * @return true if all reviews are the same, false otherwise
     */
    public boolean isAllSame() {
        if (reviews.isEmpty()) {
            return false;
        }
        int firstGrade = reviews.get(0).getGrade();
        for (Review review : reviews) {
            if (review.getGrade() != firstGrade) {
                return false;
            }
        }
        return true;
    }
}

/**
 * Manages authors and their submitted papers.
 */
 class Author {
    private String name;
    private List<Paper> submittedPapers;

public Author() {
        this.submittedPapers = new ArrayList<>();
    }
    public Author(String name) {
        this.name = name;
        this.submittedPapers = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addPaper(Paper paper) {
        submittedPapers.add(paper);
    }

    public List<Paper> getSubmittedPapers() {
        return submittedPapers;
    }

    public int getSubmittedCount() {
        return submittedPapers.size();
    }

    public void setSubmittedPapers(List<Paper> submittedPapers) {
        this.submittedPapers = submittedPapers;
    }

    /**
     * Calculates the acceptance rate of the author's papers.
     * The acceptance rate is the percentage of papers with all reviews accepted.
     * @return the acceptance rate rounded to two decimal places
     */
    public double getAcceptanceRate() {
        int accepted = 0;
        int total = submittedPapers.size();
        if (total == 0) {
            return 0.0;
        }
        for (Paper paper : submittedPapers) {
            Review[] reviews = paper.getReviews();
            boolean allAccepted = true;
            for (Review review : reviews) {
                if (review.getGrade() != 1) {
                    allAccepted = false;
                    break;
                }
            }
            if (allAccepted) {
                accepted++;
            }
        }
        return Math.round((accepted * 100.0) / total) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:18:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample7\src\FJC.java:100: 错误: 不是语句
        this paper = null;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample7\src\FJC.java:100: 错误: 需要';'
        this paper = null;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample7\src\FJC.java:101: 错误: 不是语句
        this reviewer = null;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample7\src\FJC.java:101: 错误: 需要';'
        this reviewer = null;
            ^
4 个错误
=== END COMPILE LOG ===*/
