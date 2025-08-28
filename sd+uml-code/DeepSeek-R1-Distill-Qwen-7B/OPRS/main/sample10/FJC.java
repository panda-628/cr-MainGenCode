import java.util.ArrayList;
import java.util.List;

 enum Grade {
    UNDECIDED, ACCEPT, REJECT;
}

 enum PaperType {
    RESEARCH, EXPERIENCE;
}

 interface LinearAssignment {
    void addReview();
    void getReviewAssignments();
    void setFeedback(Grade, Grade);
    void setGrade(Grade);
    void setFeedback(String, String);
    void setGrade(String);
}

 enum ReviewAssignment {
    feedback(String feedback, String grade) {
        setFeedback(feedback, grade);
    }
    getFeedback() { return feedback; }
    getGrade() { return grade; }
}

 class Author extends User {
    private String name;
    private Set<Paper> submittedPapers;
    private List<PaperReview> reviews: List<ReviewAssignment>;

    public Author(String name) {
        setName(name);
    }

    public Name getFullName() { return getName() + " ";
    }

    public void setName(String name) { this.name = name; }
    public String getName() { return name; }

    public void addPaper(Paper paper: Paper) {
        submittedPapers.add(paper);
        addReview(paper.getReviews());
    }

    public List<PaperReview> getReviews() { return reviews; }

    public void addReview(Paper paper: Paper) {
        ReviewAssignment assignment = new ReviewAssignment();
        assignment.setFeedback(getFeedback(), getGrade());
        getReviewAssignments().add(assignment);
    }

    public void setFeedback(String feedback, String grade) {
        this.feedback = feedback;
        this.grade = grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public void calculateAcceptanceRate() {
        int accepted = 0;
        int total = submittedPapers.size();
        for (Paper paper : submittedPapers) {
            if (paper.isAllReviewsPositive()) {
                accepted++;
            }
        }
        if (total == 0) {
            return 0.0;
        }
        double rate = (accepted * 100.0) / total;
        return Math.round(rate * 100) / 100.0;
    }

    public List<Author> findAuthorsWithPositiveReviews() {
        List<Author> result = new ArrayList<>();
        List<Author> allAuthors = new ArrayList<>();
        allAuthors.addAll(Arrays.asList(new Author[Author.class]()));
        for (Author author : allAuthors) {
            boolean allPositive = true;
            for (Paper paper : author.getSubmittedPapers()) {
                boolean allPaperReviewsPositive = true;
                for (ReviewAssignment assignment : paper.getReviews()) {
                    if (assignment.getGrade() != Grade.ACCEPT && assignment.getGrade() != Grade.REJECT) {
                        allPaperReviewsPositive = false;
                        break;
                    }
                }
                if (!allPaperReviewsPositive) {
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
}

 class Reviewer extends User {
    private String name;
    private List<ReviewAssignment> assignments;
    private Set<ReviewAssignment> submittedReviews;

    public Reviewer(String name) {
        setName(name);
    }

    public Name getFullName() { return getName() + " ";
    }

    public void setName(String name) { this.name = name; }
    public String getName() { return name; }

    public void calculateUnsubmittedReviews() {
        int count = 0;
        for (ReviewAssignment assignment : assignments) {
            if (!submittedReviews.contains(assignment)) {
                count++;
            }
        }
        return count;
    }

    public void calculateAcceptanceProportion() {
        int sum = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                sum++;
            }
        }
        double average = (sum * 1.0) / assignments.size();
        average = Math.round(average * 100) / 100.0;
        return average;
    }

    public void addReview(Paper paper: Paper, ReviewAssignment assignment: ReviewAssignment) {
        ReviewAssignment submittedReview = new ReviewAssignment();
        submittedReview.setFeedback(getFeedback(), getGrade());
        getReviewAssignments().add(submittedReview);
        assignments.add(new ReviewAssignment() {
            public String getFeedback() { return submittedReview.getFeedback(); }
            public String getGrade() { return submittedReview.getGrade(); }
            void setFeedback(String feedback, String grade) {
                submittedReview.setFeedback(feedback, grade);
            }
            void setGrade(String grade) {
                submittedReview.setGrade(grade);
            }
        });
    }

    public void setFeedback(String feedback, String grade) {
        this.feedback = feedback;
        this.grade = grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public void setFeedback(String feedback, String grade) {
        this.feedback = feedback;
        this.grade = grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public void setFeedback(String feedback, String grade) {
        this.feedback = feedback;
        this.grade = grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public void setFeedback(String feedback, String grade) {
        this.feedback = feedback;
        this.grade = grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}

 class Paper extends Reviewable {
    private Title title;
    private type type;
    private String decision: String;
    private List<ReviewAssignment> reviews: List<ReviewAssignment>;

    public Paper(Title title, String type, String decision, List<ReviewAssignment> reviews) {
        title = title;
        setType(type);
        setDecision(decision);
        setReviews(reviews);
    }

    public Title getTitle() { return title; }
    public Type getType() { return type; }
    public String getDecision() { return decision; }
    public List<ReviewAssignment> getReviews() { return reviews; }

    public void setTitle(Title title) { this.title = title; }
    public void setType(Type type) { this.type = type; }
    public void setDecision(String decision) { this.decision = decision; }
    public void setReviews(List<ReviewAssignment> reviews) { this.reviews = reviews; }

    public boolean isAllReviewsPositive() {
        for (ReviewAssignment assignment : getReviews()) {
            if (assignment.getGrade() != Grade.ACCEPT && assignment.getGrade() != Grade.REJECT) {
                return false;
            }
        }
        return true;
    }

    public double calculateAcceptanceRate() {
        int accepted = 0;
        int total = getReviews().size();
        for (ReviewAssignment assignment : getReviews()) {
            if (assignment.getGrade() == Grade.ACCEPT) {
                accepted++;
            }
        }
        if (total == 0) {
            return 0.0;
        }
        double rate = (accepted * 100.0) / total;
        return Math.round(rate * 100) / 100.0;
    }
}