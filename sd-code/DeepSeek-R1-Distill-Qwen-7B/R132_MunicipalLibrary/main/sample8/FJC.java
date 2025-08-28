import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.Date;

 class Library {
    private static final Set<Date> todaySet = new HashSet<>();

    private static class Document extends AbstractDocument {
        private String title;
        private String type;
        private String author; // for Volume
        private String recipient; // for BD

public Library() {
        }
        public Document(String title, String type, String author) {
            this.title = title;
            this.type = type;
            this.author = author;
        }

        public String getTitle() {
            return title;
        }

        public String getType() {
            return type;
        }

        public String getAuthor() {
            return author;
        }

        public String getRecipient() {
            return recipient;
        }
    }

    private static class Volume extends Document {
        private String author;

        public Volume(String title, String author) {
            super(title, "Volume", author);
        }

        public String getAuthor() {
            return author;
        }
    }

    private static class BD extends Document {
        private String recipient;

        public BD(String title, String recipient) {
            super(title, "BD", recipient);
        }

        public String getRecipient() {
            return recipient;
        }
    }

    private static class BorrowedBook {
        private Document document;
        private Date borrowDate;
        private Date dueDate;

        public BorrowedBook(Document doc, Date borrow, Date due) {
            this.document = doc;
            this.borrow = borrow;
            this.due = due;
        }

        public String getDocumentTitle() {
            return document.getTitle();
        }

        public String getBorrowDate() {
            return borrow;
        }

        public String getDueDate() {
            return due;
        }
    }

    private static class Member {
        private String name;
        private List<BorrowedBook> borrowedBooks;

        public Member(String name) {
            this.name = name;
            this.borrows = new ArrayList<>();
        }

        public boolean registerNewMember(String firstName, String lastName) {
            if (firstName == null || firstName.trim().isEmpty()) {
                return false;
            }
            if (lastName == null || lastName.trim().isEmpty()) {
                return false;
            }
            for (Member existing : members) {
                if (existing.getName().equalsIgnoreCase(name)) {
                    return false;
                }
            }
            return true;
        }

        public boolean borrow(String title) {
            if (title == null || title.trim().isEmpty()) {
                return false;
            }
            Set<Document> documents = documentCollection;
            Document doc = null;
            for (Document d : documents) {
                if (d.getTitle().equalsIgnoreCase(title)) {
                    doc = d;
                    break;
                }
            }
            if (doc == null) {
                return false;
            }

            String type = doc.getType();
            if (type != "Volume" && type != "BD") {
                return false;
            }

            int currentBorrows = member.borrows.size();
            if (currentBorrows >= 3) {
                return false;
            }

            for (BorrowedBook book : member.borrows) {
                if (book.getDocumentTitle().equalsIgnoreCase(title)) {
                    return false;
                }
            }

            Date today = new Date();
            BorrowedBook newBook = new BorrowedBook(doc, today, today.add(Calendar.SCHEDULED_TIME));
            member.borrows.add(newBook);
            documents.remove(doc);
            return true;
        }

        public boolean extendDueDate(String title, Date newDueDate) {
            if (title == null || title.trim().isEmpty()) {
                return false;
            }
            Set<Document> documents = documentCollection;
            Document doc = null;
            for (Document d : documents) {
                if (d.getTitle().equalsIgnoreCase(title)) {
                    doc = d;
                    break;
                }
            }
            if (doc == null) {
                return false;
            }

            String type = doc.getType();
            if (type != "Volume" && type != "BD") {
                return false;
            }

            Date currentDue = doc.due;
            if (newDueDate <= currentDue) {
                doc.due = newDueDate + Calendar.SCHEDULED_TIME;
                return true;
            } else {
                return false;
            }
        }

        public boolean returnBook(String title) {
            if (title == null || title.trim().isEmpty()) {
                return false;
            }
            Set<Document> documents = documentCollection;
            Document doc = null;
            for (Document d : documents) {
                if (d.getTitle().equalsIgnoreCase(title)) {
                    doc = d;
                    break;
                }
            }
            if (doc == null) {
                return false;
            }

            int currentBorrows = member.borrows.size();
            if (currentBorrows >= 3) {
                return false;
            }

            for (BorrowedBook book : member.borrows) {
                if (book.getDocumentTitle().equalsIgnoreCase(title)) {
                    member.borrows.remove(book);
                    documents.add(doc);
                    return true;
                }
            }
            return false;
        }

        public List<String> listBorrowedBooks() {
            List<String> titles = new ArrayList<>();
            for (BorrowedBook book : member.borrows) {
                titles.add(book.getDocumentTitle());
            }
            return titles;
        }
    }

    private static final Set<Date> documentCollection = new HashSet<>();
}s) {
                titles.add(book.getDocumentTitle());
            }
            return titles;
        }
    }

    private static final Set<Date> documentCollection = new HashSet<>();
}
/*=== COMPILE LOG ===
2025-06-29 17:36:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:9: 错误: 找不到符号
    private static class Document extends AbstractDocument {
                                          ^
  符号:   类 AbstractDocument
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:7: 错误: 找不到符号
    private static final Set<Date> todaySet = new HashSet<>();
                                                  ^
  符号:   类 HashSet
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:69: 错误: 找不到符号
            this.borrow = borrow;
                ^
  符号: 变量 borrow
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:70: 错误: 找不到符号
            this.due = due;
                ^
  符号: 变量 due
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:78: 错误: 找不到符号
            return borrow;
                   ^
  符号:   变量 borrow
  位置: 类 BorrowedBook
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:82: 错误: 找不到符号
            return due;
                   ^
  符号:   变量 due
  位置: 类 BorrowedBook
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:92: 错误: 找不到符号
            this.borrows = new ArrayList<>();
                ^
  符号: 变量 borrows
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:102: 错误: 找不到符号
public Document() {
            }
            for (Member existing : members) {
                                   ^
  符号:   变量 members
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:103: 错误: 找不到符号
                if (existing.getName().equalsIgnoreCase(name)) {
                            ^
  符号:   方法 getName()
  位置: 类型为Member的变量 existing
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:114: 错误: 不兼容的类型: Set<Date>无法转换为Set<Document>
            Set<Document> documents = documentCollection;
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:131: 错误: 程序包member不存在
            int currentBorrows = member.borrows.size();
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:136: 错误: 找不到符号
            for (BorrowedBook book : member.borrows) {
                                     ^
  符号:   变量 member
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:143: 错误: 找不到符号
            BorrowedBook newBook = new BorrowedBook(doc, today, today.add(Calendar.SCHEDULED_TIME));
                                                                          ^
  符号:   变量 Calendar
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:144: 错误: 程序包member不存在
            member.borrows.add(newBook);
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:153: 错误: 不兼容的类型: Set<Date>无法转换为Set<Document>
            Set<Document> documents = documentCollection;
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:170: 错误: 找不到符号
            Date currentDue = doc.due;
                                 ^
  符号:   变量 due
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:171: 错误: 二元运算符 '<=' 的操作数类型错误
            if (newDueDate <= currentDue) {
                           ^
  第一个类型:  Date
  第二个类型: Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:172: 错误: 找不到符号
                doc.due = newDueDate + Calendar.SCHEDULED_TIME;
                   ^
  符号:   变量 due
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:172: 错误: 找不到符号
                doc.due = newDueDate + Calendar.SCHEDULED_TIME;
                                       ^
  符号:   变量 Calendar
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:183: 错误: 不兼容的类型: Set<Date>无法转换为Set<Document>
            Set<Document> documents = documentCollection;
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:195: 错误: 程序包member不存在
            int currentBorrows = member.borrows.size();
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:200: 错误: 找不到符号
            for (BorrowedBook book : member.borrows) {
                                     ^
  符号:   变量 member
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:202: 错误: 程序包member不存在
                    member.borrows.remove(book);
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:212: 错误: 找不到符号
            for (BorrowedBook book : member.borrows) {
                                     ^
  符号:   变量 member
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:219: 错误: 找不到符号
    private static final Set<Date> documentCollection = new HashSet<>();
                                                            ^
  符号:   类 HashSet
  位置: 类 Library
25 个错误
=== END COMPILE LOG ===*/
