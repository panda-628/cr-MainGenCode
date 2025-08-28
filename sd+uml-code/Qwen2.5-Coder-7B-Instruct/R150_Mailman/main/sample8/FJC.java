import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a mailman who delivers registered mail.
 */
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

/**
 * Represents a geographical area with inhabitants and mailmen.
 */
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

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (!inhabitants.contains(newInhabitant)) {
            inhabitants.add(newInhabitant);
            return true;
        }
        return false;
    }

    public boolean removeInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.contains(newInhabitant)) {
            inhabitants.remove(newInhabitant);
            removeInhabitantFromDeliveries(newInhabitant);
            return true;
        }
        return false;
    }

    public boolean addMailman(Mailman newMailman) {
        if (!mailmen.contains(newMailman)) {
            mailmen.add(newMailman);
            return true;
        }
        return false;
    }

    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmen.contains(mailmanToRemove) && mailmanToRemove != newMailman) {
            mailmen.remove(mailmanToRemove);
            newMailman.getMailmen().addAll(mailmanToRemove.getMailmen());
            return true;
        }
        return false;
    }

    public Map<Inhabitant, Mailman> retrieveAllDeliveries() {
        return inhabitants.stream()
                .collect(Collectors.toMap(inhabitant -> inhabitant, inhabitant -> inhabitant.getCarrier()));
    }

    private void removeInhabitantFromDeliveries(Inhabitant inhabitant) {
        List<RegisteredMail> mailToRemove = new ArrayList<>();
        for (RegisteredMail mail : inhabitant.listRegisteredMail()) {
            if (mail.getCarrier() != null) {
                mailToRemove.add(mail);
            }
        }
        for (RegisteredMail mail : mailToRemove) {
            inhabitant.listRegisteredMail().remove(mail);
        }
    }

    public boolean assignRegisteredMailDelivery(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (!mailmen.contains(carrier) || !inhabitants.contains(addressee)) {
            return false;
        }
        if (mail.getCarrier() != null) {
            return false;
        }
        mail.setCarrier(carrier);
        addressee.listRegisteredMail().add(mail);
        return true;
    }
}

/**
 * Represents a registered mail item, either a letter or a parcel.
 */
abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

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
}

/**
 * Represents a letter, a type of registered mail.
 */
 class Letter extends RegisteredMail {
    // Additional properties and methods specific to letters can be added here.
}

/**
 * Represents a parcel, a type of registered mail.
 */
 class Parcel extends RegisteredMail {
    // Additional properties and methods specific to parcels can be added here.
}

/**
 * Represents an inhabitant who can receive registered mail.
 */
 class Inhabitant {
    private List<RegisteredMail> registeredMail;

    public Inhabitant() {
        this.registeredMail = new ArrayList<>();
    }

    public List<RegisteredMail> listRegisteredMail() {
        return registeredMail;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:43:50
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample8\src\FJC.java:75: 错误: 找不到符号
            newMailman.getMailmen().addAll(mailmanToRemove.getMailmen());
                      ^
  符号:   方法 getMailmen()
  位置: 类型为Mailman的变量 newMailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample8\src\FJC.java:75: 错误: 找不到符号
            newMailman.getMailmen().addAll(mailmanToRemove.getMailmen());
                                                          ^
  符号:   方法 getMailmen()
  位置: 类型为Mailman的变量 mailmanToRemove
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample8\src\FJC.java:83: 错误: 找不到符号
                .collect(Collectors.toMap(inhabitant -> inhabitant, inhabitant -> inhabitant.getCarrier()));
                                                                                            ^
  符号:   方法 getCarrier()
  位置: 类型为Inhabitant的变量 inhabitant
3 个错误
=== END COMPILE LOG ===*/
