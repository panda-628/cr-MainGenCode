import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Reviewer who has submitted reviews for papers.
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

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    /**
     * Returns the number of reviews that have not been submitted.
     * @return the count of unsubmitted reviews
     */
    public int getUnsubmittedReviews() {
        int count = 0;
        for (Review r : reviews) {
            if (!r.getSubmitted()) {
                count++;
            }
        }
        return count;
    }
}

/**
 * Represents a Review for a paper.
 */
 class Review {
    private Reviewer reviewer;
    private Paper paper;
    private boolean submitted;

public Review() {
        this.submitted = false;
    }
    public Review(Review author, Paper paper) {
        this.reviewer = author;
        this.paper = paper;
        this.submitted = false;
    }

    public Reviewer getReviewer() {
        return reviewer;
    }

    public Paper getPaper() {
        return paper;
    }

    public void setSubmitted(boolean submitted) {
        this.submitted = submitted;
    }

    public boolean isSubmitted() {
        return submitted;
    }
}

/**
 * Represents a Paper that has been reviewed.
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

    public void setTitle(String title) {
        this.title = title;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    /**
     * Checks if all reviews for this paper are either exclusively Accept or exclusively Reject.
     * @return true if all decisions are the same, false otherwise
     */
    public boolean allSameDecisions() {
        if (reviews.isEmpty()) {
            return false;
        }
        boolean allSubmitted = true;
        boolean allNotSubmitted = true;
        for (Review r : reviews) {
            if (!r.getSubmitted()) {
                allSubmitted = false;
            }
            if (r.getSubmitted()) {
                allNotSubmitted = false;
            }
        }
        return allSubmitted || allNotSubmitted;
    }
}

/**
 * Represents an Author who has submitted papers.
 */
 class Author {
    private String name;
    private List<Paper> submittedPapers;
    private List<Review> authorReviews;

public Author() {
        this.submittedPapers = new ArrayList<>();
        this.authorReviews = new ArrayList<>();
    }
    public Author(String name) {
        this.name = name;
        this.submittedPapers = new ArrayList<>();
        this.authorReviews = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setSubmittedPapers(List<Paper> submittedPapers) {
        this.submittedPapers = submittedPapers;
    }

    public void setAuthorReviews(List<Review> authorReviews) {
        this.authorReviews = authorReviews;
    }

    public List<Paper> getSubmittedPapers() {
        return submittedPapers;
    }

    /**
     * Returns the number of papers submitted by the author.
     * @return the count of submitted papers
     */
    public int getPapersSubmitted() {
        return submittedPapers.size();
    }

    /**
     * Calculates the acceptance rate of papers for this author, rounded to two decimal places.
     * @return the acceptance rate as a double
     */
    public double getAcceptanceRate() {
        int accepted = 0;
        int rejected = 0;
        for (Review r : authorReviews) {
            if (r.getSubmitted()) {
                accepted++;
            } else {
                rejected++;
            }
        }
        double rate = 0.0;
        if (accepted + rejected > 0) {
            rate = (double) accepted / (accepted + rejected);
        }
        // Round to two decimal places
        return Math.round(rate * 100) / 100.0;
    }

    public void setReviews(List<Review> reviews) {
        this.authorReviews = reviews;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:18:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample4\src\FJC.java:35: 错误: 找不到符号
            if (!r.getSubmitted()) {
                  ^
  符号:   方法 getSubmitted()
  位置: 类型为Review的变量 r
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample4\src\FJC.java:52: 错误: 不兼容的类型: Review无法转换为Reviewer
        this.reviewer = author;
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample4\src\FJC.java:123: 错误: 找不到符号
            if (!r.getSubmitted()) {
                  ^
  符号:   方法 getSubmitted()
  位置: 类型为Review的变量 r
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample4\src\FJC.java:126: 错误: 找不到符号
            if (r.getSubmitted()) {
                 ^
  符号:   方法 getSubmitted()
  位置: 类型为Review的变量 r
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample4\src\FJC.java:180: 错误: 找不到符号
            if (r.getSubmitted()) {
                 ^
  符号:   方法 getSubmitted()
  位置: 类型为Review的变量 r
5 个错误
=== END COMPILE LOG ===*/
