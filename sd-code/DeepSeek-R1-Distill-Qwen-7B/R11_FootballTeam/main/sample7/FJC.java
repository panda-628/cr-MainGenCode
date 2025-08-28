import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;

 class Position {
    enum Position {
        FORWARD(),
        MIDFIELDER(),
        GOALKEEPER()
public Position() {
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:33:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample7\src\FJC.java:7: 错误: 已在程序包 未命名程序包中定义了类 Position
    enum Position {
    ^
1 个错误
=== END COMPILE LOG ===*/
