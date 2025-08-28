### Reasoning Process

#### 1. Key Classes and Relationships
- **Member**: Represents a library member with attributes `firstName` and `surname`. It maintains a list of borrowed books.
- **Document**: Abstract base class for all documents, with a `title` attribute.
  - **Volume**: Subclass of `Document`, adds an `author` attribute.
    - **Book**: Subclass of `Volume`, can be borrowed.
    - **Comic**: Subclass of `Volume`, adds a `recipientName` attribute.
    - **Dictionary**: Subclass of `Volume`.
  - **Journal**: Subclass of `Document`, adds a `publicationDate` attribute.
- **Library**: Manages members and documents. Implements methods for registration, borrowing, extending due dates, returning books, and listing borrowed books.

#### 2. Key Methods and Annotations
- **Member**:
  - `registerMember(String firstName, String surname)`: Registers a new member.
  - `borrowBook(String title)`: Borrows a book.
  - `extendDueDate(String title)`: Extends the due date of a borrowed book.
  - `returnBook(String title)`: Returns a borrowed book.
  - `listBorrowedBooks()`: Lists all borrowed book titles.
- **Library**:
  - `addDocument(Document document)`: Adds a new document to the library.
  - Helper methods for validation and record management.

#### 3. Constraints and Logic
- Ensure no duplicate members by comparing full names.
- Validate input strings (non-null, non-empty, non-whitespace).
- Enforce borrowing limits (maximum 3 books per member).
- Maintain bidirectional relationships between members and books.
- Handle due date extensions only if the current date is within the due date.

#### 4. Java Code Implementation
Below is the complete Java implementation based on the reasoning above.
/*=== COMPILE LOG ===
2025-06-29 09:08:30
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:1: 错误: 非法字符: '#'
### Reasoning Process
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:1: 错误: 非法字符: '#'
### Reasoning Process
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:1: 错误: 非法字符: '#'
### Reasoning Process
  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:3: 错误: 非法字符: '#'
#### 1. Key Classes and Relationships
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:3: 错误: 非法字符: '#'
#### 1. Key Classes and Relationships
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:3: 错误: 非法字符: '#'
#### 1. Key Classes and Relationships
  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:3: 错误: 非法字符: '#'
#### 1. Key Classes and Relationships
   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:4: 错误: 非法字符: '`'
- **Member**: Represents a library member with attributes `firstName` and `surname`. It maintains a list of borrowed books.
                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:4: 错误: 非法字符: '`'
- **Member**: Represents a library member with attributes `firstName` and `surname`. It maintains a list of borrowed books.
                                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:4: 错误: 非法字符: '`'
- **Member**: Represents a library member with attributes `firstName` and `surname`. It maintains a list of borrowed books.
                                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:4: 错误: 非法字符: '`'
- **Member**: Represents a library member with attributes `firstName` and `surname`. It maintains a list of borrowed books.
                                                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:5: 错误: 需要<标识符>
- **Document**: Abstract base class for all documents, with a `title` attribute.
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:5: 错误: 非法字符: '`'
- **Document**: Abstract base class for all documents, with a `title` attribute.
                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:5: 错误: 非法字符: '`'
- **Document**: Abstract base class for all documents, with a `title` attribute.
                                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:6: 错误: 非法字符: '`'
  - **Volume**: Subclass of `Document`, adds an `author` attribute.
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:6: 错误: 非法字符: '`'
  - **Volume**: Subclass of `Document`, adds an `author` attribute.
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:6: 错误: 非法字符: '`'
  - **Volume**: Subclass of `Document`, adds an `author` attribute.
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:6: 错误: 非法字符: '`'
  - **Volume**: Subclass of `Document`, adds an `author` attribute.
                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:7: 错误: 非法字符: '`'
    - **Book**: Subclass of `Volume`, can be borrowed.
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:7: 错误: 非法字符: '`'
    - **Book**: Subclass of `Volume`, can be borrowed.
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:8: 错误: 非法字符: '`'
    - **Comic**: Subclass of `Volume`, adds a `recipientName` attribute.
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:8: 错误: 非法字符: '`'
    - **Comic**: Subclass of `Volume`, adds a `recipientName` attribute.
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:8: 错误: 非法字符: '`'
    - **Comic**: Subclass of `Volume`, adds a `recipientName` attribute.
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:8: 错误: 非法字符: '`'
    - **Comic**: Subclass of `Volume`, adds a `recipientName` attribute.
                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:9: 错误: 非法字符: '`'
    - **Dictionary**: Subclass of `Volume`.
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:9: 错误: 非法字符: '`'
    - **Dictionary**: Subclass of `Volume`.
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:10: 错误: 非法字符: '`'
  - **Journal**: Subclass of `Document`, adds a `publicationDate` attribute.
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:10: 错误: 非法字符: '`'
  - **Journal**: Subclass of `Document`, adds a `publicationDate` attribute.
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:10: 错误: 非法字符: '`'
  - **Journal**: Subclass of `Document`, adds a `publicationDate` attribute.
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:10: 错误: 非法字符: '`'
  - **Journal**: Subclass of `Document`, adds a `publicationDate` attribute.
                                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:13: 错误: 非法字符: '#'
#### 2. Key Methods and Annotations
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:13: 错误: 非法字符: '#'
#### 2. Key Methods and Annotations
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:13: 错误: 非法字符: '#'
#### 2. Key Methods and Annotations
  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:13: 错误: 非法字符: '#'
#### 2. Key Methods and Annotations
   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:15: 错误: 非法字符: '`'
  - `registerMember(String firstName, String surname)`: Registers a new member.
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:15: 错误: 非法字符: '`'
  - `registerMember(String firstName, String surname)`: Registers a new member.
                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:16: 错误: 非法字符: '`'
  - `borrowBook(String title)`: Borrows a book.
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:16: 错误: 非法字符: '`'
  - `borrowBook(String title)`: Borrows a book.
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:17: 错误: 非法字符: '`'
  - `extendDueDate(String title)`: Extends the due date of a borrowed book.
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:17: 错误: 非法字符: '`'
  - `extendDueDate(String title)`: Extends the due date of a borrowed book.
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:18: 错误: 非法字符: '`'
  - `returnBook(String title)`: Returns a borrowed book.
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:18: 错误: 非法字符: '`'
  - `returnBook(String title)`: Returns a borrowed book.
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:19: 错误: 非法字符: '`'
  - `listBorrowedBooks()`: Lists all borrowed book titles.
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:19: 错误: 非法字符: '`'
  - `listBorrowedBooks()`: Lists all borrowed book titles.
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:21: 错误: 非法字符: '`'
  - `addDocument(Document document)`: Adds a new document to the library.
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:21: 错误: 非法字符: '`'
  - `addDocument(Document document)`: Adds a new document to the library.
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:24: 错误: 非法字符: '#'
#### 3. Constraints and Logic
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:24: 错误: 非法字符: '#'
#### 3. Constraints and Logic
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:24: 错误: 非法字符: '#'
#### 3. Constraints and Logic
  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:24: 错误: 非法字符: '#'
#### 3. Constraints and Logic
   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:31: 错误: 非法字符: '#'
#### 4. Java Code Implementation
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:31: 错误: 非法字符: '#'
#### 4. Java Code Implementation
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:31: 错误: 非法字符: '#'
#### 4. Java Code Implementation
  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample1\src\FJC.java:31: 错误: 非法字符: '#'
#### 4. Java Code Implementation
   ^
54 个错误
=== END COMPILE LOG ===*/
