import java.util.ArrayList;
import java.util.List;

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
}

abstract class UserRole {
    // Base class for roles
}

class Author extends UserRole {
    private List<Paper> papers = new ArrayList<>();

    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Submit a paper and link bidirectionally with the author.
     * @param paper The paper to be submitted
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
        paper.setAuthor(this);
    }

    /**
     * Count total papers submitted by this author.
     * @return Total number of submitted papers
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculate acceptance rate of papers for this author.
     * @return Acceptance rate (rounded to two decimal places). Returns 0.0 if no papers.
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
}

class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    public List<ReviewAssignment> getAssignments() {
        return assignments;
    }

    public void addAssignment(ReviewAssignment assignment) {
        assignments.add(assignment);
        assignment.setReviewer(this);
    }

    /**
     * Calculate number of unsubmitted reviews (where grade is UNDECIDED).
     * @return Count of unsubmitted reviews
     */
    public int calculateUnsubmittedReviews() {
        return (int) assignments.stream()
                .filter(a -> a.getGrade() == Grade.UNDECIDED)
                .count();
    }

    /**
     * Calculate historical acceptance proportion (ACCEPT=1.0, REJECT=0.0).
     * @return Average score (rounded to two decimal places). Returns 0.0 if no submitted reviews.
     */
    public double calculateAcceptanceProportion() {
        List<ReviewAssignment> submitted = assignments.stream()
                .filter(a -> a.getGrade() != Grade.UNDECIDED)
                .toList();
        if (submitted.isEmpty()) {
            return 0.0;
        }
        double totalScore = submitted.stream()
                .mapToDouble(a -> a.getGrade() == Grade.ACCEPT ? 1.0 : 0.0)
                .sum();
        double average = totalScore / submitted.size();
        return Math.round(average * 100.0) / 100.0;
    }
}

class CoChair extends UserRole {
    /**
     * Make final decision for a paper.
     * @param paper The paper to decide
     * @param decision Final decision (ACCEPT/REJECT)
     * @return 1 (indicates one decision made)
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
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

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public void addReviewAssignment(ReviewAssignment assignment) {
        reviews.add(assignment);
        assignment.setPaper(this);
    }

    /**
     * Check if all reviews are exclusively ACCEPT or exclusively REJECT.
     * @return true if all reviews are same (ACCEPT/REJECT) with no UNDECIDED, false otherwise.
     */
    public boolean areAllReviewsExclusive() {
        if (reviews.isEmpty()) {
            return false;
        }
        boolean foundAccept = false;
        boolean foundReject = false;
        for (ReviewAssignment review : reviews) {
            Grade grade = review.getGrade();
            if (grade == Grade.UNDECIDED) {
                return false;
            } else if (grade == Grade.ACCEPT) {
                foundAccept = true;
            } else if (grade == Grade.REJECT) {
                foundReject = true;
            }
        }
        return !(foundAccept && foundReject); // True if only one type exists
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
        this.reviewer = reviewer;
    }

    public Paper getPaper() {
        return paper;
    }

    public void setPaper(Paper paper) {
        this.paper = paper;
    }
}