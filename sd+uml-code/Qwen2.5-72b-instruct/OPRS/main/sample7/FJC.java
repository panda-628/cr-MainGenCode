import java.util.ArrayList;
import java.util.List;

class User {
    private String name;
    private UserRole role;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }
}

abstract class UserRole {
    private User user;

    public UserRole(User user) {
        this.user = user;
        user.setRole(this);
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
     * @return The acceptance rate rounded to two decimal places.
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
     * Find authors with positive reviews.
     * @return A list of authors with positive reviews.
     */
    public static List<Author> findAuthorsWithPositiveReviews(List<Author> authors) {
        List<Author> authorsWithPositiveReviews = new ArrayList<>();
        for (Author author : authors) {
            for (Paper paper : author.getPapers()) {
                if (paper.isAllReviewsPositive()) {
                    authorsWithPositiveReviews.add(author);
                    break;
                }
            }
        }
        return authorsWithPositiveReviews;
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
     * Calculate the acceptance proportion of the reviewer's historical grades.
     * @return The acceptance proportion rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        int acceptCount = 0;
        int totalReviews = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() != Grade.UNDECIDED) {
                totalReviews++;
                if (assignment.getGrade() == Grade.ACCEPT) {
                    acceptCount++;
                }
            }
        }
        return totalReviews > 0 ? Math.round((double) acceptCount / totalReviews * 100) / 100.0 : 0.0;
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
        if (paper.getDecision() == Grade.UNDECIDED) {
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

    public void addReview(ReviewAssignment review) {
        reviews.add(review);
        review.setPaper(this);
    }

    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Calculate the acceptance rate of the paper based on the reviews.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int acceptCount = 0;
        int totalReviews = reviews.size();
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() == Grade.ACCEPT) {
                acceptCount++;
            }
        }
        return totalReviews > 0 ? Math.round((double) acceptCount / totalReviews * 100) / 100.0 : 0.0;
    }

    /**
     * Check if all reviews for the paper are either exclusively ACCEPT or exclusively REJECT.
     * @return True if all reviews are exclusively ACCEPT or REJECT, false otherwise.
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
        }
        return !(hasAccept && hasReject);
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

    public ReviewAssignment(Paper paper, Reviewer reviewer) {
        this.paper = paper;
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