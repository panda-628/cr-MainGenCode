import java.util.*;
import java.util.stream.Collectors;

enum PaperType {
    RESEARCH, EXPERIENCE_REPORT
}

enum Grade {
    ACCEPT, REJECT
}

enum Decision {
    ACCEPTED, REJECTED, PENDING
}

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
        return Collections.unmodifiableList(authoredPapers);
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

    public List<Review> getAssignedReviews() {
        return Collections.unmodifiableList(assignedReviews);
    }

    public void addAssignedReview(Review review) {
        if (!assignedReviews.contains(review)) {
            assignedReviews.add(review);
        }
    }

    public void removeAssignedReview(Review review) {
        if (assignedReviews.remove(review)) {
            if (review.getPaper() != null) {
                review.getPaper().removeReview(review);
            }
        }
    }

    /**
     * Calculate the number of unsubmitted reviews for this reviewer.
     * @return Count of reviews not yet submitted
     */
    public int countUnsubmittedReviews() {
        return (int) assignedReviews.stream()
            .filter(review -> !review.isSubmitted())
            .count();
    }

    /**
     * Count total papers submitted by this author.
     * @return Total number of authored papers
     */
    public int countAuthoredPapers() {
        return authoredPapers.size();
    }

    /**
     * Calculate acceptance rate of papers for this author.
     * Rate = (accepted papers) / (total papers) rounded to two decimal places.
     * @return Acceptance rate (0.0 to 1.0)
     */
    public double calculateAcceptanceRate() {
        if (authoredPapers.isEmpty()) return 0.0;
        
        long acceptedCount = authoredPapers.stream()
            .filter(p -> p.getDecision() == Decision.ACCEPTED)
            .count();
            
        double rate = (double) acceptedCount / authoredPapers.size();
        return Math.round(rate * 100.0) / 100.0;
    }

    /**
     * Calculate reviewer's average historical grade.
     * Accept=1.0, Reject=0.0. Rounded to two decimal places.
     * @return Average grade (0.0 to 1.0)
     */
    public double calculateAverageGrade() {
        List<Review> submitted = assignedReviews.stream()
            .filter(Review::isSubmitted)
            .collect(Collectors.toList());
            
        if (submitted.isEmpty()) return 0.0;
        
        double total = submitted.stream()
            .mapToDouble(r -> r.getGrade() == Grade.ACCEPT ? 1.0 : 0.0)
            .sum();
            
        double avg = total / submitted.size();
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

    public Decision getDecision() {
        return decision;
    }

    public void setDecision(Decision decision) {
        this.decision = decision;
    }

    public List<User> getAuthors() {
        return Collections.unmodifiableList(authors);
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

    public List<Review> getReviews() {
        return Collections.unmodifiableList(reviews);
    }

    public void addReview(Review review) {
        if (!reviews.contains(review)) {
            reviews.add(review);
        }
    }

    public void removeReview(Review review) {
        if (reviews.remove(review)) {
            review.getReviewer().removeAssignedReview(review);
        }
    }

    /**
     * Check if all submitted reviews are unanimous (all Accept or all Reject).
     * @return true if reviews are unanimous, false otherwise
     */
    public boolean isUnanimous() {
        List<Review> submitted = reviews.stream()
            .filter(Review::isSubmitted)
            .collect(Collectors.toList());
            
        if (submitted.isEmpty()) return false;
        
        long accepts = submitted.stream()
            .filter(r -> r.getGrade() == Grade.ACCEPT)
            .count();
            
        return accepts == 0 || accepts == submitted.size();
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
        setReviewer(reviewer);
        setPaper(paper);
        this.submitted = false;
    }

    public User getReviewer() {
        return reviewer;
    }

    public void setReviewer(User reviewer) {
        if (this.reviewer == reviewer) return;
        
        User prevReviewer = this.reviewer;
        this.reviewer = reviewer;
        
        if (prevReviewer != null) prevReviewer.removeAssignedReview(this);
        if (reviewer != null) reviewer.addAssignedReview(this);
    }

    public Paper getPaper() {
        return paper;
    }

    public void setPaper(Paper paper) {
        if (this.paper == paper) return;
        
        Paper prevPaper = this.paper;
        this.paper = paper;
        
        if (prevPaper != null) prevPaper.removeReview(this);
        if (paper != null) paper.addReview(this);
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

    public void submitReview(String feedback, Grade grade) {
        this.feedback = feedback;
        this.grade = grade;
        this.submitted = true;
    }
}
/*=== COMPILE LOG ===
2025-06-30 20:41:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
