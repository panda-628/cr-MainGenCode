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
    }

    public void removeRole(UserRole role) {
        roles.remove(role);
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

    public List<Paper> getPapers() {
        return papers;
    }

    public void submitPaper(Paper paper) {
        papers.add(paper);
        paper.addAuthor(this);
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
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        long acceptedPapers = papers.stream()
                .filter(paper -> paper.getDecision() == Grade.ACCEPT)
                .count();
        return Math.round((double) acceptedPapers / papers.size() * 100) / 100.0;
    }

    /**
     * Find all authors with positive reviews.
     * @param authors The list of authors to check.
     * @return A list of authors with positive reviews.
     */
    public static List<Author> findAuthorsWithPositiveReviews(List<Author> authors) {
        return authors.stream()
                .filter(author -> author.getPapers().stream()
                        .anyMatch(paper -> paper.isAllReviewsPositive()))
                .collect(Collectors.toList());
    }
}

class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments;

    public Reviewer(User user) {
        super(user);
        this.assignments = new ArrayList<>();
    }

    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    public void addReviewAssignment(ReviewAssignment assignment) {
        assignments.add(assignment);
        assignment.setReviewer(this);
    }

    public void removeReviewAssignment(ReviewAssignment assignment) {
        assignments.remove(assignment);
        assignment.setReviewer(null);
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
     * Calculate the acceptance proportion of the reviewer's historical grades.
     * @return The acceptance proportion rounded to two decimal places.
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
     * @return 1 if the decision is made, 0 otherwise.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        if (decision == Grade.UNDECIDED) {
            return 0;
        }
        paper.setDecision(decision);
        return 1;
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
    private List<Author> authors;

    public Paper(String title, PaperType type) {
        this.title = title;
        this.type = type;
        this.decision = Grade.UNDECIDED;
        this.reviews = new ArrayList<>();
        this.authors = new ArrayList<>();
    }

    public void addAuthor(Author author) {
        authors.add(author);
    }

    public void addReview(ReviewAssignment review) {
        reviews.add(review);
        review.setPaper(this);
    }

    public List<ReviewAssignment> getReviews() {
        return reviews;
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

    /**
     * Calculate the acceptance rate of the paper.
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
        if (reviews.isEmpty()) {
            return false;
        }
        boolean allAccept = reviews.stream().allMatch(review -> review.getGrade() == Grade.ACCEPT);
        boolean allReject = reviews.stream().allMatch(review -> review.getGrade() == Grade.REJECT);
        return allAccept || allReject;
    }
}

class ReviewAssignment {
    private String feedback;
    private Grade grade;
    private Reviewer reviewer;
    private Paper paper;

    public ReviewAssignment() {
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