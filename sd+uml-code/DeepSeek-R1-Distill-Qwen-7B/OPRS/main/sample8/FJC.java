import java.util.ArrayList;
import java.util.List;

 class User {
    private String name;
    
    public void setName(String name) { this.name = name; }
    public String getName() { return name; }
}

 class Author extends User {
    private List<Paper> papers;
    
    public void setPapers(List<Paper> papers) { this.papers = papers; }
    public List<Paper> getPapers() { return papers; }
    
    public double calculateAcceptanceRate() {
        int accepted = 0;
        for (Paper paper : getPapers()) {
            if (paper.getDecision() == Grade.ACCEPT && !paper.getReviews().isEmpty()) {
                accepted++;
            }
        }
        int total = getPapers().size();
        if (total == 0) {
            return 0.0;
        }
        double rate = (double) accepted / total;
        return Math.round(rate * 100) / 100.0;
    }
    
    public List<Author> findAuthorsWithPositiveReviews() {
        List<Author> allAuthors = getAllAuthors();
        List<Author> result = new ArrayList<>();
        for (Author author : allAuthors) {
            boolean allPositive = true;
            for (Paper paper : author.getPapers()) {
                if (paper.getReviews().stream().anyMatch(assignment -> assignment.getGrade() != Grade.ACCEPT)) {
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
    
    private List<Author> getAllAuthors() {
        List<Author> authors = new ArrayList<>();
        for (User user : getAllUsers()) {
            if (user.getName().startsWith("AUTHOR")) {
                authors.add(user);
            }
        }
        return authors;
    }
    
    private List<User> getAllUsers() {
        return Collections.emptyList();
    }
}

 class Reviewer extends User {
    private List<ReviewAssignment> assignments;
    
    public void setAssignments(List<ReviewAssignment> assignments) { this.assignments = assignments; }
    public List<ReviewAssignment> getAssignments() { return assignments; }
    
    public int calculateUnsubmittedReviews() {
        int count = 0;
        for (ReviewAssignment assignment : getAssignments()) {
            if (!assignment.isSubmitted()) {
                count++;
            }
        }
        return count;
    }
    
    public double calculateAcceptanceProportion() {
        int acceptCount = 0;
        int total = getAssignments().size();
        for (ReviewAssignment assignment : getAssignments()) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                acceptCount++;
            }
        }
        if (total == 0) {
            return 0.0;
        }
        return (double) acceptCount / total;
    }
}

 class Paper {
    private Title title;
    private type type;
    private decision decision;
    private Set<ReviewAssignment> reviews;
    
    public void setTitle(String title) { this.title = title; }
    public String getTitle() { return title; }
    
    public void setType(Type type) { this.type = type; }
    public Type getType() { return type; }
    
    public void setDecision(Decision decision) { this.decision = decision; }
    public Decision getDecision() { return decision; }
    
    public void addReview(ReviewAssignment review) {
        reviews.add(review);
    }
    
    public Set<ReviewAssignment> getReviews() {
        return reviews;
    }
    
    public boolean isAllReviewsPositive() {
        for (ReviewAssignment review : getReviews()) {
            if (review.getGrade() != Grade.ACCEPT && review.getGrade() != Grade.REJECT) {
                return false;
            }
        }
        return true;
    }
}

 class ReviewingAssignment {
    private String feedback;
    private Grade grade;
    
    public void setFeedback(String feedback) { this.feedback = feedback; }
    public void setGrade(Grade grade) { this.grade = grade; }
    
    public String getFeedback() { return feedback; }
    
    public Grade getGrade() { return grade; }
}

 class AcceptingReview extends ReviewingAssignment {
    public ReviewingAssignment getFeedback() {
        return getFeedback();
    }
    
    public Grade getGrade() {
        return getGrade();
    }
    
    public int calculateUnsubmittedReviews() {
        return getReviews().size();
    }
    
    public double calculateAcceptanceProportion() {
        int acceptCount = 0;
        int total = getReviews().size();
        for (ReviewAssignment assignment : getReviews()) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                acceptCount++;
            }
        }
        if (total == 0) {
            return 0.0;
        }
        return (double) acceptCount / total;
    }
}