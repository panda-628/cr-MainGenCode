Based on the domain description and computational requirements, we design the following classes:

1. **Customer**: Represents a bank customer with name, address, and a list of accounts.
2. **Account**: Abstract base class for accounts with common properties (id, balance).
3. **SavingsAccount**: Extends Account with an interest rate. Implements daily interest calculation.
4. **InvestmentAccount**: Extends Account with stock transactions. Implements stock purchasing and value calculation.
5. **StockTransaction**: Represents a stock purchase with ticker, quantity, and price.

Key methods with detailed Javadoc:

1. **Customer.addAccount()**: Adds an account with unique ID validation.
2. **Customer.removeAccount()**: Removes account only if balance is zero and (for investment accounts) no transactions exist.
3. **Account.deposit()**: Validates and processes deposits.
4. **SavingsAccount.applyDailyInterest()**: Calculates and adds daily interest.
5. **InvestmentAccount.buyStock()**: Validates stock purchases, applies commission, and records transactions.
6. **InvestmentAccount.calculateTotalValue()**: Computes account value (balance + stock value). Returns 0 if no transactions.

Implementation details:
- Getters/setters for all private fields to enable testing
- Bidirectional relationships not needed (Customer owns Accounts, but Accounts don't reference Customer)
- Rounding to two decimal places using Math.round()
- Strict validation for deposits and stock purchases
- Type checks when removing accounts
/*=== COMPILE LOG ===
2025-07-01 16:42:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample1\src\FJC.java:1: 错误: 需要 class、interface、enum 或 record
Based on the domain description and computational requirements, we design the following classes:
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample1\src\FJC.java:4: 错误: 需要<标识符>
2. **Account**: Abstract base class for accounts with common properties (id, balance).
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample1\src\FJC.java:19: 错误: 需要 class、interface、enum 或 record
- Getters/setters for all private fields to enable testing
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample1\src\FJC.java:20: 错误: 未结束的字符文字
- Bidirectional relationships not needed (Customer owns Accounts, but Accounts don't reference Customer)
                                                                                  ^
4 个错误
=== END COMPILE LOG ===*/
