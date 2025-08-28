import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class User {
    private String name;
    private List<UserRole> roles;

    public User(String name) {
        this.name = name;
        this.roles = new ArrayList<>();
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
        roles.add(role);
        role.setUser(this);
    }

    public void removeRole(UserRole role) {
        roles.remove(role);
        role.setUser(null);
    }
}

abstract class UserRole {
    private User user;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public abstract String getRoleName();
}

class Author extends UserRole {
    private List<Paper> papers;

    public Author() {
        this.papers = new ArrayList<>();
    }

    public void submitPaper(Paper paper) {
        papers.add(paper);
        paper.setAuthor(this);
    }

    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Count the total number of papers submitted by the author.
     * @return The total number of papers submitted by the author.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculate the acceptance rate of papers for the author.
     * @return The acceptance rate of the author's papers, rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        long acceptedPapers = papers.stream()
                .filter(paper -> paper.getDecision() == Grade.ACCEPT)
                .count();
        return Math.round((double) acceptedPapers / papers.size() * 100.0) / 100.0;
    }

    @Override
    public String getRoleName() {
        return "Author";
    }
}

class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments;

    public Reviewer() {
        this.assignments = new ArrayList<>();
    }

    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculate the number of unsubmitted reviews for the given reviewer.
     * @return The number of unsubmitted reviews. Returns 0 if all reviews are submitted.
     */
    public int calculateUnsubmittedReviews() {
        return (int) assignments.stream()
                .filter(assignment -> assignment.getGrade() == Grade.UNDECIDED)
                .count();
    }

    /**
     * Calculate the average acceptance rate of the reviewer's historical grades.
     * @return The average acceptance rate, rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        long acceptCount = assignments.stream()
                .filter(assignment -> assignment.getGrade() == Grade.ACCEPT)
                .count();
        long totalReviews = assignments.size();
        return totalReviews > 0 ? Math.round((double) acceptCount / totalReviews * 100.0) / 100.0 : 0.0;
    }

    @Override
    public String getRoleName() {
        return "Reviewer";
    }
}

class CoChair extends UserRole {
    /**
     * Make the final decision for a paper.
     * @param paper The paper to make a decision on.
     * @param decision The final decision (ACCEPT or REJECT).
     * @return 1 if the decision is ACCEPT, 0 if the decision is REJECT.
     * @throws IllegalArgumentException if the paper is null or the decision is UNDECIDED.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        if (paper == null || decision == Grade.UNDECIDED) {
            throw new IllegalArgumentException("Paper or decision is invalid.");
        }
        paper.setDecision(decision);
        return decision == Grade.ACCEPT ? 1 : 0;
    }

    @Override
    public String getRoleName() {
        return "CoChair";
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

    public void addReview(ReviewAssignment review) {
        reviews.add(review);
        review.setPaper(this);
    }

    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Calculate the acceptance rate of the paper's reviews.
     * @return The acceptance rate of the paper's reviews, rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        long acceptCount = reviews.stream()
                .filter(review -> review.getGrade() == Grade.ACCEPT)
                .count();
        long totalReviews = reviews.size();
        return totalReviews > 0 ? Math.round((double) acceptCount / totalReviews * 100.0) / 100.0 : 0.0;
    }

    /**
     * Check if all reviews for the paper are either exclusively ACCEPT or exclusively REJECT.
     * @return true if all reviews are either exclusively ACCEPT or exclusively REJECT, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        boolean allAccept = reviews.stream().allMatch(review -> review.getGrade() == Grade.ACCEPT);
        boolean allReject = reviews.stream().allMatch(review -> review.getGrade() == Grade.REJECT);
        return allAccept || allReject;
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

    public ReviewAssignment(Reviewer reviewer, Paper paper) {
        this.reviewer = reviewer;
        this.paper = paper;
        this.grade = Grade.UNDECIDED;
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