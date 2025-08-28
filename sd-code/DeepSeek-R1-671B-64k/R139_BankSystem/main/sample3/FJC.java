The task requires implementing a bank system with customers and accounts (savings and investment). Key points:

1. **Classes Needed**:
   - `Customer`: Represents a bank customer with name, address, and a list of accounts.
   - `Account`: Abstract base class for accounts with common properties (id, balance).
   - `SavingsAccount`: Extends `Account` with an interest rate. Includes daily interest calculation.
   - `InvestmentAccount`: Extends `Account` with stock transactions. Supports buying stocks and calculating account value.
   - `StockTransaction`: Represents a stock purchase with ticker, quantity, and price.

2. **Key Methods**:
   - `Customer.addAccount()`: Adds an account with uniqueness check.
   - `Customer.removeAccount()`: Removes an account if balance is zero and no stock transactions.
   - `Account.deposit()`: Validates and processes deposits.
   - `SavingsAccount.applyDailyInterest()`: Calculates and adds daily interest.
   - `InvestmentAccount.buyStock()`: Processes stock purchases with commission.
   - `InvestmentAccount.calculateTotalValue()`: Computes account value including stocks.

3. **Bidirectional Relationships**:
   - `Customer` maintains a list of `Account` objects.
   - Each `Account` references its owner (`Customer`). Back-references are updated when adding/removing accounts.

