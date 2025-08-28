package mailmanagemodel;

import java.util.ArrayList;
import java.util.List;

 class GeographicalArea {
    private List<Mailman> mailmen;
    private List<Inhabitant> inhabitants;

    public GeographicalArea() {
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    public void addInhabitant(Inhabitant newInhabitant) {
        this.inhabitants.add(newInhabitant);
    }

    public boolean addInhabitant(Inhabitant newInhabitant) {
        for (Inhabitant existing : this.inhabitants) {
            if (existing == newInhabitant) {
                return false;
            }
        }
        this.inhabitants.add(newInhabitant);
        return true;
    }

    public boolean removeInhabitant(Inhabitant newInhabitant) {
        List<Inhabitant> toRemove = new ArrayList<>();
        for (Inhabitant existing : this.inhabitants) {
            if (existing == newInhabitant) {
                toRemove.add(existing);
            }
        }
        if (toRemove.isEmpty()) {
            return false;
        }
        for (Inhabitant existing : toRemove) {
            this.inhabitants.remove(existing);
        }
        return true;
    }

    public void addMailman(Mailman newMailman) {
        this.mailmen.add(newMailman);
    }

    public boolean addMailman(Mailman newMailman) {
        for (Mailman existing : this.mailmen) {
            if (existing == newMailman) {
                return false;
            }
        }
        this.mailmen.add(newMailman);
        return true;
    }

    public void removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (this.mailmen.size() == 1) {
            return false;
        }
        for (Mailman existing : this.mailmen) {
            if (existing == mailmanToRemove) {
                for (RegisteredMail mail : existing.getMail()) {
                    mail.setCarrier(null);
                }
                this.mailmen.remove(mailmanToRemove);
                addMailman(newMailman);
                return true;
            }
        }
        return false;
    }

    public Map<Inhabitant, Mailman> getRegisterDeliveries() {
        Map<Inhabitant, Mailman> map = new HashMap<>();
        for (Mailman mailman : mailmen) {
            for (RegisteredMail mail : mailman.getMail()) {
                Inhabitant addressee = mail.getAddressee();
                map.put(addressee, mailman);
            }
        }
        return map;
    }

    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (carrier != null && addressee != null) {
            for (Mailman existing : mailman.getMailmen()) {
                if (existing.getMail().stream().anyMatch(m -> m.getAddressee().equals(addressee))) {
                    return false;
                }
            }
            for (Inhabitant existing : inhabitants) {
                if (existing.equals(addressee)) {
                    for (RegisteredMail m : existing.getMail()) {
                        m.setCarrier(null);
                    }
                    return false;
                }
            }
            carrier.setMail(mail);
            mail.setCarrier(carrier);
            return true;
        }
        return false;
    }

    public List<RegisteredMail> getAllDeliveries() {
        List<RegisteredMail> all = new ArrayList<>();
        for (Mailman mailman : mailmen) {
            all.addAll(mailman.getMail());
        }
        return all;
    }
}

 class Inhabitant {
    private List<RegisteredMail> mail;

    public Inhabitant() {
        this.mail = new ArrayList<>();
    }

    public void listRegisteredMail() {
        return mail;
    }

    public void listRegisteredMail() {
        return mail;
    }

    public void addMail(RegisteredMail mail) {
        this.mail.add(mail);
    }

    public void removeMail(RegisteredMail mail) {
        this.mail.remove(mail);
    }

    public void removeMail(RegisteredMail mail) {
        this.mail.remove(mail);
    }

    public void removeMail(RegisteredMail mail) {
        this.mail.remove(mail);
    }

    public void removeMail(RegisteredMail mail) {
        this.mail.remove(mail);
    }

    public void removeMail(RegisteredMail mail) {
        this.mail.remove(mail);
    }

    public void removeMail(RegisteredMail mail) {
        this.mail.remove(mail);
    }

    public void removeMail(RegisteredMail mail) {
        this.mail.remove(mail);
    }

    public void removeMail(RegisteredMail mail) {
        this.mail.remove(mail);
    }

    public void removeMail(RegisteredMail mail) {
        this.mail.remove(mail);
    }
}

 class Letter extends RegisteredMail {
    public Letter(Mailman carrier, Inhabitant addressee) {
        super();
        setCarrier(carrier);
        setAddressee(addressee);
    }
}

 class Parcel extends RegisteredMail {
    public Parcel(Mailman carrier, Inhabitant addressee) {
        super();
        setCarrier(carrier);
        setAddressee(addressee);
    }
}

