import java.util.ArrayList;
import java.util.List;

 class Review {
    private final String reviewer;
    private final Paper paper;
    private final String feedback;
    private final char grade;
    private boolean submitted;

public Review() {
        this.submitted = false;
    }
    public Review(String reviewer, Paper paper, String feedback, char grade) {
        this.reviewer = reviewer;
        this.paper = paper;
        this.feedback = feedback;
        this.grade = grade;
        this.submitted = false;
    }

    public void setSubmitted(boolean submitted) {
        this.submitted = submitted;
    }

    @Override
    public String toString() {
        return String.format("Review by %s for %s: %s, %s", reviewer, paper, feedback, grade);
    }

    public boolean isSubmitted() {
        return submitted;
    }
}

 class Reviewer {
    private final String name;
    private final List<Paper> reviewedPapers;
    private final List<Review> reviews;

public Reviewer() {
        this.reviewedPapers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }
    public Reviewer(String name) {
        this.name = name;
        this.reviewedPapers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }

    public int getUnsubmittedReviews() {
        int count = 0;
        for (Review review : reviews) {
            if (!review.isSubmitted()) {
                count++;
            }
        }
        return count;
    }

    public void addReview(Paper paper, char grade, String feedback) {
        Review newReview = new Review(name, paper, feedback, grade);
        newReview.setSubmitted(false);
        reviews.add(newReview);
        reviewedPapers.add(paper);
    }

    public List<Paper> getReviewedPapers() {
        return reviewedPapers;
    }
}

 class Paper {
    private final String title;
    private final String type;
    private final List<Review> reviews;

public Paper() {
        this.reviews = new ArrayList<>();
    }
    public Paper(String title, String type) {
        this.title = title;
        this.type = type;
        this.reviews = new ArrayList<>();
    }

    public boolean areAllReviewsSame() {
        if (reviews.isEmpty()) {
            return true;
        }
        char firstGrade = reviews.get(0).grade;
        for (Review review : reviews) {
            if (review.grade != firstGrade) {
                return false;
            }
        }
        return true;
    }

    public void addReview(Review review) {
        reviews.add(review);
    }

    public List<Paper> getAllPapers() {
        return new ArrayList<>(reviews.stream().mapToInt(Review::getPaper).collect(Collectors.toList()));
    }
}

 class Author {
    private final String name;
    private final List<Paper> submittedPapers;

public Author() {
    }
    public Author(String name) {
        this.name = name;
        submittedPapers = new ArrayList<>();
    }

    public int getPapersSubmitted() {
        return submittedPapers.size();
    }

    public void addSubmittedPaper(Paper paper) {
        submittedPapers.add(paper);
    }

    public List<Paper> getAllSubmittedPapers() {
        return new ArrayList<>(submittedPapers);
    }
}

 class ComputationalRequirements {
public ComputationalRequirements() {
    }
    public static double getAcceptanceRate(Author author) {
        int accepted = 0;
        int total = author.getPapersSubmitted();
        if (total == 0) {
            return 0.0;
        }
        for (Paper paper : author.getAllSubmittedPapers()) {
            for (Review review : paper.getAllPapers()) {
                if (review.grade == 'A') {
                    accepted++;
                    break;
                }
            }
        }
        double rate = (double) accepted / total;
        return Math.round(rate * 100) / 100.0;
    }

    public static boolean areAllReviewsSame(Paper paper) {
        return paper.areAllReviewsSame();
    }

    public static int getUnsubmittedReviews(Review reviewer) {
        return reviewer.getUnsubmittedReviews();
    }

    public static double getAverageGrade(Reviewer reviewer) {
        int sum = 0;
        for (Review review : reviewer.getReviews()) {
            if (review.grade == 'A') {
                sum++;
            }
        }
        int count = reviewer.getReviews().size();
        if (count == 0) {
            return 0.0;
        }
        return Math.round((double) sum / count * 100) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:18:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample6\src\FJC.java:81: 错误: grade 在 Review 中是 private 访问控制
        char firstGrade = reviews.get(0).grade;
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample6\src\FJC.java:83: 错误: grade 在 Review 中是 private 访问控制
            if (review.grade != firstGrade) {
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample6\src\FJC.java:95: 错误: 方法引用无效
        return new ArrayList<>(reviews.stream().mapToInt(Review::getPaper).collect(Collectors.toList()));
                                                         ^
  找不到符号
    符号:   方法 getPaper(T)
    位置: 类 Review
  其中, T是类型变量:
    T扩展已在接口 Stream中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample6\src\FJC.java:95: 错误: 找不到符号
        return new ArrayList<>(reviews.stream().mapToInt(Review::getPaper).collect(Collectors.toList()));
                                                                                   ^
  符号:   变量 Collectors
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample6\src\FJC.java:129: 错误: 不兼容的类型: Paper无法转换为Review
            for (Review review : paper.getAllPapers()) {
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample6\src\FJC.java:130: 错误: grade 在 Review 中是 private 访问控制
                if (review.grade == 'A') {
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample6\src\FJC.java:145: 错误: 找不到符号
        return reviewer.getUnsubmittedReviews();
                       ^
  符号:   方法 getUnsubmittedReviews()
  位置: 类型为Review的变量 reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample6\src\FJC.java:150: 错误: 找不到符号
        for (Review review : reviewer.getReviews()) {
                                     ^
  符号:   方法 getReviews()
  位置: 类型为Reviewer的变量 reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample6\src\FJC.java:151: 错误: grade 在 Review 中是 private 访问控制
            if (review.grade == 'A') {
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample6\src\FJC.java:155: 错误: 找不到符号
        int count = reviewer.getReviews().size();
                            ^
  符号:   方法 getReviews()
  位置: 类型为Reviewer的变量 reviewer
10 个错误
=== END COMPILE LOG ===*/
