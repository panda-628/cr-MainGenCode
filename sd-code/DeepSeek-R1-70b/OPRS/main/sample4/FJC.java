// Define enums for grades and paper types
enum ReviewGrade {
    ACCEPT,
    REJECT
}

enum PaperType {
    RESEARCH,
    EXPERIENCE_REPORT
}

// User class
class User {
    private String name;
    private Role role;

public User() {
    }
    public User(String name, Role role) {
        this.name = name;
        this.role = role;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
}

// Role enum
enum Role {
    AUTHOR,
    REVIEWER,
    COCHAIR
}

// Author class
class Author extends User {
    private List<Paper> papers;

public Author() {
        this.papers = new ArrayList<>();
    }
    public Author(String name) {
        super(name, Role.AUTHOR);
        this.papers = new ArrayList<>();
    }

    public List<Paper> getPapers() { return papers; }
    public void setPapers(List<Paper> papers) { this.papers = papers; }
    public void addPaper(Paper paper) { this.papers.add(paper); }
}

// Reviewer class
class Reviewer extends User {
    private List<Paper> assignedPapers;
    private List<Review> reviews;

public Reviewer() {
        this.assignedPapers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }
    public Reviewer(String name) {
        super(name, Role.REVIEWER);
        this.assignedPapers = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }

    public List<Paper> getAssignedPapers() { return assignedPapers; }
    public void setAssignedPapers(List<Paper> assignedPapers) { this.assignedPapers = assignedPapers; }
    public void addAssignedPaper(Paper paper) { this.assignedPapers.add(paper); }
    public List<Review> getReviews() { return reviews; }
    public void setReviews(List<Review> reviews) { this.reviews = reviews; }
    public void addReview(Review review) { this.reviews.add(review); }
}

// CoChair class
class CoChair extends User {
public CoChair() {
    }
    public CoChair(String name) {
        super(name, Role.COCHAIR);
    }
}

// Paper class
class Paper {
    private String title;
    private PaperType type;
    private Author author;
    private List<Reviewer> assignedReviewers;
    private List<Review> reviews;
    private FinalDecision finalDecision;

public Paper() {
        this.assignedReviewers = new ArrayList<>();
        this.reviews = new ArrayList<>();
        this.finalDecision = FinalDecision.PENDING;
    }
    public Paper(String title, PaperType type, Author author) {
        this.title = title;
        this.type = type;
        this.author = author;
        this.assignedReviewers = new ArrayList<>();
        this.reviews = new ArrayList<>();
        this.finalDecision = FinalDecision.PENDING;
    }

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public PaperType getType() { return type; }
    public void setType(PaperType type) { this.type = type; }
    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }
    public List<Reviewer> getAssignedReviewers() { return assignedReviewers; }
    public void setAssignedReviewers(List<Reviewer> assignedReviewers) { this.assignedReviewers = assignedReviewers; }
    public void addAssignedReviewer(Reviewer reviewer) {
        this.assignedReviewers.add(reviewer);
        reviewer.addAssignedPaper(this);
    }
    public List<Review> getReviews() { return reviews; }
    public void setReviews(List<Review> reviews) { this.reviews = reviews; }
    public void addReview(Review review) {
        this.reviews.add(review);
        review.setPaper(this);
    }
    public FinalDecision getFinalDecision() { return finalDecision; }
    public void setFinalDecision(FinalDecision finalDecision) { this.finalDecision = finalDecision; }

    /**
     * Checks if all reviews for this paper are either exclusively Accept or Reject.
     * @return true if all reviews are the same, false otherwise
     */
    public boolean allReviewsSame() {
        if (this.reviews.isEmpty()) {
            return false;
        }
        ReviewGrade firstGrade = this.reviews.get(0).getGrade();
        for (Review review : this.reviews) {
            if (review.getGrade() != firstGrade) {
                return false;
            }
        }
        return true;
    }
}

// FinalDecision enum
enum FinalDecision {
    PENDING,
    ACCEPT,
    REJECT
}

// Review class
class Review {
    private String feedback;
    private ReviewGrade grade;
    private Reviewer reviewer;
    private Paper paper;

public Review() {
        this.paper = null;
    }
    public Review(String feedback, ReviewGrade grade, Reviewer reviewer) {
        this.feedback = feedback;
        this.grade = grade;
        this.reviewer = reviewer;
        this.paper = null;
    }

    // Getters and setters
    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }
    public ReviewGrade getGrade() { return grade; }
    public void setGrade(ReviewGrade grade) { this.grade = grade; }
    public Reviewer getReviewer() { return reviewer; }
    public void setReviewer(Reviewer reviewer) { this.reviewer = reviewer; }
    public Paper getPaper() { return paper; }
    public void setPaper(Paper paper) { this.paper = paper; }
}

