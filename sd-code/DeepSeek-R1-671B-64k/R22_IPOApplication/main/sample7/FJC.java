Based on the domain description and computational requirements, we need to create the following classes and methods:

1. **Customer Class**: Represents a retail customer with personal details and IPO application tracking.
   - Properties: name, surname, email, telephone, failedAttempts, applications (list of IPOApplication)
   - Methods: Getters/setters, application management methods, eligibility check, and helper methods to check approved applications.

2. **Company Class**: Represents a company for which IPO applications are made.
   - Property: name
   - Methods: Getter/setter for name

3. **IPOApplication Class**: Represents an IPO application with status tracking.
   - Properties: customer, company, shares, amount, document, status (enum: PENDING, APPROVED, REJECTED, CANCELLED)
   - Methods: Getters/setters for properties, status management

4. **Document Class**: Placeholder for legal allowance documentation (minimal implementation).

5. **ApplicationStatus Enum**: Defines possible application states.

6. **Bank Class**: Core system handling IPO operations.
   - Property: emailService (for sending emails)
   - Methods: 
     - createIPOApplication(): Creates new application after validation
     - approveOrRejectApplication(): Approves/rejects applications and handles emails
     - getApplicationCountSummary(): Counts reviewed applications
     - getTotalApprovedAmount(): Sums approved application amounts
     - cancelPendingApplication(): Cancels pending applications

7. **EmailService Interface**: Abstraction for email sending.

Key implementation details:
- Bidirectional relationships maintained through Customer's application list
- Eligibility based on failed attempts threshold (MAX_FAILED_ATTEMPTS=3)
- Javadoc added for all computational methods
- Status-based application filtering
- Email content generation helper methods
- Input validation in createIPOApplication()
- Failed attempt tracking for eligible customers

