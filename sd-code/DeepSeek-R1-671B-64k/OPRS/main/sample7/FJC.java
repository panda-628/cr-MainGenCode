import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

enum Grade { ACCEPT, REJECT }
enum PaperType { RESEARCH, EXPERIENCE_REPORT }
enum Decision { ACCEPTED, REJECTED, PENDING }

class User {
    private String name;
    private List<Paper> authoredPapers = new ArrayList<>();
    private List<Review> reviews = new ArrayList<>();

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
        return Collections.unmodifiableList(authoredPapers);
    }

    public List<Review> getReviews() {
        return Collections.unmodifiableList(reviews);
    }

    public void addAuthoredPaper(Paper paper) {
        if (!authoredPapers.contains(paper)) {
            authoredPapers.add(paper);
            paper.addAuthor(this);
        }
    }

    public void removeAuthoredPaper(Paper paper) {
        if (authoredPapers.remove(paper)) {
            paper.removeAuthor(this);
        }
    }

    public void addReview(Review review) {
        if (!reviews.contains(review)) {
            reviews.add(review);
        }
    }

    public void removeReview(Review review) {
        reviews.remove(review);
    }

    /**
     * Counts the number of unsubmitted reviews for this reviewer.
     * @return The number of unsubmitted reviews, 0 if all are submitted.
     */
    public int countUnsubmittedReviews() {
        int count = 0;
        for (Review review : reviews) {
            if (!review.isSubmitted()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the total number of papers submitted by this author.
     * @return Total number of papers submitted by the author.
     */
    public int countAuthoredPapers() {
        return authoredPapers.size();
    }

    /**
     * Calculates the acceptance rate of papers for this author.
     * The acceptance rate is: (number of accepted papers) / (total submitted papers).
     * Pending papers are considered not accepted.
     * @return Acceptance rate rounded to two decimal places.
     */
    public double getAcceptanceRate() {
        int total = authoredPapers.size();
        if (total == 0) {
            return 0.0;
        }
        int accepted = 0;
        for (Paper paper : authoredPapers) {
            if (paper.getDecision() == Decision.ACCEPTED) {
                accepted++;
            }
        }
        double rate = (double) accepted / total;
        return Math.round(rate * 100.0) / 100.0;
    }

    /**
     * Calculates the average score of the reviewer's historical grades.
     * Only considers submitted reviews (Accept = 1.0, Reject = 0.0).
     * @return Average score rounded to two decimal places, or 0.0 if no submitted reviews.
     */
    public double getAverageGradeScore() {
        int count = 0;
        double sum = 0.0;
        for (Review review : reviews) {
            if (review.isSubmitted()) {
                count++;
                if (review.getGrade() == Grade.ACCEPT) {
                    sum += 1.0;
                }
            }
        }
        if (count == 0) {
            return 0.0;
        }
        double avg = sum / count;
        return Math.round(avg * 100.0) / 100.0;
    }
}

class Paper {
    private String title;
    private PaperType type;
    private List<User> authors = new ArrayList<>();
    private List<Review> reviews = new ArrayList<>();
    private Decision decision = Decision.PENDING;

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

    public List<User> getAuthors() {
        return Collections.unmodifiableList(authors);
    }

    public List<Review> getReviews() {
        return Collections.unmodifiableList(reviews);
    }

    public Decision getDecision() {
        return decision;
    }

    public void setDecision(Decision decision) {
        this.decision = decision;
    }

    public void addAuthor(User author) {
        if (!authors.contains(author)) {
            authors.add(author);
            author.addAuthoredPaper(this);
        }
    }

    public void removeAuthor(User author) {
        if (authors.remove(author)) {
            author.removeAuthoredPaper(this);
        }
    }

    public void addReview(Review review) {
        if (!reviews.contains(review)) {
            reviews.add(review);
            review.setPaper(this);
        }
    }

    public void removeReview(Review review) {
        if (reviews.remove(review)) {
            review.setPaper(null);
        }
    }

    /**
     * Checks if all submitted reviews for this paper are unanimous.
     * Only considers submitted reviews (either all Accept or all Reject).
     * @return true if all submitted reviews are the same grade, false otherwise.
     */
    public boolean isUnanimous() {
        List<Review> submittedReviews = new ArrayList<>();
        for (Review review : reviews) {
            if (review.isSubmitted()) {
                submittedReviews.add(review);
            }
        }
        if (submittedReviews.isEmpty()) {
            return false;
        }
        boolean allAccept = true;
        boolean allReject = true;
        for (Review review : submittedReviews) {
            if (review.getGrade() == Grade.ACCEPT) {
                allReject = false;
            } else {
                allAccept = false;
            }
        }
        return allAccept || allReject;
    }
}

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

    public void setReviewer(User reviewer) {
        if (this.reviewer == reviewer) {
            return;
        }
        User oldReviewer = this.reviewer;
        this.reviewer = reviewer;
        if (oldReviewer != null) {
            oldReviewer.removeReview(this);
        }
        if (reviewer != null) {
            reviewer.addReview(this);
        }
    }

    public Paper getPaper() {
        return paper;
    }

    public void setPaper(Paper paper) {
        if (this.paper == paper) {
            return;
        }
        Paper oldPaper = this.paper;
        this.paper = paper;
        if (oldPaper != null) {
            oldPaper.removeReview(this);
        }
        if (paper != null) {
            paper.addReview(this);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-30 20:46:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
