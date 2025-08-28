import java.util.*;

 class User {
    private String name;
    private String role;

public User() {
    }
    public User(String name, String role) {
        this.name = name;
        this.role = role;
    }

    public String getName() { return name; }
    public String getRole() { return role; }
}

 class Reviewer {
    private String name;
    private Set<Paper> reviewedPapers;
    private Set<Review> reviews;
    private boolean[] isSubmitted;

public Reviewer() {
        this.reviewedPapers = new HashSet<>();
        this.reviews = new HashSet<>();
        this.isSubmitted = new boolean[reviews.size()];
    }
    public Reviewer(String name) {
        this.name = name;
        this.reviewedPapers = new HashSet<>();
        this.reviews = new HashSet<>();
        this.isSubmitted = new boolean[reviews.size()];
    }

    public String getName() { return name; }
    public Set<Paper> getReviewedPapers() {
        Set<Paper> result = new HashSet<>();
        for (Paper paper : reviewedPapers) {
            result.add(paper);
        }
        return result;
    }
    public Set<Review> getReviews() {
        Set<Review> result = new HashSet<>();
        for (Review review : reviews) {
            result.add(review);
        }
        return result;
    }
    public int getReviewCount() { return reviews.size(); }
    public void setSubmitted(boolean[] submitted) {
        if (submitted.length != isSubmitted.length) {
            throw new IllegalArgumentException("Mismatch in submitted array length");
        }
        for (int i = 0; i < submitted.length; i++) {
            isSubmitted[i] = submitted[i];
        }
    }
    public boolean[] getSubmitted() {
        return isSubmitted;
    }

    public boolean allReviewsSame() {
        if (getReviews().isEmpty()) {
            return false;
        }
        String first = getReviews().iterator().next().getFeedback();
        for (Review r : getReviews()) {
            if (r.getFeedback() != first) {
                return false;
            }
        }
        return true;
    }

    public double getAverageGrade() {
        if (getReviews().isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Review r : getReviews()) {
            sum += r.getGrade();
        }
        double average = sum / getReviews().size();
        average = Math.round(average * 100.0) / 100.0;
        return average;
    }

    public double getUnsubmittedReviews() {
        int count = 0;
        for (Review r : getReviews()) {
            if (!r.isSubmitted()) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:19:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample2\src\FJC.java:18: 错误: 找不到符号
    private Set<Paper> reviewedPapers;
                ^
  符号:   类 Paper
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample2\src\FJC.java:19: 错误: 找不到符号
    private Set<Review> reviews;
                ^
  符号:   类 Review
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample2\src\FJC.java:30: 错误: 找不到符号
    public Set<Paper> getReviewedPapers() {
               ^
  符号:   类 Paper
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample2\src\FJC.java:37: 错误: 找不到符号
    public Set<Review> getReviews() {
               ^
  符号:   类 Review
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample2\src\FJC.java:31: 错误: 找不到符号
        Set<Paper> result = new HashSet<>();
            ^
  符号:   类 Paper
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample2\src\FJC.java:32: 错误: 找不到符号
        for (Paper paper : reviewedPapers) {
             ^
  符号:   类 Paper
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample2\src\FJC.java:38: 错误: 找不到符号
        Set<Review> result = new HashSet<>();
            ^
  符号:   类 Review
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample2\src\FJC.java:39: 错误: 找不到符号
        for (Review review : reviews) {
             ^
  符号:   类 Review
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample2\src\FJC.java:62: 错误: 找不到符号
        for (Review r : getReviews()) {
             ^
  符号:   类 Review
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample2\src\FJC.java:75: 错误: 找不到符号
        for (Review r : getReviews()) {
             ^
  符号:   类 Review
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample2\src\FJC.java:85: 错误: 找不到符号
        for (Review r : getReviews()) {
             ^
  符号:   类 Review
  位置: 类 Reviewer
11 个错误
=== END COMPILE LOG ===*/
