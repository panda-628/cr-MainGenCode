import java.util.ArrayList;
import java.util.List;
import java.util.Date;

 class Reviewer {
    private String name;
    private List<Review> submittedReviews;
    private List<Review> assignedReviews;

public Reviewer() {
    }
    public Reviewer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addSubmittedReview(Review review) {
        submittedReviews.add(review);
    }

    public void addAssignedReview(Review review) {
        assignedReviews.add(review);
    }

    public int getUnsubmittedReviews() {
        return assignedReviews.size() - submittedReviews.size();
    }

    public boolean allReviewsSame() {
        if (reviews.isEmpty()) {
            return false;
        }
        boolean firstIsAccept = reviews.get(0).isAccept();
        for (Review r : reviews) {
            if (r.isAccept() != firstIsAccept) {
                return false;
            }
        }
        return true;
    }

    public double getAcceptanceRate() {
        int accepted = 0;
        int total = submittedReviews.size();
        if (total == 0) {
            return 0.0;
        }
        for (Review r : submittedReviews) {
            accepted += r.isAccept() ? 1 : 0;
        }
        double rate = (accepted * 100.0) / total;
        return Math.round(rate * 100.0) / 100.0;
    }
}

 class Review {
    private Reviewer reviewer;
    private Paper paper;
    private boolean isAccept;
    private String feedback;
    private Date date;

public Review() {
    }
    public Review(Reviewers reviewer, Paper paper, boolean isAccept, String feedback, Date date) {
        this.reviewer = reviewer;
        this.paper = paper;
        this.isAccept = isAccept;
        this.feedback = feedback;
        this.date = date;
    }

    public Reviewer getReviewer() {
        return reviewer;
    }

    public Paper getPaper() {
        return paper;
    }

    public boolean isAccept() {
        return isAccept;
    }

    public void setIsAccept(boolean accept) {
        this.isAccept = accept;
    }
}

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

    public List<Review> getReviews() {
        return reviews;
    }

    public void addReview(Review review) {
        reviews.add(review);
    }
}

 class Author {
    private String name;
    private List<Paper> submittedPapers;

public Author() {
    }
    public Author(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void submitPaper(Paper paper) {
        submittedPapers.add(paper);
    }

    public int getPapersSubmitted() {
        return submittedPapers.size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:18:20
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample8\src\FJC.java:64: 错误: 找不到符号
    public Review(Reviewers reviewer, Paper paper, boolean isAccept, String feedback, Date date) {
                  ^
  符号:   类 Reviewers
  位置: 类 Review
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample8\src\FJC.java:31: 错误: 找不到符号
        if (reviews.isEmpty()) {
            ^
  符号:   变量 reviews
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample8\src\FJC.java:34: 错误: 找不到符号
        boolean firstIsAccept = reviews.get(0).isAccept();
                                ^
  符号:   变量 reviews
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample8\src\FJC.java:35: 错误: 找不到符号
        for (Review r : reviews) {
                        ^
  符号:   变量 reviews
  位置: 类 Reviewer
4 个错误
=== END COMPILE LOG ===*/
