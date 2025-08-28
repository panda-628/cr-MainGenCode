import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Calendar;
import java.util.concurrentRandom;

import static java.util.Date.SimpleDateFormat;
import static java.util.Calendar CalendarConstants;

 class LibraryManager {

    private static final String DEFAULT_DATE_FORMAT = "yyyy-MM-dd";

public LibraryManager() {
    }
    public static Date parseDueDate(String dateStr) {
        if (dateStr == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(CalendarConstants defaultTimeZone);
        calendar.setTimeFromGMT(dateStr);
        return calendar.toDate();
    }

    public static String formatDueDate(Calendar calendar) {
        SimpleDateFormat sdf = new SimpleDateFormat(DEFAULT_DATE_FORMAT);
        return sdf.format(calendar);
    }

    public static String parseStringToTimestamp(String str) {
        if (str == null) {
            return null;
        }
        return Date.parse(str);
    }

    public static java.util.Date formatToTimestamp(Calendar calendar) {
        Calendar newCalendar = Calendar.getInstance();
        newCalendar.setTime(calendar.getTimeInMillis());
        return newCalendar;
    }

    public static java.util.Date parseStringToTimestamp(String str) {
        if (str == null) {
            return null;
        }
        return Date.parse(str);
    }

    public static java.util.Date parseTimestampToString(Date date) {
        if (date == null) {
            return null;
        }
        Calendar calendar = date.getTimeZone(CalendarConstants defaultTimeZone);
        return calendar.format(DEFAULT_DATE_FORMAT);
    }

 class Member {
        private String firstName;
        private String lastName;
        private String memberId;

        public Member(String firstName, String lastName, String memberId) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.memberId = memberId;
        }

        public String getFirstName() { return firstName; }

        public String getLastName() { return lastName; }

        public String getMemberId() { return memberId; }

        public boolean isMember(String firstName, String lastName) {
            return this.firstName.equals(firstName) && this.lastName.equals(lastName);
        }

        public boolean isValidMember(String firstName, String lastName) {
            if (firstName == null || firstName.isEmpty() || firstName.trim().isEmpty()) {
                return false;
            }
            if (lastName == null || lastName.isEmpty() || lastName.trim().isEmpty()) {
                return false;
            }
            return true;
        }

        public boolean registerMember(String firstName, String lastName) {
            if (!isValidMember(firstName, lastName)) {
                return false;
            }
            // Implementation for registration
            return true;
        }

        public static boolean registerMember(String firstName, String lastName) {
            if (!isValidMember(firstName, lastName)) {
                return false;
            }
            // Implementation for registration
            return true;
        }

        public static boolean registerMember(String firstName, String lastName) {
            if (!isValidMember(firstName, lastName)) {
                return false;
            }
            return true;
        }

        public static boolean registerMember(String firstName, String lastName) {
            if (!isValidMember(firstName, lastName)) {
                return false;
            }
            return true;
        }
    }

 class Document {
        private String title;
        private String author;
        private String recipient;

        public Document(String title, String author, String recipient) {
            this.title = title;
            this.author = author;
            this.recipient = recipient;
        }

        public String getTitle() { return title; }

        public String getAuthor() { return author; }

        public String getRecipient() { return recipient; }

        public String getTitle() { return title; }

        public String getTitle() { return title; }

        public String getTitle() { return title; }

        public String getTitle() { return title; }

        public String getTitle() { return title; }
    }

 class BorrowedBooks {
        private Map<String, Map<String, BorrowedBook>> memberBorrowedBooks;

        public BorrowedBooks() {
            memberBorrowedBooks = new HashMap<>();
        }

        public void addBorrowedBook(Member member, String bookTitle, Date borrowDate, Date dueDate) {
            memberBorrowedBooks.put(member memberId, new HashMap<>());
            memberBorrowedBooks.get(memberId).put(bookTitle, new BorrowedBook(borrowDate, dueDate));
        }

        public void removeBorrowedBook(Member member, String bookTitle) {
            if (memberBorrowedBooks.containsKey(memberId)) {
                Map<String, BorrowedBook> memberBooks = memberBorrowedBooks.get(memberId);
                if (memberBooks.containsKey(bookTitle)) {
                    memberBooks.remove(bookTitle);
                }
            }
        }

        public List<String> getAllBorrowedBookTitles(Member member) {
            if (!memberBorrowedBooks.containsKey(memberId)) {
                return new ArrayList<>();
            }
            Map<String, BorrowedBook> memberBooks = memberBorrowedBooks.get(memberId);
            return new ArrayList<>(memberBooks.keySet());
        }

        public static class BorrowedBook {
            private String title;
            private Date borrowDate;
            private Date dueDate;

            public BorrowedBook(String title, Date borrowDate, Date dueDate) {
                this.title = title;
                this.borrowDate = borrowDate;
                this.dueDate = dueDate;
            }

            public String getTitle() { return title; }

            public String getTitle() { return title; }

            public Date getBorrowDate() { return borrowDate; }

            public void setBorrowDate(Date newBorrowDate) { this.borrowDate = newBorrowDate; }

            public void setDueDate(Date newDueDate) { this.dueDate = newDueDate; }

            public boolean equals(BorrowedBook other) {
                if (this == other) return true;
                if (other == null) return false;
                return this.title.equals(other.title);
            }

            public String toString() {
                return String.format("Borrowed Book: %s, Borrow Date: %s, Due Date: %s", title, getBorrowDate(), getDueDate());
            }
        }
    }

 interface ComputationalRequirements {
        // Operations
        boolean registerMember(String firstName, String lastName);
        boolean borrowBook(Member member, String bookTitle);
        void extendDueDate(Member member, String bookTitle);
        void returnBook(Member member, String bookTitle);
        List<String> listBorrowedBooks(Member member);

        // Getters and Setters
        // Other methods
    }

 class Library {
        private Member[] members;
        private BorrowedBooks borrowedBooks;

        public Library() {
            members = new Member[0];
            borrowedBooks = new BorrowedBooks();
        }

        public void registerMember(Member member) {
            if (member.isValid()) {
                members.add(member);
            }
        }

        public boolean borrowBook(Member member, String bookTitle) {
            if (memberBorrowedBooks.containsValidBorrowedBook(member, bookTitle)) {
                return false;
            }
            return borrowBook(member, bookTitle);
        }

        public void extendDueDate(Member member, String bookTitle) {
            if (memberBorrowedBooks.hasValidBorrowedBook(member, bookTitle)) {
                extendDueDate(member, bookTitle);
            }
        }

        public void returnBook(Member member, String bookTitle) {
            if (memberBorrowedBooks.hasValidBorrowedBook(member, bookTitle)) {
                returnBook(member, bookTitle);
            }
        }

        public List<String> listBorrowedBooks(Member member) {
            return memberBorrowedBooks.getAllBorrowedBookTitles(member);
        }

        private boolean hasValidBorrowedBook(Member member, String bookTitle) {
            return memberBorrowedBooks.containsKey(memberId) && memberBorrowedBooks.get(memberId).containsKey(bookTitle);
        }

        private boolean borrowBook(Member member, String bookTitle) {
            if (!borrowBook(member, bookTitle)) {
                return false;
            }
            return true;
        }

        private boolean extendDueDate(Member member, String bookTitle) {
            if (!extendDueDate(member, bookTitle)) {
                return false;
            }
            return true;
        }

        private boolean returnBook(Member member, String bookTitle) {
            if (!returnBook(member, bookTitle)) {
                return false;
            }
            return true;
        }

        private boolean borrowBook(Member member, String bookTitle) {
            if (memberBorrowedBooks.containsKey(memberId)) {
                Map<String, BorrowedBook> memberBooks = memberBorrowedBooks.get(memberId);
                if (memberBooks.containsKey(bookTitle)) {
                    return false;
                }
                if (memberBorrowedBooks.size() >= 3) {
                    return false;
                }
                memberBorrowedBooks.addBorrowedBook(member, bookTitle, new Date(), new Date().add(Calendar.DAY, 7));
                return true;
            } else {
                return borrowBook(member, bookTitle);
            }
        }

        private void extendDueDate(Member member, String bookTitle) {
            if (!hasValidBorrowedBook(member, bookTitle)) {
                return;
            }
            BorrowedBook book = getBorrowedBook(member, bookTitle);
            if (book.getBorrowDate().getTime() <= book.getDueDate().getTime()) {
                book.setDueDate(book.getDueDate().add(Calendar.DAY, 7));
                return;
            }
            return;
        }

        private void returnBook(Member member, String bookTitle) {
            if (!hasValidBorrowedBook(member, bookTitle)) {
                return;
            }
            BorrowedBook book = getBorrowedBook(member, bookTitle);
            memberBorrowedBooks.removeBorrowedBook(member, bookTitle);
            return;
        }

        private BorrowedBook getBorrowedBook(Member member, String bookTitle) {
            Map<String, BorrowedBook> memberBooks = memberBorrowedBooks.get(memberId);
            if (memberBooks.containsKey(bookTitle)) {
                return memberBooks.get(bookTitle);
            }
            return null;
        }
    }
}     return memberBooks.get(bookTitle);
            }
            return null;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:35:06
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:11: 错误: 需要';'
import static java.util.Calendar CalendarConstants;
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:22: 错误: 需要')'或','
        calendar.setTimeZone(CalendarConstants defaultTimeZone);
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:22: 错误: 不是语句
        calendar.setTimeZone(CalendarConstants defaultTimeZone);
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:22: 错误: 需要';'
        calendar.setTimeZone(CalendarConstants defaultTimeZone);
                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:56: 错误: 需要')'或','
        Calendar calendar = date.getTimeZone(CalendarConstants defaultTimeZone);
                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:56: 错误: 不是语句
        Calendar calendar = date.getTimeZone(CalendarConstants defaultTimeZone);
                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:56: 错误: 需要';'
        Calendar calendar = date.getTimeZone(CalendarConstants defaultTimeZone);
                                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:158: 错误: 需要')'或','
            memberBorrowedBooks.put(member memberId, new HashMap<>());
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:158: 错误: 不是语句
            memberBorrowedBooks.put(member memberId, new HashMap<>());
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:158: 错误: 需要';'
            memberBorrowedBooks.put(member memberId, new HashMap<>());
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample10\src\FJC.java:158: 错误: 需要';'
            memberBorrowedBooks.put(member memberId, new HashMap<>());
                                                                    ^
11 个错误
=== END COMPILE LOG ===*/