4. **Computational Logic**:
   - **Deposits**: Validate amount (positive, ≤ $1,000,000) using `BigDecimal` for precision.
   - **Interest Calculation**: Daily interest = balance * rate / 360, rounded to two decimals.
   - **Stock Purchases**: Total cost = (quantity * price) * 1.1 (includes 10% commission). Validates sufficient balance.
   - **Investment Value**: Account balance + (sum of each stock's quantity * purchase price * 1.1). Returns 0 if no stocks.

5. **Error Handling**:
   - Deposit validation returns `false` for invalid amounts.
   - Stock purchase fails with insufficient funds.
   - Account removal fails if balance isn't zero or stocks exist.

6. **Javadoc**:
   - Detailed comments for all computational methods including parameters, returns, and logic.

Implementation uses `BigDecimal` for financial precision and avoids `System.out.println`.
/*=== COMPILE LOG ===
2025-07-01 16:44:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:1: 错误: 需要 class、interface、enum 或 record
The task requires implementing a bank system with customers and accounts (savings and investment). Key points:
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:4: 错误: 非法字符: '`'
   - `Customer`: Represents a bank customer with name, address, and a list of accounts.
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:4: 错误: 非法字符: '`'
   - `Customer`: Represents a bank customer with name, address, and a list of accounts.
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:5: 错误: 非法字符: '`'
   - `Account`: Abstract base class for accounts with common properties (id, balance).
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:5: 错误: 非法字符: '`'
   - `Account`: Abstract base class for accounts with common properties (id, balance).
             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:5: 错误: 需要<标识符>
   - `Account`: Abstract base class for accounts with common properties (id, balance).
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:6: 错误: 非法字符: '`'
   - `SavingsAccount`: Extends `Account` with an interest rate. Includes daily interest calculation.
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:6: 错误: 非法字符: '`'
   - `SavingsAccount`: Extends `Account` with an interest rate. Includes daily interest calculation.
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:6: 错误: 非法字符: '`'
   - `SavingsAccount`: Extends `Account` with an interest rate. Includes daily interest calculation.
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:6: 错误: 非法字符: '`'
   - `SavingsAccount`: Extends `Account` with an interest rate. Includes daily interest calculation.
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:7: 错误: 非法字符: '`'
   - `InvestmentAccount`: Extends `Account` with stock transactions. Supports buying stocks and calculating account value.
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:7: 错误: 非法字符: '`'
   - `InvestmentAccount`: Extends `Account` with stock transactions. Supports buying stocks and calculating account value.
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:7: 错误: 非法字符: '`'
   - `InvestmentAccount`: Extends `Account` with stock transactions. Supports buying stocks and calculating account value.
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:7: 错误: 非法字符: '`'
   - `InvestmentAccount`: Extends `Account` with stock transactions. Supports buying stocks and calculating account value.
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:8: 错误: 非法字符: '`'
   - `StockTransaction`: Represents a stock purchase with ticker, quantity, and price.
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:8: 错误: 非法字符: '`'
   - `StockTransaction`: Represents a stock purchase with ticker, quantity, and price.
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:11: 错误: 非法字符: '`'
   - `Customer.addAccount()`: Adds an account with uniqueness check.
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:11: 错误: 非法字符: '`'
   - `Customer.addAccount()`: Adds an account with uniqueness check.
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:12: 错误: 非法字符: '`'
   - `Customer.removeAccount()`: Removes an account if balance is zero and no stock transactions.
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:12: 错误: 非法字符: '`'
   - `Customer.removeAccount()`: Removes an account if balance is zero and no stock transactions.
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:13: 错误: 非法字符: '`'
   - `Account.deposit()`: Validates and processes deposits.
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:13: 错误: 非法字符: '`'
   - `Account.deposit()`: Validates and processes deposits.
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:14: 错误: 非法字符: '`'
   - `SavingsAccount.applyDailyInterest()`: Calculates and adds daily interest.
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:14: 错误: 非法字符: '`'
   - `SavingsAccount.applyDailyInterest()`: Calculates and adds daily interest.
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:15: 错误: 非法字符: '`'
   - `InvestmentAccount.buyStock()`: Processes stock purchases with commission.
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:15: 错误: 非法字符: '`'
   - `InvestmentAccount.buyStock()`: Processes stock purchases with commission.
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:16: 错误: 非法字符: '`'
   - `InvestmentAccount.calculateTotalValue()`: Computes account value including stocks.
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:16: 错误: 非法字符: '`'
   - `InvestmentAccount.calculateTotalValue()`: Computes account value including stocks.
                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:19: 错误: 非法字符: '`'
   - `Customer` maintains a list of `Account` objects.
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:19: 错误: 非法字符: '`'
   - `Customer` maintains a list of `Account` objects.
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:19: 错误: 非法字符: '`'
   - `Customer` maintains a list of `Account` objects.
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:19: 错误: 非法字符: '`'
   - `Customer` maintains a list of `Account` objects.
                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:20: 错误: 非法字符: '`'
   - Each `Account` references its owner (`Customer`). Back-references are updated when adding/removing accounts.
          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:20: 错误: 非法字符: '`'
   - Each `Account` references its owner (`Customer`). Back-references are updated when adding/removing accounts.
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:20: 错误: 非法字符: '`'
   - Each `Account` references its owner (`Customer`). Back-references are updated when adding/removing accounts.
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:20: 错误: 非法字符: '`'
   - Each `Account` references its owner (`Customer`). Back-references are updated when adding/removing accounts.
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:23: 错误: 非法字符: '\u2264'
   - **Deposits**: Validate amount (positive, ≤ $1,000,000) using `BigDecimal` for precision.
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:23: 错误: 非法字符: '`'
   - **Deposits**: Validate amount (positive, ≤ $1,000,000) using `BigDecimal` for precision.
                                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:23: 错误: 非法字符: '`'
   - **Deposits**: Validate amount (positive, ≤ $1,000,000) using `BigDecimal` for precision.
                                                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:26: 错误: 未结束的字符文字
   - **Investment Value**: Account balance + (sum of each stock's quantity * purchase price * 1.1). Returns 0 if no stocks.
                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:29: 错误: 非法字符: '`'
   - Deposit validation returns `false` for invalid amounts.
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:29: 错误: 非法字符: '`'
   - Deposit validation returns `false` for invalid amounts.
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:31: 错误: 未结束的字符文字
   - Account removal fails if balance isn't zero or stocks exist.
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:36: 错误: 非法字符: '`'
Implementation uses `BigDecimal` for financial precision and avoids `System.out.println`.
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:36: 错误: 非法字符: '`'
Implementation uses `BigDecimal` for financial precision and avoids `System.out.println`.
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:36: 错误: 非法字符: '`'
Implementation uses `BigDecimal` for financial precision and avoids `System.out.println`.
                                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample3\src\FJC.java:36: 错误: 非法字符: '`'
Implementation uses `BigDecimal` for financial precision and avoids `System.out.println`.
                                                                                       ^
47 个错误
=== END COMPILE LOG ===*/
