import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

abstract class Document {
    private final String title;
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
}

class Volume extends Document {
    private final String author;
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
}

class Book extends Volume {
    private final String author;
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
}

class Dictionary extends Volume {
    // No additional fields needed beyond what's in Volume
}

class Comic extends Volume {
    // No additional fields needed beyond what's in Volume
}

class Journal extends Document {
    private final String publicationDate;
    public String getPublicationDate() {
        return publicationDate;
    }
    public void setPublicationDate(String date) {
        this.publicationDate = date;
    }
}

class BorrowRecord {
    private final Book book;
    public Book getBook() {
        return book;
    }
    public void setBook(Book book) {
        this.book = book;
    }

    private final Date borrowDate;
    public Date getBorrowDate() {
        return borrowDate;
    }
    public void setBorrowDate(Date borrowDate) {
        this.borrowDate = borrowDate;
    }

    private final Date returnDue;
    public Date getReturnDue() {
        return returnDue;
    }
    public void setReturnDue(Date returnDue) {
        this.returnDue = returnDue;
    }

    public boolean isOverdue(Date today) {
        return today > returnDue;
    }

    public void extendDueDate(Date today) {
        if (today > returnDue) {
            returnDue = today.addDays(7);
        }
        return returnDue;
    }
}

class Member {
    private final String firstName;
    private final String surname;
    private final List<BorrowRecord> borrowRecords = new ArrayList<>();

    public String firstName() {
        return firstName;
    }
    public String surname() {
        return surname;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public void setSurname(String surname) {
        this.surname = surname;
    }

    public boolean registerMember(Member member) {
        if (member.firstName == null || member.firstName.trim().isEmpty() ||
            member.surname == null || member.surname.trim().isEmpty() ||
            member.firstName.trim().containsOnlyWhitespace() ||
            member.surname.trim().containsOnlyWhitespace()) {
            return false;
        }
        if (contains(Member(member)) {
            return false;
        }
        member.borrowRecords.add(new BorrowRecord());
        return true;
    }

    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    public void setBorrowRecords(List<BorrowRecord> brs) {
        borrowRecords = brs;
    }

    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord br : borrowRecords) {
            titles.add(br.getBook().getTitle());
        }
        return titles;
    }

    public boolean borrowBook(Book book, Date today) {
        if (borrowRecords.size() >= 3) {
            return false;
        }
        if (!(book instanceof Book)) {
            return false;
        }
        for (BorrowRecord br : borrowRecords) {
            if (br.getBook().equals(book)) {
                return false;
            }
        }
        BorrowRecord br = new BorrowRecord();
        br.setBook(book);
        br.setBorrowDate(today);
        br.setReturnDue(today.addDays(7));
        borrowRecords.add(br);
        return true;
    }

    public boolean returnBook(Book book, Date today) {
        for (BorrowRecord br : borrowRecords) {
            if (br.getBook().equals(book)) {
                if (today > br.getReturnDue()) {
                    return false;
                }
                br.setReturnDue(today.addDays(7));
                return true;
            }
        }
        return false;
    }

    public Date extendReturnDueDate(Book book, Date today) {
        for (BorrowRecord br : borrowRecords) {
            if (br.getBook().equals(book)) {
                return br.extendDueDate(today);
            }
        }
        return null;
    }

    public List<BorrowRecord> getBorrowRecords(Member member) {
        return member.borrowRecords;
    }

    public void setBorrowRecords(List<BorrowRecord> brs, Member member) {
        member.borrowRecords = brs;
    }

    public boolean isOverdue(Date today) {
        return isOverdue(today);
    }
}

class Library {
    private final Set<Member> members = new HashSet<>();
    private final Set<Document> documents = new HashSet<>();

    public void registerMember(Member member) {
        if (member.firstName == null || member.firstName.trim().isEmpty() ||
            member.surname == null || member.surname.trim().isEmpty() ||
            member.firstName.trim().containsOnlyWhitespace() ||
            member.surname.trim().containsOnlyWhitespace()) {
            return false;
        }
        if (members.contains(member)) {
            return false;
        }
        members.add(member);
        return true;
    }

    public void addDocument<Document> document) {
        documents.add(document);
    }

    public Set<Member> getMembers() {
        return members;
    }

    public void setMembers(Set<Member> members) {
        this.members = members;
    }

    public List<BorrowRecord> getBorrowRecords(Member member) {
        return member.borrowRecords;
    }

    public void setBorrowRecords(List<BorrowRecord> brs, Member member) {
        member.borrowRecords = brs;
    }

    public List<Book> listBorrowedBookTitles(Member member) {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord br : member.borrowRecords) {
            titles.add(br.getBook().getTitle());
        }
        return titles;
    }

    public boolean borrowBook(Book book, Date today) {
        if (member.borrowRecords.size() >= 3) {
            return false;
        }
        if (!(book instanceof Book)) {
            return false;
        }
        for (BorrowRecord br : member.borrowRecords) {
            if (br.getBook().equals(book)) {
                return false;
            }
        }
        BorrowRecord br = new BorrowRecord();
        br.setBook(book);
        br.setBorrowDate(today);
        br.setReturnDue(today.addDays(7));
        member.borrowRecords.add(br);
        return true;
    }

    public boolean returnBook<Book> returnBook(Member member, Book book, Date today) {
        for (BorrowRecord br : member.borrowRecords) {
            if (br.getBook().equals(book)) {
                if (today > br.getReturnDue()) {
                    return false;
                }
                br.setReturnDue(today.addDays(7));
                return true;
            }
        }
        return false;
    }

    public Date extendReturnDueDate<Book> extendReturnDueDate(Member member, Book book, Date today) {
        for (BorrowRecord br : member.borrowRecords) {
            if (br.getBook().equals(book)) {
                return br.extendDueDate(today);
            }
        }
        return null;
    }

    public void listBorrowedBooks(Member member) {
        List<Book> borrowedBooks = new ArrayList<>();
        for (BorrowRecord br : member.borrowRecords) {
            borrowedBooks.add(br.getBook());
        }
        return borrowedBooks;
    }

    public void listBorrowedBookTitles(Member member) {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord br : member.borrowRecords) {
            titles.add(br.getBook().getTitle());
        }
        return titles;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:09:27
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample5\src\FJC.java:117: 错误: 需要')'
        if (contains(Member(member)) {
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample5\src\FJC.java:213: 错误: 需要'('
    public void addDocument<Document> document) {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample5\src\FJC.java:213: 错误: 需要<标识符>
    public void addDocument<Document> document) {
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample5\src\FJC.java:261: 错误: 需要';'
    public boolean returnBook<Book> returnBook(Member member, Book book, Date today) {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample5\src\FJC.java:261: 错误: 方法声明无效; 需要返回类型
    public boolean returnBook<Book> returnBook(Member member, Book book, Date today) {
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample5\src\FJC.java:274: 错误: 需要';'
    public Date extendReturnDueDate<Book> extendReturnDueDate(Member member, Book book, Date today) {
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample5\src\FJC.java:274: 错误: 方法声明无效; 需要返回类型
    public Date extendReturnDueDate<Book> extendReturnDueDate(Member member, Book book, Date today) {
                                          ^
7 个错误
=== END COMPILE LOG ===*/
