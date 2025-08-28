import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the system.
 */
class User {
    private String name;

public User() {
    }
    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a paper with a title, type, and list of reviews.
 */
class Paper {
    private String title;
    private String type; // "Research" or "Experience Report"
    private List<Review> reviews;

public Paper() {
        this.reviews = new ArrayList<>();
    }
    public Paper(String title, String type) {
        this.title = title;
        this.type = type;
        this.reviews = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void addReview(Review review) {
        reviews.add(review);
    }

    /**
     * Check if all reviews for this paper are either exclusively Accept or exclusively Reject.
     * @return true if all reviews are uniform, false otherwise.
     */
    public boolean areReviewsUniform() {
        if (reviews.isEmpty()) return false;

        String firstGrade = reviews.get(0).getGrade();
        for (Review review : reviews) {
            if (!review.getGrade().equals(firstGrade)) {
                return false;
            }
        }
        return true;
    }
}

/**
 * Represents a review with feedback and a grade.
 */
class Review {
    private String feedback;
    private String grade; // "Accept" or "Reject"

public Review() {
    }
    public Review(String feedback, String grade) {
        this.feedback = feedback;
        this.grade = grade;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}

/**
 * Represents an author who submits papers.
 */
class Author extends User {
    private List<Paper> submittedPapers;

public Author() {
        this.submittedPapers = new ArrayList<>();
    }
    public Author(String name) {
        super(name);
        this.submittedPapers = new ArrayList<>();
    }

    public List<Paper> getSubmittedPapers() {
        return submittedPapers;
    }

    public void submitPaper(Paper paper) {
        submittedPapers.add(paper);
    }

    /**
     * Count the total number of papers submitted by this author.
     * @return the total number of submitted papers.
     */
    public int countSubmittedPapers() {
        return submittedPapers.size();
    }

    /**
     * Calculate the acceptance rate of papers for this author.
     * @return the acceptance rate rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int acceptedCount = 0;
        for (Paper paper : submittedPapers) {
            if ("Accept".equals(paper.areReviewsUniform() ? paper.getReviews().get(0).getGrade() : null)) {
                acceptedCount++;
            }
        }
        return Math.round((double) acceptedCount / submittedPapers.size() * 100.0) / 100.0;
    }
}

/**
 * Represents a reviewer who reviews papers.
 */
class Reviewer extends User {
    private List<Paper> assignedPapers;

public Reviewer() {
        this.assignedPapers = new ArrayList<>();
    }
    public Reviewer(String name) {
        super(name);
        this.assignedPapers = new ArrayList<>();
    }

    public List<Paper> getAssignedPapers() {
        return assignedPapers;
    }

    public void assignPaper(Paper paper) {
        assignedPapers.add(paper);
    }

    /**
     * Calculate the number of unsubmitted reviews for this reviewer.
     * @return the number of unsubmitted reviews.
     */
    public int countUnsubmittedReviews() {
        int unsubmittedCount = 0;
        for (Paper paper : assignedPapers) {
            for (Review review : paper.getReviews()) {
                if (review.getGrade() == null || review.getGrade().isEmpty()) {
                    unsubmittedCount++;
                }
            }
        }
        return unsubmittedCount;
    }

    /**
     * Convert this reviewer's historical grades into a numerical average score.
     * @return the average score rounded to two decimal places.
     */
    public double calculateAverageScore() {
        int acceptCount = 0;
        int totalCount = 0;

        for (Paper paper : assignedPapers) {
            for (Review review : paper.getReviews()) {
                if ("Accept".equals(review.getGrade())) {
                    acceptCount++;
                }
                totalCount++;
            }
        }

        return totalCount == 0 ? 0.0 : Math.round((double) acceptCount / totalCount * 100.0) / 100.0;
    }
}

/**
 * Represents the program chair who makes final decisions.
 */
class Chair extends User {
public Chair() {
    }
    public Chair(String name) {
        super(name);
    }

    /**
     * Make a final decision on a paper based on its reviews.
     * @param paper the paper to decide on.
     * @return "Accept" if all reviews are Accept, "Reject" if all are Reject, or "Undecided" otherwise.
     */
    public String makeFinalDecision(Paper paper) {
        if (paper.areReviewsUniform()) {
            return paper.getReviews().get(0).getGrade();
        }
        return "Undecided";
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:45:02
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
