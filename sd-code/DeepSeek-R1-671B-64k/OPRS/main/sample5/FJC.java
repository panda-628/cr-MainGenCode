 class ConferenceSystem {

 enum Grade {
        ACCEPT, REJECT
    }

 enum Decision {
        ACCEPTED, REJECTED, PENDING
    }

    public static class User {
        private String name;
        private List<Paper> authoredPapers = new ArrayList<>();
        private List<Review> reviews = new ArrayList<>();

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
            return new ArrayList<>(authoredPapers);
        }

        public void addAuthoredPaper(Paper paper) {
            if (!authoredPapers.contains(paper)) {
                authoredPapers.add(paper);
                paper.setAuthor(this);
            }
        }

        public void removeAuthoredPaper(Paper paper) {
            if (authoredPapers.remove(paper)) {
                paper.setAuthor(null);
            }
        }

        public List<Review> getReviews() {
            return new ArrayList<>(reviews);
        }

        public void addReview(Review review) {
            if (!reviews.contains(review)) {
                reviews.add(review);
            }
        }

        public void removeReview(Review review) {
            reviews.remove(review);
        }

        /**
         * Calculate the number of unsubmitted reviews assigned to this reviewer.
         * @return The count of reviews that are not yet submitted. Returns 0 if all reviews are submitted.
         */
        public int countUnsubmittedReviews() {
            int count = 0;
            for (Review review : reviews) {
                if (!review.isSubmitted()) {
                    count++;
                }
            }
            return count;
        }

        /**
         * Count the total number of papers submitted by this author.
         * @return The total number of papers authored by this user.
         */
        public int countTotalPapersSubmitted() {
            return authoredPapers.size();
        }

        /**
         * Calculate the acceptance rate of papers for this author.
         * The acceptance rate is the ratio of accepted papers to the total submitted papers.
         * @return The acceptance rate rounded to two decimal places. Returns 0.0 if no papers are submitted.
         */
        public double calculateAcceptanceRate() {
            int total = authoredPapers.size();
            if (total == 0) {
                return 0.0;
            }
            int acceptedCount = 0;
            for (Paper paper : authoredPapers) {
                if (paper.getDecision() == Decision.ACCEPTED) {
                    acceptedCount++;
                }
            }
            double rate = (double) acceptedCount / total;
            return Math.round(rate * 100.0) / 100.0;
        }

        /**
         * Calculate the average score of this reviewer's historical grades.
         * Accept grades are counted as 1.0 and Reject as 0.0.
         * @return The average score between 0.0 and 1.0, rounded to two decimal places. Returns 0.0 if no reviews are submitted.
         */
        public double calculateAverageScore() {
            int count = 0;
            double sum = 0.0;
            for (Review review : reviews) {
                if (review.isSubmitted()) {
                    count++;
                    sum += (review.getGrade() == Grade.ACCEPT) ? 1.0 : 0.0;
                }
            }
            if (count == 0) {
                return 0.0;
            }
            double average = sum / count;
            return Math.round(average * 100.0) / 100.0;
        }
    }

    public static class Paper {
        private String title;
        private boolean isResearch;
        private User author;
        private List<Review> reviews = new ArrayList<>();
        private Decision decision = Decision.PENDING;

        public Paper(String title, boolean isResearch) {
            this.title = title;
            this.isResearch = isResearch;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public boolean isResearch() {
            return isResearch;
        }

        public void setResearch(boolean research) {
            isResearch = research;
        }

        public Decision getDecision() {
            return decision;
        }

        public void setDecision(Decision decision) {
            this.decision = decision;
        }

        public User getAuthor() {
            return author;
        }

        public void setAuthor(User author) {
            if (this.author == author) {
                return;
            }
            User oldAuthor = this.author;
            this.author = author;
            if (oldAuthor != null) {
                oldAuthor.removeAuthoredPaper(this);
            }
            if (author != null) {
                author.addAuthoredPaper(this);
            }
        }

        public List<Review> getReviews() {
            return new ArrayList<>(reviews);
        }

        public void addReview(Review review) {
            if (!reviews.contains(review)) {
                reviews.add(review);
            }
        }

        public void removeReview(Review review) {
            reviews.remove(review);
        }

        /**
         * Check if all submitted reviews for this paper are unanimous (all ACCEPT or all REJECT).
         * @return true if all submitted reviews have the same grade, false otherwise or if no reviews are submitted.
         */
        public boolean areAllReviewsUnanimous() {
            Set<Grade> grades = new HashSet<>();
            for (Review review : reviews) {
                if (review.isSubmitted()) {
                    grades.add(review.getGrade());
                }
            }
            return grades.size() == 1;
        }
    }

    public static class Review {
        private String feedback;
        private Grade grade;
        private User reviewer;
        private Paper paper;
        private boolean submitted;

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

        public User getReviewer() {
            return reviewer;
        }

        public void setReviewer(User reviewer) {
            if (this.reviewer == reviewer) {
                return;
            }
            User oldReviewer = this.reviewer;
            this.reviewer = reviewer;
            if (oldReviewer != null) {
                oldReviewer.removeReview(this);
            }
            if (reviewer != null) {
                reviewer.addReview(this);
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
            this.paper = paper;
            if (oldPaper != null) {
                oldPaper.removeReview(this);
            }
            if (paper != null) {
                paper.addReview(this);
            }
        }
    }
}!= null) {
                paper.addReview(this);
            }
        }
    }
}
/*=== COMPILE LOG ===
2025-06-30 20:32:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPRS_sample5\src\FJC.java:13: 错误: 找不到符号
        private List<Paper> authoredPapers = new ArrayList<>();
                ^
  符号:   类 List
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPRS_sample5\src\FJC.java:14: 错误: 找不到符号
        private List<Review> reviews = new ArrayList<>();
                ^
  符号:   类 List
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPRS_sample5\src\FJC.java:28: 错误: 找不到符号
        public List<Paper> getAuthoredPapers() {
               ^
  符号:   类 List
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPRS_sample5\src\FJC.java:45: 错误: 找不到符号
        public List<Review> getReviews() {
               ^
  符号:   类 List
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPRS_sample5\src\FJC.java:127: 错误: 找不到符号
        private List<Review> reviews = new ArrayList<>();
                ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPRS_sample5\src\FJC.java:177: 错误: 找不到符号
        public List<Review> getReviews() {
               ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPRS_sample5\src\FJC.java:13: 错误: 找不到符号
        private List<Paper> authoredPapers = new ArrayList<>();
                                                 ^
  符号:   类 ArrayList
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPRS_sample5\src\FJC.java:14: 错误: 找不到符号
        private List<Review> reviews = new ArrayList<>();
                                           ^
  符号:   类 ArrayList
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPRS_sample5\src\FJC.java:29: 错误: 找不到符号
            return new ArrayList<>(authoredPapers);
                       ^
  符号:   类 ArrayList
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPRS_sample5\src\FJC.java:46: 错误: 找不到符号
            return new ArrayList<>(reviews);
                       ^
  符号:   类 ArrayList
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPRS_sample5\src\FJC.java:127: 错误: 找不到符号
        private List<Review> reviews = new ArrayList<>();
                                           ^
  符号:   类 ArrayList
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPRS_sample5\src\FJC.java:178: 错误: 找不到符号
            return new ArrayList<>(reviews);
                       ^
  符号:   类 ArrayList
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPRS_sample5\src\FJC.java:196: 错误: 找不到符号
            Set<Grade> grades = new HashSet<>();
            ^
  符号:   类 Set
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPRS_sample5\src\FJC.java:196: 错误: 找不到符号
            Set<Grade> grades = new HashSet<>();
                                    ^
  符号:   类 HashSet
  位置: 类 Paper
14 个错误
=== END COMPILE LOG ===*/
