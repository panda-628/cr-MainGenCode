import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.text.SimpleDateFormat;
import java.util.Date;

 class LibrarySystem {
    
    private static final String DEFAULT_DATE_FORMAT = "yyyy-MM-dd";
    private static final SimpleDateFormat sdf = new SimpleDateFormat(DEFAULT_DATE_FORMAT);

    // Member class
 class Member {
        private String firstName;
        private String lastName;
        private List<BorrowedBooks> borrowedBooks;

public LibrarySystem() {
        }
        public Member(String firstName, String lastName) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.borrowedBooks = new ArrayList<>();
            if (isValidName(firstName, lastName)) {
                addToSystem();
            }
        }

        private boolean isValidName(String first, String last) {
            if (first == null || first.trim().isEmpty() || last == null || last.trim().isEmpty()) {
                return false;
            }
            String fullName = first + " " + last;
            if (fullName == null || fullName.trim().isEmpty()) {
                return false;
            }
            return !fullName.matches("^[a-zA-Z0-9\\- ]+$");
        }

        boolean checkName(String newName) {
            if (!isValidName(newName.firstName, newName.lastName)) {
                return false;
            }
            String existingName = getFullName();
            return !exists(existingName);
        }

        String getFullName() {
            return firstName + " " + lastName;
        }

        boolean exists(String name) {
            return containsKey(name);
        }

        @Override
        public String toString() {
            return String.format("Member %s %s", firstName, lastName);
        }
    }

    // Document class
 interface Document {
        boolean isBook();
        String getTitle();
        String getAuthor();
        String getRecipient();
    }

    // Book class
 class Book extends Document {
        private String title;
        private String author;

        public Book(String title, String author) {
            this.title = title;
            this.author = author;
        }

        @Override
        public String getTitle() {
            return title;
        }

        public boolean isBook() {
            return true;
        }

        public String getAuthor() {
            return author;
        }

        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }
    }

    // BorrowedBooks class
 class BorrowedBooks {
        private Map<String, List<Book>> map;

        public BorrowedBooks() {
            this.map = new HashMap<>();
        }

        void addBook(String memberId, Book book) {
            map.putIfAbsent(memberId, new ArrayList<>());
            map.get(memberId).add(book);
        }

        List<Book> getBooks(String memberId) {
            return map.getOrDefault(memberId, new ArrayList<>());
        }

        void removeBook(String memberId, Book book) {
            List<Book> books = getBooks(memberId);
            books.removeIf((b) -> b.getTitle().equals(book.getTitle()));
        }

        void removeAllBooks(String memberId) {
            List<Book> books = getBooks(memberId);
            books.clear();
        }

        public static void addToSystem() {
            // Implementation for adding new members
        }
    }

    // Member registration
    public static boolean registerNewMember(String firstName, String lastName) {
        return !Member.checkName(firstName, lastName);
    }

    // Borrow a book
    public static boolean borrowBook(Member member, Book book) {
        if (!member.checkName(firstName, lastName)) {
            return false;
        }
        if (book.isBook()) {
            member.borrowedBooks.add(book);
            member.borrowedBooks.addFirst();
            return true;
        }
        return false;
    }

    // Extend due date
    public static Date extendDueDate(Date dueDate) {
        if (dateBeforeDue(sdf.parseToString(currentDate()), dueDate)) {
            return addDays(dueDate, 7);
        }
        return null;
    }

    // Return a book
    public static boolean returnBook(Member member, Book book) {
        if (member.borrowedBooks.contains(book)) {
            member.borrowedBooks.remove(book);
            return true;
        }
        return false;
    }

    // List borrowed books
    public static List<String> listBorrowedBooks(Member member) {
        return member.borrowedBooks.stream()
                .mapToInt(b -> b.getTitle().hashCode())
                .collect(Collectors.toList());
    }

    // Helper methods
    private static Date parseCurrentDate() {
        return sdf.parse(sdf.format(new java.util.Date()));
    }

    private static boolean dateBeforeDue(Date currentDate, Date dueDate) {
        return currentDate.compareTo(dueDate) <= 0;
    }

    private static Date addDays(Date date, int days) {
        SimpleDateFormat sdf = new SimpleDateFormat(DEFAULT_DATE_FORMAT);
        java.util.Date manipulatedDate = sdf.parse(sdf.format(date) + days);
        return sdf.parse(manipulatedDate);
    }
}rse(sdf.format(date) + days);
        return sdf.parse(manipulatedDate);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:34:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:70: 错误: 此处不需要接口
 class Book extends Document {
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:92: 错误: 已在类 LibrarySystem.Book中定义了方法 getTitle()
public Book() {
        }
        public String getTitle() {
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:96: 错误: 已在类 LibrarySystem.Book中定义了方法 getAuthor()
        public String getAuthor() {
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:24: 错误: 找不到符号
                addToSystem();
                ^
  符号:   方法 addToSystem()
  位置: 类 LibrarySystem.Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:40: 错误: 找不到符号
            if (!isValidName(newName.firstName, newName.lastName)) {
                                    ^
  符号:   变量 firstName
  位置: 类型为String的变量 newName
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:40: 错误: 找不到符号
            if (!isValidName(newName.firstName, newName.lastName)) {
                                                       ^
  符号:   变量 lastName
  位置: 类型为String的变量 newName
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:52: 错误: 找不到符号
            return containsKey(name);
                   ^
  符号:   方法 containsKey(String)
  位置: 类 LibrarySystem.Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:79: 错误: 方法不会覆盖或实现超类型的方法
        @Override
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:135: 错误: 无法将类 LibrarySystem.Member中的方法 checkName应用到给定类型;
        return !Member.checkName(firstName, lastName);
                      ^
  需要: String
  找到:    String,String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:140: 错误: 找不到符号
        if (!member.checkName(firstName, lastName)) {
                              ^
  符号:   变量 firstName
  位置: 类 LibrarySystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:140: 错误: 找不到符号
        if (!member.checkName(firstName, lastName)) {
                                         ^
  符号:   变量 lastName
  位置: 类 LibrarySystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:144: 错误: 不兼容的类型: LibrarySystem.Book无法转换为LibrarySystem.BorrowedBooks
            member.borrowedBooks.add(book);
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:145: 错误: 无法将接口 List<E>中的方法 addFirst应用到给定类型;
            member.borrowedBooks.addFirst();
                                ^
  需要: LibrarySystem.BorrowedBooks
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
  其中, E是类型变量:
    E扩展已在接口 List中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:153: 错误: 找不到符号
        if (dateBeforeDue(sdf.parseToString(currentDate()), dueDate)) {
                                            ^
  符号:   方法 currentDate()
  位置: 类 LibrarySystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:171: 错误: 找不到符号
                .mapToInt(b -> b.getTitle().hashCode())
                                ^
  符号:   方法 getTitle()
  位置: 类型为LibrarySystem.BorrowedBooks的变量 b
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:172: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 LibrarySystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:187: 错误: 不兼容的类型: Date无法转换为String
        return sdf.parse(manipulatedDate);
                         ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
17 个错误
=== END COMPILE LOG ===*/
