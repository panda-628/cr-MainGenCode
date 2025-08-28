package mailmanangement;

import java.util.ArrayList;
import java.util.List;

 class GeographicalArea {
    private final String name;
    private final List<Inhabitant> inhabitants;
    private final List<Mailman> mailmen;
    
public GeographicalArea() {
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
    }
    public GeographicalArea(String name) {
        this.name = name;
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addInhabitant(Inhabitant inhabitant) {
        this.inhabitants.add(inhabitant);
    }

    public Inhabitant[] getInhabitants() {
        return this.inhabitants.toArray(new Inhabitant[0]);
    }

    public void removeInhabitant(Inhabitant inhabitant) {
        this.inhabitants.remove(inhabitant);
    }

    public void addMailman(Mailman mailman) {
        this.mailmen.add(mailman);
    }

    public Mailman[] getMailmen() {
        return this.mailmen.toArray(new Mailman[0]);
    }

    public void removeMailman(Mailman mailman) {
        this.mailmen.remove(mailman);
    }

    public boolean assignMailman(Delivery delivery) {
        if (!getSameArea(mailman, delivery.getInhabitant())) {
            return false;
        }
        if (isMailmanAssigned(delivery)) {
            return false;
        }
        assignMail(delivery);
        return true;
    }

    public boolean removeInhabitantFromDeliveries(Inhabitant inhabitant) {
        for (Delivery delivery : getAllDeliveries()) {
            if (delivery.getInhabitant().equals(inhabitant)) {
                delivery.setInhabitant(null);
            }
        }
        return true;
    }

    private boolean getSameArea(Mailman mailman, Inhabitant inhabitant) {
        for (GeographicalArea area : getAreas()) {
            if (area.containsMailman(mailman) && area.containsInhabitant(inhabitant)) {
                return true;
            }
        }
        return false;
    }

    private Mailman[] getMailmenInArea(GeographicalArea area) {
        return area.mailmen.toArray(new Mailman[0]);
    }

    private boolean isMailmanAssigned(Delivery delivery) {
        return delivery.getMailman() != null;
    }

    private void assignMail(Delivery delivery) {
        if (getSameArea(getMailmenInArea(), delivery.getInhabitant())) {
            return;
        }
        throw new IllegalStateException("Cannot assign mailman to delivery: incompatible area");
    }

    public List<Delivery> getAllDeliveries() {
        return new ArrayList<>(getAreaDeliveries());
    }

    private List<Delivery> getAreaDeliveries() {
        List<Delivery> deliveries = new ArrayList<>();
        for (GeographicalArea area : getAreas()) {
            deliveries.addAll(area.getDeliveries());
        }
        return deliveries;
    }

    // Other methods...
}

 class Inhabitant {
    private final String name;
    private final String address;
    private final GeographicalArea area;

public Inhabitant() {
    }
    public Inhabitant(String name, String address, GeographicalArea area) {
        this.name = name;
        this.address = address;
        this.area = area;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public void addArea(GeographicalArea area) {
        area.addInhabitant(this);
    }

    public void removeArea(GeographicalArea area) {
        area.removeInhabitant(this);
    }

    // Other methods...
}

 class Mailman {
    private final String name;
    private final GeographicalArea area;

public Mailman() {
    }
    public Mailman(String name, GeographicalArea area) {
        this.name = name;
        this.area = area;
    }

    public String getName() {
        return name;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public void addArea(GeographicalArea area) {
        area.addMailman(this);
    }

    public void removeArea(GeographicalArea area) {
        area.removeMailman(this);
    }

    // Other methods...
}

 class Delivery {
    private final String type;
    private final Inhabitant inhabitant;
    private final Mailman mailman;
    private final GeographicalArea area;

public Delivery() {
    }
    public Delivery(String type, Inhabitant inhabitant, Mailman mailman, GeographicalArea area) {
        this.type = type;
        this.inhabitant = inhabitant;
        this.mailman = mailman;
        this.area = area;
    }

    public String getType() {
        return type;
    }

    public Inhabitant getInhabitant() {
        return inhabitant;
    }

    public Mailman getMailman() {
        return mailman;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public void setInhabitant(Inhabitant inhabitant) {
        this.inhabitant = inhabitant;
    }

    public void setMailman(Mailman mailman) {
        this.mailman = mailman;
    }

    public void assignMail(Delivery delivery) {
        if (getSameArea(mailman, delivery.getInhabitant()) && !isAssigned(delivery)) {
            delivery.setMailman(mailman);
        }
    }

    public void removeInhabitant(Delivery delivery) {
        if (delivery.getInhabitant() != null) {
            delivery.setInhabitant(null);
        }
    }

    public void removeMailman(Delivery delivery) {
        if (delivery.getMailman() != null) {
            delivery.setMailman(null);
        }
    }

    private boolean getSameArea(Mailman mailman, Inhabitant inhabitant) {
        return mailman.getArea().containsInhabitant(inhabitant) && mailman.getArea().containsMailman(mailman);
    }

    public boolean isAssigned(Delivery delivery) {
        return delivery.getMailman() != null;
    }

    public void getAllMailmen() {
        return new ArrayList<>(getAreaMailmen());
    }

    private Mailman[] getAreaMailmen(GeographicalArea area) {
        return area.mailmen.toArray(new Mailman[0]);
    }

    public void removeInhabitantFromAllMail() {
        for (GeographicalArea area : getAreas()) {
            for (Inhabitant inhabitant : area.getInhabitants()) {
                for (Delivery delivery : area.getDeliveries()) {
                    if (delivery.getInhabitant().equals(inhabitant)) {
                        delivery.setInhabitant(null);
                    }
                }
            }
        }
    }

    public void removeMailmenFromAllDeliveries(Mailman mailman) {
        for (GeographicalArea area : getAreas()) {
            for (Mailman areaMailman : area.mailmen) {
                if (areaMailman.equals(mailman)) {
                    for (Delivery delivery : area.getDeliveries()) {
                        if (delivery.getMailman() != null && delivery.getMailman().equals(mailman)) {
                            delivery.setMailman(null);
                        }
                    }
                }
            }
        }
    }

    public void removeAllInhabitantMail(Delivery delivery) {
        for (GeographicalArea area : getAreas()) {
            for (Inhabitant inhabitant : area.getInhabitants()) {
                if (delivery.getInhabitant().equals(inhabitant)) {
                    delivery.setInhabitant(null);
                }
            }
        }
        for (GeographicalArea area : getAreas()) {
            for (Mailman mailman : area.mailmen) {
                if (delivery.getMailman().equals(mailman)) {
                    delivery.setMailman(null);
                }
            }
        }
    }

    public void removeAllMailmenFromAreas() {
        for (GeographicalArea area : getAreas()) {
            for (Mailman mailman : area.mailmen) {
                area.removeMailman(mailman);
            }
        }
    }

    public void removeAllInhabitantsFromAreas() {
        for (GeographicalArea area : getAreas()) {
            for (Inhabitant inhabitant : area.getInhabitants()) {
                area.removeInhabitant(inhabitant);
            }
        }
    }

    // Other methods...
}
/*=== COMPILE LOG ===
2025-06-29 17:44:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:46: 错误: 找不到符号
        if (!getSameArea(mailman, delivery.getInhabitant())) {
                         ^
  符号:   变量 mailman
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:66: 错误: 找不到符号
        for (GeographicalArea area : getAreas()) {
                                     ^
  符号:   方法 getAreas()
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:67: 错误: 找不到符号
            if (area.containsMailman(mailman) && area.containsInhabitant(inhabitant)) {
                    ^
  符号:   方法 containsMailman(Mailman)
  位置: 类型为GeographicalArea的变量 area
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:67: 错误: 找不到符号
            if (area.containsMailman(mailman) && area.containsInhabitant(inhabitant)) {
                                                     ^
  符号:   方法 containsInhabitant(Inhabitant)
  位置: 类型为GeographicalArea的变量 area
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:83: 错误: 无法将类 GeographicalArea中的方法 getMailmenInArea应用到给定类型;
        if (getSameArea(getMailmenInArea(), delivery.getInhabitant())) {
                        ^
  需要: GeographicalArea
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:95: 错误: 找不到符号
        for (GeographicalArea area : getAreas()) {
                                     ^
  符号:   方法 getAreas()
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:96: 错误: 找不到符号
            deliveries.addAll(area.getDeliveries());
                                  ^
  符号:   方法 getDeliveries()
  位置: 类型为GeographicalArea的变量 area
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:196: 错误: 无法为 final 变量 inhabitant 分配值
        this.inhabitant = inhabitant;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:200: 错误: 无法为 final 变量 mailman 分配值
        this.mailman = mailman;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:222: 错误: 找不到符号
        return mailman.getArea().containsInhabitant(inhabitant) && mailman.getArea().containsMailman(mailman);
                                ^
  符号:   方法 containsInhabitant(Inhabitant)
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:222: 错误: 找不到符号
        return mailman.getArea().containsInhabitant(inhabitant) && mailman.getArea().containsMailman(mailman);
                                                                                    ^
  符号:   方法 containsMailman(Mailman)
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:230: 错误: 不兼容的类型: 意外的返回值
        return new ArrayList<>(getAreaMailmen());
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:230: 错误: 无法将类 Delivery中的方法 getAreaMailmen应用到给定类型;
        return new ArrayList<>(getAreaMailmen());
                               ^
  需要: GeographicalArea
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:234: 错误: mailmen 在 GeographicalArea 中是 private 访问控制
        return area.mailmen.toArray(new Mailman[0]);
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:238: 错误: 找不到符号
        for (GeographicalArea area : getAreas()) {
                                     ^
  符号:   方法 getAreas()
  位置: 类 Delivery
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:240: 错误: 找不到符号
                for (Delivery delivery : area.getDeliveries()) {
                                             ^
  符号:   方法 getDeliveries()
  位置: 类型为GeographicalArea的变量 area
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:250: 错误: 找不到符号
        for (GeographicalArea area : getAreas()) {
                                     ^
  符号:   方法 getAreas()
  位置: 类 Delivery
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:251: 错误: mailmen 在 GeographicalArea 中是 private 访问控制
            for (Mailman areaMailman : area.mailmen) {
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:253: 错误: 找不到符号
                    for (Delivery delivery : area.getDeliveries()) {
                                                 ^
  符号:   方法 getDeliveries()
  位置: 类型为GeographicalArea的变量 area
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:264: 错误: 找不到符号
        for (GeographicalArea area : getAreas()) {
                                     ^
  符号:   方法 getAreas()
  位置: 类 Delivery
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:271: 错误: 找不到符号
        for (GeographicalArea area : getAreas()) {
                                     ^
  符号:   方法 getAreas()
  位置: 类 Delivery
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:272: 错误: mailmen 在 GeographicalArea 中是 private 访问控制
            for (Mailman mailman : area.mailmen) {
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:281: 错误: 找不到符号
        for (GeographicalArea area : getAreas()) {
                                     ^
  符号:   方法 getAreas()
  位置: 类 Delivery
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:282: 错误: mailmen 在 GeographicalArea 中是 private 访问控制
            for (Mailman mailman : area.mailmen) {
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:289: 错误: 找不到符号
        for (GeographicalArea area : getAreas()) {
                                     ^
  符号:   方法 getAreas()
  位置: 类 Delivery
25 个错误
=== END COMPILE LOG ===*/
