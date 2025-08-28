import java.util.*;
import java.text.DecimalFormat;

/**
 * Represents a user with a name.
 */
 class User {
    private String name;

public User() {
    }
    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a paper with a title, type, and a list of reviews.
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

    public void addReview(Review review) {
        this.reviews.add(review);
    }

    public void removeReview(Review review) {
        this.reviews.remove(review);
    }
}

/**
 * Represents a review with feedback and a grade (Accept or Reject).
 */
 class Review {
    private String feedback;
    private Grade grade;

public Review() {
    }
    public Review(String feedback, Grade grade) {
        this.feedback = feedback;
        this.grade = grade;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }
}

/**
 * Enum representing the grade of a review (Accept or Reject).
 */
enum Grade {
    Accept,
    Reject
}

/**
 * Represents a reviewer with a name, a list of assigned papers, and a list of reviews.
 */
 class Reviewer extends User {
    private List<Paper> assignedPapers;
    private List<Review> reviews;

public Reviewer() {
        this.assignedPapers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }
    public Reviewer(String name) {
        super(name);
        this.assignedPapers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }

    public List<Paper> getAssignedPapers() {
        return assignedPapers;
    }

    public void setAssignedPapers(List<Paper> assignedPapers) {
        this.assignedPapers = assignedPapers;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public void addAssignedPaper(Paper paper) {
        this.assignedPapers.add(paper);
    }

    public void removeAssignedPaper(Paper paper) {
        this.assignedPapers.remove(paper);
    }

    public void addReview(Review review) {
        this.reviews.add(review);
    }

    public void removeReview(Review review) {
        this.reviews.remove(review);
    }

    /**
     * Calculate the number of unsubmitted reviews for the reviewer.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        return assignedPapers.stream().mapToInt(paper -> paper.getReviews().size()).sum();
    }
}

/**
 * Represents an author with a name and a list of submitted papers.
 */
 class Author extends User {
    private List<Paper> submittedPapers;

public Author() {
        this.submittedPapers = new ArrayList<>();
    }
    public Author(String name) {
        super(name);
        this.submittedPapers = new ArrayList<>();
    }

    public List<Paper> getSubmittedPapers() {
        return submittedPapers;
    }

    public void setSubmittedPapers(List<Paper> submittedPapers) {
        this.submittedPapers = submittedPapers;
    }

    public void addSubmittedPaper(Paper paper) {
        this.submittedPapers.add(paper);
    }

    public void removeSubmittedPaper(Paper paper) {
        this.submittedPapers.remove(paper);
    }

    /**
     * Count the total number of papers submitted by the author.
     * @return The total number of submitted papers.
     */
    public int countSubmittedPapers() {
        return submittedPapers.size();
    }

    /**
     * Calculate the acceptance rate of papers for the author.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int totalPapers = submittedPapers.size();
        if (totalPapers == 0) {
            return 0.0;
        }
        int acceptedPapers = (int) submittedPapers.stream()
                .filter(paper -> paper.getReviews().stream().allMatch(review -> review.getGrade() == Grade.Accept))
                .count();
        return new DecimalFormat("0.00").parse(String.valueOf(acceptedPapers * 100.0 / totalPapers)).doubleValue();
    }
}

/**
 * Represents the chair with a name.
 */
 class Chair extends User {
public Chair() {
    }
    public Chair(String name) {
        super(name);
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:48:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPRS_sample6\src\FJC.java:208: 错误: 未报告的异常错误ParseException; 必须对其进行捕获或声明以便抛出
        return new DecimalFormat("0.00").parse(String.valueOf(acceptedPapers * 100.0 / totalPapers)).doubleValue();
                                              ^
1 个错误
=== END COMPILE LOG ===*/
