import java.util.ArrayList;
import java.util.List;

// User class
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

// Abstract UserRole class
abstract class UserRole {
    private User user;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public abstract String getRoleType();
}

// Author class
class Author extends UserRole {
    private List<Paper> papers;

    public Author() {
        this.papers = new ArrayList<>();
    }

    @Override
    public String getRoleType() {
        return "Author";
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
     * @return The acceptance rate of papers for the author, rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int acceptedPapers = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                acceptedPapers++;
            }
        }
        return Math.round((double) acceptedPapers / papers.size() * 100) / 100.0;
    }
}

// Reviewer class
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments;

    public Reviewer() {
        this.assignments = new ArrayList<>();
    }

    @Override
    public String getRoleType() {
        return "Reviewer";
    }

    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculate the number of unsubmitted reviews for the given reviewer.
     * @return The number of unsubmitted reviews. Returns 0 if all reviews are submitted.
     */
    public int calculateUnsubmittedReviews() {
        int unsubmittedReviews = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.UNDECIDED) {
                unsubmittedReviews++;
            }
        }
        return unsubmittedReviews;
    }

    /**
     * Convert the reviewer's historical grades into a numerical average score between 0.0 and 1.0.
     * @return The numerical average score of the reviewer's historical grades, rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        int totalReviews = assignments.size();
        int acceptedReviews = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                acceptedReviews++;
            }
        }
        return Math.round((double) acceptedReviews / totalReviews * 100) / 100.0;
    }
}

// CoChair class
class CoChair extends UserRole {

    @Override
    public String getRoleType() {
        return "CoChair";
    }

    /**
     * Make the final decision for a paper.
     * @param paper The paper to make the final decision for.
     * @param decision The final decision (ACCEPT or REJECT).
     * @return 1 if the decision is made, 0 if the paper already has a decision.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        if (paper.getDecision() == Grade.UNDECIDED) {
            paper.setDecision(decision);
            return 1;
        }
        return 0;
    }
}

// PaperType enum
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

// Grade enum
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}

// Paper class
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

    public void setAuthor(Author author) {
        this.author = author;
    }

    public Author getAuthor() {
        return author;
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

    public void addReview(ReviewAssignment review) {
        reviews.add(review);
        review.setPaper(this);
    }

    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Calculate the acceptance rate of the paper.
     * @return The acceptance rate of the paper, rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int totalReviews = reviews.size();
        int acceptedReviews = 0;
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() == Grade.ACCEPT) {
                acceptedReviews++;
            }
        }
        return Math.round((double) acceptedReviews / totalReviews * 100) / 100.0;
    }

    /**
     * Check if all reviews for the paper are either exclusively ACCEPT or exclusively REJECT.
     * @return true if all reviews are either exclusively ACCEPT or exclusively REJECT, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        boolean hasAccept = false;
        boolean hasReject = false;
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() == Grade.ACCEPT) {
                hasAccept = true;
            } else if (review.getGrade() == Grade.REJECT) {
                hasReject = true;
            }
            if (hasAccept && hasReject) {
                return false;
            }
        }
        return true;
    }
}

// ReviewAssignment class
class ReviewAssignment {
    private String feedback;
    private Grade grade;
    private Reviewer reviewer;
    private Paper paper;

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

// Utility class for finding authors with positive reviews
class ReviewSystem {
    /**
     * Find authors with all positive reviews for their papers.
     * @param reviewers The list of reviewers to check.
     * @return A list of authors with all positive reviews for their papers.
     */
    public static List<Author> findAuthorsWithPositiveReviews(List<Reviewer> reviewers) {
        List<Author> authorsWithPositiveReviews = new ArrayList<>();
        for (Reviewer reviewer : reviewers) {
            for (ReviewAssignment assignment : reviewer.getReviewAssignments()) {
                Paper paper = assignment.getPaper();
                if (paper.isAllReviewsPositive() && !authorsWithPositiveReviews.contains(paper.getAuthor())) {
                    authorsWithPositiveReviews.add(paper.getAuthor());
                }
            }
        }
        return authorsWithPositiveReviews;
    }
}