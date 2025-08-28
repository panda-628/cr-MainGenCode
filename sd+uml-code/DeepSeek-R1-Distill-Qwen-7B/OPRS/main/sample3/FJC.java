import java.util.ArrayList;
import java.util.List;

import user.User;
import author.Author;
import reviewer.Reviewer;
import paper.Paper;

/**
 * Represents a computational model for a computer-assisted review system.
 */
 class ComputationalRequirements {

    /**
     * Implements the domain model and computational requirements for an
     * computer-assisted review system.
     */
 class Reviewer extends UserRole {
        private List<ReviewAssignment> assignments;

        public Reviewer(List<ReviewAssignment> assignments) {
            assignments = assignments;
        }

        @Override
        public void setAssignments(List<ReviewAssignment> assignments) {
            assignments = new ArrayList<>();
            assignments.addAll(assignments);
        }

        public void addReview(Paper paper, ReviewAssignment assignment) {
            assignments.add(assignment);
        }

        @Override
        public ReviewAssignment getReviewAssignments() {
            return assignments;
        }

        @Override
        public void calculateUnsubmittedReviews() {
            int count = 0;
            for (ReviewAssignment assignment : assignments) {
                if (assignment.getSubmitted() == null) {
                    count++;
                }
            }
            return count;
        }

        @Override
        public double calculateAcceptanceProportion() {
            double sum = 0.0;
            for (ReviewAssignment assignment : assignments) {
                sum += assignment.getGrade().value();
            }
            int count = assignments.size();
            return sum / count;
        }
    }

 class Author extends UserRole {
        private List<Paper> papers;

        public Author(List<Paper> papers) {
            papers = papers;
        }

        @Override
        public void submitPaper(Paper paper) {
            papers.add(paper);
        }

        @Override
        public List<Paper> getPapers() {
            return papers;
        }

        @Override
        public int countSubmittedPapers() {
            return papers.size();
        }

        @Override
        public double calculateAcceptanceRate() {
            int accepted = 0;
            int total = countSubmittedPapers();
            for (Paper paper : getPapers()) {
                if (paper.getDecision() != Grade.UNDECIDED) {
                    accepted++;
                }
            }
            return (double) accepted / total;
        }

        @Override
        public List<Author> findAuthorsWithPositiveReviews() {
            List<Author> result = new ArrayList<>();
            for (Paper paper : getPapers()) {
                Author author = paper.getAuthor();
                boolean allPositive = true;
                for (ReviewAssignment assignment : paper.getReviews()) {
                    if (assignment.getGrade() == Grade.UNDECIDED) {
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

 class Paper {
        private List<ReviewAssignment> reviews;

        public Paper(List<ReviewAssignment> reviews) {
            this.reviews = reviews;
        }

        @Override
        public void addReview(Paper paper, ReviewAssignment assignment) {
            reviews.add(assignment);
        }

        @Override
        public ReviewAssignment[] getReviews() {
            return reviews.toArray(new ReviewAssignment[0]);
        }

        @Override
        public void isAllReviewsPositive() {
            for (ReviewAssignment assignment : getReviews()) {
                if (assignment.getGrade() == Grade.UNDECIDED) {
                    return false;
                }
            }
            return true;
        }

        @Override
        public double calculateAcceptanceRate() {
            double sum = 0.0;
            int total = getReviews().size();
            for (ReviewAssignment assignment : getReviews()) {
                sum += assignment.getGrade().value();
            }
            return sum / total;
        }

        @Override
        public boolean checkAllReviewsPositive() {
            for (ReviewAssignment assignment : getReviews()) {
                if (assignment.getGrade() == Grade.UNDECIDED) {
                    return false;
                }
            }
            return true;
        }
    }

 class User {
        private String name;
        private setName(String name) { this.name = name; }
        private setName(String name) { this.name = name; }

        public String getName() { return name; }
    }
}