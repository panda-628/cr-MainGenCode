import java.util.ArrayList;
import java.util.List;

 enum PaperType {
    RESEARCH,
    EXPERIENCE
}

 enum ReviewGrade {
    ACCEPT,
    REJECT
}

 enum PaperDecision {
    PENDING,
    ACCEPTED,
    REJECTED
}

class Author {
    private String name;
    private List<Paper> submittedPapers;

public Author() {
        this.submittedPapers = new ArrayList<>();
    }
    public Author(String name) {
        this.name = name;
        this.submittedPapers = new ArrayList<>();
    }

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

    public void addPaper(Paper paper) {
        this.submittedPapers.add(paper);
        paper.setAuthor(this);
    }

    /**
     * Count the total number of papers submitted by this author.
     * @return The number of papers submitted.
     */
    public int countPapers() {
        return submittedPapers.size();
    }

    /**
     * Calculate the acceptance rate of papers for this author.
     * The acceptance rate is the ratio of accepted papers to total submitted papers,
     * rounded to two decimal places.
     * @return The acceptance rate between 0.00 and 1.00.
     */
    public double calculateAcceptanceRate() {
        int accepted = 0;
        for (Paper paper : submittedPapers) {
            if (paper.getDecision() == PaperDecision.ACCEPTED) {
                accepted++;
            }
        }
        if (submittedPapers.isEmpty()) {
            return 0.0;
        }
        double rate = (double) accepted / submittedPapers.size();
        return Math.round(rate * 100.0) / 100.0;
    }
}

class Reviewer {
    private String name;
    private List<Paper> assignedPapers;
    private List<Review> reviewsSubmitted;

public Reviewer() {
        this.assignedPapers = new ArrayList<>();
        this.reviewsSubmitted = new ArrayList<>();
    }
    public Reviewer(String name) {
        this.name = name;
        this.assignedPapers = new ArrayList<>();
        this.reviewsSubmitted = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Paper> getAssignedPapers() {
        return assignedPapers;
    }

    public void setAssignedPapers(List<Paper> assignedPapers) {
        this.assignedPapers = assignedPapers;
    }

    public List<Review> getReviewsSubmitted() {
        return reviewsSubmitted;
    }

    public void setReviewsSubmitted(List<Review> reviewsSubmitted) {
        this.reviewsSubmitted = reviewsSubmitted;
    }

    public void assignPaper(Paper paper) {
        this.assignedPapers.add(paper);
        paper.assignReviewer(this);
    }

    public void submitReview(Review review) {
        this.reviewsSubmitted.add(review);
        review.getPaper().addReview(review);
    }

    /**
     * Calculate the number of unsubmitted reviews for this reviewer.
     * @return The count of papers assigned to this reviewer that have not yet been reviewed.
     */
    public int countUnsubmittedReviews() {
        int count = 0;
        for (Paper paper : assignedPapers) {
            boolean hasReview = false;
            for (Review review : paper.getReviews()) {
                if (review.getReviewer().equals(this)) {
                    hasReview = true;
                    break;
                }
            }
            if (!hasReview) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate the average score of this reviewer's historical grades.
     * Accept is treated as 1, Reject as 0. The result is rounded to two decimal places.
     * @return The average score between 0.00 and 1.00.
     */
    public double calculateAverageScore() {
        if (reviewsSubmitted.isEmpty()) {
            return 0.0;
        }
        int total = 0;
        for (Review review : reviewsSubmitted) {
            if (review.getGrade() == ReviewGrade.ACCEPT) {
                total++;
            }
        }
        double average = (double) total / reviewsSubmitted.size();
        return Math.round(average * 100.0) / 100.0;
    }
}

class Paper {
    private String title;
    private PaperType type;
    private Author author;
    private List<Review> reviews;
    private List<Reviewer> assignedReviewers;
    private PaperDecision decision;

public Paper() {
        this.reviews = new ArrayList<>();
        this.assignedReviewers = new ArrayList<>();
        this.decision = PaperDecision.PENDING;
    }
    public Paper(String title, PaperType type, Author author) {
        this.title = title;
        this.type = type;
        this.author = author;
        this.reviews = new ArrayList<>();
        this.assignedReviewers = new ArrayList<>();
        this.decision = PaperDecision.PENDING;
        author.addPaper(this);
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

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public List<Reviewer> getAssignedReviewers() {
        return assignedReviewers;
    }

    public void setAssignedReviewers(List<Reviewer> assignedReviewers) {
        this.assignedReviewers = assignedReviewers;
    }

    public PaperDecision getDecision() {
        return decision;
    }

    public void setDecision(PaperDecision decision) {
        this.decision = decision;
    }

    public void addReview(Review review) {
        this.reviews.add(review);
        review.setPaper(this);
    }

    public void assignReviewer(Reviewer reviewer) {
        this.assignedReviewers.add(reviewer);
        reviewer.assignPaper(this);
    }

    /**
     * Check if all reviews for this paper are either exclusively Accept or Reject.
     * @return True if all reviews are the same, false otherwise.
     */
    public boolean allReviewsSame() {
        if (reviews.isEmpty()) {
            return false;
        }
        ReviewGrade firstGrade = reviews.get(0).getGrade();
        for (Review review : reviews) {
            if (review.getGrade() != firstGrade) {
                return false;
            }
        }
        return true;
    }
}

class Review {
    private String feedback;
    private ReviewGrade grade;
    private Reviewer reviewer;
    private Paper paper;

public Review() {
    }
    public Review(String feedback, ReviewGrade grade, Reviewer reviewer, Paper paper) {
        this.feedback = feedback;
        this.grade = grade;
        this.reviewer = reviewer;
        this.paper = paper;
        reviewer.submitReview(this);
        paper.addReview(this);
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public ReviewGrade getGrade() {
        return grade;
    }

    public void setGrade(ReviewGrade grade) {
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
/*=== COMPILE LOG ===
2025-06-29 19:45:26
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
