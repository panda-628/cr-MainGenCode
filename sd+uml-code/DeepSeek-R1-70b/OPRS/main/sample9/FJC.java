import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the system.
 */
class User {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Enumerates the types of papers.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

/**
 * Enumerates the possible grades for a paper.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}

/**
 * Represents a paper submitted by an author.
 */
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
        this.reviews.add(review);
    }

    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    public double calculateAcceptanceRate() {
        // This method is redundant as acceptance rate is per author
        return 0.0;
    }

    public boolean isAllReviewsPositive() {
        if (reviews.isEmpty()) {
            return false;
        }
        Grade firstGrade = reviews.get(0).getGrade();
        if (firstGrade == Grade.UNDECIDED) {
            return false;
        }
        for (ReviewAssignment review : reviews) {
            if (review.getGrade() != firstGrade) {
                return false;
            }
        }
        return true;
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

/**
 * Represents a review assignment for a paper.
 */
class ReviewAssignment {
    private String feedback;
    private Grade grade;
    private Reviewer reviewer;

    public ReviewAssignment() {
        this.grade = Grade.UNDECIDED;
    }

    public String getFeedback() {
        return feedback;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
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
}

/**
 * Represents an author who can submit papers.
 */
class Author extends User {
    private List<Paper> papers;

    public Author() {
        this.papers = new ArrayList<>();
    }

    public void submitPaper(Paper paper) {
        this.papers.add(paper);
        paper.setAuthor(this);
    }

    public List<Paper> getPapers() {
        return papers;
    }

    public int countSubmittedPapers() {
        return papers.size();
    }

    public double calculateAcceptanceRate() {
        if (papers.isEmpty()) {
            return 0.0;
        }
        int accepted = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                accepted++;
            }
        }
        double rate = (double) accepted / papers.size();
        return Math.round(rate * 100.0) / 100.0;
    }

    // Other methods like findAuthorsWithPositiveReviews() are not implemented here as per the model
}

/**
 * Represents a reviewer who can review papers.
 */
class Reviewer extends User {
    private List<ReviewAssignment> assignments;

    public Reviewer() {
        this.assignments = new ArrayList<>();
    }

    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    public int calculateUnsubmittedReviews() {
        int count = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.UNDECIDED) {
                count++;
            }
        }
        return count;
    }

    public double calculateAcceptanceProportion() {
        if (assignments.isEmpty()) {
            return 0.0;
        }
        int acceptCount = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                acceptCount++;
            }
        }
        double proportion = (double) acceptCount / assignments.size();
        return Math.round(proportion * 100.0) / 100.0;
    }
}

/**
 * Represents a co-chair who makes final decisions.
 */
class CoChair extends User {
    public int makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
        return 0; // Assuming success
    }
}