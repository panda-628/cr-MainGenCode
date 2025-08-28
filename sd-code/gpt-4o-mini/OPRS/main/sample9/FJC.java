import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Base class representing a user in the system.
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
 * Class representing an author who can submit papers.
 */
class Author extends User {
    private List<Paper> submittedPapers = new ArrayList<>();

public Author() {
    }
    public Author(String name) {
        super(name);
    }

    public void submitPaper(Paper paper) {
        submittedPapers.add(paper);
        paper.setAuthor(this);
    }

    public int countSubmittedPapers() {
        return submittedPapers.size();
    }

    public double calculateAcceptanceRate() {
        long acceptedCount = submittedPapers.stream()
                .filter(Paper::isAccepted)
                .count();
        return submittedPapers.isEmpty() ? 0 : (double) acceptedCount / submittedPapers.size();
    }
}

/**
 * Class representing a reviewer who reviews papers.
 */
class Reviewer extends User {
    private List<Review> reviewsAssigned = new ArrayList<>();

public Reviewer() {
    }
    public Reviewer(String name) {
        super(name);
    }

    public void assignReview(Review review) {
        reviewsAssigned.add(review);
        review.setReviewer(this);
    }

    public int countUnsubmittedReviews() {
        return (int) reviewsAssigned.stream()
                .filter(review -> !review.isSubmitted())
                .count();
    }

    public double calculateAverageScore() {
        long acceptedCount = reviewsAssigned.stream()
                .filter(review -> review.getGrade() == Review.Grade.ACCEPT)
                .count();
        return reviewsAssigned.isEmpty() ? 0.0 : (double) acceptedCount / reviewsAssigned.size();
    }
}

/**
 * Class representing a co-chair who makes final decisions on papers.
 */
class CoChair extends User {
public CoChair() {
    }
    public CoChair(String name) {
        super(name);
    }

    public boolean allReviewsUniform(Paper paper) {
        List<Review.Grade> grades = paper.getReviews().stream()
                .map(Review::getGrade)
                .distinct()
                .collect(Collectors.toList());
        return grades.size() == 1; // All grades are the same
    }

    public void makeFinalDecision(Paper paper) {
        if (!allReviewsUniform(paper)) {
            throw new IllegalArgumentException("Not all reviews are uniform.");
        }
        // Logic to make a final decision on the paper
        paper.setFinalDecision(paper.getReviews().get(0).getGrade());
    }
}

/**
 * Class representing a paper submitted by an author.
 */
class Paper {
    private String title;
    private boolean isResearchPaper;
    private Author author;
    private List<Reviewer> reviewers = new ArrayList<>();
    private List<Review> reviews = new ArrayList<>();
    private Review.Grade finalDecision;

public Paper() {
    }
    public Paper(String title, boolean isResearchPaper) {
        this.title = title;
        this.isResearchPaper = isResearchPaper;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public void addReviewer(Reviewer reviewer) {
        reviewers.add(reviewer);
    }

    public void addReview(Review review) {
        reviews.add(review);
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public boolean isAccepted() {
        return reviews.stream().allMatch(review -> review.getGrade() == Review.Grade.ACCEPT);
    }

    public void setFinalDecision(Review.Grade grade) {
        this.finalDecision = grade;
    }
}

/**
 * Class representing a review of a paper by a reviewer.
 */
class Review {
 enum Grade { ACCEPT, REJECT }

    private Reviewer reviewer;
    private String feedback;
    private Grade grade;
    private boolean submitted;

public Review() {
        this.submitted = false;
    }
    public Review(Reviewer reviewer, String feedback) {
        this.reviewer = reviewer;
        this.feedback = feedback;
        this.submitted = false;
    }

    public void submit(Grade grade) {
        this.grade = grade;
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
2025-06-30 09:06:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
