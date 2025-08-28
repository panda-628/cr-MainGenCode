import java.util.ArrayList;
import java.util.List;

 enum Grade {
    ACCEPT, REJECT
}

 enum PaperType {
    RESEARCH, EXPERIENCE_REPORT
}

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
        return authoredPapers;
    }

    public void setAuthoredPapers(List<Paper> authoredPapers) {
        this.authoredPapers = authoredPapers;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    /**
     * Add a paper authored by this user and update bidirectional relationship.
     * @param paper Paper to add
     */
    public void addAuthoredPaper(Paper paper) {
        if (paper != null && !authoredPapers.contains(paper)) {
            authoredPapers.add(paper);
            paper.addAuthor(this);
        }
    }

    /**
     * Add a review assigned to this user and update bidirectional relationship.
     * @param review Review to add
     */
    public void addReview(Review review) {
        if (review != null && !reviews.contains(review)) {
            reviews.add(review);
        }
    }

    /**
     * Calculate the number of unsubmitted reviews for this reviewer.
     * @return Count of unsubmitted reviews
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
     * Count the total number of papers submitted by this author.
     * @return Total submitted papers
     */
    public int countSubmittedPapers() {
        return authoredPapers.size();
    }

    /**
     * Calculate the acceptance rate of papers for this author.
     * Rounded to two decimal places.
     * @return Acceptance rate (0.00 to 1.00), or 0.0 if no papers
     */
    public double calculateAcceptanceRate() {
        if (authoredPapers.isEmpty()) {
            return 0.0;
        }
        long acceptedCount = authoredPapers.stream()
                .filter(p -> p.getFinalDecision() == Grade.ACCEPT)
                .count();
        double rate = (double) acceptedCount / authoredPapers.size();
        return Math.round(rate * 100.0) / 100.0;
    }

    /**
     * Convert historical grades (Accept=1, Reject=0) into a numerical average.
     * Only considers submitted reviews. Rounded to two decimal places.
     * @return Average score (0.00 to 1.00), or 0.0 if no reviews
     */
    public double calculateAverageGrade() {
        int count = 0;
        double sum = 0.0;
        for (Review review : reviews) {
            if (review.isSubmitted()) {
                sum += (review.getGrade() == Grade.ACCEPT) ? 1.0 : 0.0;
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        double average = sum / count;
        return Math.round(average * 100.0) / 100.0;
    }
}

 class Paper {
    private String title;
    private PaperType type;
    private List<User> authors = new ArrayList<>();
    private List<Review> reviews = new ArrayList<>();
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

    public List<User> getAuthors() {
        return authors;
    }

    public void setAuthors(List<User> authors) {
        this.authors = authors;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public Grade getFinalDecision() {
        return finalDecision;
    }

    public void setFinalDecision(Grade finalDecision) {
        this.finalDecision = finalDecision;
    }

    /**
     * Add an author to this paper and update bidirectional relationship.
     * @param author User to add as author
     */
    public void addAuthor(User author) {
        if (author != null && !authors.contains(author)) {
            authors.add(author);
            author.addAuthoredPaper(this);
        }
    }

    /**
     * Add a review for this paper and update bidirectional relationship.
     * @param review Review to add
     */
    public void addReview(Review review) {
        if (review != null && !reviews.contains(review)) {
            reviews.add(review);
        }
    }

    /**
     * Check if all reviews for this paper are exclusively Accept or Reject.
     * Requires all reviews to be submitted.
     * @return true if all reviews are same grade, false otherwise
     */
    public boolean areAllReviewsSame() {
        if (reviews.isEmpty()) {
            return false;
        }
        for (Review review : reviews) {
            if (!review.isSubmitted()) {
                return false; // Unsubmitted review exists
            }
        }
        Grade firstGrade = reviews.get(0).getGrade();
        for (Review review : reviews) {
            if (review.getGrade() != firstGrade) {
                return false;
            }
        }
        return true;
    }
}

 class Review {
    private User reviewer;
    private Paper paper;
    private String feedback;
    private Grade grade;
    private boolean submitted;

public Review() {
        this.submitted = false;
    }
    public Review(User reviewer, Paper paper) {
        this.reviewer = reviewer;
        this.paper = paper;
        this.submitted = false;
        reviewer.addReview(this);
        paper.addReview(this);
    }

    public User getReviewer() {
        return reviewer;
    }

    public Paper getPaper() {
        return paper;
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

    /**
     * Submit the review with feedback and grade.
     * @param feedback Review feedback
     * @param grade Grade (ACCEPT/REJECT)
     */
    public void submit(String feedback, Grade grade) {
        this.feedback = feedback;
        this.grade = grade;
        this.submitted = true;
    }
}
/*=== COMPILE LOG ===
2025-06-30 20:43:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
