package project;

import java.util.ArrayList;
import java.util.List;

public abstract class Reviewer extends Abstract {
    protected String name;
    protected List<ReviewAssignment> assignments;

    public Reviewer(String name) {
        setName(name);
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double calculateUnsubmittedReviews();
    public abstract double calculateAcceptanceProportion();
}

public abstract class Author extends Abstract {
    protected List<Paper> papers;

    public Author(String name) {
        setName(name);
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int countSubmittedPapers() {
        return papers.size();
    }

    public void submitPaper(Paper paper) {
        papers.add(paper);
    }

    public double calculateAcceptanceRate() {
        int acceptedPapers = 0;
        for (Paper paper : papers) {
            boolean hasAccepted = false;
            for (ReviewAssignment assignment : paper.getReviews()) {
                if (assignment.getGrade().equals(ACCEPT)) {
                    hasAccepted = true;
                    break;
                }
            }
            if (hasAccepted) {
                acceptedPapers++;
            }
        }
        int totalPapers = papers.size();
        if (totalPapers == 0) {
            return 0.0;
        }
        double rate = (double) acceptedPapers / totalPapers;
        return Math.round(rate * 100.0) / 100.0;
    }

    /**
     * @inheritDoc
     * @param name
     * @param value
     * @return A string with method name and result.
     */
    public @Override
    String toString() {
        return "Author " + name;
    }
}

 class ReviewAssignment {
    protected Feedback feedback;
    protected Grade grade;
    protected Author author;
    protected Paper paper;

    public ReviewAssignment(Feedback feedback, Grade grade, Author author, Paper paper) {
        this.feedback = feedback;
        this.grade = grade;
        this.author = author;
        this.paper = paper;
    }

    public boolean isSubmitted() {
        return this.author != null && this.paper != null && author.getSubmittedPapers().contains(this.paper);
    }

    @Override
    public String toString() {
        return "ReviewAssignment: " + author.getName() + ", " + paper.getTitle() + ": " + grade;
    }
}

 class Paper extends Abstract {
    protected String title;
    protected PaperType type;
    protected ReviewDecision decision;
    protected List<ReviewAssignment> reviews;

    public Paper(String title, PaperType type) {
        setName(title);
        setType(type);
    }

    public void setName(String title) {
        this.title = title;
    }

    public String getName() {
        return title;
    }

    public PaperType getType() {
        return type;
    }

    public void setType(PaperType type) {
        this.type = type;
    }

    public ReviewDecision getDecision() {
        return decision;
    }

    public void setDecision(RankingDecision decision) {
        this.decision = decision;
    }

    @Override
    public String toString() {
        return "Paper: " + title + ", Type: " + type + ", Decision: " + decision + 
               ", Reviews: " + reviews.stream().map(ReviewAssignment::toString).joined(", ");
    }

    public boolean isAllReviewsPositive() {
        for (ReviewAssignment assignment : reviews) {
            if (assignment.getGrade() != UNDECIDED && assignment.getGrade() != ACCEPT && assignment.getGrade() != REJECT) {
                return false;
            }
        }
        return true;
    }

    public double calculateAcceptanceProportion() {
        int accepted = 0;
        for (ReviewAssignment assignment : reviews) {
            if (assignment.getGrade().equals(ACCEPT)) {
                accepted++;
            }
        }
        int total = reviews.size();
        if (total == 0) {
            return 0.0;
        }
        double rate = (double) accepted / total;
        return Math.round(rate * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return "Paper: " + title + ", Type: " + type + ", Decision: " + decision + 
               ", Reviews: " + reviews.stream().map(ReviewAssignment::toString).joined(", ");
    }
}

 class Reviewer extends Abstract {
    protected String name;
    protected List<ReviewAssignment> assignments;
    protected Author author;

    public Reviewer(String name) {
        setName(name);
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int countSubmittedPapers() {
        return papers.size();
    }

    public void submitPaper(Paper paper) {
        papers.add(paper);
    }

    public double calculateUnsubmittedReviews() {
        int count = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getPaper() != null && assignment.getAuthor() == author) {
                if (!assignment.getPaper().getAuthor().submittedPapers.contains(assignment.getPaper())) {
                    count++;
                }
            }
        }
        return count;
    }

    public double calculateAcceptanceProportion() {
        int accepted = 0;
        for (ReviewAssignment assignment : assignments) {
            if (assignment.getGrade() == UNDECIDED) {
                continue;
            }
            if (assignment.getGrade().equals(ACCEPT)) {
                accepted++;
            }
        }
        int total = assignments.size();
        if (total == 0) {
            return 0.0;
        }
        double rate = (double) accepted / total;
        return Math.round(rate * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return "Reviewer " + name;
    }
}