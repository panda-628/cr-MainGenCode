import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents the possible grades for a paper review.
 */
enum Grade {
    ACCEPT, REJECT
}

/**
 * Represents the type of a paper.
 */
enum PaperType {
    RESEARCH, EXPERIENCE_REPORT
}

/**
 * Represents a user in the system who can be an author, reviewer, or co-chair.
 */
class User {
    private String name;
    private List<Paper> authoredPapers = new ArrayList<>();
    private List<Review> assignedReviews = new ArrayList<>();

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

    public List<Paper> getAuthoredPapers() {
        return authoredPapers;
    }

    public void setAuthoredPapers(List<Paper> authoredPapers) {
        this.authoredPapers = authoredPapers;
    }

    public List<Review> getAssignedReviews() {
        return assignedReviews;
    }

    public void setAssignedReviews(List<Review> assignedReviews) {
        this.assignedReviews = assignedReviews;
    }

    /**
     * Adds a paper authored by this user and maintains bidirectional relationship.
     * @param paper The paper to be added to authored papers.
     */
    public void addAuthoredPaper(Paper paper) {
        if (!authoredPapers.contains(paper)) {
            authoredPapers.add(paper);
            if (!paper.getAuthors().contains(this)) {
                paper.addAuthor(this);
            }
        }
    }

    /**
     * Removes a paper from authored papers and maintains bidirectional relationship.
     * @param paper The paper to be removed.
     */
    public void removeAuthoredPaper(Paper paper) {
        if (authoredPapers.remove(paper)) {
            paper.removeAuthor(this);
        }
    }

    /**
     * Adds a review assigned to this user and maintains bidirectional relationship.
     * @param review The review to be added.
     */
    public void addReview(Review review) {
        if (!assignedReviews.contains(review)) {
            assignedReviews.add(review);
            if (review.getReviewer() != this) {
                review.setReviewer(this);
            }
        }
    }

    /**
     * Removes a review from assigned reviews and maintains bidirectional relationship.
     * @param review The review to be removed.
     */
    public void removeReview(Review review) {
        if (assignedReviews.remove(review)) {
            review.setReviewer(null);
        }
    }

