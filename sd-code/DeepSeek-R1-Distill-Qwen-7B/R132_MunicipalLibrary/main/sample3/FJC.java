import java.util.*;

 class Member {
    private String firstName;
    private String lastName;

public Member() {
    }
    public Member(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public boolean isValidName() {
        if (firstName == null || firstName.isEmpty() || firstName.trim().isEmpty() ||
            lastName == null || lastName.isEmpty() || lastName.trim().isEmpty()) {
            return false;
        }
        return true;
    }
}

 class Document {
    private String title;
    private String type;
    private String recipient;

public Document() {
    }
    public Document(String title, String type, String recipient) {
        this.title = title;
        this.type = type;
        this.recipient = recipient;
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public String getRecipient() {
        return recipient;
    }
}

 class Book extends Document {
    private String author;

public Book() {
    }
    public Book(String title, String author) {
        super(title, "book", null);
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getDueDate() {
        return dueDate;
    }
}

 class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();
    private Map<Member, List<Document>> borrowedBooks = new HashMap<>();

public Library() {
    }
    public void register(Member newMember) {
        if (!newMember.isValidName()) {
            return false;
        }
        members.add(newMember);
        return true;
    }

    public boolean borrow(String title) {
        Document document = getDocumentByTitle(title);
        if (document == null) {
            return false;
        }
        if (!document instanceof Book) {
            return false;
        }
        Member currentMember = getActiveMember();
        if (currentMember == null || currentMember.getBorrowedCount() >= 3) {
            return false;
        }
        if (!members.contains(currentMember)) {
            return false;
        }
        currentMember.getBorrowedBooks().add(document);
        document.setBorrowDate(date());
        document.setDueDate(date() + 7);
        documents.remove(document);
        return true;
    }

    public boolean extendDue(String title) {
        Document document = getDocumentByTitle(title);
        if (document == null || !document instanceof Book) {
            return false;
        }
        Member currentMember = getActiveMember();
        if (currentMember == null) {
            return false;
        }
        if (currentMember.getBorrowedCount() >= 3) {
            return false;
        }
        if (!members.contains(currentMember)) {
            return false;
        }
        if (document.getDueDate() > date()) {
            return false;
        }
        currentMember.getBorrowedBooks().add(document);
        document.setDueDate(document.getDueDate() + 7);
        return true;
    }

    public boolean returnBook(String title) {
        Document document = getDocumentByTitle(title);
        if (document == null || !document instanceof Book) {
            return false;
        }
        Member currentMember = getActiveMember();
        if (currentMember == null) {
            return false;
        }
        if (!currentMember.getBorrowedBooks().contains(document)) {
            return false;
        }
        if (document.getDueDate() > date()) {
            return false;
        }
        currentMember.getBorrowedBooks().remove(document);
        document.setBorrowDate(null);
        document.setDueDate(null);
        documents.remove(document);
        return true;
    }

    private String date() {
        return java.util.Date().toString();
    }

    private String getDocumentByTitle(String title) {
        return documents.stream().filter(d -> d.getTitle().equals(title)).findFirst().orElse(null);
    }

    private Member getActiveMember() {
        return members.stream().findFirst().orElse(null);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:36:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:70: 错误: title 在 Document 中是 private 访问控制
        return title;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:78: 错误: 找不到符号
        return dueDate;
               ^
  符号:   变量 dueDate
  位置: 类 Book
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:89: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:92: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:96: 错误: 不兼容的类型: String无法转换为Document
        Document document = getDocumentByTitle(title);
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:100: 错误: 一元运算符 '!' 的操作数类型Document错误
        if (!document instanceof Book) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:104: 错误: 找不到符号
        if (currentMember == null || currentMember.getBorrowedCount() >= 3) {
                                                  ^
  符号:   方法 getBorrowedCount()
  位置: 类型为Member的变量 currentMember
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:110: 错误: 找不到符号
        currentMember.getBorrowedBooks().add(document);
                     ^
  符号:   方法 getBorrowedBooks()
  位置: 类型为Member的变量 currentMember
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:111: 错误: 找不到符号
        document.setBorrowDate(date());
                ^
  符号:   方法 setBorrowDate(String)
  位置: 类型为Document的变量 document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:112: 错误: 找不到符号
        document.setDueDate(date() + 7);
                ^
  符号:   方法 setDueDate(String)
  位置: 类型为Document的变量 document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:118: 错误: 不兼容的类型: String无法转换为Document
        Document document = getDocumentByTitle(title);
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:119: 错误: 一元运算符 '!' 的操作数类型Document错误
        if (document == null || !document instanceof Book) {
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:126: 错误: 找不到符号
        if (currentMember.getBorrowedCount() >= 3) {
                         ^
  符号:   方法 getBorrowedCount()
  位置: 类型为Member的变量 currentMember
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:132: 错误: 找不到符号
        if (document.getDueDate() > date()) {
                    ^
  符号:   方法 getDueDate()
  位置: 类型为Document的变量 document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:135: 错误: 找不到符号
        currentMember.getBorrowedBooks().add(document);
                     ^
  符号:   方法 getBorrowedBooks()
  位置: 类型为Member的变量 currentMember
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:136: 错误: 找不到符号
        document.setDueDate(document.getDueDate() + 7);
                                    ^
  符号:   方法 getDueDate()
  位置: 类型为Document的变量 document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:141: 错误: 不兼容的类型: String无法转换为Document
        Document document = getDocumentByTitle(title);
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:142: 错误: 一元运算符 '!' 的操作数类型Document错误
        if (document == null || !document instanceof Book) {
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:149: 错误: 找不到符号
        if (!currentMember.getBorrowedBooks().contains(document)) {
                          ^
  符号:   方法 getBorrowedBooks()
  位置: 类型为Member的变量 currentMember
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:152: 错误: 找不到符号
        if (document.getDueDate() > date()) {
                    ^
  符号:   方法 getDueDate()
  位置: 类型为Document的变量 document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:155: 错误: 找不到符号
        currentMember.getBorrowedBooks().remove(document);
                     ^
  符号:   方法 getBorrowedBooks()
  位置: 类型为Member的变量 currentMember
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:156: 错误: 找不到符号
        document.setBorrowDate(null);
                ^
  符号:   方法 setBorrowDate(<空值>)
  位置: 类型为Document的变量 document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:157: 错误: 找不到符号
        document.setDueDate(null);
                ^
  符号:   方法 setDueDate(<空值>)
  位置: 类型为Document的变量 document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:163: 错误: 找不到符号
        return java.util.Date().toString();
                   ^
  符号:   类 util
  位置: 程序包 java
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample3\src\FJC.java:167: 错误: 不兼容的类型: Document无法转换为String
        return documents.stream().filter(d -> d.getTitle().equals(title)).findFirst().orElse(null);
                                                                                            ^
25 个错误
=== END COMPILE LOG ===*/
