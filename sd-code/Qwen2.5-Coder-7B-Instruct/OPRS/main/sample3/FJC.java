import java.util.*;

 class User {
    private String name;
    private String role;

public User() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}

 class Paper {
    private String title;
    private String type;
    private List<Review> reviews;

public Paper() {
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public void addReview(Review review) {
        if (reviews == null) {
            reviews = new ArrayList<>();
        }
        reviews.add(review);
    }

    public void removeReview(Review review) {
        if (reviews != null) {
            reviews.remove(review);
        }
    }
}

 class Review {
    private String feedback;
    private String grade;
    private Paper paper;

public Review() {
    }
    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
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
}

 class Author extends User {
    private List<Paper> papers;

public Author() {
    }
    public List<Paper> getPapers() {
        return papers;
    }

    public void setPapers(List<Paper> papers) {
        this.papers = papers;
    }

    public void addPaper(Paper paper) {
        if (papers == null) {
            papers = new ArrayList<>();
        }
        papers.add(paper);
    }

    public void removePaper(Paper paper) {
        if (papers != null) {
            papers.remove(paper);
        }
    }

    public int countPapers() {
        return papers != null ? papers.size() : 0;
    }

    public double calculateAcceptanceRate() {
        if (papers == null || papers.isEmpty()) {
            return 0.0;
        }
        int total = papers.size();
        int accepted = 0;
        for (Paper paper : papers) {
            if (paper.getReviews() != null) {
                for (Review review : paper.getReviews()) {
                    if ("Accept".equals(review.getGrade())) {
                        accepted++;
                        break;
                    }
                }
            }
        }
        return Math.round((double) accepted / total * 100.0) / 100.0;
    }
}

 class Reviewer extends User {
    private List<Paper> papersBeingReviewed;
    private List<Review> submittedReviews;

public Reviewer() {
    }
    public List<Paper> getPapersBeingReviewed() {
        return papersBeingReviewed;
    }

    public void setPapersBeingReviewed(List<Paper> papersBeingReviewed) {
        this.papersBeingReviewed = papersBeingReviewed;
    }

    public List<Review> getSubmittedReviews() {
        return submittedReviews;
    }

    public void setSubmittedReviews(List<Review> submittedReviews) {
        this.submittedReviews = submittedReviews;
    }

    public void addPaperBeingReviewed(Paper paper) {
        if (papersBeingReviewed == null) {
            papersBeingReviewed = new ArrayList<>();
        }
        papersBeingReviewed.add(paper);
    }

    public void removePaperBeingReviewed(Paper paper) {
        if (papersBeingReviewed != null) {
            papersBeingReviewed.remove(paper);
        }
    }

    public void addSubmittedReview(Review review) {
        if (submittedReviews == null) {
            submittedReviews = new ArrayList<>();
        }
        submittedReviews.add(review);
    }

    public void removeSubmittedReview(Review review) {
        if (submittedReviews != null) {
            submittedReviews.remove(review);
        }
    }

    public int countUnsubmittedReviews(Reviewer reviewer) {
        int count = 0;
        for (Paper paper : reviewer.getPapersBeingReviewed()) {
            boolean submitted = false;
            for (Review review : paper.getReviews()) {
                if (review.getPaper().getAuthor().equals(reviewer)) {
                    submitted = true;
                    break;
                }
            }
            if (!submitted) {
                count++;
            }
        }
        return count;
    }

    public boolean checkAllReviewsDecided(Paper paper) {
        if (paper.getReviews() == null || paper.getReviews().size() < 3) {
            return false;
        }
        boolean allAccept = true;
        boolean allReject = true;
        for (Review review : paper.getReviews()) {
            if (!"Accept".equals(review.getGrade())) {
                allAccept = false;
            }
            if (!"Reject".equals(review.getGrade())) {
                allReject = false;
            }
        }
        return allAccept || allReject;
    }
}

 class Chair extends User {
public Chair() {
    }
    public String makeFinalDecision(Paper paper) {
        if (!paper.getReviews().stream().allMatch(review -> "Accept".equals(review.getGrade()) || "Reject".equals(review.getGrade()))) {
            return "Not all reviews are decided.";
        }
        int acceptCount = (int) paper.getReviews().stream().filter(review -> "Accept".equals(review.getGrade())).count();
        if (acceptCount >= paper.getReviews().size() / 2 + 1) {
            return "Final decision: Accept";
        } else {
            return "Final decision: Reject";
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:48:27
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPRS_sample3\src\FJC.java:196: 错误: 找不到符号
                if (review.getPaper().getAuthor().equals(reviewer)) {
                                     ^
  符号:   方法 getAuthor()
  位置: 类 Paper
1 个错误
=== END COMPILE LOG ===*/
