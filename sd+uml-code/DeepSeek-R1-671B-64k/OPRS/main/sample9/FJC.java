import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// Enums
enum PaperType {
    RESEARCH, EXPERIENCE
}

enum Grade {
    UNDECIDED, ACCEPT, REJECT
}

// User class
class User {
    private String name;
    private List<UserRole> roles = new ArrayList<>();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<UserRole> getRoles() {
        return roles;
    }

    public void setRoles(List<UserRole> roles) {
        this.roles = roles;
    }

    public void addRole(UserRole role) {
        if (role != null && !roles.contains(role)) {
            roles.add(role);
            role.setUser(this);
        }
    }

    public void removeRole(UserRole role) {
        if (role != null && roles.remove(role)) {
            role.setUser(null);
        }
    }
}

// Abstract UserRole class
abstract class UserRole {
    private User user;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        if (this.user != user) {
            User oldUser = this.user;
            this.user = user;
            if (oldUser != null) {
                oldUser.removeRole(this);
            }
            if (user != null && !user.getRoles().contains(this)) {
                user.addRole(this);
            }
        }
    }
}

// Author subclass
class Author extends UserRole {
    private List<Paper> papers = new ArrayList<>();

    public void submitPaper(Paper paper) {
        if (paper != null && !papers.contains(paper)) {
            papers.add(paper);
        }
    }

    public List<Paper> getPapers() {
        return papers;
    }

    public void setPapers(List<Paper> papers) {
        this.papers = papers;
    }

    /**
     * Counts the total number of papers submitted by this author.
     * @return The number of submitted papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of papers for this author.
     * @return Acceptance rate rounded to two decimal places (0.00 to 1.00).
     */
    public double calculateAcceptanceRate() {
        if (papers.isEmpty()) {
            return 0.0;
        }
        long acceptedCount = papers.stream()
            .filter(p -> p.getDecision() == Grade.ACCEPT)
            .count();
        double rate = (double) acceptedCount / papers.size();
        return Math.round(rate * 100.0) / 100.0;
    }

    /**
     * Placeholder for model-defined method without implementation details.
     * @return Empty list of authors.
     */
    public List<Author> findAuthorsWithPositiveReviews() {
        return new ArrayList<>();
    }
}

// Reviewer subclass
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    public List<ReviewAssignment> getAssignments() {
        return assignments;
    }

    public void setAssignments(List<ReviewAssignment> assignments) {
        this.assignments = assignments;
    }

    public void addAssignment(ReviewAssignment assignment) {
        if (assignment != null && !assignments.contains(assignment)) {
            assignments.add(assignment);
            assignment.setReviewer(this);
        }
    }

    public void removeAssignment(ReviewAssignment assignment) {
        if (assignment != null && assignments.remove(assignment)) {
            assignment.setReviewer(null);
        }
    }

    /**
     * Calculates the number of unsubmitted reviews for this reviewer.
     * Unsubmitted reviews are those with Grade.UNDECIDED.
     * @return Count of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        return (int) assignments.stream()
            .filter(ra -> ra.getGrade() == Grade.UNDECIDED)
            .count();
    }

    /**
     * Converts the reviewer's historical grades to a numerical average (Accept=1, Reject=0).
     * @return Average score between 0.00 and 1.00, rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        List<ReviewAssignment> validAssignments = assignments.stream()
            .filter(ra -> ra.getGrade() == Grade.ACCEPT || ra.getGrade() == Grade.REJECT)
            .collect(Collectors.toList());
        
        if (validAssignments.isEmpty()) {
            return 0.0;
        }
        
        double sum = validAssignments.stream()
            .mapToDouble(ra -> ra.getGrade() == Grade.ACCEPT ? 1.0 : 0.0)
            .sum();
        
        double proportion = sum / validAssignments.size();
        return Math.round(proportion * 100.0) / 100.0;
    }
}

// CoChair subclass
class CoChair extends UserRole {
    /**
     * Makes a final decision for a paper.
     * @param paper The paper to decide on.
     * @param decision The final decision (ACCEPT or REJECT).
     * @return 0 on success, -1 for invalid inputs.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        if (paper == null || (decision != Grade.ACCEPT && decision != Grade.REJECT)) {
            return -1;
        }
        paper.setDecision(decision);
        return 0;
    }
}

// Paper class
class Paper {
    private String title;
    private PaperType type;
    private Grade decision = Grade.UNDECIDED;
    private List<ReviewAssignment> reviews = new ArrayList<>();

    public void addReview(ReviewAssignment review) {
        if (review != null && !reviews.contains(review)) {
            reviews.add(review);
            review.setPaper(this);
        }
    }

    public void removeReview(ReviewAssignment review) {
        if (review != null && reviews.remove(review)) {
            review.setPaper(null);
        }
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

    public Grade getDecision() {
        return decision;
    }

    public void setDecision(Grade decision) {
        this.decision = decision;
    }

    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    public void setReviews(List<ReviewAssignment> reviews) {
        this.reviews = reviews;
    }

    /**
     * Checks if all submitted reviews for this paper are unanimous.
     * Only considers reviews with ACCEPT or REJECT grades.
     * @return true if all submitted reviews are the same, false otherwise.
     */
    public boolean areAllReviewsSameDecision() {
        List<Grade> submittedGrades = reviews.stream()
            .map(ReviewAssignment::getGrade)
            .filter(g -> g == Grade.ACCEPT || g == Grade.REJECT)
            .collect(Collectors.toList());
        
        if (submittedGrades.isEmpty()) {
            return false;
        }
        
        Grade first = submittedGrades.get(0);
        return submittedGrades.stream().allMatch(g -> g == first);
    }
}

// ReviewAssignment class
class ReviewAssignment {
    private String feedback;
    private Grade grade = Grade.UNDECIDED;
    private Paper paper;
    private Reviewer reviewer;

    // Getters and Setters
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
        if (this.paper != paper) {
            Paper oldPaper = this.paper;
            this.paper = paper;
            if (oldPaper != null) {
                oldPaper.removeReview(this);
            }
            if (paper != null && !paper.getReviews().contains(this)) {
                paper.addReview(this);
            }
        }
    }

    public Reviewer getReviewer() {
        return reviewer;
    }

    public void setReviewer(Reviewer reviewer) {
        if (this.reviewer != reviewer) {
            Reviewer oldReviewer = this.reviewer;
            this.reviewer = reviewer;
            if (oldReviewer != null) {
                oldReviewer.removeAssignment(this);
            }
            if (reviewer != null && !reviewer.getAssignments().contains(this)) {
                reviewer.addAssignment(this);
            }
        }
    }
}