import java.util.ArrayList;
import java.util.List;

enum PaperType {
    RESEARCH;
    EXPERIENCE;
}

enum Grade {
    UNDECIDED;
    ACCEPT;
    REJECT;
}

class ReviewAssignment {
    private Grade grade;
    private String feedback;

    public Grade getGrade() { return grade; }
    public void setGrade(Grade grade) { this.grade = grade; }
    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }
}

class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments;
    private int submittedCount;

    public Reviewer() {
        assignments = new ArrayList<>();
        submittedCount = 0;
    }

    public void addReview(Paper paper, ReviewAssignment assignment) {
        assignments.add(assignment);
        submittedCount++;
    }

    public int calculateUnsubmittedReviews() {
        return assignments.size() - submittedCount;
    }

    public boolean isAllReviewsPositive() {
        for (ReviewAssignment assignment : assignments) {
            Grade grade = assignment.getGrade();
            if (grade == Grade.UNDECIDED) {
                return false;
            }
        }
        return true;
    }

    public double calculateAcceptanceProportion() {
        double sum = 0.0;
        int total = 0;
        for (ReviewAssignment assignment : assignments) {
            Grade grade = assignment.getGrade();
            if (grade == Grade.ACCEPT) {
                sum += 1.0;
            } else if (grade == Grade.REJECT) {
                sum += 0.0;
            } else { // UNDECIDED
                sum += 0.5;
            }
            total++;
        }
        return total == 0 ? 0.0 : sum / total;
    }
}

class Author extends UserRole {
    private List<Paper> papers;
    private int countSubmittedPapers;

    public Author() {
        papers = new ArrayList<>();
        countSubmittedPapers = 0;
    }

    public void submitPaper(Paper paper) {
        papers.add(paper);
        countSubmittedPapers++;
    }

    public List<Paper> getPapers() {
        return papers;
    }

    public int getCountSubmittedPapers() {
        return countSubmittedPapers;
    }

    public double calculateAcceptanceRate() {
        int accepted = 0;
        int rejected = 0;
        for (Paper paper : papers) {
            Grade decision = paper.getDecision();
            if (decision == Grade.ACCEPT) {
                accepted++;
            } else if (decision == Grade.REJECT) {
                rejected++;
            }
        }
        int total = accepted + rejected;
        return total == 0 ? 0.0 : (double) accepted / total;
    }

    public boolean isAllReviewsPositive() {
        for (Paper paper : papers) {
            Grade decision = paper.getDecision();
            if (decision == Grade.UNDECIDED) {
                return false;
            }
        }
        return true;
    }

    public double calculateAcceptanceProportion() {
        double sum = 0.0;
        int total = 0;
        for (Paper paper : papers) {
            Grade decision = paper.getDecision();
            if (decision == Grade.ACCEPT) {
                sum += 1.0;
            } else if (decision == Grade.REJECT) {
                sum += 0.0;
            } else { // UNDECIDED
                sum += 0.5;
            }
            total++;
        }
        return total == 0 ? 0.0 : sum / total;
    }
}

class Paper extends Reviewable {
    private List<ReviewAssignment> reviews;
    private String title;
    private String type;
    private PaperType paperType;
    private Grade decision;

    public Paper(String title, String type, PaperType paperType) {
        this.title = title;
        this.type = type;
        this.paperType = paperType;
    }

    public void addReview(ReviewAssignment assignment) {
        reviews.add(assignment);
    }

    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    public void setReviews(List<ReviewAssignment> reviews) {
        this.reviews = reviews;
    }

    public double calculateAcceptanceRate() {
        return calculateAcceptanceProportion();
    }

    public boolean isAllReviewsPositive() {
        return isAllReviewsPositive();
    }

    public double calculateAcceptanceProportion() {
        return calculateAcceptanceProportion();
    }
}

class CoChair extends UserRole {
    public CoChair() {
        // No fields needed as it's an interface
    }

    public boolean makeFinalDecision(Paper paper, Grade decision) {
        // Placeholder implementation
        return false;
    }
}