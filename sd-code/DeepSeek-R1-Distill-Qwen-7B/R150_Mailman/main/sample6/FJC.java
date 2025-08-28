import java.util.*;

class Area {
    int id;
public Area() {
    }
    Area(int id) {
        this.id = id;
    }
}

class Inhabitant {
    String name;
    String area;
    int id;
public Inhabitant() {
    }
    Inhabitant(String name, String area, int id) {
        this.name = name;
        this.area = area;
        this.id = id;
    }
    
    String getArea() {
        return area;
    }
    
    String getName() {
        return name;
    }
    
    String getUserId() {
        return id;
    }
}

class Mailman {
    String name;
    String area;
    int id;
public Mailman() {
    }
    Mailman(String name, String area, int id) {
        this.name = name;
        this.area = area;
        this.id = id;
    }
    
    String getArea() {
        return area;
    }
    
    String getName() {
        return name;
    }
    
    String getUserId() {
        return id;
    }
}

class MailDelivery {
    Inhabitant addressee;
    Mailman mailman;
    String type;
    String date;
    int id;
    
public MailDelivery() {
    }
    MailDelivery(Inhabitant addressee, Mailman mailman, String type, String date, int id) {
        this.addressee = addressee;
        this.mailman = mailman;
        this.type = type;
        this.date = date;
        this.id = id;
    }
    
    void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }
    
    void setMailman(Mailman mailman) {
        this.mailman = mailman;
    }
    
    void setType(String type) {
        this.type = type;
    }
    
    void setDate(String date) {
        this.date = date;
    }
    
    @Override
    public String toString() {
        return String.format("Addressee: %s, Mailman: %s, Type: %s, Date: %s", addressee.getName(), mailman.getName(), type, date);
    }
}

class MailmanManager {
    Map<Integer, List<Mailman>> areaMailmen = new HashMap<>();
    Map<Integer, List<Inhabitant>> areaInhabitants = new HashMap<>();
    
public MailmanManager() {
    }
    void addMailman(int area, Mailman mailman) {
        if (!areaMailmen.containsKey(area)) {
            areaMailmen.put(area, new ArrayList<>());
        }
        areaMailmen.get(area).add(mailman);
        areaInhabitants.put(area, areaInhabitants.getOrDefault(area, new ArrayList<>()).add(mailman));
    }
    
    void removeMailman(int area, Mailman mailman) {
        List<Mailman> list = getMailmenInArea(area);
        if (list != null && list.contains(mailman)) {
            list.remove(mailman);
            if (list.isEmpty()) {
                areaMailmen.put(area, null);
            }
        }
    }
    
    List<Mailman> getMailmenInArea(int area) {
        return areaMailmen.getOrDefault(area, Collections.emptyList());
    }
    
    List<Inhabitant> getInhabitantsInArea(int area) {
        return areaInhabitants.getOrDefault(area, Collections.emptyList());
    }
    
    void addInhabitant(int area, Inhabitant inhabitant) {
        if (!areaInhabitants.containsKey(area)) {
            areaInhabitants.put(area, new ArrayList<>());
        }
        areaInhabitants.get(area).add(inhabitant);
        addMailman(area, inhabitant);
    }
    
    Inhabitant findInhabitant(int area, String name) {
        List<Inhabitant> list = getInhabitantsInArea(area);
        for (Inhabitant inhabitant : list) {
            if (inhabitant.getName().equals(name)) {
                return inhabitant;
            }
        }
        return null;
    }
    
    void removeInhabitant(int area, String name) {
        Inhabitant inhabitant = findInhabitant(area, name);
        if (inhabitant == null) {
            return;
        }
        List<MailDelivery> mail = getAllMailForInhabitant(inhabitant);
        if (mail.isEmpty()) {
            return;
        }
        for (MailDelivery delivery : mail) {
            delivery.removeFromMailman(delivery.getMailman());
            delivery.setAddressee(delivery.getAddressee().remove(delivery.getMailman()));
        }
        Mailman newMailman = findNextMailman(area);
        if (newMailman != null) {
            for (MailDelivery delivery : mail) {
                assignMailman(delivery, newMailman);
            }
            removeMailman(area, newMailman);
        }
    }
    
