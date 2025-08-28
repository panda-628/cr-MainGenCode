import java.util.*;

 class Library {
    private Set<Document> documents = new HashSet<>();
    private Set<Member> members = new HashSet<>();

public Library() {
    }
    public boolean registerMember(String firstName, String lastName) {
        if (firstName == null || firstName.trim().isEmpty() ||
            lastName == null || lastName.trim().isEmpty()) {
            return false;
        }

        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getLastName().equals(lastName)) {
                return false;
            }
        }

        members.add(new Member(firstName, lastName));
        return true;
    }

    public boolean borrowBook(String title, Member member) {
        Document document = findDocumentByTitle(title);
        if (document == null || !document.isAvailable() || !(document instanceof Book)) {
            return false;
        }

        Book book = (Book) document;
        if (member.getBorrowedBooks().size() >= 3) {
            return false;
        }

        book.setBorrowed(true);
        book.setBorrowedDate(getCurrentDate());
        book.setDueDate(addDays(getCurrentDate(), 7));

        member.getBorrowedBooks().add(book);
        return true;
    }

    public String extendDueDate(String title, Member member) {
        for (Book book : member.getBorrowedBooks()) {
            if (book.getTitle().equals(title) && !book.isBorrowed()) {
                book.setDueDate(addDays(book.getDueDate(), 7));
                return book.getDueDate();
            }
        }
        return book.getDueDate();
    }

    public boolean returnBook(String title, Member member) {
        for (Book book : member.getBorrowedBooks()) {
            if (book.getTitle().equals(title)) {
                book.setBorrowed(false);
                book.setBorrowedDate(null);
                book.setDueDate(null);
                return true;
            }
        }
        return false;
    }

    public List<String> getBorrowedBooks(Member member) {
        List<String> titles = new ArrayList<>();
        for (Book book : member.getBorrowedBooks()) {
            titles.add(book.getTitle());
        }
        return titles;
    }

    private Document findDocumentByTitle(String title) {
        for (Document document : documents) {
            if (document.getTitle().equals(title)) {
                return document;
            }
        }
        return null;
    }

    private String getCurrentDate() {
        return new java.text.SimpleDateFormat("yyyy-MM-dd").format(new Date());
    }

    private String addDays(String date, int days) {
        try {
            java.util.Date d = new java.text.SimpleDateFormat("yyyy-MM-dd").parse(date);
            java.util.Calendar cal = java.util.Calendar.getInstance();
            cal.setTime(d);
            cal.add(java.util.Calendar.DAY_OF_YEAR, days);
            return new java.text.SimpleDateFormat("yyyy-MM-dd").format(cal.getTime());
        } catch (Exception e) {
            return date;
        }
    }

    public static class Member {
        private String firstName;
        private String lastName;
        private List<Book> borrowedBooks = new ArrayList<>();

        public Member(String firstName, String lastName) {
            this.firstName = firstName;
            this.lastName = lastName;
        }

        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }

        public List<Book> getBorrowedBooks() {
            return borrowedBooks;
        }

        public void setBorrowedBooks(List<Book> borrowedBooks) {
            this.borrowedBooks = borrowedBooks;
        }
    }

    public static class Document {
        private String title;
        private String uniqueId;

        public Document(String title, String uniqueId) {
            this.title = title;
            this.uniqueId = uniqueId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getUniqueId() {
            return uniqueId;
        }

        public void setUniqueId(String uniqueId) {
            this.uniqueId = uniqueId;
        }

        public boolean isAvailable() {
            return true;
        }
    }

    public static class Volume {
        private Document document;
        private String author;
        private String recipientName;

        public Volume(Document document, String author, String recipientName) {
            this.document = document;
            this.author = author;
            this.recipientName = recipientName;
        }

        public boolean isBorrowed() {
            return false;
        }
    }

    public static class Book extends Volume {
        private boolean borrowed;
        private String borrowedDate;
        private String dueDate;

        public Book(Document document, String author, String recipientName) {
            super(document, author, recipientName);
        }

        public boolean canBorrow() {
            return !isBorrowed();
        }

        public boolean isBorrowed() {
            return borrowed;
        }

        public void setBorrowed(boolean borrowed) {
            this.borrowed = borrowed;
        }

        public String getBorrowedDate() {
            return borrowedDate;
        }

        public void setBorrowedDate(String borrowedDate) {
            this.borrowedDate = borrowedDate;
        }

        public String getDueDate() {
            return dueDate;
        }

        public void setDueDate(String dueDate) {
            this.dueDate = dueDate;
        }

        public String getTitle() {
            return super.getDocument().getTitle();
        }
    }

    public static class Journal extends Volume {
        private String publicationDate;

        public Journal(Document document, String author, String recipientName, String publicationDate) {
            super(document, author, recipientName);
            this.publicationDate = publicationDate;
        }

        public boolean isValid() {
            return true;
        }

        public String getTitle() {
            return super.getDocument().getTitle();
        }
    }

    public static class Dictionary extends Volume {
        public Dictionary(Document document, String author, String recipientName) {
            super(document, author, recipientName);
        }

        public boolean isValid() {
            return true;
        }

        public String getTitle() {
            return super.getDocument().getTitle();
        }
    }

    public static class Comic extends Volume {
        private String recipientName;

        public Comic(Document document, String author, String recipientName) {
            super(document, author, recipientName);
            this.recipientName = recipientName;
        }

        public boolean isValid() {
            return true;
        }

        public String getTitle() {
            return super.getDocument().getTitle();
        }
    }

    public static class BorrowingRecord {
        private Member member;
        private Book book;
        private String borrowDate;
        private String dueDate;

        public BorrowingRecord(Member member, Book book) {
            this.member = member;
            this.book = book;
            this.borrowDate = getCurrentDate();
            this.dueDate = addDays(getCurrentDate(), 7);
        }

        public Member getMember() {
            return member;
        }

        public void setMember(Member member) {
            this.member = member;
        }

        public Book getBook() {
            return book;
        }

        public void setBook(Book book) {
            this.book = book;
        }

        public String getBorrowDate() {
            return borrowDate;
        }

        public void setBorrowDate(String borrowDate) {
            this.borrowDate = borrowDate;
        }

        public String getDueDate() {
            return dueDate;
        }

        public void setDueDate(String dueDate) {
            this.dueDate = dueDate;
        }

        public boolean extendDueDate() {
            if (isDueDatePassed()) {
                dueDate = addDays(dueDate, 7);
                return true;
            }
            return false;
        }

        private boolean isDueDatePassed() {
            return getCurrentDate().compareTo(dueDate) > 0;
        }

        private String getCurrentDate() {
            return new java.text.SimpleDateFormat("yyyy-MM-dd").format(new Date());
        }

        private String addDays(String date, int days) {
            try {
                java.util.Date d = new java.text.SimpleDateFormat("yyyy-MM-dd").parse(date);
                java.util.Calendar cal = java.util.Calendar.getInstance();
                cal.setTime(d);
                cal.add(java.util.Calendar.DAY_OF_YEAR, days);
                return new java.text.SimpleDateFormat("yyyy-MM-dd").format(cal.getTime());
            } catch (Exception e) {
                return date;
            }
        }
    }
} java.util.Calendar cal = java.util.Calendar.getInstance();
                cal.setTime(d);
                cal.add(java.util.Calendar.DAY_OF_YEAR, days);
                return new java.text.SimpleDateFormat("yyyy-MM-dd").format(cal.getTime());
            } catch (Exception e) {
                return date;
            }
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:34:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample10\src\FJC.java:25: 错误: 不兼容的类型: Document无法转换为Book
        if (document == null || !document.isAvailable() || !(document instanceof Book)) {
                                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample10\src\FJC.java:29: 错误: 不兼容的类型: Document无法转换为Book
        Book book = (Book) document;
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample10\src\FJC.java:49: 错误: 找不到符号
        return book.getDueDate();
               ^
  符号:   变量 book
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample10\src\FJC.java:216: 错误: 找不到符号
            return super.getDocument().getTitle();
                        ^
  符号: 方法 getDocument()
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample10\src\FJC.java:233: 错误: 找不到符号
            return super.getDocument().getTitle();
                        ^
  符号: 方法 getDocument()
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample10\src\FJC.java:247: 错误: 找不到符号
            return super.getDocument().getTitle();
                        ^
  符号: 方法 getDocument()
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample10\src\FJC.java:264: 错误: 找不到符号
            return super.getDocument().getTitle();
                        ^
  符号: 方法 getDocument()
7 个错误
=== END COMPILE LOG ===*/
