import java.util.*;

 class Mailman {
    private String name;

    public Mailman(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

 class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public boolean addInhabitant(Inhabitant newInhabitant) {
        return inhabitants.add(newInhabitant);
    }

    public boolean removeInhabitant(Inhabitant newInhabitant) {
        boolean removed = inhabitants.remove(newInhabitant);
        if (removed) {
            List<RegisteredMail> mailToRemove = new ArrayList<>();
            for (RegisteredMail mail : newInhabitant.listRegisteredMail()) {
                if (mail.getCarrier() != null) {
                    mailToRemove.add(mail);
                }
            }
            for (RegisteredMail mail : mailToRemove) {
                newInhabitant.listRegisteredMail().remove(mail);
            }
        }
        return removed;
    }

    public boolean addMailman(Mailman newMailman) {
        return mailmen.add(newMailman);
    }

    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmen.size() <= 1) {
            return false;
        }
        mailmen.remove(mailmanToRemove);
        for (RegisteredMail mail : mailmanToRemove.getDeliveries()) {
            mail.setCarrier(newMailman);
            newMailman.getDeliveries().add(mail);
        }
        return true;
    }

    public Map<Inhabitant, Mailman> retrieveAllDeliveries() {
        Map<Inhabitant, Mailman> deliveries = new HashMap<>();
        for (Inhabitant inhabitant : inhabitants) {
            for (RegisteredMail mail : inhabitant.listRegisteredMail()) {
                deliveries.put(inhabitant, mail.getCarrier());
            }
        }
        return deliveries;
    }

    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (mail.getCarrier() != null || !inhabitants.contains(addressee) || !mailmen.contains(carrier)) {
            return false;
        }
        mail.setCarrier(carrier);
        mail.setAddressee(addressee);
        addressee.listRegisteredMail().add(mail);
        carrier.getDeliveries().add(mail);
        return true;
    }
}

 class Inhabitant {
    private List<RegisteredMail> registeredMail = new ArrayList<>();

    public List<RegisteredMail> listRegisteredMail() {
        return registeredMail;
    }
}

abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;
    private GeographicalArea area;

    public RegisteredMail(GeographicalArea area) {
        this.area = area;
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

    public GeographicalArea getArea() {
        return area;
    }

    public List<Mailman> getDeliveries() {
        return area.getMailmen();
    }
}

class Letter extends RegisteredMail {
    public Letter(GeographicalArea area) {
        super(area);
    }
}

class Parcel extends RegisteredMail {
    public Parcel(GeographicalArea area) {
        super(area);
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:43:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample2\src\FJC.java:64: 错误: 找不到符号
        for (RegisteredMail mail : mailmanToRemove.getDeliveries()) {
                                                  ^
  符号:   方法 getDeliveries()
  位置: 类型为Mailman的变量 mailmanToRemove
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample2\src\FJC.java:66: 错误: 找不到符号
            newMailman.getDeliveries().add(mail);
                      ^
  符号:   方法 getDeliveries()
  位置: 类型为Mailman的变量 newMailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample2\src\FJC.java:88: 错误: 找不到符号
        carrier.getDeliveries().add(mail);
               ^
  符号:   方法 getDeliveries()
  位置: 类型为Mailman的变量 carrier
3 个错误
=== END COMPILE LOG ===*/
