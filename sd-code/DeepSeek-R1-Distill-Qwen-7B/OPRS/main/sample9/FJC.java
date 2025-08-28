import java.util.ArrayList;
import java.util.List;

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

    public void addReview(Review review) {
        this.reviews.add(review);
    }

    @Override
    public int countUnsubmittedReviews() {
        int count = 0;
        for (Review review : reviews) {
            if (!review.isSubmitted()) {
                count++;
            }
        }
        return count;
    }

    @Override
    public void markSubmitted(Review review) {
        review.setSubmitted(true);
    }

    public void getReviews() {
        return this.reviews;
    }

    @Override
    public String getName() {
        return name;
    }
}

 class Review {
    private ReviewReviewer reviewer;
    private Paper paper;
    private String feedback;
    private int grade;

public Review() {
    }
    public Review(ReviewReviewer reviewer, Paper paper, String feedback) {
        this.reviewer = reviewer;
        this.paper = paper;
        this.feedback = feedback;
        this.grade = (feedback.equals("Accept") ? 1 : 0);
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
        this.grade = (feedback.equals("Accept") ? 1 : 0);
    }

    public String getFeedback() {
        return feedback;
    }

    public boolean isSubmitted() {
        return this.reviews.contains(this); // Assuming each Review has a reference to the Reviewer
    }

    public void setSubmitted(boolean submitted) {
        thissubmitted = submitted;
    }

    @Override
    public String getName() {
        return "";// This method is not used, so returning empty string
    }
}

 class Paper {
    private String title;
    private String type;
    private List<Review> reviews;
    private Chair chair;

public Paper() {
        this.reviews = new ArrayList<>();
        this.chair = null;
    }
    public Paper(String title, String type) {
        this.title = title;
        this.type = type;
        this.reviews = new ArrayList<>();
        this.chair = null;
    }

    public void setChair(Chair chair) {
        this.chair = chair;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getType() {
        return type;
    }

    @Override
    public List<Review> getReviews() {
        return reviews;
    }

    @Override
    public String getName() {
        return "";
    }
}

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

    public void submitPaper(Paper paper) {
        this.submittedPapers.add(paper);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int countSubmittedPapers() {
        return this.submittedPapers.size();
    }
}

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
}

 class ComputationalRequirements {
public ComputationalRequirements() {
    }
    public int countUnsubmittedReviews(ReviewReviewer reviewer) {
        int count = 0;
        for (Review review : reviewer.getReviews()) {
            if (!review.isSubmitted()) {
                count++;
            }
        }
        return count;
    }

    public boolean checkAllReviewsConsistent(Paper paper) {
        Set<Integer> grades = new HashSet<>();
        for (Review review : paper.getReviews()) {
            grades.add(review.getGrade());
        }
        return grades.size() <= 1;
    }

    public int countSubmittedPapersAuthor(Author author) {
        return author.countSubmittedPapers();
    }

    public double calculateAcceptanceRateAuthor(Author author) {
        int accepted = 0;
        int total = author.countSubmittedPapers();
        if (total == 0) {
            return 0.0;
        }
        for (Paper paper : author.getSubmittedPapers()) {
            boolean allAccepted = true;
            for (Review review : paper.getReviews()) {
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

    public double calculateAverageGradeReviewer(ReviewReviewer reviewer) {
        int sum = 0;
        int count = reviewer.getReviews().size();
        if (count == 0) {
            return 0.0;
        }
        for (Review review : reviewer.getReviews()) {
            sum += review.getGrade();
        }
        return Math.round((sum * 100.0) / count) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:18:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:44: 错误: 找不到符号
    private ReviewReviewer reviewer;
            ^
  符号:   类 ReviewReviewer
  位置: 类 Review
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:49: 错误: 找不到符号
    public Review(ReviewReviewer reviewer, Paper paper, String feedback) {
                  ^
  符号:   类 ReviewReviewer
  位置: 类 Review
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:154: 错误: 找不到符号
    public int countUnsubmittedReviews(ReviewReviewer reviewer) {
                                       ^
  符号:   类 ReviewReviewer
  位置: 类 ComputationalRequirements
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:197: 错误: 找不到符号
    public double calculateAverageGradeReviewer(ReviewReviewer reviewer) {
                                                ^
  符号:   类 ReviewReviewer
  位置: 类 ComputationalRequirements
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:17: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:28: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:34: 错误: 不兼容的类型: 意外的返回值
        return this.reviews;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:37: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:66: 错误: 找不到符号
        return this.reviews.contains(this); // Assuming each Review has a reference to the Reviewer
                   ^
  符号: 变量 reviews
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:70: 错误: 找不到符号
        thissubmitted = submitted;
        ^
  符号:   变量 thissubmitted
  位置: 类 Review
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:73: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:96: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:101: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:106: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:111: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:130: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:135: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:165: 错误: 找不到符号
        Set<Integer> grades = new HashSet<>();
        ^
  符号:   类 Set
  位置: 类 ComputationalRequirements
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:165: 错误: 找不到符号
        Set<Integer> grades = new HashSet<>();
                                  ^
  符号:   类 HashSet
  位置: 类 ComputationalRequirements
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:167: 错误: 找不到符号
            grades.add(review.getGrade());
                             ^
  符号:   方法 getGrade()
  位置: 类型为Review的变量 review
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:182: 错误: 找不到符号
        for (Paper paper : author.getSubmittedPapers()) {
                                 ^
  符号:   方法 getSubmittedPapers()
  位置: 类型为Author的变量 author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:185: 错误: 找不到符号
                if (review.getGrade() != 1) {
                          ^
  符号:   方法 getGrade()
  位置: 类型为Review的变量 review
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample9\src\FJC.java:204: 错误: 找不到符号
            sum += review.getGrade();
                         ^
  符号:   方法 getGrade()
  位置: 类型为Review的变量 review
23 个错误
=== END COMPILE LOG ===*/
