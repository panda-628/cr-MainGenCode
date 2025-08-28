import java.util.*;

class Library {
  private Set<Member> members = new HashSet<>();
  private Set<Document> documents = new HashSet<>();

  /**
   * Registers a new member.
   * @param firstName The first name of the member.
   * @param surname The surname of the member.
   * @return true if the registration is successful, false otherwise.
   */
  public boolean registerMember(String firstName, String surname) {
    if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
      return false;
    }
    Member newMember = new Member(firstName, surname);
    for (Member existingMember : members) {
      if (existingMember.getFirstName().equals(newMember.getFirstName()) && existingMember.getSurname().equals(newMember.getSurname())) {
        return false;
      }
    }
    members.add(newMember);
    return true;
  }

  /**
   * Adds a document to the library.
   * @param doc The document to add.
   */
  public void addDocument(Document doc) {
    documents.add(doc);
  }

  /**
   * Gets the set of members.
   * @return The set of members.
   */
  public Set<Member> getMembers() {
    return members;
  }

  /**
   * Sets the set of members.
   * @param m The set of members to set.
   */
  public void setMembers(Set<Member> m) {
    members = m;
  }

  /**
   * Gets the set of documents.
   * @return The set of documents.
   */
  public Set<Document> getDocuments() {
    return documents;
  }

  /**
   * Sets the set of documents.
   * @param d The set of documents to set.
   */
  public void setDocuments(Set<Document> d) {
    documents = d;
  }
}

class Member {
  private String firstName;
  private String surname;
  private List<BorrowRecord> borrowRecords = new ArrayList<>();

  public Member(String firstName, String surname) {
    this.firstName = firstName;
    this.surname = surname;
  }

  /**
   * Borrows a book.
   * @param bookTitle The title of the book to borrow.
   * @param today The date today.
   * @return true if the book is borrowed successfully, false otherwise.
   */
  public boolean borrowBook(String bookTitle, Date today) {
    for (Document doc : Library.getDocuments()) {
      if (doc instanceof Book && doc.getTitle().equals(bookTitle) && !doc.isBorrowed()) {
        if (borrowRecords.size() < 3) {
          BorrowRecord record = new BorrowRecord(today, new Date(today.getTime() + 7 * 24 * 60 * 60 * 1000), (Book) doc);
          borrowRecords.add(record);
          doc.setBorrowed(true);
          return true;
        } else {
          return false;
        }
      }
    }
    return false;
  }

  /**
   * Returns a book.
   * @param bookTitle The title of the book to return.
   * @param today The date today.
   * @return true if the book is returned successfully, false otherwise.
   */
  public boolean returnBook(String bookTitle, Date today) {
    for (BorrowRecord record : borrowRecords) {
      if (record.getBook().getTitle().equals(bookTitle)) {
        borrowRecords.remove(record);
        record.getBook().setBorrowed(false);
        return true;
      }
    }
    return false;
  }

  /**
   * Extends the return due date of a borrowed book.
   * @param bookTitle The title of the book to extend the due date for.
   * @param today The date today.
   * @return The new due date if the extension is successful, the current due date otherwise.
   */
  public Date extendReturnDueDate(String bookTitle, Date today) {
    for (BorrowRecord record : borrowRecords) {
      if (record.getBook().getTitle().equals(bookTitle)) {
        if (record.isOverdue(today)) {
          return record.extendDueDate(today);
        }
      }
    }
    return null;
  }

  /**
   * Lists all borrowed book titles for the member.
   * @return A list of borrowed book titles.
   */
  public List<String> listBorrowedBookTitles() {
    List<String> titles = new ArrayList<>();
    for (BorrowRecord record : borrowRecords) {
      titles.add(record.getBook().getTitle());
    }
    return titles;
  }

  /**
   * Gets the first name of the member.
   * @return The first name of the member.
   */
  public String getFirstName() {
    return firstName;
  }

  /**
   * Sets the first name of the member.
   * @param fn The first name of the member to set.
   */
  public void setFirstName(String fn) {
    firstName = fn;
  }

  /**
   * Gets the surname of the member.
   * @return The surname of the member.
   */
  public String getSurname() {
    return surname;
  }

  /**
   * Sets the surname of the member.
   * @param sn The surname of the member to set.
   */
  public void setSurname(String sn) {
    surname = sn;
  }

