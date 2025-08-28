import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a user, which can be an author, reviewer, or co-chair.
 */
 class User {
    private String name;

    /**
     * Gets the name of the user.
     * @return The name of the user.
     */
public User() {
    }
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
 * Represents a paper, which can be a research paper or an experience report paper.
 */
 class Paper {
    private String title;
    private boolean researchPaper;
    private List<Review> reviews;
    private Author author;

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
     * Checks if the paper is a research paper.
     * @return true if the paper is a research paper, false otherwise.
     */
    public boolean isResearchPaper() {
        return researchPaper;
    }

    /**
     * Sets whether the paper is a research paper.
     * @param researchPaper true if the paper is a research paper, false otherwise.
     */
    public void setResearchPaper(boolean researchPaper) {
        this.researchPaper = researchPaper;
    }

    /**
     * Gets the list of reviews for the paper.
     * @return The list of reviews for the paper.
     */
    public List<Review> getReviews() {
        return reviews;
    }

    /**
     * Sets the list of reviews for the paper.
     * @param reviews The list of reviews for the paper.
     */
    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    /**
     * Gets the author of the paper.
     * @return The author of the paper.
     */
    public Author getAuthor() {
        return author;
    }

    /**
     * Sets the author of the paper.
     * @param author The author of the paper.
     */
    public void setAuthor(Author author) {
        this.author = author;
    }
}

/**
 * Represents a review of a paper by a reviewer.
 */
 class Review {
    private String feedback;
    private Grade grade;

    /**
     * Gets the feedback of the review.
     * @return The feedback of the review.
     */
public Review() {
    }
    public String getFeedback() {
        return feedback;
    }

    /**
     * Sets the feedback of the review.
     * @param feedback The feedback of the review.
     */
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    /**
     * Gets the grade of the review.
     * @return The grade of the review.
     */
    public Grade getGrade() {
        return grade;
    }

    /**
     * Sets the grade of the review.
     * @param grade The grade of the review.
     */
    public void setGrade(Grade grade) {
        this.grade = grade;
    }
}

/**
 * Represents a grade for a review.
 */
enum Grade {
    Accept,
    Reject
}

/**
 * Represents an author who can submit multiple papers.
 */
 class Author extends User {
    private List<Paper> papers;

    /**
     * Gets the list of papers submitted by the author.
     * @return The list of papers submitted by the author.
     */
public Author() {
    }
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Sets the list of papers submitted by the author.
     * @param papers The list of papers submitted by the author.
     */
    public void setPapers(List<Paper> papers) {
        this.papers = papers;
    }

    /**
     * Counts the total number of papers submitted by the author.
     * @return The total number of papers submitted by the author.
     */
    public int countPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of papers for the author.
     * @return The acceptance rate of papers for the author, rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int totalPapers = countPapers();
        int acceptedPapers = 0;

        for (Paper paper : papers) {
            for (Review review : paper.getReviews()) {
                if (review.getGrade() == Grade.Accept) {
                    acceptedPapers++;
                    break;
                }
            }
        }

        return Math.round((double) acceptedPapers / totalPapers * 100.0) / 100.0;
    }
}

/**
 * Represents a reviewer who can review multiple papers.
 */
 class Reviewer extends User {
    private List<Review> reviews;
    private List<Paper> assignedPapers;

    /**
     * Gets the list of reviews submitted by the reviewer.
     * @return The list of reviews submitted by the reviewer.
     */
public Reviewer() {
    }
    public List<Review> getReviews() {
        return reviews;
    }

    /**
     * Sets the list of reviews submitted by the reviewer.
     * @param reviews The list of reviews submitted by the reviewer.
     */
    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    /**
     * Gets the list of papers assigned to the reviewer for review.
     * @return The list of papers assigned to the reviewer for review.
     */
    public List<Paper> getAssignedPapers() {
        return assignedPapers;
    }

    /**
     * Sets the list of papers assigned to the reviewer for review.
     * @param assignedPapers The list of papers assigned to the reviewer for review.
     */
    public void setAssignedPapers(List<Paper> assignedPapers) {
        this.assignedPapers = assignedPapers;
    }

    /**
     * Calculates the number of unsubmitted reviews for the reviewer.
     * @return The number of unsubmitted reviews for the reviewer.
     */
    public int calculateUnsubmittedReviews() {
        int unsubmittedReviews = 0;

        for (Paper paper : assignedPapers) {
            for (Review review : paper.getReviews()) {
                if (review.getGrade() == null) {
                    unsubmittedReviews++;
                }
            }
        }

        return unsubmittedReviews;
    }

    /**
     * Checks if all reviews for a paper are either exclusively Accept or exclusively Reject.
     * @param paper The paper to check.
     * @return true if all reviews are either exclusively Accept or exclusively Reject, false otherwise.
     */
    public boolean areReviewsConsistent(Paper paper) {
        boolean hasAccept = false;
        boolean hasReject = false;

        for (Review review : paper.getReviews()) {
            if (review.getGrade() == Grade.Accept) {
                hasAccept = true;
            } else if (review.getGrade() == Grade.Reject) {
                hasReject = true;
            }

            if (hasAccept && hasReject) {
                return false;
            }
        }

        return true;
    }
}

/**
 * Represents the chair who can make the final decision on papers.
 */
 class Chair extends User {
    /**
     * Makes the final decision on the paper.
     * @param paper The paper to make the final decision on.
     * @return A message indicating the final decision.
     */
public Chair() {
    }
    public String makeFinalDecision(Paper paper) {
        // Implementation of final decision logic
        return "Final decision made for paper: " + paper.getTitle();
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:07:49
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
