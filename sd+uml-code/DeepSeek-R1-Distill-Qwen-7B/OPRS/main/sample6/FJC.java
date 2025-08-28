import java.util.ArrayList;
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
    
    public void setName(String name) { this.name = name; }
    public String getName() { return name; }
}

abstract class UserRole {
}

class Author extends UserRole {
    private List<Paper> papers;
    
    public void addPaper(Paper paper) { papers.add(paper); }
    public List<Paper> getPapers() { return papers; }
    public void setName(String name) { this.name = name; }
    public String getName() { return name; }
    
    public int countSubmittedPapers() {
        int count = 0;
        for (Paper paper : getPapers()) {
            if (paper.getDecision() != Grade.UNDECIDED) {
                count++;
            }
        }
        return count;
    }
    
    public List<Paper> findAuthorsWithPositiveReviews() {
        List<Author> result = new ArrayList<>();
        for (Author author : getAuthors()) {
            boolean allPositive = true;
            for (Paper paper : author.getPapers()) {
                if (paper.getDecision() != Grade.UNDECIDED) {
                    allPositive = true;
                } else {
                    allPositive = false;
                    break;
                }
            }
            if (allPositive) {
                result.add(author);
            }
        }
        return result;
    }
    
    public String getTitle() { return ""; }
    public String getType() { return ""; }
    public void setType(String type) { this.type = type; }
    public Paper[] getReviews() { return getReviews(); }
    
    public void setReviews(List<ReviewAssignment> reviews) { this.reviews = reviews; }
}

class Reviewer extends UserRole {
    private List<ReviewAssignment> assignments;
    
    public void setAssignments(List<ReviewAssignment> assignments) { this.assignments = assignments; }
    public List<ReviewAssignment> getAssignments() { return assignments; }
    
    public int calculateUnsubmittedReviews() {
        int count = 0;
        for (ReviewAssignment assignment : getAssignments()) {
            if (assignment == null) {
                count++;
            }
        }
        return count;
    }
    
    public double calculateAcceptanceProportion() {
        double sum = 0.0;
        int count = 0;
        for (ReviewAssignment assignment : getAssignments()) {
            Grade grade = assignment.getGrade();
            if (grade != null) {
                sum += grade == Grade.ACCEPT ? 1.0 : 0.0;
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return Math.round(sum * 100.0) / 100.0;
    }
}

class CoChair extends UserRole {
    public CoChair() {}
    
    public void makeFinalDecision(Paper paper, Grade decision) {
        paper.setDecision(decision);
        return decision == Grade.ACCEPT ? 1 : 0;
    }
    
    public String getTitle() { return ""; }
    public String getType() { return ""; }
    public void setType(String type) { this.type = type; }
    public Paper[] getReviews() { return getReviews(); }
    
    public void setReviews(List<ReviewAssignment> reviews) { this.reviews = reviews; }
}

class Paper extends ReviewAssignment {
    private String title;
    private PaperType type;
    private Grade decision;
    private List<ReviewAssignment> reviews;
    
    public void addReview(ReviewAssignment assignment) {
        reviews.add(assignment);
    }
    public ReviewAssignment[] getReviews() {
        return reviews;
    }
    public void setReviews(List<ReviewAssignment> reviews) {
        this.reviews = reviews;
    }
    
    public void setTitle(String title) { this.title = title; }
    public String getTitle() { return title; }
    public void setType(PaperType type) { this.type = type; }
    public PaperType getType() { return type; }
    public void setDecision(Grade decision) { this.decision = decision; }
    public Grade getDecision() { return decision; }
    
    public int calculateAvailableReviews() {
        int count = 0;
        for (Paper paper : getPapers()) {
            for (ReviewAssignment assignment : paper.getReviews()) {
                if (assignment == null) {
                    count++;
                }
            }
        }
        return count;
    }
    
    public boolean isAllReviewsPositive() {
        for (ReviewAssignment assignment : getReviews()) {
            if (assignment.getGrade() == Grade.UNDECIDED) {
                return false;
            }
        }
        return true;
    }
    
    public int countSubmittedPapers() {
        int count = 0;
        for (Paper paper : getPapers()) {
            if (paper.getDecision() != Grade.UNDECIDED) {
                count++;
            }
        }
        return count;
    }
    
    public double calculateAcceptanceRate() {
        int accepted = 0;
        int total = 0;
        for (Paper paper : getPapers()) {
            if (paper.getDecision() != Grade.UNDECIDED) {
                total++;
                if (paper.getDecision() == Grade.ACCEPT) {
                    accepted++;
                }
            }
        }
        if (total == 0) {
            return 0.0;
        }
        double rate = (double) accepted / total;
        return Math.round(rate * 100.0) / 100.0;
    }
    
    public double convertGradesToScore() {
        double sum = 0.0;
        int count = 0;
        for (Paper paper : getPapers()) {
            for (ReviewAssignment assignment : paper.getReviews()) {
                Grade grade = assignment.getGrade();
                if (grade != null) {
                    sum += grade == Grade.ACCEPT ? 1.0 : 0.0;
                    count++;
                }
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return Math.round(sum * 100.0) / 100.0;
    }
    
    public void setTitle(String title) { this.title = title; }
    public String getTitle() { return title; }
    public void setType(PaperType type) { this.type = type; }
    public PaperType getType() { return type; }
    public void setDecision(Grade decision) { this.decision = decision; }
    public Grade getDecision() { return decision; }
    
    public int getPaperCount() { return getPapers().size(); }
}

// Helper methods for Javadoc comments
 class Helper {
    public static void print(String message) { System.out.println(message); }
    public static void print(String message, String color) { Color color = Color.get cyan(); System.out.println(String.format("%s (%s) %s", color, message, color)); }
    public static void print(String message, String color, String width) { Color color = Color.get cyan(); System.out.println(String.format("%s (%s) %s", color, message, String.format("%s", width).center(100, ' '))); }
    public static void print(String message, String color, String width, String alignment) { Color color = Color.get cyan(); System.out.println(String.format("%s (%s) %s", color, message, String.format("%s", width).right-align(100, ' '))); }
}