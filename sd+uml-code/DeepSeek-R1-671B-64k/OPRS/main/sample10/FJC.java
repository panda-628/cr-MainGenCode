import java.util.*;
import java.util.stream.Collectors;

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
    private Set<UserRole> roles = new HashSet<>();

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<UserRole> getRoles() {
        return Collections.unmodifiableSet(roles);
    }

    public void addRole(UserRole role) {
        roles.add(role);
    }

    public void removeRole(UserRole role) {
        roles.remove(role);
    }
}

abstract class UserRole {
    protected User user;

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
    private List<Paper> papers = new ArrayList<>();

    public Author(User user) {
        super(user);
    }

    public void submitPaper(Paper paper) {
        if (paper != null && !papers.contains(paper)) {
            papers.add(paper);
            paper.setAuthor(this);
        }
    }

    public List<Paper> getPapers() {
        return Collections.unmodifiableList(papers);
    }

    /**
     * Count the total number of papers submitted by this author.
     * @return The count of submitted papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculate the acceptance rate of papers for this author.
     * Rate = (number of accepted papers) / (total submitted papers)
     * @return Acceptance rate rounded to two decimal places, or 0.0 if no papers exist.
     */
    public double calculateAcceptanceRate() {
        if (papers.isEmpty()) return 0.0;
        long acceptedCount = papers.stream()
            .filter(p -> p.getDecision() == Grade.ACCEPT)
            .count();
        double rate = (double) acceptedCount / papers.size();
        return Math.round(rate * 100.0) / 100.0;
    }
}

class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    public Reviewer(User user) {
        super(user);
    }

    public void addAssignment(ReviewAssignment assignment) {
        if (assignment != null && !assignments.contains(assignment)) {
            assignments.add(assignment);
            assignment.setReviewer(this);
        }
    }

    public void removeAssignment(ReviewAssignment assignment) {
        if (assignments.remove(assignment)) {
            assignment.setReviewer(null);
        }
    }

    public List<ReviewAssignment> getReviewAssignments() {
        return Collections.unmodifiableList(assignments);
    }

    /**
     * Calculate unsubmitted reviews for this reviewer.
     * Unsubmitted reviews have grade = UNDECIDED.
     * @return Count of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        return (int) assignments.stream()
            .filter(a -> a.getGrade() == Grade.UNDECIDED)
            .count();
    }

    /**
     * Calculate average score from reviewer's historical grades.
     * Accept = 1.0, Reject = 0.0. Undecided grades are excluded.
     * @return Average score rounded to two decimal places, or 0.0 if no valid reviews.
     */
    public double calculateAcceptanceProportion() {
        List<ReviewAssignment> validAssignments = assignments.stream()
            .filter(a -> a.getGrade() != Grade.UNDECIDED)
            .collect(Collectors.toList());
            
        if (validAssignments.isEmpty()) return 0.0;
        
        double total = validAssignments.stream()
            .mapToDouble(a -> a.getGrade() == Grade.ACCEPT ? 1.0 : 0.0)
            .sum();
            
        double avg = total / validAssignments.size();
        return Math.round(avg * 100.0) / 100.0;
    }
}

class CoChair extends UserRole {
    public CoChair(User user) {
        super(user);
    }

    /**
     * Make final decision for a paper.
     * @param paper Paper to decide on.
     * @param decision Final decision (ACCEPT/REJECT).
     * @return 1 if successful, 0 if decision is invalid.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        if (decision != Grade.ACCEPT && decision != Grade.REJECT) {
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

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public void addReview(ReviewAssignment review) {
        if (review != null && !reviews.contains(review)) {
            reviews.add(review);
            review.setPaper(this);
        }
    }

    public void removeReview(ReviewAssignment review) {
        if (reviews.remove(review)) {
            review.setPaper(null);
        }
    }

    public List<ReviewAssignment> getReviews() {
        return Collections.unmodifiableList(reviews);
    }

    /**
     * Check if all reviews are unanimous (exclusively ACCEPT or REJECT).
     * @return true if all submitted reviews are unanimous, false otherwise.
     */
    public boolean areReviewsUnanimous() {
        if (reviews.isEmpty()) return false;
        
        Set<Grade> uniqueGrades = reviews.stream()
            .map(ReviewAssignment::getGrade)
            .filter(g -> g != Grade.UNDECIDED)
            .collect(Collectors.toSet());
            
        return uniqueGrades.size() == 1;
    }

    /**
     * Calculate acceptance rate based on submitted reviews.
     * @return Proportion of ACCEPT grades rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        List<Grade> submittedGrades = reviews.stream()
            .map(ReviewAssignment::getGrade)
            .filter(g -> g != Grade.UNDECIDED)
            .collect(Collectors.toList());
            
        if (submittedGrades.isEmpty()) return 0.0;
        
        long acceptCount = submittedGrades.stream()
            .filter(g -> g == Grade.ACCEPT)
            .count();
            
        double rate = (double) acceptCount / submittedGrades.size();
        return Math.round(rate * 100.0) / 100.0;
    }
}

class ReviewAssignment {
    private String feedback;
    private Grade grade = Grade.UNDECIDED;
    private Reviewer reviewer;
    private Paper paper;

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
        if (this.reviewer != reviewer) {
            Reviewer oldReviewer = this.reviewer;
            this.reviewer = reviewer;
            
            if (oldReviewer != null) {
                oldReviewer.removeAssignment(this);
            }
            if (reviewer != null) {
                reviewer.addAssignment(this);
            }
        }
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
            if (paper != null) {
                paper.addReview(this);
            }
        }
    }
}