// Main methods implementation

// In Author class
class Author extends User {
    // ... existing code ...

    /**
     * Counts the total number of papers submitted by this author.
     * @return The number of submitted papers
     */
public Author() {
    }
    public int countSubmittedPapers() {
        return this.papers.size();
    }

    /**
     * Calculates the acceptance rate of papers submitted by this author.
     * Acceptance rate is the ratio of accepted papers to total submitted papers.
     * @return The acceptance rate rounded to two decimal places
     */
    public double calculateAcceptanceRate() {
        int accepted = 0;
        int total = 0;
        for (Paper paper : this.papers) {
            if (paper.getFinalDecision() != FinalDecision.PENDING) {
                total++;
                if (paper.getFinalDecision() == FinalDecision.ACCEPT) {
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
}

// In Reviewer class
class Reviewer extends User {
    // ... existing code ...

    /**
     * Calculates the number of unsubmitted reviews for this reviewer.
     * @return The count of papers assigned to this reviewer that have not been reviewed yet
     */
public Reviewer() {
    }
    public int calculateUnsubmittedReviews() {
        int count = 0;
        for (Paper paper : this.assignedPapers) {
            boolean hasReview = false;
            for (Review review : paper.getReviews()) {
                if (review.getReviewer().equals(this)) {
                    hasReview = true;
                    break;
                }
            }
            if (!hasReview) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the average grade given by this reviewer based on their historical reviews.
     * Accept is treated as 1 and Reject as 0.
     * @return The average score rounded to two decimal places
     */
    public double calculateAverageGrade() {
        int total = 0;
        int count = 0;
        for (Review review : this.reviews) {
            if (review.getGrade() == ReviewGrade.ACCEPT) {
                total += 1;
            } else {
                total += 0;
            }
            count++;
        }
        if (count == 0) {
            return 0.0;
        }
        double average = (double) total / count;
        return Math.round(average * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:25:31
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:169: 错误: 类重复: Author
class Author extends User {
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:205: 错误: 类重复: Reviewer
class Reviewer extends User {
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:38: 错误: 找不到符号
    private List<Paper> papers;
            ^
  符号:   类 List
  位置: 类 Author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:45: 错误: 找不到符号
public Author() {
    }
    public List<Paper> getPapers() { return papers; }
           ^
  符号:   类 List
  位置: 类 Author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:46: 错误: 找不到符号
    public void setPapers(List<Paper> papers) { this.papers = papers; }
                          ^
  符号:   类 List
  位置: 类 Author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:81: 错误: 找不到符号
    private List<Reviewer> assignedReviewers;
            ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:82: 错误: 找不到符号
    private List<Review> reviews;
            ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:101: 错误: 找不到符号
    public List<Reviewer> getAssignedReviewers() { return assignedReviewers; }
           ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:102: 错误: 找不到符号
    public void setAssignedReviewers(List<Reviewer> assignedReviewers) { this.assignedReviewers = assignedReviewers; }
                                     ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:107: 错误: 找不到符号
    public List<Review> getReviews() { return reviews; }
           ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:108: 错误: 找不到符号
    public void setReviews(List<Review> reviews) { this.reviews = reviews; }
                           ^
  符号:   类 List
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:52: 错误: 找不到符号
    private List<Paper> assignedPapers;
            ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:53: 错误: 找不到符号
    private List<Review> reviews;
            ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:61: 错误: 找不到符号
    public List<Paper> getAssignedPapers() { return assignedPapers; }
           ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:62: 错误: 找不到符号
    public void setAssignedPapers(List<Paper> assignedPapers) { this.assignedPapers = assignedPapers; }
                                  ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:64: 错误: 找不到符号
    public List<Review> getReviews() { return reviews; }
           ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:65: 错误: 找不到符号
    public void setReviews(List<Review> reviews) { this.reviews = reviews; }
                           ^
  符号:   类 List
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:42: 错误: 找不到符号
        this.papers = new ArrayList<>();
                          ^
  符号:   类 ArrayList
  位置: 类 Author
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:89: 错误: 找不到符号
        this.assignedReviewers = new ArrayList<>();
                                     ^
  符号:   类 ArrayList
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:90: 错误: 找不到符号
        this.reviews = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 Paper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:57: 错误: 找不到符号
        this.assignedPapers = new ArrayList<>();
                                  ^
  符号:   类 ArrayList
  位置: 类 Reviewer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OPRS_sample4\src\FJC.java:58: 错误: 找不到符号
        this.reviews = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 Reviewer
22 个错误
=== END COMPILE LOG ===*/
=== END COMPILE LOG ===*/
