import java.util.*;
import java.text.DecimalFormat;

/**
 * Represents a user with a name and a list of papers submitted by the user.
 */
 class User {
    private String name;
    private List<Paper> papers;

    /**
     * Constructs a User with a given name.
     * @param name The user's name.
     */
public User() {
        this.papers = new ArrayList<>();
    }
    public User(String name) {
        this.name = name;
        this.papers = new ArrayList<>();
    }

    /**
     * Returns the user's name.
     * @return The user's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the list of papers submitted by the user.
     * @return The list of papers.
     */
    public List<Paper> getPapers() {
        return papers;
    }

    /**
     * Submits a paper to the user.
     * @param paper The paper to be submitted.
     */
    public void submitPaper(Paper paper) {
        papers.add(paper);
    }
}

/**
 * Represents a paper with a title, type, and a list of reviews.
 */
 class Paper {
    private String title;
    private String type;
    private List<Review> reviews;

    /**
     * Constructs a Paper with a given title and type.
     * @param title The paper's title.
     * @param type The paper's type (Research or Experience Report).
     */
public Paper() {
        this.reviews = new ArrayList<>();
    }
    public Paper(String title, String type) {
        this.title = title;
        this.type = type;
        this.reviews = new ArrayList<>();
    }

    /**
     * Returns the paper's title.
     * @return The paper's title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the paper's type.
     * @return The paper's type.
     */
    public String getType() {
        return type;
    }

    /**
     * Returns the list of reviews for the paper.
     * @return The list of reviews.
     */
    public List<Review> getReviews() {
        return reviews;
    }

    /**
     * Adds a review to the paper.
     * @param review The review to be added.
     */
    public void addReview(Review review) {
        reviews.add(review);
    }
}

/**
 * Represents a review with feedback and a grade.
 */
 class Review {
    private String feedback;
    private String grade;

    /**
     * Constructs a Review with a given feedback and grade.
     * @param feedback The review's feedback.
     * @param grade The review's grade (Accept or Reject).
     */
public Review() {
    }
    public Review(String feedback, String grade) {
        this.feedback = feedback;
        this.grade = grade;
    }

    /**
     * Returns the review's feedback.
     * @return The review's feedback.
     */
    public String getFeedback() {
        return feedback;
    }

    /**
     * Returns the review's grade.
     * @return The review's grade.
     */
    public String getGrade() {
        return grade;
    }
}

/**
 * Represents the program chair with methods to make final decisions on papers based on reviews.
 */
 class Chair {
    /**
     * Makes a final decision on a paper based on reviews.
     * @param paper The paper to make a decision on.
     * @return A message indicating the decision.
     */
public Chair() {
    }
    public String makeFinalDecision(Paper paper) {
        if (paper.getReviews().size() < 3) {
            return "Not enough reviews yet.";
        }

        boolean allAccept = true;
        boolean allReject = true;

        for (Review review : paper.getReviews()) {
            if (!review.getGrade().equals("Accept")) {
                allAccept = false;
            }
            if (!review.getGrade().equals("Reject")) {
                allReject = false;
            }
        }

        if (allAccept) {
            return "Decision: Accept";
        } else if (allReject) {
            return "Decision: Reject";
        } else {
            return "Decision: Pending";
        }
    }
}

/**
 * Represents a reviewer with a name and a list of reviews.
 */
 class Reviewer {
    private String name;
    private List<Review> reviews;

    /**
     * Constructs a Reviewer with a given name.
     * @param name The reviewer's name.
     */
public Reviewer() {
        this.reviews = new ArrayList<>();
    }
    public Reviewer(String name) {
        this.name = name;
        this.reviews = new ArrayList<>();
    }

    /**
     * Returns the reviewer's name.
     * @return The reviewer's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the list of reviews made by the reviewer.
     * @return The list of reviews.
     */
    public List<Review> getReviews() {
        return reviews;
    }

    /**
     * Adds a review to the reviewer.
     * @param review The review to be added.
     */
    public void addReview(Review review) {
        reviews.add(review);
    }
}

/**
 * Provides utility methods for the review system.
 */
 class ReviewSystemUtil {
    /**
     * Counts the number of unsubmitted reviews for a given reviewer.
     * @param reviewer The reviewer to count unsubmitted reviews for.
     * @return The number of unsubmitted reviews.
     */
public ReviewSystemUtil() {
    }
    public static int countUnsubmittedReviews(Reviewer reviewer) {
        return 0; // Logic to count unsubmitted reviews
    }

    /**
     * Checks if all reviews for a paper are either exclusively Accept or exclusively Reject.
     * @param paper The paper to check reviews for.
     * @return True if all reviews are either Accept or Reject, false otherwise.
     */
    public static boolean checkReviewsForFinalDecision(Paper paper) {
        boolean allAccept = true;
        boolean allReject = true;

        for (Review review : paper.getReviews()) {
            if (!review.getGrade().equals("Accept")) {
                allAccept = false;
            }
            if (!review.getGrade().equals("Reject")) {
                allReject = false;
            }
        }

        return allAccept || allReject;
    }

    /**
     * Counts the total number of papers submitted by an author.
     * @param user The user (author) to count papers for.
     * @return The total number of papers submitted.
     */
    public static int countPapersSubmittedByAuthor(User user) {
        return user.getPapers().size();
    }

    /**
     * Calculates the acceptance rate of papers for an author.
     * @param user The user (author) to calculate the acceptance rate for.
     * @return The acceptance rate rounded to two decimal places.
     */
    public static double calculateAcceptanceRate(User user) {
        int totalPapers = user.getPapers().size();
        int acceptedPapers = 0;

        for (Paper paper : user.getPapers()) {
            if (ReviewSystemUtil.checkReviewsForFinalDecision(paper)) {
                if (paper.getReviews().get(0).getGrade().equals("Accept")) {
                    acceptedPapers++;
                }
            }
        }

        if (totalPapers == 0) {
            return 0.0;
        }

        DecimalFormat df = new DecimalFormat("#.00");
        return Double.parseDouble(df.format((double) acceptedPapers / totalPapers));
    }

    /**
     * Converts a reviewer's historical grades into a numerical average score between 0.0 and 1.0.
     * @param reviewer The reviewer to calculate the average grade for.
     * @return The average grade rounded to two decimal places.
     */
    public static double calculateAverageGrade(Reviewer reviewer) {
        int totalGrades = 0;

        for (Review review : reviewer.getReviews()) {
            if (review.getGrade().equals("Accept")) {
                totalGrades += 1;
            } else if (review.getGrade().equals("Reject")) {
                totalGrades += 0;
            }
        }

        int totalReviews = reviewer.getReviews().size();
        if (totalReviews == 0) {
            return 0.0;
        }

        double averageGrade = (double) totalGrades / totalReviews;
        DecimalFormat df = new DecimalFormat("#.00");
        return Double.parseDouble(df.format(averageGrade));
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:02:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
