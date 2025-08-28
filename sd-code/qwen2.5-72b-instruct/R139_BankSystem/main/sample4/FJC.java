### Reasoning Process

1. **Domain Analysis**:
   - The system involves two main entities: `Customer` and `Account`. 
   - `Account` has two subtypes: `SavingsAccount` and `InvestmentAccount`.
   - `InvestmentAccount` interacts with `StockTransaction`, which records stock purchases.
   - Relationships:
     - A `Customer` can have multiple `Account` objects.
     - Each `Account` belongs to a single `Customer`.
     - `InvestmentAccount` maintains a list of `StockTransaction` objects.

2. **Key Methods**:
   - **Manage Accounts**:
     - Add/remove accounts to/from a customer.
     - Ensure accounts are only removed if they meet the criteria (no balance or transactions).
   - **Deposit Operation**:
     - Validate deposit amount and update account balance.
   - **Daily Interest Calculation**:
     - Calculate daily interest for `SavingsAccount` and update the balance.
   - **Buy Stocks**:
     - Validate sufficient balance, calculate commission, and record transactions.
   - **Calculate Investment Account Value**:
     - Compute the total value of stocks and add it to the account balance.

3. **Implementation Details**:
   - Use encapsulation with private fields and public getter/setter methods.
   - Ensure bidirectional relationships between `Customer` and `Account`.
   - Use helper methods for validation and calculations.
   - Format monetary values to two decimal places using `BigDecimal`.

4. **Javadoc Comments**:
   - Provide detailed descriptions for all computational methods, including parameters, return values, and logic.

### Java Code Implementation
/*=== COMPILE LOG ===
2025-06-29 09:29:34
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:1: 错误: 非法字符: '#'
### Reasoning Process
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:1: 错误: 非法字符: '#'
### Reasoning Process
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:1: 错误: 非法字符: '#'
### Reasoning Process
  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:1: 错误: 需要 class、interface、enum 或 record
### Reasoning Process
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:4: 错误: 非法字符: '`'
   - The system involves two main entities: `Customer` and `Account`. 
                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:4: 错误: 非法字符: '`'
   - The system involves two main entities: `Customer` and `Account`. 
                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:4: 错误: 非法字符: '`'
   - The system involves two main entities: `Customer` and `Account`. 
                                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:4: 错误: 非法字符: '`'
   - The system involves two main entities: `Customer` and `Account`. 
                                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:5: 错误: 非法字符: '`'
   - `Account` has two subtypes: `SavingsAccount` and `InvestmentAccount`.
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:5: 错误: 非法字符: '`'
   - `Account` has two subtypes: `SavingsAccount` and `InvestmentAccount`.
             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:5: 错误: 非法字符: '`'
   - `Account` has two subtypes: `SavingsAccount` and `InvestmentAccount`.
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:5: 错误: 非法字符: '`'
   - `Account` has two subtypes: `SavingsAccount` and `InvestmentAccount`.
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:5: 错误: 非法字符: '`'
   - `Account` has two subtypes: `SavingsAccount` and `InvestmentAccount`.
                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:5: 错误: 非法字符: '`'
   - `Account` has two subtypes: `SavingsAccount` and `InvestmentAccount`.
                                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:6: 错误: 非法字符: '`'
   - `InvestmentAccount` interacts with `StockTransaction`, which records stock purchases.
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:6: 错误: 非法字符: '`'
   - `InvestmentAccount` interacts with `StockTransaction`, which records stock purchases.
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:6: 错误: 非法字符: '`'
   - `InvestmentAccount` interacts with `StockTransaction`, which records stock purchases.
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:6: 错误: 非法字符: '`'
   - `InvestmentAccount` interacts with `StockTransaction`, which records stock purchases.
                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:8: 错误: 非法字符: '`'
     - A `Customer` can have multiple `Account` objects.
         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:8: 错误: 非法字符: '`'
     - A `Customer` can have multiple `Account` objects.
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:8: 错误: 非法字符: '`'
     - A `Customer` can have multiple `Account` objects.
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:8: 错误: 非法字符: '`'
     - A `Customer` can have multiple `Account` objects.
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:9: 错误: 非法字符: '`'
     - Each `Account` belongs to a single `Customer`.
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:9: 错误: 非法字符: '`'
     - Each `Account` belongs to a single `Customer`.
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:9: 错误: 非法字符: '`'
     - Each `Account` belongs to a single `Customer`.
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:9: 错误: 非法字符: '`'
     - Each `Account` belongs to a single `Customer`.
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:10: 错误: 非法字符: '`'
     - `InvestmentAccount` maintains a list of `StockTransaction` objects.
       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:10: 错误: 非法字符: '`'
     - `InvestmentAccount` maintains a list of `StockTransaction` objects.
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:10: 错误: 非法字符: '`'
     - `InvestmentAccount` maintains a list of `StockTransaction` objects.
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:10: 错误: 非法字符: '`'
     - `InvestmentAccount` maintains a list of `StockTransaction` objects.
                                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:19: 错误: 非法字符: '`'
     - Calculate daily interest for `SavingsAccount` and update the balance.
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:19: 错误: 非法字符: '`'
     - Calculate daily interest for `SavingsAccount` and update the balance.
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:26: 错误: 需要 class、interface、enum 或 record
   - Use encapsulation with private fields and public getter/setter methods.
                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:27: 错误: 非法字符: '`'
   - Ensure bidirectional relationships between `Customer` and `Account`.
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:27: 错误: 非法字符: '`'
   - Ensure bidirectional relationships between `Customer` and `Account`.
                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:27: 错误: 非法字符: '`'
   - Ensure bidirectional relationships between `Customer` and `Account`.
                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:27: 错误: 非法字符: '`'
   - Ensure bidirectional relationships between `Customer` and `Account`.
                                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:29: 错误: 非法字符: '`'
   - Format monetary values to two decimal places using `BigDecimal`.
                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:29: 错误: 非法字符: '`'
   - Format monetary values to two decimal places using `BigDecimal`.
                                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:34: 错误: 非法字符: '#'
### Java Code Implementation
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:34: 错误: 非法字符: '#'
### Java Code Implementation
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample4\src\FJC.java:34: 错误: 非法字符: '#'
### Java Code Implementation
  ^
42 个错误
=== END COMPILE LOG ===*/
