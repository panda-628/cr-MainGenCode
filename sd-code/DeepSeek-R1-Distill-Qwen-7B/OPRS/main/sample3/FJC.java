import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

 class Review {
    private String grade;
    private boolean submitted;
    private User submittedBy;

public Review() {
    }
    public Review(String grade, boolean submitted, User submittedBy) {
        this.grade = grade;
        this.submitted = submitted;
        this.submittedBy = submittedBy;
    }

    public String getGrade() {
        return grade;
    }

    public boolean getSubmitted() {
        return submitted;
    }

    public User getSubmittedBy() {
        return submittedBy;
    }

    public void setSubmitted(boolean submitted) {
        this.submitted = submitted;
        if (submitted) {
            submittedBy.addSubmittedReview(this);
        }
    }

    @Override
    public String toString() {
        return String.format("Review(grade: %s, submitted: %s, submittedBy: %s)", grade, submitted, submittedBy != null ? submittedBy.getName() : "unknown");
    }
}

 class User {
    private String name;

    public User() {
        this.name = "";
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    private List<Review> reviews;

    public User() {
        this.reviews = new ArrayList<>();
    }

    public void addReview(Review review) {
        reviews.add(review);
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public int getUnsubmittedReviews(User reviewer) {
        int count = 0;
        for (Review review : getReviewsByUser(reviewer)) {
            if (!review.getSubmitted()) {
                count++;
            }
        }
        return count;
    }

    private List<Review> reviewsByUser;

    public User() {
        this.reviewsByUser = new ArrayList<>();
    }

    public void addReviewByUser(User user, Review review) {
        reviewsByUser.add(review);
    }

    public List<Review> getReviewsByUser(User user) {
        return user.getReviewsByUser();
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return name;
    }
}

 class Paper {
    private String title;
    private String type;
    private User author;
    private List<Review> reviews;

public Paper() {
        this.reviews = new ArrayList<>();
    }
    public Paper(String title, String type, User author) {
        this.title = title;
        this.type = type;
        this.author = author;
        this.reviews = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public User getAuthor() {
        return author;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void addReview(Review review) {
        reviews.add(review);
    }

    @Override
    public String toString() {
        return String.format("Paper(%s, %s, %s)", title, type, author.getName());
    }
}

 class Reviewer extends User {
    // No additional fields or methods needed as it inherits from User
public Reviewer() {
    }
}

 class Main {
public Main() {
    }
    public static void main(String[] args) {
        // Example usage and testing
        // Create a user
        User author = new User();
        author.setName("Alice");
        author.addReview(new Review("Accept", true, new Reviewer()));
        author.addReview(new Review("Reject", false, new Reviewer()));
        
        // Example method calls
        System.out.println("Unsubmitted Reviews: " + author.getUnsubmittedReviews(new Reviewer()));
        System.out.println("All Reviews Same: " + author.allReviewsSame(new Paper("Example", "research", author)));
        System.out.println("Submitted Papers: " + author.countSubmittedPapers());
        System.out.println("Acceptance Rate: " + author.acceptanceRateOfPapers());
        System.out.println("Average Grade: " + author.getAverageGrade());
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:19:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample3\src\FJC.java:58: 错误: 已在类 User中定义了构造器 User()
    public User() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample3\src\FJC.java:82: 错误: 已在类 User中定义了构造器 User()
    public User() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample3\src\FJC.java:31: 错误: 找不到符号
            submittedBy.addSubmittedReview(this);
                       ^
  符号:   方法 addSubmittedReview(Review)
  位置: 类型为User的变量 submittedBy
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample3\src\FJC.java:91: 错误: 无法将类 User中的方法 getReviewsByUser应用到给定类型;
        return user.getReviewsByUser();
                   ^
  需要: User
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample3\src\FJC.java:159: 错误: 找不到符号
        System.out.println("All Reviews Same: " + author.allReviewsSame(new Paper("Example", "research", author)));
                                                        ^
  符号:   方法 allReviewsSame(Paper)
  位置: 类型为User的变量 author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample3\src\FJC.java:160: 错误: 找不到符号
        System.out.println("Submitted Papers: " + author.countSubmittedPapers());
                                                        ^
  符号:   方法 countSubmittedPapers()
  位置: 类型为User的变量 author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample3\src\FJC.java:161: 错误: 找不到符号
        System.out.println("Acceptance Rate: " + author.acceptanceRateOfPapers());
                                                       ^
  符号:   方法 acceptanceRateOfPapers()
  位置: 类型为User的变量 author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPRS_sample3\src\FJC.java:162: 错误: 找不到符号
        System.out.println("Average Grade: " + author.getAverageGrade());
                                                     ^
  符号:   方法 getAverageGrade()
  位置: 类型为User的变量 author
8 个错误
=== END COMPILE LOG ===*/
