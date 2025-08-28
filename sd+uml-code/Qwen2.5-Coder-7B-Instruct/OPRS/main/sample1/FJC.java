import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a user in the system.
 */
 class User {
    private String name;

    /**
     * Gets the name of the user.
     * @return The name of the user.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the user.
     * @param name The name of the user.
     */
    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Abstract class representing different user roles.
 */
abstract class UserRole {
}

/**
 * Represents an author who can submit papers.
 */
class Author extends UserRole {
    private List<Paper> papers = new ArrayList<>();

    /**
     * Submits a paper.
     * @param paper The paper to submit.
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
    }

    /**
     * Gets the list of papers submitted by the author.
     * @return The list of papers.
     */
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Counts the number of papers submitted by the author.
     * @return The count of submitted papers.
     */
    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of the author's papers.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int totalPapers = papers.size();
        if (totalPapers == 0) {
            return 0.0;
        }
        long acceptedPapers = papers.stream().filter(p -> p.getDecision() == Grade.ACCEPT).count();
        return Math.round((double) acceptedPapers / totalPapers * 100.0) / 100.0;
    }

    /**
     * Finds authors with positive reviews.
     * @return The list of authors with positive reviews.
     */
    public List<Author> findAuthorsWithPositiveReviews() {
        return papers.stream()
                .flatMap(p -> p.getReviews().stream())
                .filter(r -> r.getGrade() == Grade.ACCEPT)
                .map(r -> (Author) r.getPaper().getAuthors().get(0))
                .distinct()
                .collect(Collectors.toList());
    }
}

/**
 * Represents a reviewer who can assign reviews.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    /**
     * Gets the list of review assignments.
     * @return The list of review assignments.
     */
    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    /**
     * Calculates the number of unsubmitted reviews.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        return assignments.stream().filter(a -> a.getGrade() == Grade.UNDECIDED).collect(Collectors.toList()).size();
    }

    /**
     * Calculates the acceptance proportion.
     * @return The acceptance proportion rounded to two decimal places.
     */
    public double calculateAcceptanceProportion() {
        long totalReviews = assignments.size();
        if (totalReviews == 0) {
            return 0.0;
        }
        long acceptReviews = assignments.stream().filter(a -> a.getGrade() == Grade.ACCEPT).count();
        long rejectReviews = assignments.stream().filter(a -> a.getGrade() == Grade.REJECT).count();
        if (acceptReviews == totalReviews || rejectReviews == totalReviews) {
            return 1.0;
        }
        return 0.0;
    }
}

/**
 * Represents a co-chair who can make final decisions.
 */
class CoChair extends UserRole {
    /**
     * Makes a final decision on a paper.
     * @param paper The paper to decide.
     * @param decision The final decision.
     * @return The decision made.
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
        return 0; // Assuming return type is int, though not used in this example
    }
}

/**
 * Represents a type of paper.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}

/**
 * Represents a grade for a review.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}

/**
 * Represents a paper with a title, type, decision, and list of reviews.
 */
class Paper {
    private String title;
    private PaperType type;
    private Grade decision = Grade.UNDECIDED;
    private List<ReviewAssignment> reviews = new ArrayList<>();

    /**
     * Adds a review assignment to the paper.
     */
    public void addReview() {
        reviews.add(new ReviewAssignment());
    }

    /**
     * Gets the list of review assignments.
     * @return The list of review assignments.
     */
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    /**
     * Calculates the acceptance rate of the paper.
     * @return The acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        long totalReviews = reviews.size();
        if (totalReviews == 0) {
            return 0.0;
        }
        long acceptReviews = reviews.stream().filter(r -> r.getGrade() == Grade.ACCEPT).count();
        return Math.round((double) acceptReviews / totalReviews * 100.0) / 100.0;
    }

    /**
     * Checks if all reviews for the paper are either exclusively Accept or exclusively Reject.
     * @return True if all reviews are consistent, false otherwise.
     */
    public boolean isAllReviewsPositive() {
        return reviews.stream().allMatch(r -> r.getGrade() == Grade.ACCEPT) || reviews.stream().allMatch(r -> r.getGrade() == Grade.REJECT);
    }

    /**
     * Gets the title of the paper.
     * @return The title of the paper.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the paper.
     * @param title The title of the paper.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the type of the paper.
     * @return The type of the paper.
     */
    public PaperType getType() {
        return type;
    }

    /**
     * Sets the type of the paper.
     * @param type The type of the paper.
     */
    public void setType(PaperType type) {
        this.type = type;
    }

    /**
     * Gets the decision of the paper.
     * @return The decision of the paper.
     */
    public Grade getDecision() {
        return decision;
    }

    /**
     * Sets the decision of the paper.
     * @param decision The decision of the paper.
     */
    public void setDecision(Grade decision) {
        this.decision = decision;
    }
}

/**
 * Represents a review assignment with feedback and grade.
 */
class ReviewAssignment {
    private String feedback;
    private Grade grade = Grade.UNDECIDED;

    /**
     * Gets the feedback of the review assignment.
     * @return The feedback of the review assignment.
     */
    public String getFeedback() {
        return feedback;
    }

    /**
     * Sets the feedback of the review assignment.
     * @param feedback The feedback of the review assignment.
     */
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    /**
     * Gets the grade of the review assignment.
     * @return The grade of the review assignment.
     */
    public Grade getGrade() {
        return grade;
    }

    /**
     * Sets the grade of the review assignment.
     * @param grade The grade of the review assignment.
     */
    public void setGrade(Grade grade) {
        this.grade = grade;
    }
}