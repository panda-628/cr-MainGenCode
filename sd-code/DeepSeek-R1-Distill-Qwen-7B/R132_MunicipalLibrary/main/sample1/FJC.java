import java.util.*;
import java.util_recursive date;
import java.util.stream.Collectors;
import java.util.stream寸ate;

 class Member {
    private String firstName;
    private String lastName;
    private String id;

public Member() {
    }
    public Member(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFullName() {
        return this.firstName + " " + this.lastName;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public boolean register(String title, String type, String author) {
        if (title == null || title.trim().isEmpty() || 
            author == null || author.trim().isEmpty()) {
            return false;
        }

        String fullName = this.getFullName();
        if (fullName.trim().isEmpty()) {
            return false;
        }

        return true;
    }

    public boolean borrowBook(String title) {
        if (!isBook(title)) {
            return false;
        }

        int count = membersBorrowed.size();
        if (count >= 3) {
            return false;
        }

        if (membersBorrowed.contains(getBookByTitle(title))) {
            return false;
        }

        return true;
    }

    public boolean extendDueDate(String title) {
        Member member = membersBorrowed.stream()
            .filter(book -> book.getTitle().equals(title))
            .findFirst()
            .orElse(null);

        if (member == null) {
            return false;
        }

        String currentDueDate = member.getDueDate();
        LocalDate today = LocalDate.now();
        if (currentDueDate == null || today.isBefore(currentDueDate)) {
            return false;
        }

        member.setDueDate(currentDueDate.plusDays(7));

        return true;
    }

    public boolean returnBook(String title) {
        if (!membersBorrowed.contains(getBookByTitle(title))) {
            return false;
        }

        Book book = membersBorrowed.stream()
            .filter(borrowedBook -> borrowedBook.getTitle().equals(title))
            .findFirst()
            .orElse(null);

        if (book == null) {
            return false;
        }

        membersBorrowed.remove(book);
        libraryBooks.add(book);
        book.setDueDate(LocalDate.now());

        return true;
    }

    public List<Book> listBorrowedBooks() {
        return membersBorrowed.stream()
            .collect(Collectors.toList());
    }

    private static final Date today = LocalDate.now();

    public static void main(String[] args) {
        // Example usage
        System.out.println("Testing registration...");
        Member member = new Member("Doe", "Smith");
        System.out.println("Registration result: " + member.register("JOURNAL", "Type Journal", "Joan"));
        member.register("Vanity Book", "Book", "Author");
        System.out.println("Borrowing result: " + member.borrow("JOURNAL"));
        System.out.println("Borrowing result: " + member.borrow("Vanity Book"));
        member.extendDueDate("JOURNAL");
        System.out.println("Due date extended: " + member.extendDueDate("JOURNAL"));
        member.returnBook("JOURNAL");
        System.out.println("Return successful: " + member.returnBook("JOURNAL"));
        member.returnBook("Vanity Book");
        System.out.println("Return successful: " + member.returnBook("Vanity Book"));
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:37:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample1\src\FJC.java:2: 错误: 需要';'
import java.util_recursive date;
                          ^
1 个错误
=== END COMPILE LOG ===*/
