import java.util.ArrayList;
import java.util.List;

 enum PaperType {
    RESEARCH, EXPERIENCE_REPORT
}

 enum Grade {
    ACCEPT, REJECT
}

 enum Decision {
    PENDING, ACCEPTED, REJECTED
}

 class User {
    private String name;
    private List<Paper> submittedPapers = new ArrayList<>();
    private List<Review> assignedReviews = new ArrayList<>();

public User() {
    }
    public User(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Paper> getSubmittedPapers() {
        return submittedPapers;
    }

    public void setSubmittedPapers(List<Paper> submittedPapers) {
        this.submittedPapers = submittedPapers;
    }

    public List<Review> getAssignedReviews() {
        return assignedReviews;
    }

    public void setAssignedReviews(List<Review> assignedReviews) {
        this.assignedReviews = assignedReviews;
    }

    /**
     * Count the total number of papers submitted by this author.
     * @return Total number of submitted papers.
     */
    public int countTotalPapersSubmitted() {
        return submittedPapers.size();
    }

    /**
     * Calculate the acceptance rate of papers for this author.
     * The rate is computed as (accepted papers / total papers) rounded to two decimal places.
     * @return Acceptance rate between 0.00 and 1.00. Returns 0.00 if no papers exist.
     */
    public double getAcceptanceRate() {
        if (submittedPapers.isEmpty()) {
            return 0.00;
        }
        long acceptedCount = submittedPapers.stream()
            .filter(p -> p.getDecision() == Decision.ACCEPTED)
            .count();
        double rate = (double) acceptedCount / submittedPapers.size();
        return Math.round(rate * 100.0) / 100.0;
    }

    /**
     * Calculate the number of unsubmitted reviews for this reviewer.
     * @return Count of unsubmitted reviews. Returns 0 if all reviews are submitted.
     */
    public int getUnsubmittedReviewCount() {
        return (int) assignedReviews.stream()
            .filter(r -> !r.isSubmitted())
            .count();
    }

    /**
     * Compute the reviewer's historical average grade score.
     * Converts grades to numerical values (ACCEPT=1.0, REJECT=0.0) and calculates the average.
     * @return Average score between 0.00 and 1.00. Returns 0.00 if no submitted reviews exist.
     */
    public double getAverageGradeScore() {
        List<Review> submittedReviews = assignedReviews.stream()
            .filter(Review::isSubmitted)
            .toList();
        if (submittedReviews.isEmpty()) {
            return 0.00;
        }
        double sum = submittedReviews.stream()
            .mapToDouble(r -> r.getGrade() == Grade.ACCEPT ? 1.0 : 0.0)
            .sum();
        double avg = sum / submittedReviews.size();
        return Math.round(avg * 100.0) / 100.0;
    }
}

 class Paper {
    private String title;
    private PaperType type;
    private User author;
    private List<Review> reviews = new ArrayList<>();
    private Decision decision = Decision.PENDING;

public Paper() {
    }
    public Paper(String title, PaperType type) {
        this.title = title;
        this.type = type;
    }

    // Getters and Setters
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

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
        if (this.author != null) {
            this.author.getSubmittedPapers().remove(this);
        }
        this.author = author;
        if (author != null && !author.getSubmittedPapers().contains(this)) {
            author.getSubmittedPapers().add(this);
        }
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public Decision getDecision() {
        return decision;
    }

    public void setDecision(Decision decision) {
        this.decision = decision;
    }

    /**
     * Check if all submitted reviews for this paper have the same grade (all ACCEPT or all REJECT).
     * @return true if all submitted reviews are unanimous, false otherwise or if no reviews exist.
     */
    public boolean isAllReviewsSameGrade() {
        if (reviews.isEmpty()) {
            return false;
        }
        Grade firstGrade = null;
        for (Review review : reviews) {
            if (!review.isSubmitted()) continue;
            if (firstGrade == null) {
                firstGrade = review.getGrade();
            } else if (review.getGrade() != firstGrade) {
                return false;
            }
        }
        return firstGrade != null;
    }
}

 class Review {
    private String feedback;
    private Grade grade;
    private boolean submitted;
    private Paper paper;
    private User reviewer;

    // Getters and Setters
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

    public Paper getPaper() {
        return paper;
    }

    public void setPaper(Paper paper) {
        if (this.paper != null) {
            this.paper.getReviews().remove(this);
        }
        this.paper = paper;
        if (paper != null && !paper.getReviews().contains(this)) {
            paper.getReviews().add(this);
        }
    }

    public User getReviewer() {
        return reviewer;
    }

    public void setReviewer(User reviewer) {
        if (this.reviewer != null) {
            this.reviewer.getAssignedReviews().remove(this);
        }
        this.reviewer = reviewer;
        if (reviewer != null && !reviewer.getAssignedReviews().contains(this)) {
            reviewer.getAssignedReviews().add(this);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-30 20:47:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
