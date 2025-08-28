import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Represents a library that manages members and documents.
 */
 class Library {
  private Set<Member> members = new HashSet<>();
  private Set<Document> documents = new HashSet<>();

  /**
   * Registers a new member.
   * @param firstName The first name of the member.
   * @param surname The surname of the member.
   * @return true if the member is registered successfully, false otherwise.
   */
  public boolean registerMember(String firstName, String surname) {
    if (firstName == null || firstName.trim().isEmpty() || surname == null || surname.trim().isEmpty()) {
      return false;
    }
    Member newMember = new Member(firstName, surname);
    if (members.contains(newMember)) {
      return false;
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
   * @param members The new set of members.
   */
  public void setMembers(Set<Member> members) {
    this.members = members;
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
   * @param documents The new set of documents.
   */
  public void setDocuments(Set<Document> documents) {
    this.documents = documents;
  }
}

/**
 * Represents a library member.
 */
class Member {
  private String firstName;
  private String surname;
  private List<BorrowRecord> borrowRecords = new ArrayList<>();

  /**
   * Constructor for Member.
   * @param firstName The first name of the member.
   * @param surname The surname of the member.
   */
  public Member(String firstName, String surname) {
    this.firstName = firstName;
    this.surname = surname;
  }

  /**
   * Borrows a book.
   * @param bookTitle The title of the book to borrow.
   * @param today The current date.
   * @return true if the book is borrowed successfully, false otherwise.
   */
  public boolean borrowBook(String bookTitle, Date today) {
    Document doc = findDocumentByTitle(bookTitle);
    if (doc == null || !(doc instanceof Book)) {
      return false;
    }
    Book book = (Book) doc;
    if (borrowRecords.size() >= 3) {
      return false;
    }
    BorrowRecord record = new BorrowRecord(today, calculateDueDate(today), book);
    borrowRecords.add(record);
    return true;
  }

  /**
   * Returns a book.
   * @param bookTitle The title of the book to return.
   * @param today The current date.
   * @return true if the book is returned successfully, false otherwise.
   */
  public boolean returnBook(String bookTitle, Date today) {
    BorrowRecord record = findBorrowRecordByBookTitle(bookTitle);
    if (record == null) {
      return false;
    }
    if (record.isOverdue(today)) {
      return false;
    }
    borrowRecords.remove(record);
    return true;
  }

  /**
   * Extends the return due date of a borrowed book.
   * @param bookTitle The title of the book to extend.
   * @param today The current date.
   * @return The new due date.
   */
  public Date extendReturnDueDate(String bookTitle, Date today) {
    BorrowRecord record = findBorrowRecordByBookTitle(bookTitle);
    if (record == null || record.isOverdue(today)) {
      return null;
    }
    return record.extendDueDate(today);
  }

  /**
   * Lists all borrowed book titles.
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
   * Gets the first name.
   * @return The first name.
   */
  public String getFirstName() {
    return firstName;
  }

  /**
   * Sets the first name.
   * @param firstName The new first name.
   */
  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  /**
   * Gets the surname.
   * @return The surname.
   */
  public String getSurname() {
    return surname;
  }

  /**
   * Sets the surname.
   * @param surname The new surname.
   */
  public void setSurname(String surname) {
    this.surname = surname;
  }

  /**
   * Gets the borrow records.
   * @return The borrow records.
   */
  public List<BorrowRecord> getBorrowRecords() {
    return borrowRecords;
  }

  /**
   * Sets the borrow records.
   * @param borrowRecords The new borrow records.
   */
  public void setBorrowRecords(List<BorrowRecord> borrowRecords) {
    this.borrowRecords = borrowRecords;
  }

  private Document findDocumentByTitle(String title) {
    for (Document doc : Library.this.getDocuments()) {
      if (doc.getTitle().equals(title)) {
        return doc;
      }
    }
    return null;
  }

  private BorrowRecord findBorrowRecordByBookTitle(String bookTitle) {
    for (BorrowRecord record : borrowRecords) {
      if (record.getBook().getTitle().equals(bookTitle)) {
        return record;
      }
    }
    return null;
  }

  private Date calculateDueDate(Date today) {
    Calendar calendar = Calendar.getInstance();
    calendar.setTime(today);
    calendar.add(Calendar.DAY_OF_YEAR, 7);
    return calendar.getTime();
  }
}

/**
 * Represents a borrowing record.
 */
class BorrowRecord {
  private Date borrowingDate;
  private Date returnDue;
  private Book book;

  /**
   * Constructor for BorrowRecord.
   * @param borrowingDate The borrowing date.
   * @param returnDue The return due date.
   * @param book The book borrowed.
   */
  public BorrowRecord(Date borrowingDate, Date returnDue, Book book) {
    this.borrowingDate = borrowingDate;
    this.returnDue = returnDue;
    this.book = book;
  }

  /**
   * Extends the return due date.
   * @param today The current date.
   * @return The new due date.
   */
  public Date extendDueDate(Date today) {
    if (isOverdue(today)) {
      return null;
    }
    Calendar calendar = Calendar.getInstance();
    calendar.setTime(returnDue);
    calendar.add(Calendar.DAY_OF_YEAR, 7);
    returnDue = calendar.getTime();
    return returnDue;
  }

  /**
   * Checks if the record is overdue.
   * @param today The current date.
   * @return true if the record is overdue, false otherwise.
   */
  public boolean isOverdue(Date today) {
    return today.after(returnDue);
  }

  /**
   * Gets the borrowing date.
   * @return The borrowing date.
   */
  public Date getBorrowingDate() {
    return borrowingDate;
  }

  /**
   * Sets the borrowing date.
   * @param borrowingDate The new borrowing date.
   */
  public void setBorrowingDate(Date borrowingDate) {
    this.borrowingDate = borrowingDate;
  }

  /**
   * Gets the return due date.
   * @return The return due date.
   */
  public Date getReturnDue() {
    return returnDue;
  }

  /**
   * Sets the return due date.
   * @param returnDue The new return due date.
   */
  public void setReturnDue(Date returnDue) {
    this.returnDue = returnDue;
  }

  /**
   * Gets the book.
   * @return The book.
   */
  public Book getBook() {
    return book;
  }

  /**
   * Sets the book.
   * @param book The new book.
   */
  public void setBook(Book book) {
    this.book = book;
  }
}

/**
 * Represents a document.
 */
abstract class Document {
  private String title;

  /**
   * Constructor for Document.
   * @param title The title of the document.
   */
  public Document(String title) {
    this.title = title;
  }

  /**
   * Gets the title.
   * @return The title.
   */
  public String getTitle() {
    return title;
  }

  /**
   * Sets the title.
   * @param title The new title.
   */
  public void setTitle(String title) {
    this.title = title;
  }
}

/**
 * Represents a journal.
 */
class Journal extends Document {
  private Date publicationDate;

  /**
   * Constructor for Journal.
   * @param title The title of the journal.
   * @param publicationDate The publication date of the journal.
   */
  public Journal(String title, Date publicationDate) {
    super(title);
    this.publicationDate = publicationDate;
  }

  /**
   * Gets the publication date.
   * @return The publication date.
   */
  public Date getPublicationDate() {
    return publicationDate;
  }

  /**
   * Sets the publication date.
   * @param publicationDate The new publication date.
   */
  public void setPublicationDate(Date publicationDate) {
    this.publicationDate = publicationDate;
  }
}

/**
 * Represents a volume.
 */
abstract class Volume extends Document {
  private String author;

  /**
   * Constructor for Volume.
   * @param title The title of the volume.
   * @param author The author of the volume.
   */
  public Volume(String title, String author) {
    super(title);
    this.author = author;
  }

  /**
   * Gets the author.
   * @return The author.
   */
  public String getAuthor() {
    return author;
  }

  /**
   * Sets the author.
   * @param author The new author.
   */
  public void setAuthor(String author) {
    this.author = author;
  }
}

/**
 * Represents a book.
 */
class Book extends Volume {
  /**
   * Constructor for Book.
   * @param title The title of the book.
   * @param author The author of the book.
   */
  public Book(String title, String author) {
    super(title, author);
  }
}

/**
 * Represents a dictionary.
 */
class Dictionary extends Volume {
  /**
   * Constructor for Dictionary.
   * @param title The title of the dictionary.
   * @param author The author of the dictionary.
   */
  public Dictionary(String title, String author) {
    super(title, author);
  }
}

/**
 * Represents a comic.
 */
class Comic extends Volume {
  private String recipientName;

  /**
   * Constructor for Comic.
   * @param title The title of the comic.
   * @param author The author of the comic.
   * @param recipientName The recipient name of the comic.
   */
  public Comic(String title, String author, String recipientName) {
    super(title, author);
    this.recipientName = recipientName;
  }

  /**
   * Gets the recipient name.
   * @return The recipient name.
   */
  public String getRecipientName() {
    return recipientName;
  }

  /**
   * Sets the recipient name.
   * @param recipientName The new recipient name.
   */
  public void setRecipientName(String recipientName) {
    this.recipientName = recipientName;
  }
}
/*=== COMPILE LOG ===
2025-06-28 21:28:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample10\src\FJC.java:202: 错误: 不是封闭类: Library
    for (Document doc : Library.this.getDocuments()) {
                               ^
1 个错误
=== END COMPILE LOG ===*/
