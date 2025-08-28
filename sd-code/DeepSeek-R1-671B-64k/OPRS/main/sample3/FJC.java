import java.util.ArrayList;
import java.util.List;

 class ConferenceSystem {

 enum PaperType {
        RESEARCH, EXPERIENCE_REPORT
    }

 enum Grade {
        ACCEPT, REJECT
    }

 enum Decision {
        ACCEPTED, REJECTED
    }

    public static class Review {
        private String feedback;
        private Grade grade;

public ConferenceSystem() {
        }
        public Review(String feedback, Grade grade) {
            this.feedback = feedback;
            this.grade = grade;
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
    }

    public static class ReviewAssignment {
        private final User reviewer;
        private final Paper paper;
        private Review review;

        public ReviewAssignment(User reviewer, Paper paper) {
            this.reviewer = reviewer;
            this.paper = paper;
            if (!reviewer.getReviewAssignments().contains(this)) {
                reviewer.getReviewAssignments().add(this);
            }
            if (!paper.getReviewAssignments().contains(this)) {
                paper.getReviewAssignments().add(this);
            }
        }

        public User getReviewer() {
            return reviewer;
        }

        public Paper getPaper() {
            return paper;
        }

        public Review getReview() {
            return review;
        }

        public void setReview(Review review) {
            this.review = review;
        }
    }

    public static class User {
        private String name;
        private List<Paper> authoredPapers = new ArrayList<>();
        private List<ReviewAssignment> reviewAssignments = new ArrayList<>();

        public User(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public List<Paper> getAuthoredPapers() {
            return authoredPapers;
        }

        public void setAuthoredPapers(List<Paper> authoredPapers) {
            this.authoredPapers = authoredPapers;
        }

        public List<ReviewAssignment> getReviewAssignments() {
            return reviewAssignments;
        }

        public void setReviewAssignments(List<ReviewAssignment> reviewAssignments) {
            this.reviewAssignments = reviewAssignments;
        }

        public void addAuthoredPaper(Paper paper) {
            if (!authoredPapers.contains(paper)) {
                authoredPapers.add(paper);
                if (!paper.getAuthors().contains(this)) {
                    paper.addAuthor(this);
                }
            }
        }

        public void removeAuthoredPaper(Paper paper) {
            authoredPapers.remove(paper);
            if (paper.getAuthors().contains(this)) {
                paper.removeAuthor(this);
            }
        }

        /**
         * Counts the number of unsubmitted reviews for this reviewer.
         * Unsubmitted reviews are assignments that have no associated Review object.
         *
         * @return The number of unsubmitted reviews. Returns 0 if all reviews are submitted.
         */
        public int countUnsubmittedReviews() {
            int count = 0;
            for (ReviewAssignment assignment : reviewAssignments) {
                if (assignment.getReview() == null) {
                    count++;
                }
            }
            return count;
        }

        /**
         * Counts the total number of papers submitted by this author.
         *
         * @return The total number of papers authored by this user.
         */
        public int countAuthoredPapers() {
            return authoredPapers.size();
        }

        /**
         * Calculates the acceptance rate of papers for this author.
         * Only considers papers with a final decision (ACCEPTED or REJECTED).
         * Papers without a decision are excluded from the calculation.
         *
         * @return Acceptance rate as a double between 0.00 and 1.00, rounded to two decimal places.
         *         Returns 0.0 if there are no papers with decisions.
         */
        public double calculateAcceptanceRate() {
            int totalDecided = 0;
            int accepted = 0;
            for (Paper paper : authoredPapers) {
                if (paper.getDecision() == Decision.ACCEPTED) {
                    accepted++;
                    totalDecided++;
                } else if (paper.getDecision() == Decision.REJECTED) {
                    totalDecided++;
                }
            }
            if (totalDecided == 0) {
                return 0.0;
            }
            double rate = (double) accepted / totalDecided;
            return Math.round(rate * 100.0) / 100.0;
        }

        /**
         * Calculates the average score of submitted reviews by this reviewer.
         * Accept = 1.0, Reject = 0.0. Only submitted reviews are considered.
         *
         * @return Average score between 0.00 and 1.00, rounded to two decimal places.
         *         Returns 0.0 if the reviewer has no submitted reviews.
         */
        public double calculateReviewerAverage() {
            double total = 0.0;
            int count = 0;
            for (ReviewAssignment assignment : reviewAssignments) {
                if (assignment.getReview() != null) {
                    count++;
                    total += (assignment.getReview().getGrade() == Grade.ACCEPT) ? 1.0 : 0.0;
                }
            }
            if (count == 0) {
                return 0.0;
            }
            double avg = total / count;
            return Math.round(avg * 100.0) / 100.0;
        }
    }

    public static class Paper {
        private String title;
        private PaperType type;
        private List<User> authors = new ArrayList<>();
        private List<ReviewAssignment> reviewAssignments = new ArrayList<>();
        private Decision decision;

        public Paper(String title, PaperType type) {
            this.title = title;
            this.type = type;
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

        public List<User> getAuthors() {
            return authors;
        }

        public void setAuthors(List<User> authors) {
            this.authors = authors;
        }

        public List<ReviewAssignment> getReviewAssignments() {
            return reviewAssignments;
        }

        public void setReviewAssignments(List<ReviewAssignment> reviewAssignments) {
            this.reviewAssignments = reviewAssignments;
        }

        public Decision getDecision() {
            return decision;
        }

        public void setDecision(Decision decision) {
            this.decision = decision;
        }

        public void addAuthor(User author) {
            if (!authors.contains(author)) {
                authors.add(author);
                if (!author.getAuthoredPapers().contains(this)) {
                    author.addAuthoredPaper(this);
                }
            }
        }

        public void removeAuthor(User author) {
            authors.remove(author);
            if (author.getAuthoredPapers().contains(this)) {
                author.removeAuthoredPaper(this);
            }
        }

        public void addReviewAssignment(ReviewAssignment assignment) {
            if (!reviewAssignments.contains(assignment)) {
                reviewAssignments.add(assignment);
            }
        }

        /**
         * Checks if all submitted reviews for this paper are unanimous.
         * A paper has unanimous reviews if all submitted reviews are either all ACCEPT or all REJECT.
         * Papers with no submitted reviews are considered non-unanimous.
         *
         * @return true if all submitted reviews have the same grade, false otherwise.
         */
        public boolean areReviewsUnanimous() {
            Grade firstGrade = null;
            for (ReviewAssignment assignment : reviewAssignments) {
                Review review = assignment.getReview();
                if (review != null) {
                    if (firstGrade == null) {
                        firstGrade = review.getGrade();
                    } else if (review.getGrade() != firstGrade) {
                        return false;
                    }
                }
            }
            return firstGrade != null;
        }
    }
}n false;
                    }
                }
            }
            return firstGrade != null;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-30 20:44:46
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