    Mailman findNextMailman(int area) {
        for (Mailman mailman : getMailmenInArea(area)) {
            if (mailman != null) {
                return mailman;
            }
        }
        return null;
    }
}

 class Main {
public Main() {
    }
    public static void main(String[] args) {
        // Example usage
        Area area1 = new Area(1);
        Inhabitant in1 = new Inhabitant("John Doe", area1, 1);
        Mailman mailman1 = new Mailman("John", area1, 1);
        MailDelivery delivery1 = new MailDelivery(in1, mailman1, "letter", "2023-01-01", 1);
        
        MailmanManager mm = new MailmanManager();
        mm.addMailman(area1, mailman1);
        mm.addInhabitant(area1, in1);
        
        // Assign mailman
        boolean assigned = assignMailman(delivery1, mailman1);
        System.out.println("Assigned: " + assigned);
        
        // Remove inhabitant
        Inhabitant removedIn = mm.removeInhabitant(area1, "John Doe");
        System.out.println("Removed: " + removedIn != null);
        
        // Reassign mail
        Mailman newMailman = new Mailman("Jane", area1, 2);
        mm.removeMailman(area1, mailman1);
        mm.addMailman(area1, newMailman);
        
        boolean reassigned = assignMailman(delivery1, newMailman);
        System.out.println("Reassigned: " + reassigned);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:44:50
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:29: 错误: 不兼容的类型: int无法转换为String
        return id;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:52: 错误: 不兼容的类型: int无法转换为String
        return id;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:102: 错误: 不兼容的类型: Mailman无法转换为Inhabitant
        areaInhabitants.put(area, areaInhabitants.getOrDefault(area, new ArrayList<>()).add(mailman));
                                                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:128: 错误: 不兼容的类型: Inhabitant无法转换为Mailman
        addMailman(area, inhabitant);
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:146: 错误: 找不到符号
        List<MailDelivery> mail = getAllMailForInhabitant(inhabitant);
                                  ^
  符号:   方法 getAllMailForInhabitant(Inhabitant)
  位置: 类 MailmanManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:151: 错误: 找不到符号
            delivery.removeFromMailman(delivery.getMailman());
                                               ^
  符号:   方法 getMailman()
  位置: 类型为MailDelivery的变量 delivery
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:152: 错误: 找不到符号
            delivery.setAddressee(delivery.getAddressee().remove(delivery.getMailman()));
                                          ^
  符号:   方法 getAddressee()
  位置: 类型为MailDelivery的变量 delivery
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:152: 错误: 找不到符号
            delivery.setAddressee(delivery.getAddressee().remove(delivery.getMailman()));
                                                                         ^
  符号:   方法 getMailman()
  位置: 类型为MailDelivery的变量 delivery
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:157: 错误: 找不到符号
                assignMailman(delivery, newMailman);
                ^
  符号:   方法 assignMailman(MailDelivery,Mailman)
  位置: 类 MailmanManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:177: 错误: 不兼容的类型: Area无法转换为String
        Inhabitant in1 = new Inhabitant("John Doe", area1, 1);
                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:178: 错误: 不兼容的类型: Area无法转换为String
        Mailman mailman1 = new Mailman("John", area1, 1);
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:182: 错误: 不兼容的类型: Area无法转换为int
        mm.addMailman(area1, mailman1);
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:183: 错误: 不兼容的类型: Area无法转换为int
        mm.addInhabitant(area1, in1);
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:186: 错误: 找不到符号
        boolean assigned = assignMailman(delivery1, mailman1);
                           ^
  符号:   方法 assignMailman(MailDelivery,Mailman)
  位置: 类 Main
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:190: 错误: 不兼容的类型: Area无法转换为int
        Inhabitant removedIn = mm.removeInhabitant(area1, "John Doe");
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:194: 错误: 不兼容的类型: Area无法转换为String
        Mailman newMailman = new Mailman("Jane", area1, 2);
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:195: 错误: 不兼容的类型: Area无法转换为int
        mm.removeMailman(area1, mailman1);
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:196: 错误: 不兼容的类型: Area无法转换为int
        mm.addMailman(area1, newMailman);
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:198: 错误: 找不到符号
        boolean reassigned = assignMailman(delivery1, newMailman);
                             ^
  符号:   方法 assignMailman(MailDelivery,Mailman)
  位置: 类 Main
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
19 个错误
=== END COMPILE LOG ===*/
