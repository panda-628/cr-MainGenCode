/**
 * Represents a user who can be an author, reviewer, or co-chair.
 */
 class User {
    private String name;
    private List<Paper> papers;
    private List<Review> reviews;

public User() {
        this.papers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }
    public User(String name) {
        this.name = name;
        this.papers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Paper> getPapers() {
        return papers;
    }

    public void addPaper(Paper paper) {
        papers.add(paper);
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void addReview(Review review) {
        reviews.add(review);
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:48:28
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPRS_sample10\src\FJC.java:6: 错误: 找不到符号
    private List<Paper> papers;
            ^
  符号:   类 List
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPRS_sample10\src\FJC.java:6: 错误: 找不到符号
    private List<Paper> papers;
                 ^
  符号:   类 Paper
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPRS_sample10\src\FJC.java:7: 错误: 找不到符号
    private List<Review> reviews;
            ^
  符号:   类 List
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPRS_sample10\src\FJC.java:7: 错误: 找不到符号
    private List<Review> reviews;
                 ^
  符号:   类 Review
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPRS_sample10\src\FJC.java:24: 错误: 找不到符号
    public List<Paper> getPapers() {
           ^
  符号:   类 List
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPRS_sample10\src\FJC.java:24: 错误: 找不到符号
    public List<Paper> getPapers() {
                ^
  符号:   类 Paper
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPRS_sample10\src\FJC.java:28: 错误: 找不到符号
    public void addPaper(Paper paper) {
                         ^
  符号:   类 Paper
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPRS_sample10\src\FJC.java:32: 错误: 找不到符号
    public List<Review> getReviews() {
           ^
  符号:   类 List
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPRS_sample10\src\FJC.java:32: 错误: 找不到符号
    public List<Review> getReviews() {
                ^
  符号:   类 Review
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPRS_sample10\src\FJC.java:36: 错误: 找不到符号
    public void addReview(Review review) {
                          ^
  符号:   类 Review
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPRS_sample10\src\FJC.java:11: 错误: 找不到符号
        this.papers = new ArrayList<>();
                          ^
  符号:   类 ArrayList
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPRS_sample10\src\FJC.java:12: 错误: 找不到符号
        this.reviews = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 User
12 个错误
=== END COMPILE LOG ===*/