Now we'll implement the Java code accordingly.
/*=== COMPILE LOG ===
2025-07-01 19:24:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:1: 错误: 需要 class、interface、enum 或 record
Based on the domain description and computational requirements, we need to create the following classes and methods:
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:12: 错误: 需要<标识符>
   - Properties: customer, company, shares, amount, document, status (enum: PENDING, APPROVED, REJECTED, CANCELLED)
                                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:12: 错误: 需要',', '}'或';'
   - Properties: customer, company, shares, amount, document, status (enum: PENDING, APPROVED, REJECTED, CANCELLED)
                                                                                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:13: 错误: 需要',', '}'或';'
   - Methods: Getters/setters for properties, status management
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:13: 错误: 需要',', '}'或';'
   - Methods: Getters/setters for properties, status management
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:13: 错误: 需要',', '}'或';'
   - Methods: Getters/setters for properties, status management
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:13: 错误: 非法的类型开始
   - Methods: Getters/setters for properties, status management
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:13: 错误: 需要',', '}'或';'
   - Methods: Getters/setters for properties, status management
                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:13: 错误: 需要',', '}'或';'
   - Methods: Getters/setters for properties, status management
                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:15: 错误: 非法的类型开始
4. **Document Class**: Placeholder for legal allowance documentation (minimal implementation).
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:15: 错误: 需要',', '}'或';'
4. **Document Class**: Placeholder for legal allowance documentation (minimal implementation).
             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:15: 错误: 需要',', '}'或';'
4. **Document Class**: Placeholder for legal allowance documentation (minimal implementation).
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:15: 错误: 需要',', '}'或';'
4. **Document Class**: Placeholder for legal allowance documentation (minimal implementation).
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:15: 错误: 非法的类型开始
4. **Document Class**: Placeholder for legal allowance documentation (minimal implementation).
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:15: 错误: 需要',', '}'或';'
4. **Document Class**: Placeholder for legal allowance documentation (minimal implementation).
                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:15: 错误: 需要',', '}'或';'
4. **Document Class**: Placeholder for legal allowance documentation (minimal implementation).
                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:15: 错误: 需要')'或','
4. **Document Class**: Placeholder for legal allowance documentation (minimal implementation).
                                                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:15: 错误: 需要',', '}'或';'
4. **Document Class**: Placeholder for legal allowance documentation (minimal implementation).
                                                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:17: 错误: 需要',', '}'或';'
5. **ApplicationStatus Enum**: Defines possible application states.
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:17: 错误: 需要',', '}'或';'
5. **ApplicationStatus Enum**: Defines possible application states.
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:17: 错误: 需要',', '}'或';'
5. **ApplicationStatus Enum**: Defines possible application states.
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:17: 错误: 需要',', '}'或';'
5. **ApplicationStatus Enum**: Defines possible application states.
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:17: 错误: 需要',', '}'或';'
5. **ApplicationStatus Enum**: Defines possible application states.
                                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:17: 错误: 需要',', '}'或';'
5. **ApplicationStatus Enum**: Defines possible application states.
                                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:19: 错误: 需要',', '}'或';'
6. **Bank Class**: Core system handling IPO operations.
         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:19: 错误: 需要',', '}'或';'
6. **Bank Class**: Core system handling IPO operations.
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:19: 错误: 需要',', '}'或';'
6. **Bank Class**: Core system handling IPO operations.
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:19: 错误: 需要',', '}'或';'
6. **Bank Class**: Core system handling IPO operations.
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:19: 错误: 需要',', '}'或';'
6. **Bank Class**: Core system handling IPO operations.
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:19: 错误: 需要',', '}'或';'
6. **Bank Class**: Core system handling IPO operations.
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:19: 错误: 需要',', '}'或';'
6. **Bank Class**: Core system handling IPO operations.
                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:20: 错误: 需要',', '}'或';'
   - Property: emailService (for sending emails)
             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:20: 错误: 非法的表达式开始
   - Property: emailService (for sending emails)
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:20: 错误: 需要',', '}'或';'
   - Property: emailService (for sending emails)
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:20: 错误: 需要',', '}'或';'
   - Property: emailService (for sending emails)
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:21: 错误: 需要',', '}'或';'
   - Methods: 
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:22: 错误: 需要',', '}'或';'
     - createIPOApplication(): Creates new application after validation
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:22: 错误: 需要',', '}'或';'
     - createIPOApplication(): Creates new application after validation
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:22: 错误: 非法的类型开始
     - createIPOApplication(): Creates new application after validation
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:22: 错误: 需要',', '}'或';'
     - createIPOApplication(): Creates new application after validation
                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:22: 错误: 需要',', '}'或';'
     - createIPOApplication(): Creates new application after validation
                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:22: 错误: 需要',', '}'或';'
     - createIPOApplication(): Creates new application after validation
                                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:23: 错误: 非法的类型开始
     - approveOrRejectApplication(): Approves/rejects applications and handles emails
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:23: 错误: 需要',', '}'或';'
     - approveOrRejectApplication(): Approves/rejects applications and handles emails
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:23: 错误: 需要',', '}'或';'
     - approveOrRejectApplication(): Approves/rejects applications and handles emails
                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:23: 错误: 需要',', '}'或';'
     - approveOrRejectApplication(): Approves/rejects applications and handles emails
                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:23: 错误: 需要',', '}'或';'
     - approveOrRejectApplication(): Approves/rejects applications and handles emails
                                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:23: 错误: 需要',', '}'或';'
     - approveOrRejectApplication(): Approves/rejects applications and handles emails
                                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:23: 错误: 需要',', '}'或';'
     - approveOrRejectApplication(): Approves/rejects applications and handles emails
                                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:23: 错误: 需要',', '}'或';'
     - approveOrRejectApplication(): Approves/rejects applications and handles emails
                                                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:24: 错误: 非法的类型开始
     - getApplicationCountSummary(): Counts reviewed applications
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:24: 错误: 需要',', '}'或';'
     - getApplicationCountSummary(): Counts reviewed applications
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:24: 错误: 需要',', '}'或';'
     - getApplicationCountSummary(): Counts reviewed applications
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:24: 错误: 需要',', '}'或';'
     - getApplicationCountSummary(): Counts reviewed applications
                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:24: 错误: 需要',', '}'或';'
     - getApplicationCountSummary(): Counts reviewed applications
                                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:25: 错误: 非法的类型开始
     - getTotalApprovedAmount(): Sums approved application amounts
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:25: 错误: 需要',', '}'或';'
     - getTotalApprovedAmount(): Sums approved application amounts
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:25: 错误: 需要',', '}'或';'
     - getTotalApprovedAmount(): Sums approved application amounts
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:25: 错误: 需要',', '}'或';'
     - getTotalApprovedAmount(): Sums approved application amounts
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:25: 错误: 需要',', '}'或';'
     - getTotalApprovedAmount(): Sums approved application amounts
                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:25: 错误: 需要',', '}'或';'
     - getTotalApprovedAmount(): Sums approved application amounts
                                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:26: 错误: 非法的类型开始
     - cancelPendingApplication(): Cancels pending applications
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:26: 错误: 需要',', '}'或';'
     - cancelPendingApplication(): Cancels pending applications
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:26: 错误: 需要',', '}'或';'
     - cancelPendingApplication(): Cancels pending applications
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:26: 错误: 需要',', '}'或';'
     - cancelPendingApplication(): Cancels pending applications
                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:26: 错误: 需要',', '}'或';'
     - cancelPendingApplication(): Cancels pending applications
                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:28: 错误: 非法的类型开始
7. **EmailService Interface**: Abstraction for email sending.
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:28: 错误: 需要',', '}'或';'
7. **EmailService Interface**: Abstraction for email sending.
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:28: 错误: 需要',', '}'或';'
7. **EmailService Interface**: Abstraction for email sending.
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:28: 错误: 需要',', '}'或';'
7. **EmailService Interface**: Abstraction for email sending.
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:28: 错误: 非法的类型开始
7. **EmailService Interface**: Abstraction for email sending.
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:28: 错误: 需要',', '}'或';'
7. **EmailService Interface**: Abstraction for email sending.
                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:28: 错误: 需要',', '}'或';'
7. **EmailService Interface**: Abstraction for email sending.
                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:30: 错误: 需要',', '}'或';'
Key implementation details:
   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:30: 错误: 需要',', '}'或';'
Key implementation details:
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:30: 错误: 需要',', '}'或';'
Key implementation details:
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:31: 错误: 需要',', '}'或';'
- Bidirectional relationships maintained through Customer's application list
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:31: 错误: 需要',', '}'或';'
- Bidirectional relationships maintained through Customer's application list
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:31: 错误: 需要',', '}'或';'
- Bidirectional relationships maintained through Customer's application list
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:31: 错误: 需要',', '}'或';'
- Bidirectional relationships maintained through Customer's application list
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:31: 错误: 未结束的字符文字
- Bidirectional relationships maintained through Customer's application list
                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:31: 错误: 需要<标识符>
- Bidirectional relationships maintained through Customer's application list
                                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:32: 错误: 需要',', '}'或';'
- Eligibility based on failed attempts threshold (MAX_FAILED_ATTEMPTS=3)
             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:32: 错误: 需要',', '}'或';'
- Eligibility based on failed attempts threshold (MAX_FAILED_ATTEMPTS=3)
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:32: 错误: 需要',', '}'或';'
- Eligibility based on failed attempts threshold (MAX_FAILED_ATTEMPTS=3)
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:32: 错误: 需要',', '}'或';'
- Eligibility based on failed attempts threshold (MAX_FAILED_ATTEMPTS=3)
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:32: 错误: 需要',', '}'或';'
- Eligibility based on failed attempts threshold (MAX_FAILED_ATTEMPTS=3)
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:32: 错误: 需要',', '}'或';'
- Eligibility based on failed attempts threshold (MAX_FAILED_ATTEMPTS=3)
                                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:33: 错误: 非法的类型开始
- Javadoc added for all computational methods
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:33: 错误: 需要',', '}'或';'
- Javadoc added for all computational methods
         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:33: 错误: 需要',', '}'或';'
- Javadoc added for all computational methods
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:33: 错误: 非法的类型开始
- Javadoc added for all computational methods
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:33: 错误: 需要',', '}'或';'
- Javadoc added for all computational methods
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:33: 错误: 需要',', '}'或';'
- Javadoc added for all computational methods
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:33: 错误: 需要',', '}'或';'
- Javadoc added for all computational methods
                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:34: 错误: 非法的类型开始
- Status-based application filtering
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:34: 错误: 需要',', '}'或';'
- Status-based application filtering
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:34: 错误: 需要',', '}'或';'
- Status-based application filtering
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:34: 错误: 需要',', '}'或';'
- Status-based application filtering
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample7\src\FJC.java:34: 错误: 需要',', '}'或';'
- Status-based application filtering
                                    ^
100 个错误
仅显示前 100 个错误（共 125 个）；若要查看更多错误，请使用 -Xmaxerrs
=== END COMPILE LOG ===*/