    /**
     * Calculate the number of unsubmitted reviews for this reviewer.
     * @return The count of reviews assigned to this reviewer that have not been submitted.
     */
    public int countUnsubmittedReviews() {
        int count = 0;
        for (Review review : assignedReviews) {
            if (!review.isSubmitted()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Count the total number of papers submitted by this author.
     * @return The total number of papers authored by this user.
     */
    public int countAuthoredPapers() {
        return authoredPapers.size();
    }

    /**
     * Calculate the acceptance rate of papers for this author.
     * The acceptance rate is computed as (accepted papers / total submitted papers) rounded to two decimal places.
     * Papers without a final decision are considered rejected.
     * @return The acceptance rate between 0.0 and 1.0 rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        if (authoredPapers.isEmpty()) {
            return 0.0;
        }
        int acceptedCount = 0;
        for (Paper paper : authoredPapers) {
            if (paper.getFinalDecision() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        double rate = (double) acceptedCount / authoredPapers.size();
        return Math.round(rate * 100.0) / 100.0;
    }

    /**
     * Calculate the average of historical grades for this reviewer.
     * Accept grades count as 1.0, Reject as 0.0. Only considers submitted reviews.
     * @return The average score between 0.0 and 1.0 rounded to two decimal places. Returns 0.0 if no reviews submitted.
     */
    public double calculateAverageGrade() {
        int totalSubmitted = 0;
        int totalScore = 0;
        for (Review review : assignedReviews) {
            if (review.isSubmitted()) {
                totalSubmitted++;
                totalScore += (review.getGrade() == Grade.ACCEPT ? 1 : 0);
            }
        }
        if (totalSubmitted == 0) {
            return 0.0;
        }
        double avg = (double) totalScore / totalSubmitted;
        return Math.round(avg * 100.0) / 100.0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(name, user.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

/**
 * Represents a paper submitted to the system.
 */
class Paper {
    private String title;
    private PaperType type;
    private List<Review> reviews = new ArrayList<>();
    private List<User> authors = new ArrayList<>();
    private Grade finalDecision;

public Paper() {
    }
    public Paper(String title, PaperType type) {
        this.title = title;
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public PaperType getType() {
        return type;
    }

    public void setType(PaperType type) {
        this.type = type;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public List<User> getAuthors() {
        return authors;
    }

    public void setAuthors(List<User> authors) {
        this.authors = authors;
    }

    public Grade getFinalDecision() {
        return finalDecision;
    }

    public void setFinalDecision(Grade finalDecision) {
        this.finalDecision = finalDecision;
    }

    /**
     * Adds an author to this paper and maintains bidirectional relationship.
     * @param author The user to be added as an author.
     */
    public void addAuthor(User author) {
        if (!authors.contains(author)) {
            authors.add(author);
            if (!author.getAuthoredPapers().contains(this)) {
                author.addAuthoredPaper(this);
            }
        }
    }

    /**
     * Removes an author from this paper and maintains bidirectional relationship.
     * @param author The user to be removed as an author.
     */
    public void removeAuthor(User author) {
        if (authors.remove(author)) {
            author.removeAuthoredPaper(this);
        }
    }

    /**
     * Adds a review to this paper and maintains bidirectional relationship.
     * @param review The review to be added.
     */
    public void addReview(Review review) {
        if (!reviews.contains(review)) {
            reviews.add(review);
            if (review.getPaper() != this) {
                review.setPaper(this);
            }
        }
    }

    /**
     * Removes a review from this paper and maintains bidirectional relationship.
     * @param review The review to be removed.
     */
    public void removeReview(Review review) {
        if (reviews.remove(review)) {
            review.setPaper(null);
        }
    }

    /**
     * Check if all submitted reviews for this paper are either exclusively Accept or exclusively Reject.
     * @return true if all submitted reviews have the same grade (all ACCEPT or all REJECT), false otherwise.
     */
    public boolean areAllReviewsSame() {
        Grade firstGrade = null;
        for (Review review : reviews) {
            if (review.isSubmitted()) {
                if (firstGrade == null) {
                    firstGrade = review.getGrade();
                } else if (review.getGrade() != firstGrade) {
                    return false;
                }
            }
        }
        return firstGrade != null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Paper paper = (Paper) o;
        return Objects.equals(title, paper.title) && type == paper.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, type);
    }
}

/**
 * Represents a review for a paper.
 */
class Review {
    private String feedback;
    private Grade grade;
    private boolean submitted;
    private User reviewer;
    private Paper paper;

public Review() {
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

    public boolean isSubmitted() {
        return submitted;
    }

    public void setSubmitted(boolean submitted) {
        this.submitted = submitted;
    }

    public User getReviewer() {
        return reviewer;
    }

    /**
     * Sets the reviewer for this review and maintains bidirectional relationship.
     * @param reviewer The user assigned as reviewer.
     */
    public void setReviewer(User reviewer) {
        if (this.reviewer == reviewer) {
            return;
        }
        User oldReviewer = this.reviewer;
        this.reviewer = reviewer;
        if (oldReviewer != null) {
            oldReviewer.removeReview(this);
        }
        if (reviewer != null && !reviewer.getAssignedReviews().contains(this)) {
            reviewer.addReview(this);
        }
    }

    public Paper getPaper() {
        return paper;
    }

    /**
     * Sets the paper for this review and maintains bidirectional relationship.
     * @param paper The paper being reviewed.
     */
    public void setPaper(Paper paper) {
        if (this.paper == paper) {
            return;
        }
        Paper oldPaper = this.paper;
        this.paper = paper;
        if (oldPaper != null) {
            oldPaper.removeReview(this);
        }
        if (paper != null && !paper.getReviews().contains(this)) {
            paper.addReview(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Review review = (Review) o;
        return Objects.equals(feedback, review.feedback) && grade == review.grade;
    }

    @Override
    public int hashCode() {
        return Objects.hash(feedback, grade);
    }
}
/*=== COMPILE LOG ===
2025-06-30 20:44:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
