We are modeling a timbered house system with the following key components:
1. **House**: Represents a timbered house with properties: hid (unique ID), rooms, floors, logs, bricks, nails, and a list of carpenters.
2. **Carpenter**: Represents a carpenter with properties: cid (unique ID), name, hourly wage, and a reference to the house they are currently assigned to.

Functional requirements:
1. **Create a timbered house**: Validate input ranges for logs (5-10), bricks (200-400), nails (1000-2000). If valid, create the house and return true; else false.
2. **Add carpenter to a house**: Assign a carpenter to a house only if they are not currently assigned elsewhere. Maintain bidirectional relationship.
3. **Remove a carpenter from a house**: Remove the carpenter from the house and clear their assignment. Maintain bidirectional relationship.
4. **Add/remove building materials**: Adjust counts of logs, bricks, or nails and validate the new totals stay within allowed ranges.
5. **Calculate daily labour cost**: Sum the hourly wages of all carpenters assigned to the house, multiply by 8 hours, and round to two decimal places.

Key considerations:
- Bidirectional relationships: When a carpenter is added to a house, the carpenter's current house reference must be updated, and vice versa.
- Validation: Material counts must be within specified ranges after any addition/removal.
- Encapsulation: Use private fields with public getters and setters as required.

We'll implement the following classes:
- `TimberedHouseSystem`: Central manager to handle house and carpenter operations.
- `House`: Represents a timbered house with methods to manage materials and carpenters.
- `Carpenter`: Represents a carpenter with methods to manage their assignment.

Javadoc comments will be added to methods implementing computational requirements as specified.
/*=== COMPILE LOG ===
2025-07-01 18:53:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample9\src\FJC.java:1: 错误: 需要 class、interface、enum 或 record
We are modeling a timbered house system with the following key components:
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample9\src\FJC.java:6: 错误: 需要 class、interface、enum 或 record
1. **Create a timbered house**: Validate input ranges for logs (5-10), bricks (200-400), nails (1000-2000). If valid, create the house and return true; else false.
                                                                                                                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample9\src\FJC.java:13: 错误: 未结束的字符文字
- Bidirectional relationships: When a carpenter is added to a house, the carpenter's current house reference must be updated, and vice versa.
                                                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample9\src\FJC.java:15: 错误: 需要 class、interface、enum 或 record
- Encapsulation: Use private fields with public getters and setters as required.
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample9\src\FJC.java:17: 错误: 未结束的字符文字
We'll implement the following classes:
  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample9\src\FJC.java:18: 错误: 非法字符: '`'
- `TimberedHouseSystem`: Central manager to handle house and carpenter operations.
  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample9\src\FJC.java:18: 错误: 非法字符: '`'
- `TimberedHouseSystem`: Central manager to handle house and carpenter operations.
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample9\src\FJC.java:19: 错误: 非法字符: '`'
- `House`: Represents a timbered house with methods to manage materials and carpenters.
  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample9\src\FJC.java:19: 错误: 非法字符: '`'
- `House`: Represents a timbered house with methods to manage materials and carpenters.
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample9\src\FJC.java:20: 错误: 非法字符: '`'
- `Carpenter`: Represents a carpenter with methods to manage their assignment.
  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample9\src\FJC.java:20: 错误: 非法字符: '`'
- `Carpenter`: Represents a carpenter with methods to manage their assignment.
            ^
11 个错误
=== END COMPILE LOG ===*/
