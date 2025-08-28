import java.util.*;
import java.text.DecimalFormat;

/**
 * Represents a user with a name and roles.
 */
 class User {
    private String name;
    private Set<String> roles;

    /**
     * @param name The name of the user.
     * @param roles The roles of the user (e.g., author, reviewer, chair).
     */
public User() {
    }
    public User(String name, Set<String> roles) {
        this.name = name;
        this.roles = roles;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }
}

/**
 * Represents a paper with a title, type (research or experience report), and a list of reviewers.
 */
 class Paper {
    private String title;
    private String type;
    private List<Review> reviews;
    private User author;
    private boolean submitted;
    private boolean allReviewsSubmitted;
    private boolean allReviewsSame;

    /**
     * @param title The title of the paper.
     * @param type The type of the paper (research or experience report).
     * @param author The author of the paper.
     */
public Paper() {
        this.reviews = new ArrayList<>();
        this.submitted = false;
        this.allReviewsSubmitted = false;
        this.allReviewsSame = false;
    }
    public Paper(String title, String type, User author) {
        this.title = title;
        this.type = type;
        this.reviews = new ArrayList<>();
        this.author = author;
        this.submitted = false;
        this.allReviewsSubmitted = false;
        this.allReviewsSame = false;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getType() {
        return type;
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

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
        this.author = author;
    }

    public boolean isSubmitted() {
        return submitted;
    }

    public void setSubmitted(boolean submitted) {
        this.submitted = submitted;
    }

    public boolean isAllReviewsSubmitted() {
        return allReviewsSubmitted;
    }

    public void setAllReviewsSubmitted(boolean allReviewsSubmitted) {
        this.allReviewsSubmitted = allReviewsSubmitted;
    }

    public boolean isAllReviewsSame() {
        return allReviewsSame;
    }

    public void setAllReviewsSame(boolean allReviewsSame) {
        this.allReviewsSame = allReviewsSame;
    }

    public int countUnsubmittedReviews(User reviewer) {
        int count = 0;
        for (Review review : reviews) {
            if (review.getReviewer() == reviewer && !review.isSubmitted()) {
                count++;
            }
        }
        return count;
    }

    public boolean isAllReviewsSubmitted() {
        for (Review review : reviews) {
            if (!review.isSubmitted()) {
                return false;
            }
        }
        return true;
    }

    public boolean isAllReviewsSame() {
        if (reviews.isEmpty()) {
            return true;
        }
        String firstGrade = reviews.get(0).getGrade();
        for (Review review : reviews) {
            if (!firstGrade.equals(review.getGrade())) {
                return false;
            }
        }
        return true;
    }

    public double calculateAcceptanceRate() {
        if (reviews.isEmpty()) {
            return 0.0;
        }
        int acceptedCount = 0;
        for (Review review : reviews) {
            if ("Accept".equals(review.getGrade())) {
                acceptedCount++;
            }
        }
        double rate = (double) acceptedCount / reviews.size();
        DecimalFormat df = new DecimalFormat("#.00");
        return Double.parseDouble(df.format(rate));
    }
}

/**
 * Represents a review with feedback and a grade (Accept or Reject).
 */
 class Review {
    private String feedback;
    private String grade;
    private User reviewer;
    private boolean submitted;

    /**
     * @param feedback The feedback of the review.
     * @param grade The grade of the review (Accept or Reject).
     * @param reviewer The reviewer who wrote the review.
     */
public Review() {
        this.submitted = false;
    }
    public Review(String feedback, String grade, User reviewer) {
        this.feedback = feedback;
        this.grade = grade;
        this.reviewer = reviewer;
        this.submitted = false;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public User getReviewer() {
        return reviewer;
    }

    public void setReviewer(User reviewer) {
        this.reviewer = reviewer;
    }

    public boolean isSubmitted() {
        return submitted;
    }

    public void setSubmitted(boolean submitted) {
        this.submitted = submitted;
    }
}

/**
 * Represents the chair responsible for making the final decision on papers.
 */
 class Chair {
public Chair() {
    }
    public String makeFinalDecision(Paper paper) {
        if (paper.isAllReviewsSubmitted()) {
            if (paper.isAllReviewsSame()) {
                return "Final decision made: " + paper.getReviews().get(0).getGrade();
            } else {
                return "Final decision made: Pending";
            }
        } else {
            return "Final decision made: Pending";
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:48:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPRS_sample2\src\FJC.java:130: 错误: 已在类 Paper中定义了方法 isAllReviewsSubmitted()
    public boolean isAllReviewsSubmitted() {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPRS_sample2\src\FJC.java:139: 错误: 已在类 Paper中定义了方法 isAllReviewsSame()
    public boolean isAllReviewsSame() {
                   ^
2 个错误
=== END COMPILE LOG ===*/
