import java.util.Date;
import java.util.List;
import java.util.Set;

 class Library {
    private Set<Member> members;
    private Set<Document> documents;

    public Library() {
        this.members = new HashSet<>();
        this.documents = new HashSet<>();
    }

    public Set<Member> getMembers() {
        return members;
    }

    public void setMembers(Set<Member> members) {
        this.members = members;
    }

    public Set<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(Set<Document> documents) {
        this.documents = documents;
    }

    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.isEmpty() || surname == null || surname.isEmpty()) {
            return false;
        }
        String fullName = firstName + " " + surname;
        for (Member m : members) {
            if (m.getFirstName() + " " + m.getSurname().equals(fullName)) {
                return false;
            }
        }
        Member newMember = new Member(firstName, surname);
        members.add(newMember);
        return true;
    }

    public void addDocument<Document>(Document doc) {
        if (this.documents.contains(doc)) {
            throw new IllegalStateException("Document already exists in library.");
        }
        documents.add(doc);
    }
}

public abstract class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords;

    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowRecords = new ArrayList<>();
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

    public void setBorrowRecords(List<BorrowRecord> newBorrowRecords) {
        this.borrowRecords = newBorrowRecords;
    }

    public boolean borrowBook<Document>(Document doc) {
        if (!(doc instanceof Book)) {
            return false;
        }
        if (borrowRecords.size() >= 3) {
            return false;
        }
        if (!documents.contains(doc)) {
            return false;
        }
        BorrowRecord newRecord = new BorrowRecord(currentDate(), doc);
        borrowRecords.add(newRecord);
        return true;
    }

    public boolean returnBook<Document>(Document doc) {
        if (!borrowRecords.contains(new BorrowRecord(new Date(), doc))) {
            return false;
        }
        for (BorrowRecord br : borrowRecords) {
            if (br.getBook().equals(doc)) {
                borrowRecords.remove(br);
                return true;
            }
        }
        return false;
    }

    public BorrowRecord extendReturnDueDate(Date today) {
        if (isOverdue(today)) {
            return dueDate();
        }
        dueDate(today);
        return dueDate();
    }

    public boolean isOverdue(Date today) {
        return today > getReturnDue();
    }

    public Date getReturnDue() {
        return returnDue;
    }

    public void setReturnDue(Date returnDue) {
        this.returnDue = returnDue;
    }

    public Date getBorrowingDate() {
        return borrowingDate;
    }

    public void setBorrowingDate(Date borrowingDate) {
        this.borrowningDate = borrowingDate;
    }

    public void listBorrowedBookTitles() {
        return borrowRecords.stream().map(BorrowRecord::getBook::getTitle()).collect(Collectors.toList());
    }

    public void setBorrowRecords(List<BorrowRecord> newBorrowRecords) {
        this.borrowRecords = newBorrowRecords;
    }
}

 interface Document {
    public String getTitle();
    public void setTitle(String title);
}

public abstract class Volume extends Document {
    public Volume(String author) {
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

 class Book extends Volume {
}

 class Dictionary extends Volume {
    public Dictionary(String recipientName) {
        this.recipientName = recipientName;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }
}

 class Journal extends Document {
    public Journal(String publicationDate) {
        this	publicationDate = publicationDate;
    }

    public String getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(String publicationDate) {
        this	publicationDate = publicationDate;
    }
}

 class BorrowRecord {
    private Date borrowingDate;
    private Date returnDue;
    private Document book;

    public BorrowRecord(Date borrowingDate, Document book) {
        this.borrowningDate = borrowingDate;
        this.book = book;
        this.returnDue = new Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000);
    }

    public Date getBorrowingDate() {
        return borrowingDate;
    }

    public void setBorrowingDate(Date borrowingDate) {
        this.borrowningDate = borrowingDate;
    }

    public Date getReturnDue() {
        return returnDue;
    }

    public void setReturnDue(Date returnDue) {
        this.returnDue = returnDue;
    }

    public Document getBook() {
        return book;
    }

    public void setBook(Document book) {
        this.book = book;
    }

    public boolean isOverdue(Date today) {
        return today > getReturnDue();
    }

    public Date getDueDate() {
        return returnDue;
    }

    public void dueDate(Date newDueDate) {
        if (isOverdue(newDueDate)) {
            return;
        }
        returnDue = newDueDate;
    }

    public void extendDueDate(Date today) {
        if (isOverdue(today)) {
            return dueDate(today);
        }
        Date newDue = new Date(today + 7 * 24 * 60 * 60 * 1000);
        return newDue;
    }
}

 class Member extends AbstractMember {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords;

    public Member(String firstName, String surname) {
        super(firstName, surname);
        this.borrowRecords = new ArrayList<>();
    }

    public void listBorrowedBookTitles() {
        return borrowRecords.stream().map(BorrowRecord::getBook::getTitle()).collect(Collectors.toList());
    }

    public void setBorrowingDate(Date borrowingDate) {
        super.setBorrowingDate(borrowingDate);
    }

    public void setReturnDue(Date returnDue) {
        super.setReturnDue(returnDue);
    }

    public void setBorrowRecords(List<BorrowRecord> newBorrowRecords) {
        super.setBorrowRecords(newBorrowRecords);
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:08:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:45: 错误: 需要'('
    public void addDocument<Document>(Document doc) {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:45: 错误: 非法的类型开始
    public void addDocument<Document>(Document doc) {
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:88: 错误: 需要';'
    public boolean borrowBook<Document>(Document doc) {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:88: 错误: 非法的类型开始
    public boolean borrowBook<Document>(Document doc) {
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:103: 错误: 需要';'
    public boolean returnBook<Document>(Document doc) {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:103: 错误: 非法的类型开始
    public boolean returnBook<Document>(Document doc) {
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:145: 错误: 需要')'或','
        return borrowRecords.stream().map(BorrowRecord::getBook::getTitle()).collect(Collectors.toList());
                                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:191: 错误: 不是语句
        this	publicationDate = publicationDate;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:191: 错误: 需要';'
        this	publicationDate = publicationDate;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:199: 错误: 不是语句
        this	publicationDate = publicationDate;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:199: 错误: 需要';'
        this	publicationDate = publicationDate;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:273: 错误: 需要')'或','
        return borrowRecords.stream().map(BorrowRecord::getBook::getTitle()).collect(Collectors.toList());
                                                                         ^
12 个错误
=== END COMPILE LOG ===*/
