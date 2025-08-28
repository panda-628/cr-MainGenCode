import java.util.*;

 class Library {
    private Set<Member> members;
    private Set<Document> documents;

    public Library() {
        this.members = new HashSet<>();
        this.documents = new HashSet<>();
    }

    /**
     * Register a new member.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if registration is successful, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                return false;
            }
        }
        Member newMember = new Member(firstName, surname);
        members.add(newMember);
        return true;
    }

    /**
     * Add a document to the library.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Get all members.
     * @return A set of all members.
     */
    public Set<Member> getMembers() {
        return members;
    }

    /**
     * Get all documents.
     * @return A set of all documents.
     */
    public Set<Document> getDocuments() {
        return documents;
    }

    public static class Member {
        private String firstName;
        private String surname;
        private List<BorrowRecord> borrowRecords;

        public Member(String firstName, String surname) {
            this.firstName = firstName;
            this.surname = surname;
            this.borrowRecords = new ArrayList<>();
        }

        public boolean borrowBook(String bookTitle, Date today) {
            Document book = null;
            for (Document doc : Library.this.documents) {
                if (doc.getTitle().equals(bookTitle) && doc instanceof Book) {
                    book = doc;
                    break;
                }
            }
            if (book == null || book instanceof Dictionary || book instanceof Comic) {
                return false;
            }
            for (BorrowRecord record : borrowRecords) {
                if (!record.isOverdue(today)) {
                    return false;
                }
            }
            if (borrowRecords.size() >= 3) {
                return false;
            }
            BorrowRecord newRecord = new BorrowRecord(today, new Date(today.getTime() + 7 * 24 * 60 * 60 * 1000), (Book) book);
            borrowRecords.add(newRecord);
            return true;
        }

        public boolean returnBook(String bookTitle, Date today) {
            for (BorrowRecord record : borrowRecords) {
                if (record.getBook().getTitle().equals(bookTitle)) {
                    borrowRecords.remove(record);
                    return true;
                }
            }
            return false;
        }

        public Date extendReturnDueDate(String bookTitle, Date today) {
            for (BorrowRecord record : borrowRecords) {
                if (record.getBook().getTitle().equals(bookTitle)) {
                    if (record.isOverdue(today)) {
                        return record.getReturnDue();
                    }
                    record.extendDueDate(today);
                    return record.getReturnDue();
                }
            }
            return null;
        }

        public List<String> listBorrowedBookTitles() {
            List<String> titles = new ArrayList<>();
            for (BorrowRecord record : borrowRecords) {
                titles.add(record.getBook().getTitle());
            }
            return titles;
        }

        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public String getSurname() {
            return surname;
        }

        public void setSurname(String surname) {
            this.surname = surname;
        }

        public List<BorrowRecord> getBorrowRecords() {
            return borrowRecords;
        }

        public void setBorrowRecords(List<BorrowRecord> borrowRecords) {
            this.borrowRecords = borrowRecords;
        }
    }

    public static class BorrowRecord {
        private Date borrowingDate;
        private Date returnDue;
        private Book book;

        public BorrowRecord(Date borrowingDate, Date returnDue, Book book) {
            this.borrowingDate = borrowingDate;
            this.returnDue = returnDue;
            this.book = book;
        }

        public Date extendDueDate(Date today) {
            if (today.before(returnDue)) {
                returnDue = new Date(today.getTime() + 7 * 24 * 60 * 60 * 1000);
            }
            return returnDue;
        }

        public boolean isOverdue(Date today) {
            return today.after(returnDue);
        }

        public Date getBorrowingDate() {
            return borrowingDate;
        }

        public void setBorrowingDate(Date borrowingDate) {
            this.borrowingDate = borrowingDate;
        }

        public Date getReturnDue() {
            return returnDue;
        }

        public void setReturnDue(Date returnDue) {
            this.returnDue = returnDue;
        }

        public Book getBook() {
            return book;
        }

        public void setBook(Book book) {
            this.book = book;
        }
    }

    public abstract static class Document {
        private String title;

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }
    }

    public static class Journal extends Document {
        private Date publicationDate;

        public Date getPublicationDate() {
            return publicationDate;
        }

        public void setPublicationDate(Date publicationDate) {
            this.publicationDate = publicationDate;
        }
    }

    public abstract static class Volume extends Document {
        private String author;

        public String getAuthor() {
            return author;
        }

        public void setAuthor(String author) {
            this.author = author;
        }
    }

    public static class Book extends Volume {
    }

    public static class Dictionary extends Volume {
    }

    public static class Comic extends Volume {
        private String recipientName;

        public String getRecipientName() {
            return recipientName;
        }

        public void setRecipientName(String recipientName) {
            this.recipientName = recipientName;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:28:05
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample2\src\FJC.java:69: 错误: 无法从静态上下文中引用非静态 变量 this
            for (Document doc : Library.this.documents) {
                                       ^
1 个错误
=== END COMPILE LOG ===*/
