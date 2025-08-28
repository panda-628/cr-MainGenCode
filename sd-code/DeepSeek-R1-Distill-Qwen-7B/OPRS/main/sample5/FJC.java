import java.util.ArrayList;
import java.util.List;

 class Reviewer {
    private String name;
    private List<Review> reviews;

public Reviewer() {
        this.reviews = new ArrayList<>();
    }
    public Reviewer(String name) {
        this.name = name;
        this.reviews = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public int getUnsubmittedReviewsCount() {
        int count = 0;
        for (Review review : this.reviews) {
            if (!review.isSubmitted()) {
                count++;
            }
        }
        return count;
    }
}

 class Review {
    private String grade;
    private Paper paper;
    private boolean isSubmitted;

public Review() {
        this.isSubmitted = false;
    }
    public Review(String grade, Paper paper) {
        this.grade = grade;
        this.paper = paper;
        this.isSubmitted = false;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public Paper getPaper() {
        return paper;
    }

    public void setPaper(Paper paper) {
        this.paper = paper;
    }

    public boolean isSubmitted() {
        return isSubmitted;
    }

    public void setSubmitted(boolean submitted) {
        this.isSubmitted = submitted;
    }
}

 class Author {
    private String name;
    private List<Paper> papers;

public Author() {
        this.papers = new ArrayList<>();
    }
    public Author(String name) {
        this.name = name;
        this.papers = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Paper> getPapers() {
        return papers;
    }

    public void setPapers(List<Paper> papers) {
        this.papers = papers;
    }

    public int countSubmittedPapers() {
        return this.papers.size();
    }

    public double getAcceptanceRate() {
        int accepted = 0;
        int total = this.papers.size();
        for (Paper paper : this.papers) {
            if (paper.getReviews().size() >= 3 && paper.areAllReviewsSame()) {
                accepted++;
            }
        }
        double rate = (double) accepted / total;
        return Math.round(rate * 100.0) / 100.0;
    }
}

 class Paper {
    private Author author;
    private List<Review> reviews;

public Paper() {
        this.reviews = new ArrayList<>();
    }
    public Paper(Author author) {
        this.author = author;
        this.reviews = new ArrayList<>();
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public boolean areAllReviewsSame() {
        if (this.reviews.isEmpty()) {
            return true;
        }
        String firstGrade = this.reviews.get(0).getGrade();
        for (Review review : this.reviews) {
            if (review.getGrade() != firstGrade) {
                return false;
            }
        }
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:31:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
