import java.util.*;
import java.util.stream.Collectors;

 class ConferenceSystem {

 enum Grade {
        ACCEPT, REJECT
    }

 enum PaperType {
        RESEARCH, EXPERIENCE_REPORT
    }

 enum Decision {
        ACCEPT, REJECT, PENDING
    }

    public static class User {
        private String name;
        private List<Paper> authoredPapers = new ArrayList<>();
        private List<Review> assignedReviews = new ArrayList<>();

public ConferenceSystem() {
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

        public List<Paper> getAuthoredPapers() {
            return Collections.unmodifiableList(authoredPapers);
        }

        public List<Review> getAssignedReviews() {
            return Collections.unmodifiableList(assignedReviews);
        }

        void internalAddAuthoredPaper(Paper paper) {
            if (!authoredPapers.contains(paper)) {
                authoredPapers.add(paper);
            }
        }

        void internalRemoveAuthoredPaper(Paper paper) {
            authoredPapers.remove(paper);
        }

        void internalAddAssignedReview(Review review) {
            if (!assignedReviews.contains(review)) {
                assignedReviews.add(review);
            }
        }

        void internalRemoveAssignedReview(Review review) {
            assignedReviews.remove(review);
        }

        /**
         * Calculate the number of unsubmitted reviews for this reviewer.
         * @return The count of reviews assigned but not yet submitted.
         */
        public int calculateUnsubmittedReviews() {
            return (int) assignedReviews.stream()
                .filter(review -> !review.isSubmitted())
                .count();
        }

        /**
         * Count the total number of papers submitted by this author.
         * @return The number of authored papers.
         */
        public int countAuthoredPapers() {
            return authoredPapers.size();
        }

        /**
         * Calculate the acceptance rate of papers for this author.
         * Acceptance rate is computed as (accepted papers / total papers) rounded to two decimal places.
         * @return Acceptance rate between 0.00 and 1.00.
         */
        public double calculateAcceptanceRate() {
            if (authoredPapers.isEmpty()) {
                return 0.00;
            }
            long acceptedCount = authoredPapers.stream()
                .filter(paper -> paper.getDecision() == Decision.ACCEPT)
                .count();
            double rate = (double) acceptedCount / authoredPapers.size();
            return Math.round(rate * 100.0) / 100.0;
        }

        /**
         * Calculate the average score of historical grades for this reviewer.
         * Each ACCEPT is 1.0 and REJECT is 0.0. Only submitted reviews are considered.
         * @return Average score rounded to two decimal places (0.00 to 1.00).
         */
        public double calculateAverageScore() {
            List<Review> submittedReviews = assignedReviews.stream()
                .filter(Review::isSubmitted)
                .collect(Collectors.toList());
            if (submittedReviews.isEmpty()) {
                return 0.00;
            }
            double total = submittedReviews.stream()
                .mapToDouble(review -> review.getGrade() == Grade.ACCEPT ? 1.0 : 0.0)
                .sum();
            double average = total / submittedReviews.size();
            return Math.round(average * 100.0) / 100.0;
        }
    }

    public static class Paper {
        private String title;
        private PaperType type;
        private List<User> authors = new ArrayList<>();
        private List<Review> reviews = new ArrayList<>();
        private Decision decision = Decision.PENDING;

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

        public Decision getDecision() {
            return decision;
        }

        public void setDecision(Decision decision) {
            this.decision = decision;
        }

        public List<User> getAuthors() {
            return Collections.unmodifiableList(authors);
        }

        public List<Review> getReviews() {
            return Collections.unmodifiableList(reviews);
        }

        void internalAddAuthor(User author) {
            if (!authors.contains(author)) {
                authors.add(author);
            }
        }

        void internalRemoveAuthor(User author) {
            authors.remove(author);
        }

        void internalAddReview(Review review) {
            if (!reviews.contains(review)) {
                reviews.add(review);
            }
        }

        void internalRemoveReview(Review review) {
            reviews.remove(review);
        }

        /**
         * Check if all submitted reviews for this paper are unanimous (all ACCEPT or all REJECT).
         * @return true if all submitted reviews have the same grade, false otherwise.
         */
        public boolean areAllReviewsSame() {
            List<Review> submittedReviews = reviews.stream()
                .filter(Review::isSubmitted)
                .collect(Collectors.toList());
            if (submittedReviews.isEmpty()) {
                return false;
            }
            Grade firstGrade = submittedReviews.get(0).getGrade();
            return submittedReviews.stream()
                .allMatch(review -> review.getGrade() == firstGrade);
        }
    }

    public static class Review {
        private User reviewer;
        private Paper paper;
        private String feedback;
        private Grade grade;
        private boolean submitted;

        public Review(User reviewer, Paper paper) {
            setReviewer(reviewer);
            setPaper(paper);
        }

        public User getReviewer() {
            return reviewer;
        }

        public void setReviewer(User reviewer) {
            if (this.reviewer == reviewer) {
                return;
            }
            User oldReviewer = this.reviewer;
            this.reviewer = null;
            if (oldReviewer != null) {
                oldReviewer.internalRemoveAssignedReview(this);
            }
            this.reviewer = reviewer;
            if (reviewer != null) {
                reviewer.internalAddAssignedReview(this);
            }
        }

        public Paper getPaper() {
            return paper;
        }

        public void setPaper(Paper paper) {
            if (this.paper == paper) {
                return;
            }
            Paper oldPaper = this.paper;
            this.paper = null;
            if (oldPaper != null) {
                oldPaper.internalRemoveReview(this);
            }
            this.paper = paper;
            if (paper != null) {
                paper.internalAddReview(this);
            }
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

        public boolean isSubmitted() {
            return submitted;
        }

        public void setSubmitted(boolean submitted) {
            this.submitted = submitted;
        }
    }
}ed(boolean submitted) {
            this.submitted = submitted;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-30 20:46:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
