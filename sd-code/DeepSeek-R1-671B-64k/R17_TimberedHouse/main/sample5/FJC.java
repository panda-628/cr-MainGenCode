<Your reasoning process>

Key Classes:
1. TimberedHouse: Represents a timbered house with materials and assigned carpenters.
2. Carpenter: Represents a carpenter with unique ID and wage.
3. TimberedHouseSystem: Manages houses and carpenters, implements business operations.

Key Methods in TimberedHouseSystem:
- createTimberedHouse: Validates material ranges and creates house if valid.
- addCarpenterToHouse: Assigns carpenter to house if not already assigned.
- removeCarpenterFromHouse: Removes carpenter from house (prevents last carpenter removal).
- add/remove Material methods: Update counts and validate ranges.
- calculateDailyLabourCost: Computes total daily labour cost.

Method Annotations:
- Javadoc for all computational methods per requirements.
- Private helper validateHouseMaterials checks material constraints.

Implementation Details:
- Bidirectional references: Carpenter ↔ TimberedHouse.
- Material setters are public for testing but operations use validation.
- Round labour cost to two decimals using BigDecimal.

Now the Java code:
/*=== COMPILE LOG ===
2025-07-01 18:53:06
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample5\src\FJC.java:1: 错误: 需要 class、interface、enum 或 record
<Your reasoning process>
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample5\src\FJC.java:20: 错误: 非法字符: '\u2194'
- Bidirectional references: Carpenter ? TimberedHouse.
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample5\src\FJC.java:21: 错误: 需要 class、interface、enum 或 record
- Material setters are public for testing but operations use validation.
                              ^
3 个错误
=== END COMPILE LOG ===*/
