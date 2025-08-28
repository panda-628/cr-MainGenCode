import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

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
 * Represents an author with a name and a list of submitted papers.
 */
class Author extends User {
    private List<Paper> papers;

public Author() {
        this.papers = new ArrayList<>();
    }
    public Author(String name) {
        super(name);
        this.papers = new ArrayList<>();
    }

    /**
     * Submit a paper.
     * @param paper The paper to submit.
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
    }

    /**
     * Count the number of papers submitted by the author.
     * @return The number of papers submitted.
     */
    public int countPapers() {
        return papers.size();
    }

    /**
     * Calculate the acceptance rate of papers for the author.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double getAcceptanceRate() {
        int totalCount = papers.size();
        int acceptedCount = 0;
        for (Paper paper : papers) {
            if (paper.isAllReviewsSameGrade()) {
                if (paper.getReviews().get(0).getGrade() == Grade.Accept) {
                    acceptedCount++;
                }
            }
        }
        return (double) acceptedCount / totalCount;
    }
}

/**
 * Represents a reviewer with a name and a list of unsubmitted reviews.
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

    /**
     * Calculate the number of unsubmitted reviews for the reviewer.
     * @return The number of unsubmitted reviews.
     */
    public int getUnsubmittedReviews() {
        int unsubmittedCount = 0;
        for (Review review : reviews) {
            if (!review.isSubmitted()) {
                unsubmittedCount++;
            }
        }
        return unsubmittedCount;
    }

    /**
     * Calculate the average grade of the reviewer.
     * @return The average grade rounded to two decimal places.
     */
    public double calculateAverageGrade() {
        int totalCount = reviews.size();
        int acceptCount = 0;
        for (Review review : reviews) {
            if (review.isSubmitted() && review.getGrade() == Grade.Accept) {
                acceptCount++;
            }
        }
        return (double) acceptCount / totalCount;
    }
}

/**
 * Represents a paper with a title, type, and a list of reviews.
 */
class Paper {
    private String title;
    private boolean isResearchPaper;
    private List<Review> reviews;

    public Paper(String title, boolean isResearchPaper) {
        this.title = title;
        this.isResearchPaper = isResearchPaper;
        this.reviews = new ArrayList<>();
    }

    /**
     * Add a review to the paper.
     * @param review The review to add.
     */
    public void addReview(Review review) {
        reviews.add(review);
    }

    /**
     * Check if all reviews for a paper are either exclusively Accept or exclusively Reject.
     * @return True if all reviews are the same, false otherwise.
     */
    public boolean isAllReviewsSameGrade() {
        if (reviews.isEmpty()) {
            return false;
        }
        Grade firstGrade = reviews.get(0).getGrade();
        for (Review review : reviews) {
            if (review.getGrade() != firstGrade) {
                return false;
            }
        }
        return true;
    }

    /**
     * Get the title of the paper.
     * @return The title of the paper.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Get the type of the paper.
     * @return True if the paper is a research paper, false otherwise.
     */
    public boolean isResearchPaper() {
        return isResearchPaper;
    }

    /**
     * Get the list of reviews for the paper.
     * @return The list of reviews.
     */
    public List<Review> getReviews() {
        return reviews;
    }
}

/**
 * Represents a review with feedback and grade.
 */
class Review {
    private Grade grade;
    private boolean isSubmitted;

    public Review() {
        this.grade = Grade.None;
        this.isSubmitted = false;
    }

    /**
     * Get the grade of the review.
     * @return The grade of the review.
     */
    public Grade getGrade() {
        return grade;
    }

    /**
     * Set the grade of the review.
     * @param grade The grade to set.
     */
    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    /**
     * Check if the review is submitted.
     * @return True if the review is submitted, false otherwise.
     */
    public boolean isSubmitted() {
        return isSubmitted;
    }

    /**
     * Mark the review as submitted.
     */
    public void submit() {
        this.isSubmitted = true;
    }
}

/**
 * Represents the grade of a review.
 */
enum Grade {
    Accept,
    Reject,
    None
}
/*=== COMPILE LOG ===
2025-06-29 23:04:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
