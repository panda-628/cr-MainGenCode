import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

 class DomainModel {
    
 enum PaperType {
        RESEARCH,
        EXPERIENCE
    }
    
 enum Grade {
        UNDECIDED,
        ACCEPT,
        REJECT
    }
    
    public static class User {
        private String name;
        private List<UserRole> roles = new ArrayList<>();
        
        public User(String name) {
            this.name = name;
        }
        
        public String getName() {
            return name;
        }
        
        public void setName(String name) {
            this.name = name;
        }
        
        public List<UserRole> getRoles() {
            return roles;
        }
        
        public void addRole(UserRole role) {
            if (!roles.contains(role)) {
                roles.add(role);
            }
        }
        
        public void removeRole(UserRole role) {
            roles.remove(role);
        }
    }
    
    public abstract static class UserRole {
        protected User user;
        
        public User getUser() {
            return user;
        }
        
        public void setUser(User user) {
            this.user = user;
        }
    }
    
    public static class Author extends UserRole {
        private List<Paper> papers = new ArrayList<>();
        
        public void submitPaper(Paper paper) {
            if (!papers.contains(paper)) {
                papers.add(paper);
                paper.setAuthor(this);
            }
        }
        
        public List<Paper> getPapers() {
            return papers;
        }
        
        /**
         * Counts the total number of papers submitted by this author.
         * @return Total number of submitted papers.
         */
        public int countSubmittedPapers() {
            return papers.size();
        }
        
        /**
         * Calculates the acceptance rate of papers for this author.
         * Acceptance rate = (number of accepted papers) / (total papers submitted)
         * @return Acceptance rate rounded to two decimal places, or 0.0 if no papers submitted.
         */
        public double calculateAcceptanceRate() {
            if (papers.isEmpty()) {
                return 0.0;
            }
            
            long acceptedCount = papers.stream()
                .filter(p -> p.getDecision() == Grade.ACCEPT)
                .count();
                
            double rate = (double) acceptedCount / papers.size();
            return Math.round(rate * 100.0) / 100.0;
        }
        
        public List<Author> findAuthorsWithPositiveReviews() {
            // Method body not implemented as per requirements
            return new ArrayList<>();
        }
    }
    
    public static class Reviewer extends UserRole {
        private List<ReviewAssignment> assignments = new ArrayList<>();
        
        public List<ReviewAssignment> getReviewAssignments() {
            return assignments;
        }
        
        public void addAssignment(ReviewAssignment assignment) {
            if (!assignments.contains(assignment)) {
                assignments.add(assignment);
                assignment.setReviewer(this);
            }
        }
        
        public void removeAssignment(ReviewAssignment assignment) {
            if (assignments.remove(assignment)) {
                assignment.setReviewer(null);
            }
        }
        
        /**
         * Calculates the number of unsubmitted reviews for this reviewer.
         * Unsubmitted reviews are those with Grade.UNDECIDED.
         * @return Count of unsubmitted reviews, or 0 if all reviews are submitted.
         */
        public int calculateUnsubmittedReviews() {
            return (int) assignments.stream()
                .filter(a -> a.getGrade() == Grade.UNDECIDED)
                .count();
        }
        
        /**
         * Calculates the reviewer's historical acceptance proportion.
         * Converts grades to numerical values (ACCEPT=1, REJECT=0, UNDECIDED excluded).
         * @return Average score between 0.0-1.0 rounded to two decimal places, or 0.0 if no reviews submitted.
         */
        public double calculateAcceptanceProportion() {
            int total = 0;
            int sum = 0;
            
            for (ReviewAssignment assignment : assignments) {
                if (assignment.getGrade() == Grade.ACCEPT) {
                    sum++;
                    total++;
                } else if (assignment.getGrade() == Grade.REJECT) {
                    total++;
                }
            }
            
            if (total == 0) {
                return 0.0;
            }
            
            double proportion = (double) sum / total;
            return Math.round(proportion * 100.0) / 100.0;
        }
    }
    
    public static class CoChair extends UserRole {
        /**
         * Makes a final decision for a paper.
         * @param paper Paper to decide on
         * @param decision Final decision (ACCEPT/REJECT)
         * @return Status code (always 0)
         */
        public int makeFinalDecision(Paper paper, Grade decision) {
            paper.setDecision(decision);
            return 0;
        }
    }
    
    public static class Paper {
        private String title;
        private PaperType type;
        private Grade decision = Grade.UNDECIDED;
        private List<ReviewAssignment> reviews = new ArrayList<>();
        private Author author;
        
        public Paper(String title, PaperType type) {
            this.title = title;
            this.type = type;
        }
        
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
        
        public List<ReviewAssignment> getReviews() {
            return reviews;
        }
        
        public void addReview(ReviewAssignment review) {
            if (!reviews.contains(review)) {
                reviews.add(review);
                review.setPaper(this);
            }
        }
        
        public void removeReview(ReviewAssignment review) {
            if (reviews.remove(review)) {
                review.setPaper(null);
            }
        }
        
        public Author getAuthor() {
            return author;
        }
        
        public void setAuthor(Author author) {
            this.author = author;
        }
        
        /**
         * Checks if all reviews for this paper have the same decision (all ACCEPT or all REJECT).
         * @return true if all submitted reviews have the same non-UNDECIDED grade, false otherwise.
         */
        public boolean isAllReviewsPositive() {
            if (reviews.isEmpty()) {
                return false;
            }
            
            Grade firstGrade = null;
            for (ReviewAssignment review : reviews) {
                Grade grade = review.getGrade();
                if (grade == Grade.UNDECIDED) {
                    return false;
                }
                if (firstGrade == null) {
                    firstGrade = grade;
                } else if (firstGrade != grade) {
                    return false;
                }
            }
            return true;
        }
    }
    
    public static class ReviewAssignment {
        private String feedback;
        private Grade grade = Grade.UNDECIDED;
        private Paper paper;
        private Reviewer reviewer;
        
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
        
        public Paper getPaper() {
            return paper;
        }
        
        public void setPaper(Paper paper) {
            if (this.paper != paper) {
                Paper oldPaper = this.paper;
                this.paper = paper;
                
                if (oldPaper != null) {
                    oldPaper.removeReview(this);
                }
                if (paper != null && !paper.getReviews().contains(this)) {
                    paper.addReview(this);
                }
            }
        }
        
        public Reviewer getReviewer() {
            return reviewer;
        }
        
        public void setReviewer(Reviewer reviewer) {
            if (this.reviewer != reviewer) {
                Reviewer oldReviewer = this.reviewer;
                this.reviewer = reviewer;
                
                if (oldReviewer != null) {
                    oldReviewer.removeAssignment(this);
                }
                if (reviewer != null && !reviewer.getReviewAssignments().contains(this)) {
                    reviewer.addAssignment(this);
                }
            }
        }
    }
}