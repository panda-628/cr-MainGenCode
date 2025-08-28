package {{package));

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user who can be an author, reviewer, or co-chair.
 */
public abstract class UserRole {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Base class for all roles.
 */
 class User extends UserRole {}

/**
 * Represents an author who can submit papers.
 */
 class Author extends UserRole {
    private List<Paper> papers;

    public List<Paper> getPapers() {
        return papers;
    }

    public void submitPaper(Paper paper) {
        papers.add(paper);
    }

    public void countSubmittedPapers() {
        int count = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() != null && paper.getDecision() != Grade.UNDECIDED) {
                count++;
            }
        }
        return count;
    }

    public double calculateAcceptanceRate() {
        int accepted = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                accepted++;
            }
        }
        int total = countSubmittedPapers();
        if (total == 0) {
            return 0.0;
        }
        return Math.round((double) accepted / total * 100.0) / 100.0;
    }

    public List<Author> findAuthorsWithPositiveReviews() {
        List<Author> authors = new ArrayList<>();
        for (Paper paper : getPapers()) {
            for (ReviewAssignment assignment : paper.getReviews()) {
                if (assignment.getGrade() == Grade.ACCEPT) {
                    authors.add(paper.getAuthor());
                }
            }
        }
        return authors;
    }

    /**
     * @param author the author to find
     * @return the number of papers submitted by the author
     */
    public int countSubmittedPapers() {
        return countSubmittedPapers();
    }
}

/**
 * Represents a reviewer who can assign reviews to papers.
 */
 class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments;

    public List<ReviewAssignment> getAssignments() {
        return assignments;
    }

    public void calculateUnsubmittedReviews() {
        int count = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == null) {
                count++;
            }
        }
        return count;
    }

    public double calculateAcceptanceProportion() {
        int total = assignments.size();
        if (total == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                sum += 1.0;
            } else if (assignment.getGrade() == Grade.REJECT) {
                sum += 0.0;
            }
        }
        return Math.round(sum * 100.0) / 100.0;
    }

    public Reviewer() {
        assignments = new ArrayList<>();
    }
}

/**
 * Represents a paper that can be reviewed by multiple reviewers.
 */
 class Paper {
    private String title;
    private PaperType type;
    private Grade decision;
    private List<ReviewAssignment> reviews;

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

    public void addReview(ReviewAssignment assignment) {
        reviews.add(assignment);
    }

    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    public void calculateAcceptanceRate() {
        int accepted = 0;
        int total = 0;
        for (ReviewAssignment assignment : getReviews()) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                accepted++;
            }
            total++;
        }
        if (total == 0) {
            return 0.0;
        }
        return Math.round((double) accepted / total * 100.0) / 100.0;
    }

    public boolean isAllReviewsPositive() {
        for (ReviewAssignment assignment : getReviews()) {
            if (assignment.getFeedback() == null) {
                return false;
            }
        }
        return true;
    }

    public void setFeedback(String feedback) {
        for (ReviewAssignment assignment : getReviews()) {
            assignment.setFeedback(feedback);
        }
    }

    public void setGrade(Grade grade) {
        for (ReviewAssignment assignment : getReviews()) {
            assignment.setGrade(grade);
        }
    }
}

/**
 * Represents a review assignment from a reviewer to a paper.
 */
 class ReviewAssignment {
    private String feedback;
    private Grade grade;

    public ReviewAssignment(String feedback, Grade grade) {
        this.feedback = feedback;
        this.grade = grade;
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
}

/**
 * Manages the state of a paper during the review process.
 */
 class Paper {
    // (This class is already defined above)
}

/**
 * Manages the state of a co-chair.
 */
 class CoChair extends UserRole {
    private List<Paper> papers;

    public List<Paper> getPapers() {
        return papers;
    }

    public void makeFinalDecision(Paper paper, Grade decision) {
        for (Paper paper : getPapers()) {
            if (paper.getDecision() == null) {
                paper.setDecision(decision);
            }
        }
    }
}

/**
 * Manages the state of a paper during the review process.
 */
 class Paper {
    // (This class is already defined above)
}

/**
 * Manages the state of a paper during the review process.
 */
 class Reviewer {
    // (This class is already defined above)
}

/**
 * Manages the state of a paper during the review process.
 */
 class Author {
    // (This class is already defined above)
}