/**
 * Represents a mailman with a carrier and addressee.
 */
 class Mailman {
    private Mailman() {
    }

    public Mailman getCarrier() {
        return carrier;
    }

    public void setCarrier(Mailman carrier) {
        this.carrier = carrier;
    }

    public Mailman getAddressee() {
        return addressee;
    }

    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:13:07
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:31: 错误: 已在类 GeographicalArea中定义了方法 addInhabitant(Inhabitant)
    public boolean addInhabitant(Inhabitant newInhabitant) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:61: 错误: 已在类 GeographicalArea中定义了方法 addMailman(Mailman)
    public boolean addMailman(Mailman newMailman) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:88: 错误: 找不到符号
    public Map<Inhabitant, Mailman> getRegisterDeliveries() {
           ^
  符号:   类 Map
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:99: 错误: 找不到符号
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
                                                                                      ^
  符号:   类 RegisteredMail
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:121: 错误: 找不到符号
    public List<RegisteredMail> getAllDeliveries() {
                ^
  符号:   类 RegisteredMail
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:131: 错误: 找不到符号
    private List<RegisteredMail> mail;
                 ^
  符号:   类 RegisteredMail
  位置: 类 Inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:141: 错误: 已在类 Inhabitant中定义了方法 listRegisteredMail()
    public void listRegisteredMail() {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:145: 错误: 找不到符号
    public void addMail(RegisteredMail mail) {
                        ^
  符号:   类 RegisteredMail
  位置: 类 Inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:149: 错误: 找不到符号
    public void removeMail(RegisteredMail mail) {
                           ^
  符号:   类 RegisteredMail
  位置: 类 Inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:153: 错误: 找不到符号
    public void removeMail(RegisteredMail mail) {
                           ^
  符号:   类 RegisteredMail
  位置: 类 Inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:157: 错误: 找不到符号
    public void removeMail(RegisteredMail mail) {
                           ^
  符号:   类 RegisteredMail
  位置: 类 Inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:161: 错误: 找不到符号
    public void removeMail(RegisteredMail mail) {
                           ^
  符号:   类 RegisteredMail
  位置: 类 Inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:165: 错误: 找不到符号
    public void removeMail(RegisteredMail mail) {
                           ^
  符号:   类 RegisteredMail
  位置: 类 Inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:169: 错误: 找不到符号
    public void removeMail(RegisteredMail mail) {
                           ^
  符号:   类 RegisteredMail
  位置: 类 Inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:173: 错误: 找不到符号
    public void removeMail(RegisteredMail mail) {
                           ^
  符号:   类 RegisteredMail
  位置: 类 Inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:177: 错误: 找不到符号
    public void removeMail(RegisteredMail mail) {
                           ^
  符号:   类 RegisteredMail
  位置: 类 Inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:181: 错误: 找不到符号
    public void removeMail(RegisteredMail mail) {
                           ^
  符号:   类 RegisteredMail
  位置: 类 Inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:186: 错误: 找不到符号
 class Letter extends RegisteredMail {
                      ^
  符号: 类 RegisteredMail
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:194: 错误: 找不到符号
 class Parcel extends RegisteredMail {
                      ^
  符号: 类 RegisteredMail
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:73: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:77: 错误: 找不到符号
                for (RegisteredMail mail : existing.getMail()) {
                                                   ^
  符号:   方法 getMail()
  位置: 类型为Mailman的变量 existing
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:77: 错误: 找不到符号
                for (RegisteredMail mail : existing.getMail()) {
                     ^
  符号:   类 RegisteredMail
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:82: 错误: 不兼容的类型: 意外的返回值
                return true;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:85: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:89: 错误: 找不到符号
        Map<Inhabitant, Mailman> map = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:89: 错误: 找不到符号
        Map<Inhabitant, Mailman> map = new HashMap<>();
                                           ^
  符号:   类 HashMap
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:91: 错误: 找不到符号
            for (RegisteredMail mail : mailman.getMail()) {
                                              ^
  符号:   方法 getMail()
  位置: 类型为Mailman的变量 mailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:91: 错误: 找不到符号
            for (RegisteredMail mail : mailman.getMail()) {
                 ^
  符号:   类 RegisteredMail
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:101: 错误: 找不到符号
            for (Mailman existing : mailman.getMailmen()) {
                                    ^
  符号:   变量 mailman
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:102: 错误: 找不到符号
                if (existing.getMail().stream().anyMatch(m -> m.getAddressee().equals(addressee))) {
                            ^
  符号:   方法 getMail()
  位置: 类型为Mailman的变量 existing
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:108: 错误: 找不到符号
                    for (RegisteredMail m : existing.getMail()) {
                                                    ^
  符号:   方法 getMail()
  位置: 类型为Inhabitant的变量 existing
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:108: 错误: 找不到符号
                    for (RegisteredMail m : existing.getMail()) {
                         ^
  符号:   类 RegisteredMail
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:122: 错误: 找不到符号
        List<RegisteredMail> all = new ArrayList<>();
             ^
  符号:   类 RegisteredMail
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:124: 错误: 找不到符号
            all.addAll(mailman.getMail());
                              ^
  符号:   方法 getMail()
  位置: 类型为Mailman的变量 mailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:210: 错误: 找不到符号
        return carrier;
               ^
  符号:   变量 carrier
  位置: 类 Mailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:214: 错误: 找不到符号
        this.carrier = carrier;
            ^
  符号: 变量 carrier
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:218: 错误: 找不到符号
        return addressee;
               ^
  符号:   变量 addressee
  位置: 类 Mailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:222: 错误: 找不到符号
        this.addressee = addressee;
            ^
  符号: 变量 addressee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:138: 错误: 不兼容的类型: 意外的返回值
        return mail;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:142: 错误: 不兼容的类型: 意外的返回值
        return mail;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:189: 错误: 找不到符号
        setCarrier(carrier);
        ^
  符号:   方法 setCarrier(Mailman)
  位置: 类 Letter
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:190: 错误: 找不到符号
        setAddressee(addressee);
        ^
  符号:   方法 setAddressee(Inhabitant)
  位置: 类 Letter
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:197: 错误: 找不到符号
        setCarrier(carrier);
        ^
  符号:   方法 setCarrier(Mailman)
  位置: 类 Parcel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample9\src\FJC.java:198: 错误: 找不到符号
        setAddressee(addressee);
        ^
  符号:   方法 setAddressee(Inhabitant)
  位置: 类 Parcel
44 个错误
=== END COMPILE LOG ===*/
