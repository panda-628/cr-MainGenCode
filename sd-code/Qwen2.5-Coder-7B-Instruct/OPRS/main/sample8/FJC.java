import java.util.ArrayList;
import java.util.List;
import java.text.DecimalFormat;

/**
 * Represents a user in the review system.
 */
 class User {
    private String name;
    private List<Paper> papers;
    private List<Review> reviews;

public User() {
        this.papers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }
    public User(String name) {
        this.name = name;
        this.papers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }

    // Getter and Setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for papers
    public List<Paper> getPapers() {
        return papers;
    }

    public void setPapers(List<Paper> papers) {
        this.papers = papers;
    }

    // Getter and Setter for reviews
    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    /**
     * Adds a paper to the user's list of papers.
     * @param paper The paper to be added.
     */
    public void addPaper(Paper paper) {
        this.papers.add(paper);
    }

    /**
     * Adds a review to the user's list of reviews.
     * @param review The review to be added.
     */
    public void addReview(Review review) {
        this.reviews.add(review);
    }

    /**
     * Calculates the number of unsubmitted reviews for a given reviewer.
     * @param reviewer The reviewer to check.
     * @return The number of unsubmitted reviews.
     */
    public int getNumberOfUnsubmittedReviews(Reviewer reviewer) {
        int count = 0;
        for (Review review : this.reviews) {
            if (review.getGrade() == null) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the total number of papers submitted by the author.
     * @return The total number of papers.
     */
    public int getTotalPapersSubmitted() {
        return this.papers.size();
    }

    /**
     * Calculates the acceptance rate of papers for the author.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double getAcceptanceRate() {
        int total = this.papers.size();
        int accepted = 0;
        for (Paper paper : this.papers) {
            if ("Accept".equals(paper.getFinalDecision())) {
                accepted++;
            }
        }
        if (total == 0) return 0.0;
        double rate = (double) accepted / total;
        DecimalFormat df = new DecimalFormat("#.00");
        return Double.parseDouble(df.format(rate));
    }
}

/**
 * Represents a paper in the review system.
 */
 class Paper {
    private String title;
    private boolean isResearchPaper;
    private List<User> authors;
    private List<Review> reviewers;
    private String finalDecision;

    public Paper(String title, boolean isResearchPaper) {
        this.title = title;
        this.isResearchPaper = isResearchPaper;
        this.authors = new ArrayList<>();
        this.reviewers = new ArrayList<>();
        this.finalDecision = null;
    }

    // Getter and Setter for title
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // Getter and Setter for isResearchPaper
    public boolean isResearchPaper() {
        return isResearchPaper;
    }

    public void setResearchPaper(boolean researchPaper) {
        isResearchPaper = researchPaper;
    }

    // Getter and Setter for authors
    public List<User> getAuthors() {
        return authors;
    }

    public void setAuthors(List<User> authors) {
        this.authors = authors;
    }

    // Getter and Setter for reviewers
    public List<Review> getReviewers() {
        return reviewers;
    }

    public void setReviewers(List<Review> reviewers) {
        this.reviewers = reviewers;
    }

    // Getter and Setter for finalDecision
    public String getFinalDecision() {
        return finalDecision;
    }

    public void setFinalDecision(String finalDecision) {
        this.finalDecision = finalDecision;
    }

    /**
     * Adds an author to the paper's list of authors.
     * @param author The author to be added.
     */
    public void addAuthor(User author) {
        this.authors.add(author);
    }

    /**
     * Adds a reviewer to the paper's list of reviewers.
     * @param reviewer The reviewer to be added.
     */
    public void addReviewer(Review reviewer) {
        this.reviewers.add(reviewer);
    }

    /**
     * Checks if all reviews for the paper are either exclusively Accept or exclusively Reject.
     * @return True if all reviews are either Accept or Reject, false otherwise.
     */
    public boolean isAllReviewsEitherAcceptOrReject() {
        boolean acceptFound = false;
        boolean rejectFound = false;
        for (Review review : this.reviewers) {
            if ("Accept".equals(review.getGrade())) {
                acceptFound = true;
            } else if ("Reject".equals(review.getGrade())) {
                rejectFound = true;
            }
            if (acceptFound && rejectFound) {
                return false;
            }
        }
        return true;
    }

    /**
     * Updates the final decision of the paper based on the reviewers' grades.
     */
    public void updateFinalDecision() {
        boolean allAccept = true;
        boolean allReject = true;
        for (Review review : this.reviewers) {
            if (!"Accept".equals(review.getGrade())) {
                allAccept = false;
            }
            if (!"Reject".equals(review.getGrade())) {
                allReject = false;
            }
        }
        if (allAccept) {
            this.setFinalDecision("Accept");
        } else if (allReject) {
            this.setFinalDecision("Reject");
        } else {
            this.setFinalDecision("Pending");
        }
    }
}

/**
 * Represents a review in the review system.
 */
 class Review {
    private String feedback;
    private String grade;
    private Reviewer reviewer;

public Review() {
        this.grade = null;
    }
    public Review(String feedback, Reviewer reviewer) {
        this.feedback = feedback;
        this.grade = null;
        this.reviewer = reviewer;
    }

    // Getter and Setter for feedback
    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    // Getter and Setter for grade
    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    // Getter and Setter for reviewer
    public Reviewer getReviewer() {
        return reviewer;
    }

    public void setReviewer(Reviewer reviewer) {
        this.reviewer = reviewer;
    }
}

/**
 * Represents a reviewer in the review system.
 */
 class Reviewer extends User {
public Reviewer() {
    }
    public Reviewer(String name) {
        super(name);
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:05:04
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
