abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    public RegisteredMail(Mailman carrier, Inhabitant addressee) {
        this.carrier = carrier;
        this.addressee = addressee;
    }

    public void setCarrier(Mailman carrier) {
        this.carrier = carrier;
    }

    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }

    public Mailman getCarrier() {
        return carrier;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }
}

abstract class Mailman {
    private GeographicalArea area;

    public Mailman(GeographicalArea area) {
        this.area = area;
    }
}

abstract class Inhabitant {
    private GeographicalArea area;

    public Inhabitant(GeographicalArea area) {
        this.area = area;
    }
}

class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private GeographicalArea area;

    public GeographicalArea() {
        this.area = null;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public void setInhabitants(List<Inhabitant> inhabitants) {
        this.inhabitants = inhabitants;
    }

    public boolean addInhabitant(Inhabitant newInhab) {
        if (inhabitants.contains(newInhab)) {
            return false;
        }
        inhabitants.add(newInhab);
        for (RegisteredMail mail : getMail()) {
            if (mail.getAddressee() == newInhab) {
                mail.setCarrier(null);
            }
        }
        return true;
    }

    public boolean removeInhabitant(Inhabitant newInhab) {
        if (!inhabitants.contains(newInhab)) {
            return false;
        }
        List<Inhabitant> currentInhabitants = getInhabitants();
        currentInhabitants.remove(newInhab);
        for (RegisteredMail mail : getMail()) {
            if (mail.getAddressee() == newInhab) {
                mail.setCarrier(null);
            }
        }
        if (mailmen.isEmpty()) {
            return false;
        }
        return true;
    }

    public boolean addMailman(Mailman newMailman) {
        if (mailmen.contains(newMailman)) {
            return false;
        }
        mailmen.add(newMailman);
        return true;
    }

    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (newMailman == null || newMailman.getArea() != mailmanToRemove.getArea()) {
            return false;
        }
        if (mailmen.size() == 1) {
            return false;
        }
        for (RegisteredMail mail : getMail()) {
            if (mail.getCarrier() == mailmanToRemove) {
                mail.setCarrier(newMailman);
            }
        }
        List<Mailman> currentMailmen = mailmen;
        currentMailmen.remove(mailmanToRemove);
        currentMailmen.add(newMailman);
        return true;
    }

    public List<RegisteredMail> getAllDeliveries() {
        return getMail();
    }

    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (carrier.getArea() != addressee.getArea()) {
            return false;
        }
        for (RegisteredMail existingMail : getAllDeliveries()) {
            if (existingMail.getCarrier().equals(carrier) && existingMail.getAddressee().equals(addressee)) {
                return false;
            }
        }
        mail.setCarrier(carrier);
        mail.setAddressee(addressee);
        return true;
    }

    public List<RegisteredMail> listMailItems(Inhabitant inhabitant) {
        List<RegisteredMail> result = new ArrayList<>();
        for (RegisteredMail mail : getMail()) {
            if (mail.getAddressee() == inhabitant) {
                result.add(mail);
            }
        }
        return result;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:13:50
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:44: 错误: 找不到符号
    private List<Mailman> mailmen = new ArrayList<>();
            ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:45: 错误: 找不到符号
    private List<Inhabitant> inhabitants = new ArrayList<>();
            ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:60: 错误: 找不到符号
    public List<Mailman> getMailmen() {
           ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:64: 错误: 找不到符号
    public void setMailmen(List<Mailman> mailmen) {
                           ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:68: 错误: 找不到符号
    public List<Inhabitant> getInhabitants() {
           ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:72: 错误: 找不到符号
    public void setInhabitants(List<Inhabitant> inhabitants) {
                               ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:132: 错误: 找不到符号
    public List<RegisteredMail> getAllDeliveries() {
           ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:150: 错误: 找不到符号
    public List<RegisteredMail> listMailItems(Inhabitant inhabitant) {
           ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:44: 错误: 找不到符号
    private List<Mailman> mailmen = new ArrayList<>();
                                        ^
  符号:   类 ArrayList
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:45: 错误: 找不到符号
    private List<Inhabitant> inhabitants = new ArrayList<>();
                                               ^
  符号:   类 ArrayList
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:81: 错误: 找不到符号
        for (RegisteredMail mail : getMail()) {
                                   ^
  符号:   方法 getMail()
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:93: 错误: 找不到符号
        List<Inhabitant> currentInhabitants = getInhabitants();
        ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:95: 错误: 找不到符号
        for (RegisteredMail mail : getMail()) {
                                   ^
  符号:   方法 getMail()
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:115: 错误: 找不到符号
        if (newMailman == null || newMailman.getArea() != mailmanToRemove.getArea()) {
                                            ^
  符号:   方法 getArea()
  位置: 类型为Mailman的变量 newMailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:115: 错误: 找不到符号
        if (newMailman == null || newMailman.getArea() != mailmanToRemove.getArea()) {
                                                                         ^
  符号:   方法 getArea()
  位置: 类型为Mailman的变量 mailmanToRemove
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:121: 错误: 找不到符号
        for (RegisteredMail mail : getMail()) {
                                   ^
  符号:   方法 getMail()
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:126: 错误: 找不到符号
        List<Mailman> currentMailmen = mailmen;
        ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:133: 错误: 找不到符号
        return getMail();
               ^
  符号:   方法 getMail()
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:137: 错误: 找不到符号
        if (carrier.getArea() != addressee.getArea()) {
                   ^
  符号:   方法 getArea()
  位置: 类型为Mailman的变量 carrier
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:137: 错误: 找不到符号
        if (carrier.getArea() != addressee.getArea()) {
                                          ^
  符号:   方法 getArea()
  位置: 类型为Inhabitant的变量 addressee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:151: 错误: 找不到符号
        List<RegisteredMail> result = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:151: 错误: 找不到符号
        List<RegisteredMail> result = new ArrayList<>();
                                          ^
  符号:   类 ArrayList
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:152: 错误: 找不到符号
        for (RegisteredMail mail : getMail()) {
                                   ^
  符号:   方法 getMail()
  位置: 类 GeographicalArea
23 个错误
=== END COMPILE LOG ===*/
