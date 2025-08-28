import java.util.*;

/**
 * Represents a user of the review system.
 */
 class User {
    private String name;
    private List<Paper> papers = new ArrayList<>();
    private List<Review> reviews = new ArrayList<>();

    /**
     * Constructs a user.
     * @param name The name of the user.
     */
public User() {
    }
    public User(String name) {
        this.name = name;
    }

    /**
     * Adds a paper to the user's submissions.
     * @param paper The paper to add.
     */
    public void addPaper(Paper paper) {
        papers.add(paper);
    }

    /**
     * Returns the number of unsubmitted reviews for a given reviewer.
     * @param reviewer The reviewer to check.
     * @return The number of unsubmitted reviews.
     */
    public int getUnsubmittedReviews(Reviewer reviewer) {
        int count = 0;
        for (Review review : reviews) {
            if (review.getReviewer() == reviewer && !review.isSubmitted()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the number of accepted papers.
     * @return The number of accepted papers.
     */
    public int getAcceptedPapers() {
        int count = 0;
        for (Paper paper : papers) {
            if (paper.isAccepted()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the number of rejected papers.
     * @return The number of rejected papers.
     */
    public int getRejectedPapers() {
        int count = 0;
        for (Paper paper : papers) {
            if (paper.isRejected()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns all papers submitted by the author.
     * @return A list of papers.
     */
    public List<Paper> getPapersByAuthor() {
        return papers;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Paper> getPapers() {
        return papers;
    }

    public void setPapers(List<Paper> papers) {
        this.papers = papers;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }
}

/**
 * Represents a paper in the review system.
 */
 class Paper {
    private String title;
    private boolean isResearchPaper;
    private List<Review> reviews = new ArrayList<>();
    private boolean isAccepted = false;
    private boolean isRejected = false;

    /**
     * Constructs a paper.
     * @param title The title of the paper.
     * @param isResearchPaper Whether the paper is a research paper.
     */
    public Paper(String title, boolean isResearchPaper) {
        this.title = title;
        this.isResearchPaper = isResearchPaper;
    }

    /**
     * Adds a review to the paper.
     * @param review The review to add.
     */
    public void addReview(Review review) {
        reviews.add(review);
    }

    /**
     * Checks if all reviews are submitted.
     * @return True if all reviews are submitted, false otherwise.
     */
    public boolean isAllReviewsSubmitted() {
        for (Review review : reviews) {
            if (!review.isSubmitted()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Checks if all reviews are either exclusively Accept or exclusively Reject.
     * @return True if all reviews are either exclusively Accept or exclusively Reject, false otherwise.
     */
    public boolean isAllReviewsAcceptOrReject() {
        boolean hasAccept = false;
        boolean hasReject = false;
        for (Review review : reviews) {
            if (review.getGrade() == Grade.Accept) {
                hasAccept = true;
            } else if (review.getGrade() == Grade.Reject) {
                hasReject = true;
            }
            if (hasAccept && hasReject) {
                return false;
            }
        }
        return true;
    }

    /**
     * Marks the paper as accepted.
     */
    public void accept() {
        isAccepted = true;
        isRejected = false;
    }

    /**
     * Marks the paper as rejected.
     */
    public void reject() {
        isAccepted = false;
        isRejected = true;
    }

    /**
     * Returns true if the paper is accepted, false otherwise.
     * @return True if the paper is accepted, false otherwise.
     */
    public boolean isAccepted() {
        return isAccepted;
    }

    /**
     * Returns true if the paper is rejected, false otherwise.
     * @return True if the paper is rejected, false otherwise.
     */
    public boolean isRejected() {
        return isRejected;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isResearchPaper() {
        return isResearchPaper;
    }

    public void setResearchPaper(boolean researchPaper) {
        isResearchPaper = researchPaper;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }
}

/**
 * Represents a review of a paper.
 */
 class Review {
    private Reviewer reviewer;
    private Grade grade;
    private boolean isSubmitted = false;

    /**
     * Constructs a review.
     * @param reviewer The reviewer who wrote the review.
     * @param grade The grade of the review (Accept or Reject).
     */
public Review() {
    }
    public Review(Reviewer reviewer, Grade grade) {
        this.reviewer = reviewer;
        this.grade = grade;
    }

    /**
     * Submits the review.
     */
    public void submit() {
        isSubmitted = true;
    }

    /**
     * Returns the grade of the review.
     * @return The grade of the review (Accept or Reject).
     */
    public Grade getGrade() {
        return grade;
    }

    /**
     * Returns true if the review is submitted, false otherwise.
     * @return True if the review is submitted, false otherwise.
     */
    public boolean isSubmitted() {
        return isSubmitted;
    }

    /**
     * Returns the reviewer who wrote the review.
     * @return The reviewer.
     */
    public Reviewer getReviewer() {
        return reviewer;
    }

    // Getters and Setters
    public void setReviewer(Reviewer reviewer) {
        this.reviewer = reviewer;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    public void setSubmitted(boolean submitted) {
        isSubmitted = submitted;
    }
}

/**
 * Represents a reviewer in the review system.
 */
 class Reviewer {
    private String name;
    private List<Review> reviews = new ArrayList<>();

    /**
     * Constructs a reviewer.
     * @param name The name of the reviewer.
     */
public Reviewer() {
    }
    public Reviewer(String name) {
        this.name = name;
    }

    /**
     * Adds a review to the reviewer's list.
     * @param review The review to add.
     */
    public void addReview(Review review) {
        reviews.add(review);
    }

    /**
     * Returns the name of the reviewer.
     * @return The name of the reviewer.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the list of reviews written by the reviewer.
     * @return The list of reviews.
     */
    public List<Review> getReviews() {
        return reviews;
    }

    // Getters and Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }
}

/**
 * Represents the grade of a review.
 */
enum Grade {
    Accept,
    Reject
}

/**
 * Represents the chair of the review system.
 */
 class Chair {
    private List<Paper> papers = new ArrayList<>();

    /**
     * Constructs a chair.
     */
    public Chair() {
    }

    /**
     * Adds a paper to the chair's list.
     * @param paper The paper to add.
     */
    public void addPaper(Paper paper) {
        papers.add(paper);
    }

    /**
     * Makes the final decision for a paper based on the reviews.
     * @param paper The paper to make the decision for.
     * @return The decision message.
     */
    public String makeFinalDecision(Paper paper) {
        if (paper.isAllReviewsSubmitted() && paper.isAllReviewsAcceptOrReject()) {
            if (paper.isAccepted()) {
                return "Final decision: Accepted";
            } else {
                return "Final decision: Rejected";
            }
        } else {
            return "Decision cannot be made yet";
        }
    }

    // Getters and Setters
    public List<Paper> getPapers() {
        return papers;
    }

    public void setPapers(List<Paper> papers) {
        this.papers = papers;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:08:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