  /**
   * Gets the list of borrow records.
   * @return The list of borrow records.
   */
  public List<BorrowRecord> getBorrowRecords() {
    return borrowRecords;
  }

  /**
   * Sets the list of borrow records.
   * @param br The list of borrow records to set.
   */
  public void setBorrowRecords(List<BorrowRecord> br) {
    borrowRecords = br;
  }
}

class BorrowRecord {
  private Date borrowingDate;
  private Date returnDue;
  private Book book;

  public BorrowRecord(Date borrowingDate, Date returnDue, Book book) {
    this.borrowingDate = borrowingDate;
    this.returnDue = returnDue;
    this.book = book;
  }

  /**
   * Extends the due date of the borrow record.
   * @param today The date today.
   * @return The new due date.
   */
  public Date extendDueDate(Date today) {
    returnDue = new Date(today.getTime() + 7 * 24 * 60 * 60 * 1000);
    return returnDue;
  }

  /**
   * Checks if the borrow record is overdue.
   * @param today The date today.
   * @return true if the borrow record is overdue, false otherwise.
   */
  public boolean isOverdue(Date today) {
    return today.after(returnDue);
  }

  /**
   * Gets the borrowing date of the borrow record.
   * @return The borrowing date of the borrow record.
   */
  public Date getBorrowingDate() {
    return borrowingDate;
  }

  /**
   * Sets the borrowing date of the borrow record.
   * @param d The borrowing date of the borrow record to set.
   */
  public void setBorrowingDate(Date d) {
    borrowingDate = d;
  }

  /**
   * Gets the return due date of the borrow record.
   * @return The return due date of the borrow record.
   */
  public Date getReturnDue() {
    return returnDue;
  }

  /**
   * Sets the return due date of the borrow record.
   * @param d The return due date of the borrow record to set.
   */
  public void setReturnDue(Date d) {
    returnDue = d;
  }

  /**
   * Gets the book of the borrow record.
   * @return The book of the borrow record.
   */
  public Book getBook() {
    return book;
  }

  /**
   * Sets the book of the borrow record.
   * @param b The book of the borrow record to set.
   */
  public void setBook(Book b) {
    book = b;
  }
}

abstract class Document {
  private String title;
  private boolean borrowed = false;

  /**
   * Gets the title of the document.
   * @return The title of the document.
   */
  public String getTitle() {
    return title;
  }

  /**
   * Sets the title of the document.
   * @param t The title of the document to set.
   */
  public void setTitle(String t) {
    title = t;
  }

  /**
   * Checks if the document is borrowed.
   * @return true if the document is borrowed, false otherwise.
   */
  public boolean isBorrowed() {
    return borrowed;
  }

  /**
   * Sets the borrow status of the document.
   * @param b The borrow status of the document to set.
   */
  public void setBorrowed(boolean b) {
    borrowed = b;
  }
}

class Journal extends Document {
  private Date publicationDate;

  /**
   * Gets the publication date of the journal.
   * @return The publication date of the journal.
   */
  public Date getPublicationDate() {
    return publicationDate;
  }

  /**
   * Sets the publication date of the journal.
   * @param d The publication date of the journal to set.
   */
  public void setPublicationDate(Date d) {
    publicationDate = d;
  }
}

abstract class Volume extends Document {
  private String author;

  /**
   * Gets the author of the volume.
   * @return The author of the volume.
   */
  public String getAuthor() {
    return author;
  }

  /**
   * Sets the author of the volume.
   * @param a The author of the volume to set.
   */
  public void setAuthor(String a) {
    author = a;
  }
}

class Book extends Volume {
}

class Dictionary extends Volume {
}

class Comic extends Volume {
  private String recipientName;

  /**
   * Gets the recipient name of the comic.
   * @return The recipient name of the comic.
   */
  public String getRecipientName() {
    return recipientName;
  }

  /**
   * Sets the recipient name of the comic.
   * @param r The recipient name of the comic to set.
   */
  public void setRecipientName(String r) {
    recipientName = r;
  }
}
/*=== COMPILE LOG ===
2025-06-28 21:28:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample8\src\FJC.java:85: 错误: 无法从静态上下文中引用非静态 方法 getDocuments()
    for (Document doc : Library.getDocuments()) {
                               ^
1 个错误
=== END COMPILE LOG ===*/
