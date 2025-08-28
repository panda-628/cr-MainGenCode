import java.util.ArrayList;
import java.util.List;

 class Author {
    private List<Paper> submittedPapers;
    private List<ReviewAssignment> reviewAssignments;
    private List<Paper> papers;
    
    public Author() {
        this.submittedPapers = new ArrayList<>();
        this.papers = new ArrayList<>();
    }
    
    public void submitPaper(Paper paper) {
        authorSubmitPapers(paper);
    }
    
    public List<Paper> getSubmittedPapers() {
        return submittedPapers;
    }
    
    public void setSubmittedPapers(List<Paper> papers) {
        this.submittedPapers = papers;
    }
    
    public List<ReviewAssignment> getReviewAssignments() {
        return reviewAssignments;
    }
    
    public void addReview(Paper paper, ReviewAssignment grade) {
        reviewAssignments.add(new ReviewAssignment(paper, grade));
    }
    
    public List<ReviewAssignment> getReviewAssignments() {
        return reviewAssignments;
    }
    
    public int countSubmittedPapers() {
        return submittedPapers.size();
    }
    
    public double calculateAcceptanceRate() {
        int accepted = 0;
        int total = countSubmittedPapers();
        if (total == 0) {
            return 0.0;
        }
        for (Paper paper : submittedPapers) {
            if (paper.getDecision() == Grade.ACCEPT) {
                accepted++;
            }
        }
        double rate = (double) accepted / total;
        return Math.round(rate * 100.0) / 100.0;
    }
    
    public boolean isAllReviewsPositive() {
        for (ReviewAssignment assignment : getReviewAssignments()) {
            Grade grade = assignment.getGrade();
            if (grade != Grade.ACCEPT && grade != Grade.REJECT) {
                return false;
            }
        }
        return true;
    }
    
    public double calculateAverageGrade() {
        double sum = 0.0;
        int count = getReviewAssignments().size();
        if (count == 0) {
            return 0.0;
        }
        for (ReviewAssignment assignment : getReviewAssignments()) {
            Grade grade = assignment.getGrade();
            switch (grade) {
                case UNDECIDED:
                    sum += 0.5;
                    break;
                case ACCEPT:
                    sum += 1.0;
                    break;
                case REJECT:
                    sum += 0.0;
                    break;
                default:
                    sum += 0.0;
            }
        }
        return Math.round(sum / count * 100.0) / 100.0;
    }
    
    public int calculateUnsubmittedReviews() {
        int count = 0;
        for (ReviewAssignment assignment : getReviewAssignments()) {
            boolean inAnyPaper = false;
            for (Paper paper : getPapers()) {
                if (paper.getReviews().contains(assignment)) {
                    inAnyPaper = true;
                    break;
                }
            }
            if (!inAnyPaper) {
                count++;
            }
        }
        return count;
    }
}

 interface Reviewer extends UserRole {
    public List<ReviewAssignment> getReviewAssignments() { ... }
    public void setReviewAssignments(List<ReviewAssignment> assignments) { ... }
}

 class Reviewer extends CoChair {
    private List<ReviewAssignment> assignments;
    
    public Reviewer() {
        this.assignments = new ArrayList<>();
    }
    
    public void getReviewAssignments() {
        return assignments;
    }
    
    public void setReviewAssignments(List<ReviewAssignment> assignments) {
        this.assignments = assignments;
    }
    
    public int calculateUnsubmittedReviews() {
        int count = 0;
        for (ReviewAssignment assignment : getReviewAssignments()) {
            boolean inAnyPaper = false;
            for (Paper paper : getPapers()) {
                if (paper.getReviews().contains(assignment)) {
                    inAnyPaper = true;
                    break;
                }
            }
            if (!inAnyPaper) {
                count++;
            }
        }
        return count;
    }
    
    public double calculateAverageGrade() {
        double sum = 0.0;
        int count = getReviewAssignments().size();
        if (count == 0) {
            return 0.0;
        }
        for (ReviewAssignment assignment : getReviewAssignments()) {
            Grade grade = assignment.getGrade();
            switch (grade) {
                case UNDECIDED:
                    sum += 0.5;
                    break;
                case ACCEPT:
                    sum += 1.0;
                    break;
                case REJECT:
                    sum += 0.0;
                    break;
                default:
                    sum += 0.0;
            }
        }
        return Math.round(sum / count * 100.0) / 100.0;
    }
    
    public boolean isAllReviewsPositive() {
        for (ReviewAssignment assignment : getReviewAssignments()) {
            Grade grade = assignment.getGrade();
            if (grade != Grade.ACCEPT && grade != Grade.REJECT) {
                return false;
            }
        }
        return true;
    }
}

 class CoChair extends UserRole {
    public CoChair() {}
    
    public void makeFinalDecision(Paper paper) { ... }
}