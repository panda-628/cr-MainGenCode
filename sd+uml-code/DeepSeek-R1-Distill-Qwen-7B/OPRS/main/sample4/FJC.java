package com.example.model;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.getValueType;

import org.junit.jupiter.apiann;
import org.mockito.Mockito;

import net beans.model.*;
import net beans.valueann.*;

import java.io.*;
import java.util.Date;
import java.util.TimeZone;

import com.example.modelAuthor;
import com.example.modelPaper;
import com.example.modelReviewAssignment;
import com.example.modelUser;

/**
 * Represents a user who can be an author, reviewer, or co-chair.
 */
class User {
    private String name;

    @ ann.name("name")
    @ ValueType(String.class)
    public String getName() {
        return name;
    }

    @ ann.nameSetter("name")
    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Abstract base class for all roles.
 */
abstract class UserRole {
}

/**
 * Represents an author who submits papers.
 */
class Author extends UserRole {
    private List<Paper> papers;

    @ ann.name("papers")
    @ ValueType(List.class)
    public List<Paper> getPapers() {
        return papers;
    }

    @ ann.nameSetter("papers")
    public void setPapers(List<Paper> papers) {
        this.papers = papers;
    }

    public void submitPaper(Paper paper) {
        papers.add(paper);
    }

    public int countSubmittedPapers() {
        return papers.size();
    }

    /**
     * Calculates the acceptance rate of papers for the author.
     * The rate is the percentage of papers that have been accepted or rejected.
     * Returns 0.0 if no papers have been submitted.
     * @return The acceptance rate as a double rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int accepted = 0;
        for (Paper paper : getPapers()) {
            Grade grade = paper.getDecision();
            if (grade != UNDECIDED) {
                accepted++;
            }
        }
        int total = countSubmittedPapers();
        if (total == 0) {
            return 0.0;
        }
        return (double) accepted / total;
    }

    /**
     * Finds all authors who have submitted only papers with all reviews accepted.
     * @return A list of authors who meet the criteria.
     */
    public List<Author> findAuthorsWithPositiveReviews() {
        List<Author> result = new ArrayList<>();
        for (Author author : getAuthors()) {
            boolean allAccepted = true;
            for (Paper paper : author.getPapers()) {
                for (ReviewAssignment assignment : paper.getReviews()) {
                    Grade grade = assignment.getGrade();
                    if (grade == UNDECIDED) {
                        allAccepted = false;
                        break;
                    }
                }
                if (!allAccepted) {
                    break;
                }
            }
            if (allAccepted) {
                result.add(author);
            }
        }
        return result;
    }
}

/**
 * Represents a reviewer who assigns reviews to papers.
 */
class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments;

    @ ann.name("assignments")
    @ ValueType(List.class)
    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    @ ann.nameSetter("assignments")
    public void setReviewAssignments(List<ReviewAssignment> assignments) {
        this.assignments = assignments;
    }

    public void getReviewAssignments() {
        return getReviewAssignments();
    }

    /**
     * Calculates the number of unsubmitted reviews for the reviewer.
     * @return The number of unsubmitted reviews.
     */
    public int calculateUnsubmittedReviews() {
        int count = 0;
        for (ReviewAssignment assignment : getReviewAssignments()) {
            if (assignment.getGrade() == null) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the average acceptance proportion of reviews for the reviewer.
     * The average is the sum of grades (1 for Accept, 0 for Reject) divided by the total number of reviews.
     * @return The average acceptance proportion as a double between 0.0 and 1.0.
     */
    public double calculateAcceptanceProportion() {
        double sum = 0.0;
        int count = 0;
        for (ReviewAssignment assignment : getReviewAssignments()) {
            Grade grade = assignment.getGrade();
            switch (grade) {
                case UNDECIDED:
                    sum += 0.5;
                    count++;
                    break;
                case ACCEPT:
                    sum += 1.0;
                    count++;
                    break;
                case REJECT:
                    sum += 0.0;
                    count++;
                    break;
                default:
                    break;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return Math.round(sum * 100) / 100.0;
    }
}

/**
 * Represents a paper that can be reviewed by multiple reviewers.
 */
class Paper extends UserRole {
    private List<ReviewAssignment> reviews;

    @ ann.name("reviews")
    @ ValueType(List.class)
    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    @ ann.nameSetter("reviews")
    public void setReviews(List<ReviewAssignment> reviews) {
        this.reviews = reviews;
    }

    public void addReview(ReviewAssignment assignment) {
        reviews.add(assignment);
    }

    /**
     * Calculates the acceptance rate of papers for the author.
     * The rate is the percentage of papers that have been accepted or rejected.
     * Returns 0.0 if no papers have been submitted.
     * @return The acceptance rate as a double rounded to two decimal places.
     */
    public double calculateAcceptanceRate() {
        int accepted = 0;
        for (Paper paper : getPapers()) {
            Grade grade = paper.getDecision();
            if (grade != UNDECIDED) {
                accepted++;
            }
        }
        int total = countSubmittedPapers();
        if (total == 0) {
            return 0.0;
        }
        return (double) accepted / total;
    }

    /**
     * Checks if all reviews for the paper are positive.
     * @return true if all reviews are either Accept or Reject; false otherwise.
     */
    public boolean isAllReviewsPositive() {
        for (ReviewAssignment assignment : getReviews()) {
            Grade grade = assignment.getGrade();
            if (grade == UNDECIDED) {
                return false;
            }
        }
        return true;
    }

    @ ValueType(String.class)
    @ ann.name("title")
    public String getTitle() {
        return title;
    }

    @ ValueType(String.class)
    @ ann.name("type")
    public String getType() {
        return type;
    }

    @ ValueType(Grade.class)
    @ ann.name("decision")
    public Grade getDecision() {
        return decision;
    }

    @ ann.nameSetter("decision")
    public void setDecision(Grade decision) {
        this.decision = decision;
    }
}

/**
 * Represents a review assignment from a reviewer to a paper.
 */
class ReviewAssignment {
    private String feedback;
    private Grade grade;

    @ ann.name("feedback")
    @ ValueType(String.class)
    public String getFeedback() {
        return feedback;
    }

    @ ann.nameSetter("feedback")
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    @ ann.name("grade")
    @ ValueType(Grade.class)
    public Grade getGrade() {
        return grade;
    }

    @ ann.nameSetter("grade")
    public void setGrade(Grade grade) {
        this.grade = grade;
    }
}

/**
 * Manages the chair's final decision for a paper.
 */
class CoChair {
    public void makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
    }

    @ ValueType(int.class)
    @ ann.name("result")
    public int getResult() {
        return getDecision().ordinal();
    }

    @ ValueType(Grade.class)
    @ ann.name("decision")
    public Grade getDecision() {
        return decision;
    }

    @ ann.nameSetter("decision")
    public void setDecision(Grade decision) {
        this.decision = decision;
    }
}