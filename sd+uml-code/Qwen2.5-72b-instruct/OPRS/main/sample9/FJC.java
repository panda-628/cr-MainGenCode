import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

 class User {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

abstract class UserRole {
    private User user;

    public UserRole(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}

class Author extends UserRole {
    private List<Paper> papers;

    public Author(User user) {
        super(user);
        this.papers = new ArrayList<>();
    }

    /**
     * Submit a paper to the system.
     * @param paper The paper to be submitted.
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
        paper.setAuthor(this);
    }

    /**
     * Get the list of papers submitted by the author.
     * @return A list of papers.
     */
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Count the total number of papers submitted by the author.
     * @return The total number of papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculate the acceptance rate of papers for the author.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        long acceptedPapers = papers.stream()
                .filter(paper -> paper.getDecision() == Grade.ACCEPT)
                .count();
        return Math.round((double) acceptedPapers / papers.size() * 100) / 100.0;
    }
}

class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments;

    public Reviewer(User user) {
        super(user);
        this.assignments = new ArrayList<>();
    }

    /**
     * Get the list of review assignments for the reviewer.
     * @return A list of review assignments.
     */
    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculate the number of unsubmitted reviews for the reviewer.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        return (int) assignments.stream()
                .filter(assignment -> assignment.getGrade() == Grade.UNDECIDED)
                .count();
    }

    /**
     * Calculate the average acceptance proportion of the reviews submitted by the reviewer.
     * @return The average acceptance proportion rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        long acceptedReviews = assignments.stream()
                .filter(assignment -> assignment.getGrade() == Grade.ACCEPT)
                .count();
        return Math.round((double) acceptedReviews / assignments.size() * 100) / 100.0;
    }
}

class CoChair extends UserRole {
    public CoChair(User user) {
        super(user);
    }

    /**
     * Make the final decision for a paper.
     * @param paper The paper to make a decision on.
     * @param decision The final decision (ACCEPT or REJECT).
     * @return 1 if the decision is made, 0 if the decision cannot be made (e.g., not all reviews are submitted).
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        if (paper.isAllReviewsPositive() || paper.isAllReviewsNegative()) {
            paper.setDecision(decision);
            return 1;
        }
        return 0;
    }
}

enum PaperType {
    RESEARCH,
    EXPERIENCE
}

enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}

class Paper {
    private String title;
    private PaperType type;
    private Grade decision;
    private List<ReviewAssignment> reviews;
    private Author author;

    public Paper(String title, PaperType type) {
        this.title = title;
        this.type = type;
        this.decision = Grade.UNDECIDED;
        this.reviews = new ArrayList<>();
    }

    /**
     * Add a review to the paper.
     * @param review The review to be added.
     */
    public void addReview(ReviewAssignment review) {
        reviews.add(review);
        review.setPaper(this);
    }

    /**
     * Get the list of reviews for the paper.
     * @return A list of reviews.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Calculate the acceptance rate of the paper based on the reviews.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        long acceptedReviews = reviews.stream()
                .filter(review -> review.getGrade() == Grade.ACCEPT)
                .count();
        return Math.round((double) acceptedReviews / reviews.size() * 100) / 100.0;
    }

    /**
     * Check if all reviews for the paper are either exclusively ACCEPT or exclusively REJECT.
     * @return True if all reviews are either exclusively ACCEPT or exclusively REJECT, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        return reviews.stream().allMatch(review -> review.getGrade() == Grade.ACCEPT);
    }

    /**
     * Check if all reviews for the paper are either exclusively ACCEPT or exclusively REJECT.
     * @return True if all reviews are either exclusively ACCEPT or exclusively REJECT, false otherwise.
     */
    public boolean isAllReviewsNegative() {
        return reviews.stream().allMatch(review -> review.getGrade() == Grade.REJECT);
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

    public Grade getDecision() {
        return decision;
    }

    public void setDecision(Grade decision) {
        this.decision = decision;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }
}

class ReviewAssignment {
    private String feedback;
    private Grade grade;
    private Paper paper;
    private Reviewer reviewer;

    public ReviewAssignment(Reviewer reviewer) {
        this.reviewer = reviewer;
        this.grade = Grade.UNDECIDED;
    }

    /**
     * Get the feedback for the review.
     * @return The feedback.
     */
    public String getFeedback() {
        return feedback;
    }

    /**
     * Set the feedback for the review.
     * @param feedback The feedback to be set.
     */
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    /**
     * Get the grade for the review.
     * @return The grade.
     */
    public Grade getGrade() {
        return grade;
    }

    /**
     * Set the grade for the review.
     * @param grade The grade to be set.
     */
    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    public Paper getPaper() {
        return paper;
    }

    public void setPaper(Paper paper) {
        this.paper = paper;
    }

    public Reviewer getReviewer() {
        return reviewer;
    }

    public void setReviewer(Reviewer reviewer) {
        this.reviewer = reviewer;
    }
}