import java.util.ArrayList;
import java.util.List;

 class Mailman {
    private List<Mailman> mailmen;
    private List<Inhabitant> inhabitants;

    public Mailman() {
        mailmen = new ArrayList<>();
        inhabitants = new ArrayList<>();
    }

    public void listRegisteredMail() {
        return mailmen;
    }

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    public boolean addInhabitant(Inhabitant newInhabitant) {
        this.inhabitants.add(newInhabitant);
        return true;
    }

    public boolean removeInhabitant(Inhabitant newInhabitant) {
        List<Inhabitant> toRemove = new ArrayList<>();
        for (Inhabitant inh : inhabitants) {
            if (inh.equals(newInhabitant)) {
                toRemove.add(inh);
            }
        }
        if (!toRemove.isEmpty()) {
            for (Inhabitant inh : toRemove) {
                inhabitants.remove(inh);
            }
        }
        return true;
    }

    public boolean addMailman(Mailman newMailman) {
        this.mailmen.add(newMailman);
        return true;
    }

    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmanToRemove == null || newMailman == null) {
            return false;
        }
        if (mailmanToRemove == newMailman) {
            return false;
        }
        List<Mailman> mailmenCopy = new ArrayList<>(mailmen);
        for (Mailman m : mailmenCopy) {
            if (m == mailmanToRemove) {
                m = newMailman;
            }
        }
        mailmen.clear();
        mailmen.addAll(mailmenCopy);
        return true;
    }

    public void assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (getMailmen().isEmpty() || getInhabitants().isEmpty()) {
            return false;
        }
        if (carrier == null || addressee == null) {
            return false;
        }
        if (getMailmen().contains(carrier) && getInhabitants().contains(addressee)) {
            for (Mailman mailman : getMailmen()) {
                for (RegisteredMail m : mailman.getMail()) {
                    if (m.getAddressee().equals(addressee) && m.getCarrier() == null) {
                        m.setCarrier(carrier);
                        m.setAddressee(null);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public List<RegisteredMail> getAllDeliveries() {
        List<RegisteredMail> result = new ArrayList<>();
        for (Mailman mailman : mailmen) {
            result.addAll(mailman.getMail());
        }
        return result;
    }

    public List<RegisteredMail> getAllMailForInhabitant(Inhabitant inhabitant) {
        List<RegisteredMail> result = new ArrayList<>();
        for (Mailman mailman : mailmen) {
            for (RegisteredMail mail : mailman.getMail()) {
                if (mail.getAddressee().equals(inhabitant)) {
                    result.add(mail);
                }
            }
        }
        return result;
    }

    public Map<Inhabitant, Mailman> getInhabitantMailmanMap() {
        Map<Inhabitant, Mailman> map = new HashMap<>();
        for (Mailman mailman : mailmen) {
            for (RegisteredMail mail : mailman.getMail()) {
                Inhabitant addressee = mail.getAddressee();
                if (!map.containsKey(addressee)) {
                    map.put(addressee, mailman);
                }
            }
        }
        return map;
    }
}

 class Inhabitant {
    private List<RegisteredMail> mailList;

    public Inhabitant() {
        mailList = new ArrayList<>();
    }

    public void addAddressee(Inhabitant addressee) {
        mailList.add(addressee);
    }

    public boolean containsAddressee(Inhabitant addressee) {
        return mailList.contains(addressee);
    }

    public List<Inhabitant> getAddresseeList() {
        return mailList;
    }

    public void removeAddressee(Inhabitant addressee) {
        mailList.remove(addressee);
    }

    public void setAddressee(Inhabitant addressee) {
        mailList.add(addressee);
    }

    public List<RegisteredMail> listRegisteredMail() {
        return mailList;
    }

    public void addResponsibleMail(RegisteredMail mail) {
        mail.setCarrier(null);
        mail.setAddressee(null);
        mailList.add(mail);
    }

    public void removeResponsibleMail(RegisteredMail mail) {
        mail.setCarrier(null);
        mail.setAddressee(null);
        mailList.remove(mail);
    }

    public void addRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (getMailmen().isEmpty() || getInhabitants().isEmpty()) {
            return false;
        }
        if (carrier == null || addressee == null) {
            return false;
        }
        if (getMailmen().contains(carrier) && getInhabitants().contains(addressee)) {
            for (Mailman mailman : getMailmen()) {
                for (RegisteredMail m : mailman.getMail()) {
                    if (m.getAddressee().equals(addressee) && m.getCarrier() == null) {
                        m.setCarrier(carrier);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public List<Mailman> getMailmen() {
        return getMailmen();
    }

    public List<Inhabitant> getInhabitants() {
        return getInhabitants();
    }

    public List<RegisteredMail> getAllDeliveries() {
        List<RegisteredMail> result = new ArrayList<>();
        for (Mailman mailman : getMailmen()) {
            result.addAll(mailman.getMail());
        }
        return result;
    }

    public List<RegisteredMail> getAllMailForInhabitant(Inhabitant inhabitant) {
        List<RegisteredMail> result = new ArrayList<>();
        for (Mailman mailman : getMailmen()) {
            for (RegisteredMail mail : mailman.getMail()) {
                if (mail.getAddressee().equals(inhabitant)) {
                    result.add(mail);
                }
            }
        }
        return result;
    }

    public Map<Inhabitant, Mailman> getInhabitantMailmanMap() {
        Map<Inhabitant, Mailman> map = new HashMap<>();
        for (Mailman mailman : getMailmen()) {
            for (RegisteredMail mail : mailman.getMail()) {
                Inhabitant addressee = mail.getAddressee();
                if (!map.containsKey(addressee)) {
                    map.put(addressee, mailman);
                }
            }
        }
        return map;
    }
}

public abstract class RegisteredMail extends Mailman {
    private Mailman carrier;
    private Inhabitant addressee;

    public RegisteredMail() {
        // Constructor
    }

    public Mailman getCarrier() {
        return carrier;
    }

    public void setCarrier(Mailman carrier) {
        this.carrier = carrier;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }

    public void addToMap(Map<Inhabitant, Mailman> map) {
        if (getAddressee() != null && getCarrier() != null) {
            map.put(getAddressee(), getCarrier());
        }
    }

    public void removeFromMap(Map<Inhabitant, Mailman> map) {
        Inhabitant addressee = getAddressee();
        Mailman carrier = getCarrier();
        if (addressee != null && carrier != null) {
            if (map.containsKey(addressee) && map.get(addressee).equals(carrier)) {
                map.remove(addressee);
            }
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:14:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:232: 错误: 类 RegisteredMail 是公共的, 应在名为 RegisteredMail.java 的文件中声明
public abstract class RegisteredMail extends Mailman {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:113: 错误: 找不到符号
    public Map<Inhabitant, Mailman> getInhabitantMailmanMap() {
           ^
  符号:   类 Map
  位置: 类 Mailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:256: 错误: 找不到符号
    public void addToMap(Map<Inhabitant, Mailman> map) {
                         ^
  符号:   类 Map
  位置: 类 RegisteredMail
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:262: 错误: 找不到符号
    public void removeFromMap(Map<Inhabitant, Mailman> map) {
                              ^
  符号:   类 Map
  位置: 类 RegisteredMail
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:218: 错误: 找不到符号
    public Map<Inhabitant, Mailman> getInhabitantMailmanMap() {
           ^
  符号:   类 Map
  位置: 类 Inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:14: 错误: 不兼容的类型: 意外的返回值
        return mailmen;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:66: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:69: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:73: 错误: 找不到符号
                for (RegisteredMail m : mailman.getMail()) {
                                               ^
  符号:   方法 getMail()
  位置: 类型为Mailman的变量 mailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:80: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:82: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:96: 错误: 找不到符号
            result.addAll(mailman.getMail());
                                 ^
  符号:   方法 getMail()
  位置: 类型为Mailman的变量 mailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:104: 错误: 找不到符号
            for (RegisteredMail mail : mailman.getMail()) {
                                              ^
  符号:   方法 getMail()
  位置: 类型为Mailman的变量 mailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:114: 错误: 找不到符号
        Map<Inhabitant, Mailman> map = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 Mailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:114: 错误: 找不到符号
        Map<Inhabitant, Mailman> map = new HashMap<>();
                                           ^
  符号:   类 HashMap
  位置: 类 Mailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:116: 错误: 找不到符号
            for (RegisteredMail mail : mailman.getMail()) {
                                              ^
  符号:   方法 getMail()
  位置: 类型为Mailman的变量 mailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:135: 错误: 不兼容的类型: Inhabitant无法转换为RegisteredMail
        mailList.add(addressee);
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:143: 错误: 不兼容的类型: List<RegisteredMail>无法转换为List<Inhabitant>
        return mailList;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:151: 错误: 不兼容的类型: Inhabitant无法转换为RegisteredMail
        mailList.add(addressee);
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:172: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:175: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:179: 错误: 找不到符号
                for (RegisteredMail m : mailman.getMail()) {
                                               ^
  符号:   方法 getMail()
  位置: 类型为Mailman的变量 mailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:185: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:187: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:201: 错误: 找不到符号
            result.addAll(mailman.getMail());
                                 ^
  符号:   方法 getMail()
  位置: 类型为Mailman的变量 mailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:209: 错误: 找不到符号
            for (RegisteredMail mail : mailman.getMail()) {
                                              ^
  符号:   方法 getMail()
  位置: 类型为Mailman的变量 mailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:219: 错误: 找不到符号
        Map<Inhabitant, Mailman> map = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 Inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:219: 错误: 找不到符号
        Map<Inhabitant, Mailman> map = new HashMap<>();
                                           ^
  符号:   类 HashMap
  位置: 类 Inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample8\src\FJC.java:221: 错误: 找不到符号
            for (RegisteredMail mail : mailman.getMail()) {
                                              ^
  符号:   方法 getMail()
  位置: 类型为Mailman的变量 mailman
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
29 个错误
=== END COMPILE LOG ===*/
