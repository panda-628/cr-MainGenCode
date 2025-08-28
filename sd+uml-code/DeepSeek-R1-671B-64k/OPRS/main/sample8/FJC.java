import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

enum PaperType {
    RESEARCH,
    EXPERIENCE
}

enum Grade {
    UNDECIDED,
    ACCEPT,
    REJECT
}

class User {
    private String name;
    private List<UserRole> roles = new ArrayList<>();
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public List<UserRole> getRoles() {
        return Collections.unmodifiableList(roles);
    }
    
    public void addRole(UserRole role) {
        if (role != null && !roles.contains(role)) {
            roles.add(role);
        }
    }
    
    public void removeRole(UserRole role) {
        roles.remove(role);
    }
}

abstract class UserRole {
    // Base class for all user roles
}

class Author extends UserRole {
    private List<Paper> papers = new ArrayList<>();
    
    public List<Paper> getPapers() {
        return Collections.unmodifiableList(papers);
    }
    
    /**
     * Submit a paper authored by this author.
     * @param paper The paper to submit
     */
    public void submitPaper(Paper paper) {
        if (paper != null && !papers.contains(paper)) {
            papers.add(paper);
        }
    }
    
    /**
     * Count the total number of papers submitted by this author.
     * @return The number of submitted papers
     */
    public int countSubmittedPapers() {
        return papers.size();
    }
    
    /**
     * Calculate the acceptance rate of papers for this author.
     * The rate is calculated as (accepted papers) / (total papers).
     * Rounds to two decimal places. Returns 0.0 if no papers submitted.
     * @return Acceptance rate between 0.00 and 1.00
     */
    public double calculateAcceptanceRate() {
        if (papers.isEmpty()) {
            return 0.0;
        }
        
        int acceptedCount = 0;
        for (Paper paper : papers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                acceptedCount++;
            }
        }
        
        double rate = (double) acceptedCount / papers.size();
        return Math.round(rate * 100.0) / 100.0;
    }
    
    // Placeholder method as shown in model
    public List<Author> findAuthorsWithPositiveReviews() {
        return Collections.emptyList();
    }
}

class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();
    
    public List<ReviewAssignment> getReviewAssignments() {
        return Collections.unmodifiableList(assignments);
    }
    
    /**
     * Add a review assignment to this reviewer.
     * Maintains bidirectional relationship with ReviewAssignment.
     * @param assignment The review assignment to add
     */
    public void addAssignment(ReviewAssignment assignment) {
        if (assignment != null && !assignments.contains(assignment)) {
            assignments.add(assignment);
            assignment.setReviewer(this);
        }
    }
    
    /**
     * Remove a review assignment from this reviewer.
     * Maintains bidirectional relationship with ReviewAssignment.
     * @param assignment The review assignment to remove
     */
    public void removeAssignment(ReviewAssignment assignment) {
        if (assignment != null && assignments.remove(assignment)) {
            if (assignment.getReviewer() == this) {
                assignment.setReviewer(null);
            }
        }
    }
    
    /**
     * Calculate the number of unsubmitted reviews for this reviewer.
     * A review is considered unsubmitted if its grade is UNDECIDED.
     * @return Number of unsubmitted reviews
     */
    public int calculateUnsubmittedReviews() {
        int count = 0;
        for (ReviewAssignment ra : assignments) {
            if (ra.getGrade() == Grade.UNDECIDED) {
                count++;
            }
        }
        return count;
    }
    
    /**
     * Calculate the reviewer's historical acceptance proportion.
     * Accept=1, Reject=0. Only considers submitted reviews (non-UNDECIDED).
     * Rounds to two decimal places. Returns 0.0 if no submitted reviews.
     * @return Average score between 0.00 and 1.00
     */
    public double calculateAcceptanceProportion() {
        int submittedCount = 0;
        double totalScore = 0.0;
        
        for (ReviewAssignment ra : assignments) {
            if (ra.getGrade() == Grade.ACCEPT) {
                totalScore += 1;
                submittedCount++;
            } else if (ra.getGrade() == Grade.REJECT) {
                submittedCount++;
            }
        }
        
        if (submittedCount == 0) {
            return 0.0;
        }
        
        double proportion = totalScore / submittedCount;
        return Math.round(proportion * 100.0) / 100.0;
    }
}

class CoChair extends UserRole {
    /**
     * Make a final decision for a paper.
     * @param paper The paper to decide on
     * @param decision The final decision (ACCEPT/REJECT)
     * @return 0 on success (placeholder)
     */
    public int makeFinalDecision(Paper paper, Grade decision) {
        if (paper != null && (decision == Grade.ACCEPT || decision == Grade.REJECT)) {
            paper.setDecision(decision);
        }
        return 0;
    }
}

class Paper {
    private String title;
    private PaperType type;
    private Grade decision = Grade.UNDECIDED;
    private List<ReviewAssignment> reviews = new ArrayList<>();
    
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
    
    public Grade getDecision() {
        return decision;
    }
    
    public void setDecision(Grade decision) {
        this.decision = decision;
    }
    
    public List<ReviewAssignment> getReviews() {
        return Collections.unmodifiableList(reviews);
    }
    
    /**
     * Add a review assignment to this paper.
     * Maintains bidirectional relationship with ReviewAssignment.
     * @param assignment The review assignment to add
     */
    public void addReviewAssignment(ReviewAssignment assignment) {
        if (assignment != null && !reviews.contains(assignment)) {
            reviews.add(assignment);
            assignment.setPaper(this);
        }
    }
    
    /**
     * Remove a review assignment from this paper.
     * Maintains bidirectional relationship with ReviewAssignment.
     * @param assignment The review assignment to remove
     */
    public void removeReviewAssignment(ReviewAssignment assignment) {
        if (assignment != null && reviews.remove(assignment)) {
            if (assignment.getPaper() == this) {
                assignment.setPaper(null);
            }
        }
    }
    
    /**
     * Check if all reviews for this paper are unanimous.
     * Returns true if all submitted reviews are either exclusively ACCEPT 
     * or exclusively REJECT (no mixed decisions). UNDECIDED reviews break unanimity.
     * @return true if reviews are unanimous, false otherwise
     */
    public boolean areReviewsUnanimous() {
        if (reviews.isEmpty()) {
            return false;
        }
        
        boolean foundAccept = false;
        boolean foundReject = false;
        
        for (ReviewAssignment ra : reviews) {
            Grade grade = ra.getGrade();
            if (grade == Grade.UNDECIDED) {
                return false; // Undecided review breaks unanimity
            } else if (grade == Grade.ACCEPT) {
                foundAccept = true;
            } else if (grade == Grade.REJECT) {
                foundReject = true;
            }
            
            if (foundAccept && foundReject) {
                return false; // Mixed decisions
            }
        }
        
        return true;
    }
    
    // Model-mandated method (implementation matches model but not requirements)
    public boolean isAllReviewsPositive() {
        for (ReviewAssignment ra : reviews) {
            if (ra.getGrade() != Grade.ACCEPT) {
                return false;
            }
        }
        return !reviews.isEmpty();
    }
    
    // Placeholder method as shown in model
    public double calculateAcceptanceRate() {
        return 0.0;
    }
}

class ReviewAssignment {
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
    
    void setPaper(Paper paper) {
        this.paper = paper;
    }
    
    public Reviewer getReviewer() {
        return reviewer;
    }
    
    void setReviewer(Reviewer reviewer) {
        this.reviewer = reviewer;
    }
}