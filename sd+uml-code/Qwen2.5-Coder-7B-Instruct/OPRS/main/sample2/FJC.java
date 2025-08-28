import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

enum PaperType {
    RESEARCH, EXPERIENCE
}

enum Grade {
    UNDECIDED, ACCEPT, REJECT
}

class User {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

abstract class UserRole {
}

class Author extends UserRole {
    private List<Paper> papers = new ArrayList<>();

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
        return papers.stream()
                .mapToDouble(paper -> paper.getDecision() == Grade.ACCEPT ? 1.0 : 0.0)
                .average()
                .orElse(0.0);
    }

    public List<Author> findAuthorsWithPositiveReviews() {
        return papers.stream()
                .flatMap(paper -> paper.getReviews().stream())
                .filter(review -> review.getGrade() == Grade.ACCEPT)
                .map(review -> review.getPaper().getAuthor())
                .distinct()
                .collect(Collectors.toList());
    }
}

class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments = new ArrayList<>();

    public List<ReviewAssignment> getReviewAssignments() {
        return assignments;
    }

    public int calculateUnsubmittedReviews() {
        return (int) assignments.stream()
                .filter(assignment -> assignment.getGrade() == Grade.UNDECIDED)
                .count();
    }

    public double calculateAcceptanceProportion() {
        long totalAssignments = assignments.size();
        long acceptedAssignments = assignments.stream()
                .filter(assignment -> assignment.getGrade() == Grade.ACCEPT)
                .count();
        return totalAssignments > 0 ? (double) acceptedAssignments / totalAssignments : 0.0;
    }
}

class Paper {
    private String title;
    private PaperType type;
    private Grade decision = Grade.UNDECIDED;
    private List<ReviewAssignment> reviews = new ArrayList<>();

    public void addReview(ReviewAssignment review) {
        reviews.add(review);
    }

    public List<ReviewAssignment> getReviews() {
        return reviews;
    }

    public boolean isAllReviewsPositive() {
        return reviews.stream()
                .allMatch(review -> review.getGrade() == Grade.ACCEPT);
    }

    public double calculateAcceptanceRate() {
        return reviews.stream()
                .mapToDouble(review -> review.getGrade() == Grade.ACCEPT ? 1.0 : 0.0)
                .average()
                .orElse(0.0);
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
}

class ReviewAssignment {
    private String feedback;
    private Grade grade = Grade.UNDECIDED;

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
        // Assuming a way to get the associated paper
        return new Paper();
    }
}