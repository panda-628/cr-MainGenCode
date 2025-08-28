package com.example.task manager;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user who can be an author, reviewer, or co-chair.
 */
 class User {
    private String name;

    public User(String name) {
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Abstract base class for roles in the system.
 */
public abstract class UserRole {

}

/**
 * Represents an author who submits papers.
 */
 class Author extends User {
    private List<Paper> papers;

    public Author(String name) {
        super(name);
    }

    public void submitPaper(Paper paper) {
        papers.add(paper);
    }

    public List<Paper> getPapers() {
        return papers;
    }

    public int countSubmittedPapers() {
        return papers.size();
    }

    public double calculateAcceptanceRate() {
        int accepted = 0;
        int total = 0;
        for (Paper paper : getPapers()) {
            if (paper.getDecision() == Grade.ACCEPT) {
                accepted++;
            }
            total++;
        }
        if (total == 0) {
            return 0.0;
        }
        double rate = (double) accepted / total;
        return Math.round(rate * 100.0) / 100.0;
    }

    public List<Author> findAuthorsWithPositiveReviews() {
        List<Author> authors = new ArrayList<>();
        for (Author author : getAuthors()) {
            boolean allPositive = true;
            for (Paper paper : author.papers) {
                if (!paper.isAllReviewsPositive()) {
                    allPositive = false;
                    break;
                }
            }
            if (allPositive) {
                authors.add(author);
            }
        }
        return authors;
    }
}

/**
 * Represents a reviewer who assigns reviews to papers.
 */
 class Reviewer extends User {
    private List<ReviewAssignment> assignments;

    public Reviewer(String name) {
        super(name);
    }

    public void getAssignments() {
        return assignments;
    }

    public int calculateUnsubmittedReviews() {
        int count = 0;
        for (ReviewAssignment assignment : getAssignments()) {
            if (!assignment.isSubmitted()) {
                count++;
            }
        }
        return count;
    }

    public double calculateAcceptanceProportion() {
        double sum = 0.0;
        int count = 0;
        for (ReviewAssignment assignment : getAssignments()) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                sum += 1.0;
            } else if (assignment.getGrade() == Grade.REJECT) {
                sum += 0.0;
            }
            count++;
        }
        if (count == 0) {
            return 0.0;
        }
        double average = sum / count;
        return Math.round(average * 100.0) / 100.0;
    }
}

/**
 * Represents a paper in the review system.
 */
 class Paper extends User {
    private String title;
    private String type;
    private Grade decision;
    private List<ReviewAssignment> reviews;

    public Paper(String title, String type) {
        setName(title);
        setType(type);
        this.title = title;
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public void addReview(ReviewAssignment assignment) {
        reviews.add(assignment);
    }

    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    public boolean isAllReviewsPositive() {
        for (ReviewAssignment assignment : getReviews()) {
            if (assignment.getGrade() == Grade.UNDECIDED) {
                return false;
            }
        }
        return true;
    }

    public double calculateAcceptanceRate() {
        int accepted = 0;
        int total = 0;
        for (Paper paper : getPapers()) {
            if (paper.getDecision() == Grade.ACCEPT) {
                accepted++;
            }
            total++;
        }
        if (total == 0) {
            return 0.0;
        }
        double rate = (double) accepted / total;
        return Math.round(rate * 100.0) / 100.0;
    }
}

/**
 * Represents a co-chair responsible for final decisions.
 */
 class CoChair extends User {
    public void makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
    }
}

/**
 * Represents an enum for grades.
 */
enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}

/**
 * Represents an enum for paper types.
 */
enum PaperType {
    RESEARCH,
    EXPERIENCE
}