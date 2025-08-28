import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;

 class Library {
    private Set<Member> members = new HashMap<>();
    private Set<Document> documents = new HashMap<>();

    public void registerMember(String firstName, String surname) {
        if (firstName == null || firstName.isEmpty() || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid first name");
        }
        if (surname == null || surname.isEmpty() || surname.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid surname");
        }
        if (members.containsKey(new Member(firstName, surname))) {
            throw new IllegalArgumentException("Member already exists");
        }
        members.put(new Member(firstName, surname), null);
    }

    public void addDocument(Document doc) {
        documents.put(null, doc);
    }

    public void getMembers() {
        return members.values().stream().collect(Collectors.toList());
    }

    public void setMembers(List<Member> membersList) {
        members.put(null, membersList);
    }

    public void getDocuments() {
        return documents.values().stream().collect(Collectors.toList());
    }

    public void setDocuments(List<Document> documentsList) {
        documents.put(null, documentsList);
    }

    private Document findDocumentByTitle(String title) {
        return documents.values().stream()
                .filter(doc -> doc.getTitle().equals(title))
                .findFirst();
    }
}

 class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords;

    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowRecords = new ArrayList<>();
    }

    public void borrowBook(String bookTitle, Date today) {
        Document book = findDocumentByTitle(bookTitle);
        if (book == null) {
            throw new IllegalArgumentException("Book not found");
        }
        if (borrowRecords.size() >= 3) {
            throw new IllegalArgumentException("Maximum 3 borrows allowed");
        }
        BorrowRecord existingBorrow = borrowRecords.stream()
                .filter(br -> br.getBook().getTitle().equals(bookTitle))
                .findFirst();
        if (existingBorrow == null) {
            BorrowRecord newBorrow = new BorrowRecord(today, today.plusDays(7));
            newBorrow.setBook(book);
            borrowRecords.add(newBorrow);
            return;
        } else {
            throw new IllegalArgumentException("Member already owns this book");
        }
    }

    public void returnBook(String bookTitle, Date today) {
        BorrowRecord existingBorrow = borrowRecords.stream()
                .filter(br -> br.getBook().getTitle().equals(bookTitle))
                .findFirst();
        if (existingBorrow == null) {
            throw new IllegalArgumentException("Member does not own this book");
        }
        if (existingBorrow.getDueDate().isBefore(today)) {
            throw new IllegalArgumentException("Return after due date");
        }
        existingBorrow.setDueDate(existingBorrow.getDueDate().plusDays(7));
        findDocumentByTitle(bookTitle).remove();
        borrowRecords.clear();
    }

    public boolean isBorrowed(String bookTitle) {
        return borrowRecords.stream()
                .anyMatch(br -> br.getBook().getTitle().equals(bookTitle));
    }

    public List<String> listBorrowedBookTitles() {
        return borrowRecords.stream()
                .map(br -> br.getBook().getTitle())
                .collect(Collectors.toList());
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public List<BorrowRecord> getBorrowRecords() { return borrowRecords; }
    public void setBorrowRecords(List<BorrowRecord> records) { borrowRecords = records; }
}

 class BorrowRecord {
    private Book book;
    private Date borrowDate;
    private Date dueDate;

    public BorrowRecord(Book book, Date borrowDate, Date dueDate) {
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Date getBorrowingDate() { return borrowDate; }
    public Date getReturnDueDate() { return dueDate; }
    public Date getDueDate() { return dueDate; }
    public Date getBorrowingDate() { return borrowDate; }

    public void extendDueDate(Date newDate) {
        dueDate = newDate.plusDays(7);
    }

    public boolean isOverdue(Date today) {
        return dueDate.isAfter(today);
    }

    public void setBorrowingDate(Date newBorrowDate) { borrowDate = newBorrowDate; }
    public void setReturnDueDate(Date newReturnDueDate) { dueDate = newReturnDueDate; }
    public void setDueDate(Date newDueDate) { dueDate = newDueDate; }
}

 class Document implements Serializable {
    private String title;

    public Document(String title) {
        this.title = title;
    }

    public String getTitle() { return title; }
}
/*=== COMPILE LOG ===
2025-06-29 03:09:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:146: 错误: 找不到符号
 class Document implements Serializable {
                           ^
  符号: 类 Serializable
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:62: 错误: 找不到符号
    public void borrowBook(String bookTitle, Date today) {
                                             ^
  符号:   类 Date
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:83: 错误: 找不到符号
    public void returnBook(String bookTitle, Date today) {
                                             ^
  符号:   类 Date
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:118: 错误: 找不到符号
    private Book book;
            ^
  符号:   类 Book
  位置: 类 BorrowRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:119: 错误: 找不到符号
    private Date borrowDate;
            ^
  符号:   类 Date
  位置: 类 BorrowRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:120: 错误: 找不到符号
    private Date dueDate;
            ^
  符号:   类 Date
  位置: 类 BorrowRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:122: 错误: 找不到符号
    public BorrowRecord(Book book, Date borrowDate, Date dueDate) {
                        ^
  符号:   类 Book
  位置: 类 BorrowRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:122: 错误: 找不到符号
    public BorrowRecord(Book book, Date borrowDate, Date dueDate) {
                                   ^
  符号:   类 Date
  位置: 类 BorrowRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:122: 错误: 找不到符号
    public BorrowRecord(Book book, Date borrowDate, Date dueDate) {
                                                    ^
  符号:   类 Date
  位置: 类 BorrowRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:128: 错误: 找不到符号
    public Date getBorrowingDate() { return borrowDate; }
           ^
  符号:   类 Date
  位置: 类 BorrowRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:129: 错误: 找不到符号
    public Date getReturnDueDate() { return dueDate; }
           ^
  符号:   类 Date
  位置: 类 BorrowRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:130: 错误: 找不到符号
    public Date getDueDate() { return dueDate; }
           ^
  符号:   类 Date
  位置: 类 BorrowRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:131: 错误: 找不到符号
    public Date getBorrowingDate() { return borrowDate; }
           ^
  符号:   类 Date
  位置: 类 BorrowRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:133: 错误: 找不到符号
    public void extendDueDate(Date newDate) {
                              ^
  符号:   类 Date
  位置: 类 BorrowRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:137: 错误: 找不到符号
    public boolean isOverdue(Date today) {
                             ^
  符号:   类 Date
  位置: 类 BorrowRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:141: 错误: 找不到符号
    public void setBorrowingDate(Date newBorrowDate) { borrowDate = newBorrowDate; }
                                 ^
  符号:   类 Date
  位置: 类 BorrowRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:142: 错误: 找不到符号
    public void setReturnDueDate(Date newReturnDueDate) { dueDate = newReturnDueDate; }
                                 ^
  符号:   类 Date
  位置: 类 BorrowRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:143: 错误: 找不到符号
    public void setDueDate(Date newDueDate) { dueDate = newDueDate; }
                           ^
  符号:   类 Date
  位置: 类 BorrowRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:8: 错误: 不兼容的类型: 无法推断HashMap<>的类型参数
    private Set<Member> members = new HashMap<>();
                                             ^
    原因: 不存在类型变量K,V的实例, 以使HashMap<K,V>与Set<Member>一致
  其中, K,V是类型变量:
    K扩展已在类 HashMap中声明的Object
    V扩展已在类 HashMap中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:9: 错误: 不兼容的类型: 无法推断HashMap<>的类型参数
    private Set<Document> documents = new HashMap<>();
                                                 ^
    原因: 不存在类型变量K,V的实例, 以使HashMap<K,V>与Set<Document>一致
  其中, K,V是类型变量:
    K扩展已在类 HashMap中声明的Object
    V扩展已在类 HashMap中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:18: 错误: 找不到符号
        if (members.containsKey(new Member(firstName, surname))) {
                   ^
  符号:   方法 containsKey(Member)
  位置: 类型为Set<Member>的变量 members
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:21: 错误: 找不到符号
        members.put(new Member(firstName, surname), null);
               ^
  符号:   方法 put(Member,<空值>)
  位置: 类型为Set<Member>的变量 members
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:25: 错误: 找不到符号
        documents.put(null, doc);
                 ^
  符号:   方法 put(<空值>,Document)
  位置: 类型为Set<Document>的变量 documents
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:29: 错误: 不兼容的类型: 意外的返回值
        return members.values().stream().collect(Collectors.toList());
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:29: 错误: 找不到符号
        return members.values().stream().collect(Collectors.toList());
                      ^
  符号:   方法 values()
  位置: 类型为Set<Member>的变量 members
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:29: 错误: 找不到符号
        return members.values().stream().collect(Collectors.toList());
                                                 ^
  符号:   变量 Collectors
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:33: 错误: 找不到符号
        members.put(null, membersList);
               ^
  符号:   方法 put(<空值>,List<Member>)
  位置: 类型为Set<Member>的变量 members
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:37: 错误: 不兼容的类型: 意外的返回值
        return documents.values().stream().collect(Collectors.toList());
                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:37: 错误: 找不到符号
        return documents.values().stream().collect(Collectors.toList());
                        ^
  符号:   方法 values()
  位置: 类型为Set<Document>的变量 documents
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:37: 错误: 找不到符号
        return documents.values().stream().collect(Collectors.toList());
                                                   ^
  符号:   变量 Collectors
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:41: 错误: 找不到符号
        documents.put(null, documentsList);
                 ^
  符号:   方法 put(<空值>,List<Document>)
  位置: 类型为Set<Document>的变量 documents
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:45: 错误: 找不到符号
        return documents.values().stream()
                        ^
  符号:   方法 values()
  位置: 类型为Set<Document>的变量 documents
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:63: 错误: 找不到符号
        Document book = findDocumentByTitle(bookTitle);
                        ^
  符号:   方法 findDocumentByTitle(String)
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:71: 错误: 找不到符号
                .filter(br -> br.getBook().getTitle().equals(bookTitle))
                                ^
  符号:   方法 getBook()
  位置: 类型为BorrowRecord的变量 br
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:72: 错误: 不兼容的类型: Optional<BorrowRecord>无法转换为BorrowRecord
                .findFirst();
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:75: 错误: 找不到符号
            newBorrow.setBook(book);
                     ^
  符号:   方法 setBook(Document)
  位置: 类型为BorrowRecord的变量 newBorrow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:85: 错误: 找不到符号
                .filter(br -> br.getBook().getTitle().equals(bookTitle))
                                ^
  符号:   方法 getBook()
  位置: 类型为BorrowRecord的变量 br
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:86: 错误: 不兼容的类型: Optional<BorrowRecord>无法转换为BorrowRecord
                .findFirst();
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:94: 错误: 找不到符号
        findDocumentByTitle(bookTitle).remove();
        ^
  符号:   方法 findDocumentByTitle(String)
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:100: 错误: 找不到符号
                .anyMatch(br -> br.getBook().getTitle().equals(bookTitle));
                                  ^
  符号:   方法 getBook()
  位置: 类型为BorrowRecord的变量 br
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:105: 错误: 找不到符号
                .map(br -> br.getBook().getTitle())
                             ^
  符号:   方法 getBook()
  位置: 类型为BorrowRecord的变量 br
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:106: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Member
42 个错误
=== END COMPILE LOG ===*/
