import java.util.*;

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

class Letter extends RegisteredMail {}

class Parcel extends RegisteredMail {}

class Inhabitant {
    private List<RegisteredMail> registeredMail = new ArrayList<>();

    public List<RegisteredMail> listRegisteredMail() {
        return registeredMail;
    }

    public void addRegisteredMail(RegisteredMail mail) {
        this.registeredMail.add(mail);
    }

    public void removeRegisteredMail(RegisteredMail mail) {
        this.registeredMail.remove(mail);
    }
}

class Mailman {
    private String name;
    private GeographicalArea area;

    public Mailman(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }
}

class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();

    public List<Mailman> getMailmen() {
        return new ArrayList<>(mailmen);
    }

    public List<Inhabitant> getInhabitants() {
        return new ArrayList<>(inhabitants);
    }

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen.clear();
        this.mailmen.addAll(mailmen);
    }

    /**
     * Assigns a specific mailman to deliver a registered mail item.
     * @param carrier The mailman to assign
     * @param addressee The inhabitant receiving the mail
     * @param mail The registered mail item
     * @return True if assignment is successful, false otherwise
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (carrier == null || addressee == null || mail == null) {
            return false;
        }
        if (!mailmen.contains(carrier) || !inhabitants.contains(addressee)) {
            return false;
        }
        if (mail.getCarrier() != null) {
            return false;
        }
        mail.setCarrier(carrier);
        mail.setAddressee(addressee);
        carrier.setArea(this);
        addressee.addRegisteredMail(mail);
        return true;
    }

    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.contains(newInhabitant)) {
            return false;
        }
        return inhabitants.add(newInhabitant);
    }

    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.remove(inhabitant)) {
            return false;
        }
        List<RegisteredMail> mailsToRemove = new ArrayList<>();
        for (RegisteredMail mail : inhabitant.listRegisteredMail()) {
            if (mail.getCarrier() != null) {
                mail.setCarrier(null);
                mail.setAddressee(null);
                mailsToRemove.add(mail);
            }
        }
        inhabitant.listRegisteredMail().removeAll(mailsToRemove);
        return true;
    }

    public boolean addMailman(Mailman newMailman) {
        if (mailmen.contains(newMailman)) {
            return false;
        }
        newMailman.setArea(this);
        return mailmen.add(newMailman);
    }

    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmen.size() <= 1) {
            return false;
        }
        if (!mailmen.contains(mailmanToRemove)) {
            return false;
        }
        if (newMailman == null || !mailmen.contains(newMailman)) {
            return false;
        }
        for (RegisteredMail mail : getDeliveries().values()) {
            if (mail.getCarrier().equals(mailmanToRemove)) {
                mail.setCarrier(newMailman);
            }
        }
        mailmen.remove(mailmanToRemove);
        return true;
    }

    public Map<Inhabitant, Mailman> getDeliveries() {
        Map<Inhabitant, Mailman> deliveries = new HashMap<>();
        for (Inhabitant inhabitant : inhabitants) {
            for (RegisteredMail mail : inhabitant.listRegisteredMail()) {
                if (mail.getCarrier() != null) {
                    deliveries.put(inhabitant, mail.getCarrier());
                }
            }
        }
        return deliveries;
    }
}
/*=== COMPILE LOG ===
2025-06-28 20:06:32
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample8\src\FJC.java:147: 错误: 不兼容的类型: Mailman无法转换为RegisteredMail
        for (RegisteredMail mail : getDeliveries().values()) {
                                                         ^
1 个错误
=== END COMPILE LOG ===*/
