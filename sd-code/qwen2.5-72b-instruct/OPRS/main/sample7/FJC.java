import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the system.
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
 * Represents a paper with a title, type, and reviews.
 */
class Paper {
    private String title;
    private String type; // "Research" or "Experience Report"
    private List<Review> reviews = new ArrayList<>();
    private Author author;

public Paper() {
    }
    public Paper(String title, String type, Author author) {
        this.title = title;
        this.type = type;
        this.author = author;
        this.author.addPaper(this);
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

    public void addReview(Review review) {
        reviews.add(review);
    }

    public Author getAuthor() {
        return author;
    }
}

/**
 * Represents a review with feedback and grade.
 */
class Review {
    private String feedback;
    private String grade; // "Accept" or "Reject"
    private Paper paper;
    private Reviewer reviewer;

public Review() {
    }
    public Review(String feedback, String grade, Paper paper, Reviewer reviewer) {
        this.feedback = feedback;
        this.grade = grade;
        this.paper = paper;
        this.reviewer = reviewer;
        this.paper.addReview(this);
        this.reviewer.addAssignedPaper(paper);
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

    public Paper getPaper() {
        return paper;
    }

    public Reviewer getReviewer() {
        return reviewer;
    }
}

/**
 * Represents a reviewer who reviews papers.
 */
class Reviewer extends User {
    private List<Paper> assignedPapers = new ArrayList<>();
    private List<Review> submittedReviews = new ArrayList<>();

public Reviewer() {
    }
    public Reviewer(String name) {
        super(name);
    }

    public List<Paper> getAssignedPapers() {
        return assignedPapers;
    }

    public void addAssignedPaper(Paper paper) {
        assignedPapers.add(paper);
    }

    public List<Review> getSubmittedReviews() {
        return submittedReviews;
    }

    public void submitReview(Review review) {
        submittedReviews.add(review);
    }

    /**
     * Calculate the number of unsubmitted reviews for this reviewer.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        return assignedPapers.size() - submittedReviews.size();
    }

    /**
     * Convert the reviewer's historical grades into a numerical average score.
     * @return The average score rounded to two decimal places.
     */
    public double calculateHistoricalGradeAverage() {
        if (submittedReviews.isEmpty()) {
            return 0.0;
        }
        double total = 0;
        for (Review review : submittedReviews) {
            total += "Accept".equals(review.getGrade()) ? 1 : 0;
        }
        return Math.round((total / submittedReviews.size()) * 100.0) / 100.0;
    }
}

/**
 * Represents an author who submits papers.
 */
class Author extends User {
    private List<Paper> submittedPapers = new ArrayList<>();

public Author() {
    }
    public Author(String name) {
        super(name);
    }

    public List<Paper> getSubmittedPapers() {
        return submittedPapers;
    }

    public void addPaper(Paper paper) {
        submittedPapers.add(paper);
    }

    /**
     * Count the total number of papers submitted by this author.
     * @return The total number of submitted papers.
     */
    public int countSubmittedPapers() {
        return submittedPapers.size();
    }

    /**
     * Calculate the acceptance rate of papers for this author.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        if (submittedPapers.isEmpty()) {
            return 0.0;
        }
        int accepted = 0;
        for (Paper paper : submittedPapers) {
            boolean isAccepted = true;
            for (Review review : paper.getReviews()) {
                if ("Reject".equals(review.getGrade())) {
                    isAccepted = false;
                    break;
                }
            }
            if (isAccepted) {
                accepted++;
            }
        }
        return Math.round((accepted / (double) submittedPapers.size()) * 100.0) / 100.0;
    }
}

/**
 * Represents the program chair who makes final decisions.
 */
class Chair {
    /**
     * Check if all reviews for a paper are either exclusively Accept or Reject.
     * @param paper The paper to check.
     * @return True if all reviews are consistent, false otherwise.
     */
public Chair() {
    }
    public boolean areAllReviewsConsistent(Paper paper) {
        List<Review> reviews = paper.getReviews();
        if (reviews.isEmpty()) {
            return false;
        }
        String firstGrade = reviews.get(0).getGrade();
        for (Review review : reviews) {
            if (!review.getGrade().equals(firstGrade)) {
                return false;
            }
        }
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:53:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
