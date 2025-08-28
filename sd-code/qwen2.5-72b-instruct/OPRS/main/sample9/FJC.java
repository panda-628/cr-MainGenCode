import java.util.ArrayList;
import java.util.List;

/**
 * Base class representing a user in the system.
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

    public List<Paper> getSubmittedPapers() {
        return submittedPapers;
    }

    /**
     * Adds a paper to the author's list of submitted papers.
     * @param paper The paper to be added.
     */
    public void addPaper(Paper paper) {
        submittedPapers.add(paper);
        paper.setAuthor(this);
    }
}

/**
 * Represents a reviewer who reviews papers.
 */
class Reviewer extends User {
    private List<Paper> assignedPapers;
    private List<Review> submittedReviews;

public Reviewer() {
        this.assignedPapers = new ArrayList<>();
        this.submittedReviews = new ArrayList<>();
    }
    public Reviewer(String name) {
        super(name);
        this.assignedPapers = new ArrayList<>();
        this.submittedReviews = new ArrayList<>();
    }

    public List<Paper> getAssignedPapers() {
        return assignedPapers;
    }

    public List<Review> getSubmittedReviews() {
        return submittedReviews;
    }

    /**
     * Assigns a paper to the reviewer.
     * @param paper The paper to be assigned.
     */
    public void assignPaper(Paper paper) {
        assignedPapers.add(paper);
        paper.addReviewer(this);
    }

    /**
     * Submits a review for a paper.
     * @param paper The paper being reviewed.
     * @param feedback The feedback provided by the reviewer.
     * @param grade The grade (Accept/Reject) given by the reviewer.
     */
    public void submitReview(Paper paper, String feedback, Grade grade) {
        Review review = new Review(feedback, grade, this, paper);
        submittedReviews.add(review);
        paper.addReview(review);
    }
}

/**
 * Represents a paper submitted by an author.
 */
class Paper {
    private String title;
    private String type; // "Research" or "Experience Report"
    private Author author;
    private List<Reviewer> reviewers;
    private List<Review> reviews;

public Paper() {
        this.reviewers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }
    public Paper(String title, String type) {
        this.title = title;
        this.type = type;
        this.reviewers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public List<Reviewer> getReviewers() {
        return reviewers;
    }

    /**
     * Adds a reviewer to the paper.
     * @param reviewer The reviewer to be added.
     */
    public void addReviewer(Reviewer reviewer) {
        reviewers.add(reviewer);
    }

    public List<Review> getReviews() {
        return reviews;
    }

    /**
     * Adds a review to the paper.
     * @param review The review to be added.
     */
    public void addReview(Review review) {
        reviews.add(review);
    }
}

/**
 * Represents a review submitted by a reviewer for a paper.
 */
class Review {
    private String feedback;
    private Grade grade;
    private Reviewer reviewer;
    private Paper paper;

public Review() {
    }
    public Review(String feedback, Grade grade, Reviewer reviewer, Paper paper) {
        this.feedback = feedback;
        this.grade = grade;
        this.reviewer = reviewer;
        this.paper = paper;
    }

    public String getFeedback() {
        return feedback;
    }

    public Grade getGrade() {
        return grade;
    }

    public Reviewer getReviewer() {
        return reviewer;
    }

    public Paper getPaper() {
        return paper;
    }
}

/**
 * Enum representing the grade of a review.
 */
enum Grade {
    ACCEPT, REJECT
}

/**
 * Computational methods for the review system.
 */
 class ReviewSystem {

    /**
     * Calculate the number of unsubmitted reviews for a given reviewer.
     * @param reviewer The reviewer whose unsubmitted reviews are to be counted.
     * @return The number of unsubmitted reviews. Returns 0 if all reviews are submitted.
     */
public ReviewSystem() {
    }
    public static int calculateUnsubmittedReviews(Reviewer reviewer) {
        int assignedCount = reviewer.getAssignedPapers().size();
        int submittedCount = reviewer.getSubmittedReviews().size();
        return Math.max(0, assignedCount - submittedCount);
    }

    /**
     * Check if all reviews for a paper are either exclusively Accept or exclusively Reject.
     * @param paper The paper to check.
     * @return True if all reviews are consistent, false otherwise.
     */
    public static boolean checkConsistentReviews(Paper paper) {
        List<Review> reviews = paper.getReviews();
        if (reviews.isEmpty()) {
            return false;
        }
        Grade firstGrade = reviews.get(0).getGrade();
        for (Review review : reviews) {
            if (!review.getGrade().equals(firstGrade)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Count the total number of papers submitted by an author.
     * @param author The author whose papers are to be counted.
     * @return The total number of papers submitted by the author.
     */
    public static int countPapersSubmittedByAuthor(Author author) {
        return author.getSubmittedPapers().size();
    }

    /**
     * Calculate the acceptance rate of papers for an author.
     * @param author The author whose acceptance rate is to be calculated.
     * @return The acceptance rate rounded to two decimal places.
     */
    public static double calculateAcceptanceRate(Author author) {
        List<Paper> papers = author.getSubmittedPapers();
        int acceptedCount = 0;
        for (Paper paper : papers) {
            if (checkConsistentReviews(paper) && paper.getReviews().get(0).getGrade() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        return Math.round((double) acceptedCount / papers.size() * 100.0) / 100.0;
    }

    /**
     * Convert a reviewer's historical grades into a numerical average score.
     * @param reviewer The reviewer whose average score is to be calculated.
     * @return The average score rounded to two decimal places.
     */
    public static double calculateReviewerAverageScore(Reviewer reviewer) {
        List<Review> reviews = reviewer.getSubmittedReviews();
        if (reviews.isEmpty()) {
            return 0.0;
        }
        int acceptCount = 0;
        for (Review review : reviews) {
            if (review.getGrade() == Grade.ACCEPT) {
                acceptCount++;
            }
        }
        double average = (double) acceptCount / reviews.size();
        return Math.round(average * 100.0) / 100.0;
    }

    public static void main(String[] args) {
        // Example usage
        Author author = new Author("John Doe");
        Reviewer reviewer1 = new Reviewer("Alice");
        Reviewer reviewer2 = new Reviewer("Bob");

        Paper paper1 = new Paper("AI in Healthcare", "Research");
        Paper paper2 = new Paper("Agile Practices", "Experience Report");

        author.addPaper(paper1);
        author.addPaper(paper2);

        reviewer1.assignPaper(paper1);
        reviewer2.assignPaper(paper1);

        reviewer1.submitReview(paper1, "Great work!", Grade.ACCEPT);
        reviewer2.submitReview(paper1, "Needs improvement.", Grade.REJECT);

        System.out.println("Unsubmitted Reviews: " + calculateUnsubmittedReviews(reviewer1));
        System.out.println("Consistent Reviews: " + checkConsistentReviews(paper1));
        System.out.println("Papers Submitted: " + countPapersSubmittedByAuthor(author));
        System.out.println("Acceptance Rate: " + calculateAcceptanceRate(author));
        System.out.println("Reviewer Average Score: " + calculateReviewerAverageScore(reviewer1));
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:45:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
