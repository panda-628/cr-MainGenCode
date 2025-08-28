import java.util.ArrayList;
import java.util.List;

// Base class for all users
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

// Represents a paper's review
class Review {
    private String feedback;
    private String grade;
    private Reviewer reviewer;
    private Paper paper;

public Review() {
    }
    public Review(String feedback, String grade, Reviewer reviewer, Paper paper) {
        this.feedback = feedback;
        this.grade = grade;
        this.reviewer = reviewer;
        this.paper = paper;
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

    public Reviewer getReviewer() {
        return reviewer;
    }

    public void setReviewer(Reviewer reviewer) {
        this.reviewer = reviewer;
    }

    public Paper getPaper() {
        return paper;
    }

    public void setPaper(Paper paper) {
        this.paper = paper;
    }
}

// Represents a paper
class Paper {
    private String title;
    private String type;
    private List<Review> reviews;
    private Author author;
    private String decision;

public Paper() {
        this.reviews = new ArrayList<>();
        this.decision = null;
    }
    public Paper(String title, String type, Author author) {
        this.title = title;
        this.type = type;
        this.author = author;
        this.reviews = new ArrayList<>();
        this.decision = null;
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

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public String getDecision() {
        return decision;
    }

    public void setDecision(String decision) {
        this.decision = decision;
    }

    /**
     * Checks if all reviews for this paper are either exclusively Accept or Reject.
     * @return True if all reviews are the same, false otherwise
     */
    public boolean allReviewsSame() {
        if (reviews.isEmpty()) {
            return true; // No reviews yet, consider as same
        }
        String firstGrade = reviews.get(0).getGrade();
        for (Review review : reviews) {
            if (!review.getGrade().equals(firstGrade)) {
                return false;
            }
        }
        return true;
    }

    public void addReview(Review review) {
        this.reviews.add(review);
    }
}

// Represents an author
class Author extends User {
    private List<Paper> papers;

public Author() {
        this.papers = new ArrayList<>();
    }
    public Author(String name) {
        super(name);
        this.papers = new ArrayList<>();
    }

    public List<Paper> getPapers() {
        return papers;
    }

    public void setPapers(List<Paper> papers) {
        this.papers = papers;
    }

    /**
     * Adds a paper to this author's list of submitted papers.
     * @param paper The paper to add
     */
    public void addPaper(Paper paper) {
        this.papers.add(paper);
        paper.setAuthor(this);
    }

    /**
     * Gets the total number of papers submitted by this author.
     * @return The count of papers
     */
    public int getPapersCount() {
        return this.papers.size();
    }

    /**
     * Calculates the acceptance rate of this author's papers.
     * @return The acceptance rate rounded to two decimal places
     */
    public double calculateAcceptanceRate() {
        int totalPapers = this.papers.size();
        if (totalPapers == 0) {
            return 0.0;
        }
        int acceptedCount = 0;
        for (Paper paper : this.papers) {
            if (paper.getDecision() != null && paper.getDecision().equals("Accept")) {
                acceptedCount++;
            }
        }
        return Math.round((acceptedCount * 100.0) / totalPapers) / 100.0;
    }
}

// Represents a reviewer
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

    public void setAssignedPapers(List<Paper> assignedPapers) {
        this.assignedPapers = assignedPapers;
    }

    public List<Review> getSubmittedReviews() {
        return submittedReviews;
    }

    public void setSubmittedReviews(List<Review> submittedReviews) {
        this.submittedReviews = submittedReviews;
    }

    /**
     * Assigns a paper to this reviewer.
     * @param paper The paper to assign
     */
    public void addAssignedPaper(Paper paper) {
        this.assignedPapers.add(paper);
    }

    /**
     * Submits a review for a paper.
     * @param review The review to submit
     */
    public void submitReview(Review review) {
        this.submittedReviews.add(review);
        review.setReviewer(this);
        review.getPaper().addReview(review);
    }

    /**
     * Counts the number of unsubmitted reviews for this reviewer.
     * @return The count of unsubmitted reviews
     */
    public int countUnsubmittedReviews() {
        int unsubmitted = 0;
        for (Paper paper : this.assignedPapers) {
            boolean hasSubmitted = false;
            for (Review review : this.submittedReviews) {
                if (review.getPaper().equals(paper)) {
                    hasSubmitted = true;
                    break;
                }
            }
            if (!hasSubmitted) {
                unsubmitted++;
            }
        }
        return unsubmitted;
    }

    /**
     * Calculates the average score of this reviewer's grades.
     * @return The average score rounded to two decimal places
     */
    public double calculateAverageScore() {
        int totalReviews = this.submittedReviews.size();
        if (totalReviews == 0) {
            return 0.0;
        }
        double sum = 0;
        for (Review review : this.submittedReviews) {
            if (review.getGrade().equals("Accept")) {
                sum += 1;
            } else {
                sum += 0;
            }
        }
        double average = sum / totalReviews;
        return Math.round(average * 100.0) / 100.0;
    }
}

// Main class to demonstrate usage
 class ReviewSystem {
public ReviewSystem() {
    }
    public static void main(String[] args) {
        // Example usage:
        Author author = new Author("Alice");
        Paper paper = new Paper("Test Paper", "Research", author);
        author.addPaper(paper);

        Reviewer reviewer = new Reviewer("Bob");
        reviewer.addAssignedPaper(paper);

        Review review = new Review("Good paper", "Accept", reviewer, paper);
        reviewer.submitReview(review);

        System.out.println("Unsubmitted reviews: " + reviewer.countUnsubmittedReviews());
        System.out.println("All reviews same: " + paper.allReviewsSame());
        System.out.println("Papers count: " + author.getPapersCount());
        System.out.println("Acceptance rate: " + author.calculateAcceptanceRate());
        System.out.println("Reviewer average: " + reviewer.calculateAverageScore());
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:33:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
