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
    }

    public void removeRole(UserRole role) {
        roles.remove(role);
    }
}

// UserRole abstract class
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

// Author class
class Author extends UserRole {
    private List<Paper> papers;

    public Author(User user) {
        super(user);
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

    /**
     * Find authors with all positive reviews for their papers.
     * @return A list of authors with all positive reviews.
     */
    public List<Author> findAuthorsWithPositiveReviews() {
        List<Author> authorsWithPositiveReviews = new ArrayList<>();
        for (Paper paper : papers) {
            if (paper.isAllReviewsPositive()) {
                authorsWithPositiveReviews.add(this);
            }
        }
        return authorsWithPositiveReviews;
    }
}

// Reviewer class
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments;

    public Reviewer(User user) {
        super(user);
        this.assignments = new ArrayList<>();
    }

    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculate the number of unsubmitted reviews for the reviewer.
     * @return The number of unsubmitted reviews.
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
     * Calculate the average acceptance proportion of the reviewer's grades.
     * @return The average acceptance proportion, rounded to two decimal places.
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

    public void addReview(ReviewAssignment review) {
        reviews.add(review);
        review.setPaper(this);
    }

    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Calculate the acceptance rate of the paper based on its reviews.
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
     * @return True if all reviews are either exclusively ACCEPT or exclusively REJECT, false otherwise.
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

// ReviewAssignment class
class ReviewAssignment {
    private String feedback;
    private Grade grade;
    private Paper paper;
    private Reviewer reviewer;

    public ReviewAssignment(Reviewer reviewer) {
        this.reviewer = reviewer;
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