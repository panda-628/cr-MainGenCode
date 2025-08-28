import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Represents a user in the system, which can be an Author, Reviewer, or Co-Chair.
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
 * Represents an author who can submit papers.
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
        long acceptedCount = submittedPapers.stream().filter(Paper::isAccepted).count();
        return submittedPapers.isEmpty() ? 0.0 : 
               BigDecimal.valueOf((double) acceptedCount / submittedPapers.size())
                         .setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}

/**
 * Represents a reviewer who can review papers.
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
        return (int) reviews.stream().filter(review -> !review.isSubmitted()).count();
    }

    public double calculateAverageGrade() {
        long acceptCount = reviews.stream().filter(review -> review.getGrade() == Review.Grade.ACCEPT).count();
        return reviews.isEmpty() ? 0.0 : 
               BigDecimal.valueOf((double) acceptCount / reviews.size())
                         .setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}

/**
 * Represents a co-chair who can make final decisions on papers.
 */
class CoChair extends User {
    
public CoChair() {
    }
    public CoChair(String name) {
        super(name);
    }

    public boolean canMakeFinalDecision(Paper paper) {
        return paper.allReviewsAreSame();
    }
}

/**
 * Represents a paper with a title and type.
 */
class Paper {
    private String title;
    private String type; // "Research" or "Experience Report"
    private List<Review> reviews;
    private Author author;

public Paper() {
        this.reviews = new ArrayList<>();
    }
    public Paper(String title, String type) {
        this.title = title;
        this.type = type;
        this.reviews = new ArrayList<>();
    }

    public void addReview(Review review) {
        reviews.add(review);
        review.setPaper(this);
    }

    public boolean isAccepted() {
        return reviews.stream().allMatch(review -> review.getGrade() == Review.Grade.ACCEPT);
    }

    public boolean allReviewsAreSame() {
        return reviews.stream().map(Review::getGrade).distinct().count() == 1;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }
}

/**
 * Represents a review of a paper.
 */
class Review {
 enum Grade {
        ACCEPT, REJECT
    }

    private Grade grade;
    private String feedback;
    private boolean submitted;
    private Reviewer reviewer;
    private Paper paper;

public Review() {
        this.submitted = false;
    }
    public Review(Grade grade, String feedback) {
        this.grade = grade;
        this.feedback = feedback;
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

    public void setPaper(Paper paper) {
        this.paper = paper;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:02:17
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
