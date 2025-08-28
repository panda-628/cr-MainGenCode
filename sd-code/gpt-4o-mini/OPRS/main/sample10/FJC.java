import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a User in the system.
 */
abstract class User {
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
 * Represents an Author who can submit papers.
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

    public void submitPaper(Paper paper) {
        submittedPapers.add(paper);
        paper.setAuthor(this);
    }

    public int countSubmittedPapers() {
        return submittedPapers.size();
    }

    public double calculateAcceptanceRate() {
        int acceptedCount = 0;
        for (Paper paper : submittedPapers) {
            if (paper.getFinalDecision() == Paper.Decision.ACCEPT) {
                acceptedCount++;
            }
        }
        return submittedPapers.isEmpty() ? 0.0 : Math.round((double) acceptedCount / submittedPapers.size() * 100.0) / 100.0;
    }
}

/**
 * Represents a Reviewer who can review papers.
 */
class Reviewer extends User {
    private List<Review> reviews;

public Reviewer() {
        this.reviews = new ArrayList<>();
    }
    public Reviewer(String name) {
        super(name);
        this.reviews = new ArrayList<>();
    }

    public void assignReview(Review review) {
        reviews.add(review);
        review.setReviewer(this);
    }

    public int countUnsubmittedReviews() {
        int count = 0;
        for (Review review : reviews) {
            if (!review.isSubmitted()) {
                count++;
            }
        }
        return count;
    }

    public double calculateHistoricalAverage() {
        int acceptedCount = 0;
        for (Review review : reviews) {
            if (review.getGrade() == Review.Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        return reviews.isEmpty() ? 0.0 : Math.round((double) acceptedCount / reviews.size() * 100.0) / 100.0;
    }
}

/**
 * Represents a Paper that can be reviewed.
 */
class Paper {
    private String title;
    private boolean isResearchPaper;
    private List<Review> reviews;
    private Decision finalDecision;

 enum Decision {
        ACCEPT, REJECT, NONE
    }

public Paper() {
        this.reviews = new ArrayList<>();
        this.finalDecision = Decision.NONE;
    }
    public Paper(String title, boolean isResearchPaper) {
        this.title = title;
        this.isResearchPaper = isResearchPaper;
        this.reviews = new ArrayList<>();
        this.finalDecision = Decision.NONE;
    }

    public void addReview(Review review) {
        reviews.add(review);
    }

    public boolean allReviewsAreConsistent() {
        if (reviews.isEmpty()) return false;

        boolean allAccept = reviews.stream().allMatch(r -> r.getGrade() == Review.Grade.ACCEPT);
        boolean allReject = reviews.stream().allMatch(r -> r.getGrade() == Review.Grade.REJECT);
        return allAccept || allReject;
    }

    public Decision getFinalDecision() {
        return finalDecision;
    }

    public void setFinalDecision(Decision finalDecision) {
        this.finalDecision = finalDecision;
    }
}

/**
 * Represents a Review of a paper by a reviewer.
 */
class Review {
 enum Grade {
        ACCEPT, REJECT
    }

    private Reviewer reviewer;
    private String feedback;
    private Grade grade;
    private boolean submitted;

public Review() {
        this.submitted = false;
    }
    public Review(Reviewer reviewer, String feedback, Grade grade) {
        this.reviewer = reviewer;
        this.feedback = feedback;
        this.grade = grade;
        this.submitted = false;
    }

    public void submit() {
        this.submitted = true;
    }

    public boolean isSubmitted() {
        return submitted;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setReviewer(Reviewer reviewer) {
        this.reviewer = reviewer;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:39:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\OPRS_sample10\src\FJC.java:36: 错误: 找不到符号
        paper.setAuthor(this);
             ^
  符号:   方法 setAuthor(Author)
  位置: 类型为Paper的变量 paper
1 个错误
=== END COMPILE LOG ===*/
