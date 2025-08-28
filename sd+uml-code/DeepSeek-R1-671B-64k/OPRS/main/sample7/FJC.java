import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.math.BigDecimal;
import java.math.RoundingMode;

enum PaperType {
    RESEARCH,
    EXPERIENCE
}

enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}

class User {
    private String name;
    private List<UserRole> roles = new ArrayList<>();

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<UserRole> getRoles() {
        return roles;
    }

    public void addRole(UserRole role) {
        if (role != null && !roles.contains(role)) {
            roles.add(role);
        }
    }

    public void removeRole(UserRole role) {
        roles.remove(role);
    }
}

abstract class UserRole {
    protected User user;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}

class Author extends UserRole {
    private List<Paper> papers = new ArrayList<>();

    public void submitPaper(Paper paper) {
        if (paper != null && !papers.contains(paper)) {
            papers.add(paper);
            paper.setAuthor(this);
        }
    }

    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Count the total number of papers submitted by this author.
     * @return Total number of submitted papers
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculate the acceptance rate of papers for this author.
     * Acceptance rate is defined as: (number of accepted papers) / (total submitted papers)
     * @return Acceptance rate rounded to two decimal places. Returns 0.0 if no papers submitted.
     */
    public double calculateAcceptanceRate() {
        if (papers.isEmpty()) {
            return 0.0;
        }

        long acceptedCount = papers.stream()
            .filter(p -> p.getDecision() == Grade.ACCEPT)
            .count();
        
        double rate = (double) acceptedCount / papers.size();
        return BigDecimal.valueOf(rate)
            .setScale(2, RoundingMode.HALF_UP)
            .doubleValue();
    }
}

class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    void addAssignment(ReviewAssignment assignment) {
        if (assignment != null && !assignments.contains(assignment)) {
            assignments.add(assignment);
        }
    }

    void removeAssignment(ReviewAssignment assignment) {
        assignments.remove(assignment);
    }

    /**
     * Calculate the number of unsubmitted reviews for this reviewer.
     * A review is considered unsubmitted if its grade is UNDECIDED.
     * @return Count of unsubmitted reviews
     */
    public int calculateUnsubmittedReviews() {
        return (int) assignments.stream()
            .filter(ra -> ra.getGrade() == Grade.UNDECIDED)
            .count();
    }

    /**
     * Calculate the historical average score of this reviewer's reviews.
     * Accept = 1, Reject = 0. Only considers submitted reviews (non-UNDECIDED).
     * @return Average score between 0.0 and 1.0 rounded to two decimal places. 
     *         Returns 0.0 if no reviews submitted.
     */
    public double calculateAcceptanceProportion() {
        List<ReviewAssignment> submittedReviews = assignments.stream()
            .filter(ra -> ra.getGrade() != Grade.UNDECIDED)
            .toList();
        
        if (submittedReviews.isEmpty()) {
            return 0.0;
        }

        double totalScore = submittedReviews.stream()
            .mapToDouble(ra -> ra.getGrade() == Grade.ACCEPT ? 1.0 : 0.0)
            .sum();
        
        double avg = totalScore / submittedReviews.size();
        return BigDecimal.valueOf(avg)
            .setScale(2, RoundingMode.HALF_UP)
            .doubleValue();
    }
}

class CoChair extends UserRole {
    /**
     * Make a final decision for a paper.
     * @param paper Paper to decide on
     * @param decision Final decision (ACCEPT or REJECT)
     * @return 1 if successful, 0 if decision couldn't be made (e.g., invalid input)
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        if (paper == null || (decision != Grade.ACCEPT && decision != Grade.REJECT)) {
            return 0;
        }
        paper.setDecision(decision);
        return 1;
    }
}

class Paper {
    private String title;
    private PaperType type;
    private Grade decision = Grade.UNDECIDED;
    private List<ReviewAssignment> reviews = new ArrayList<>();
    private Author author;

    public Paper(String title, PaperType type) {
        this.title = title;
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public PaperType getType() {
        return type;
    }

    public Grade getDecision() {
        return decision;
    }

    public void setDecision(Grade decision) {
        this.decision = decision;
    }

    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    void addReview(ReviewAssignment review) {
        if (review != null && !reviews.contains(review)) {
            reviews.add(review);
        }
    }

    public Author getAuthor() {
        return author;
    }

    void setAuthor(Author author) {
        this.author = author;
    }

    /**
     * Check if all submitted reviews for this paper are unanimous.
     * Only considers submitted reviews (non-UNDECIDED). A paper must have at least one submitted review.
     * @return true if all submitted reviews are ACCEPT or all are REJECT, false otherwise
     */
    public boolean areAllReviewsSame() {
        Set<Grade> submittedGrades = new HashSet<>();
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() != Grade.UNDECIDED) {
                submittedGrades.add(review.getGrade());
            }
        }
        
        // If no submitted reviews, return false
        if (submittedGrades.isEmpty()) {
            return false;
        }
        return submittedGrades.size() == 1;
    }
}

class ReviewAssignment {
    private String feedback;
    private Grade grade = Grade.UNDECIDED;
    private Paper paper;
    private Reviewer reviewer;

    public ReviewAssignment(Paper paper, Reviewer reviewer) {
        this.paper = paper;
        this.reviewer = reviewer;
        paper.addReview(this);
        reviewer.addAssignment(this);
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

    public Paper getPaper() {
        return paper;
    }

    public Reviewer getReviewer() {
        return reviewer;
    }
}