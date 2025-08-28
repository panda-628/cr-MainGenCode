// GeographicalArea.java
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

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public boolean addInhabitant(Inhabitant newInhabitant) {
        return this.inhabitants.add(newInhabitant);
    }

    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!this.inhabitants.remove(inhabitant)) {
            return false;
        }
        // Remove all registered mail for this inhabitant that has been assigned
        List<RegisteredMail> assignedMails = new ArrayList<>();
        for (RegisteredMail mail : inhabitant.getRegisteredMail()) {
            if (mail.getCarrier() != null) {
                assignedMails.add(mail);
            }
        }
        for (RegisteredMail mail : assignedMails) {
            Mailman carrier = mail.getCarrier();
            carrier.getDeliveredMails().remove(mail);
            mail.setCarrier(null);
            mail.setAddressee(null);
        }
        return true;
    }

    public boolean addMailman(Mailman newMailman) {
        return this.mailmen.add(newMailman);
    }

    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (this.mailmen.size() == 1) {
            return false;
        }
        if (!this.mailmen.contains(mailmanToRemove)) {
            return false;
        }
        if (!this.mailmen.contains(newMailman)) {
            return false;
        }

        List<RegisteredMail> mailsToReassign = mailmanToRemove.getDeliveredMails();
        for (RegisteredMail mail : mailsToReassign) {
            Inhabitant addressee = mail.getAddressee();
            if (!this.inhabitants.contains(addressee)) {
                return false;
            }
        }

        this.mailmen.remove(mailmanToRemove);
        for (RegisteredMail mail : mailsToReassign) {
            mail.setCarrier(newMailman);
            newMailman.getDeliveredMails().add(mail);
        }
        return true;
    }

    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (!this.mailmen.contains(carrier)) {
            return false;
        }
        if (!this.inhabitants.contains(addressee)) {
            return false;
        }
        if (mail.getCarrier() != null) {
            return false;
        }

        mail.setCarrier(carrier);
        mail.setAddressee(addressee);
        addressee.getRegisteredMail().add(mail);
        carrier.getDeliveredMails().add(mail);
        return true;
    }

    public List<RegisteredMail> getAllDeliveries() {
        List<RegisteredMail> deliveries = new ArrayList<>();
        for (Inhabitant inhabitant : this.inhabitants) {
            deliveries.addAll(inhabitant.getRegisteredMail());
        }
        return deliveries;
    }

    public Map<Inhabitant, Mailman> retrieveAllDeliveries() {
        Map<Inhabitant, Mailman> deliveries = new HashMap<>();
        for (RegisteredMail mail : this.getAllDeliveries()) {
            if (mail.getCarrier() != null && mail.getAddressee() != null) {
                deliveries.put(mail.getAddressee(), mail.getCarrier());
            }
        }
        return deliveries;
    }
}

// Mailman.java
import java.util.ArrayList;
import java.util.List;

 class Mailman {
    private String name;
    private List<RegisteredMail> deliveredMails;

    public Mailman(String name) {
        this.name = name;
        this.deliveredMails = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<RegisteredMail> getDeliveredMails() {
        return deliveredMails;
    }

    public void setDeliveredMails(List<RegisteredMail> deliveredMails) {
        this.deliveredMails = deliveredMails;
    }
}

// Inhabitant.java
import java.util.ArrayList;
import java.util.List;

 class Inhabitant {
    private String name;
    private List<RegisteredMail> registeredMail;

    public Inhabitant(String name) {
        this.name = name;
        this.registeredMail = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<RegisteredMail> getRegisteredMail() {
        return registeredMail;
    }

    public void setRegisteredMail(List<RegisteredMail> registeredMail) {
        this.registeredMail = registeredMail;
    }

    public List<RegisteredMail> listRegisteredMail() {
        return new ArrayList<>(this.registeredMail);
    }
}

// RegisteredMail.java
abstract class RegisteredMail {
    protected Mailman carrier;
    protected Inhabitant addressee;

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

// Letter.java
class Letter extends RegisteredMail {}

// Parcel.java
class Parcel extends RegisteredMail {}
/*=== COMPILE LOG ===
2025-06-28 20:08:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample1\src\FJC.java:119: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample1\src\FJC.java:120: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample1\src\FJC.java:149: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample1\src\FJC.java:150: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
4 个错误
=== END COMPILE LOG ===*/
