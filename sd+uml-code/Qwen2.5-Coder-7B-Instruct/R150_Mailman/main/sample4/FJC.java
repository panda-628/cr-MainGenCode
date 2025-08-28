import java.util.*;

/**
 * Represents a geographical area with mailmen and inhabitants.
 */
 class GeographicalArea {
    private List<Mailman> mailmen;
    private List<Inhabitant> inhabitants;

    public GeographicalArea() {
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
    }

    /**
     * Adds a mailman to the geographical area.
     * @param newMailman The mailman to add.
     * @return true if the mailman is successfully added, false otherwise.
     */
    public boolean addMailman(Mailman newMailman) {
        if (!mailmen.contains(newMailman)) {
            mailmen.add(newMailman);
            return true;
        }
        return false;
    }

    /**
     * Removes a mailman from the geographical area.
     * @param mailmanToRemove The mailman to remove.
     * @param newMailman The new mailman to take over deliveries.
     * @return true if the mailman is successfully removed, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (!mailmen.contains(mailmanToRemove) || mailmen.size() <= 1) {
            return false;
        }
        mailmen.remove(mailmanToRemove);
        mailmanToRemove.getGeographicalArea().getMailmen().remove(mailmanToRemove);
        if (newMailman != null) {
            addMailman(newMailman);
            reassignMail(mailmanToRemove, newMailman);
        }
        return true;
    }

    /**
     * Assigns a registered mail to a mailman.
     * @param carrier The mailman to assign the mail to.
     * @param addressee The addressee of the mail.
     * @param mail The mail to assign.
     * @return true if the assignment is successful, false otherwise.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (carrier == null || addressee == null || mail == null) {
            return false;
        }
        if (mail.getCarrier() != null) {
            return false;
        }
        mail.setCarrier(carrier);
        addressee.listRegisteredMail().add(mail);
        carrier.getGeographicalArea().getMailmen().add(carrier);
        return true;
    }

    /**
     * Retrieves all deliveries for the geographical area.
     * @return A map of deliveries with addressees and responsible mailmen.
     */
    public Map<Inhabitant, Mailman> RetrieveAllDeliveries() {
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

    /**
     * Retrieves all deliveries for the geographical area along with the responsible mailman and the addressees.
     * @return A list of deliveries.
     */
    public List<MailmanDelivery> getAllDeliveries() {
        List<MailmanDelivery> deliveries = new ArrayList<>();
        for (Inhabitant inhabitant : inhabitants) {
            for (RegisteredMail mail : inhabitant.listRegisteredMail()) {
                if (mail.getCarrier() != null) {
                    deliveries.add(new MailmanDelivery(mail.getCarrier(), inhabitant, mail));
                }
            }
        }
        return deliveries;
    }

    /**
     * Deletes all registered mail whose addressee is the given inhabitant and which has already been assigned to a mailman.
     * @param inhabitant The inhabitant whose mail should be deleted.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean deleteRegisteredMail(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return false;
        }
        List<RegisteredMail> registeredMail = inhabitant.listRegisteredMail();
        registeredMail.removeIf(mail -> mail.getCarrier() != null);
        inhabitant.listRegisteredMail().removeAll(registeredMail);
        return true;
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
}

/**
 * Represents an inhabitant with registered mail.
 */
 class Inhabitant {
    private List<RegisteredMail> registeredMail;

    public Inhabitant() {
        this.registeredMail = new ArrayList<>();
    }

    /**
     * Lists all registered mail items directed to the inhabitant.
     * @return A list of registered mail items.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMail;
    }
}

/**
 * Represents a registered mail item.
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
 * Represents a letter as a type of registered mail.
 */
 class Letter extends RegisteredMail {
    // Letter specific properties and methods can be added here
}

/**
 * Represents a parcel as a type of registered mail.
 */
 class Parcel extends RegisteredMail {
    // Parcel specific properties and methods can be added here
}

/**
 * Represents a mailman responsible for deliveries.
 */
 class Mailman {
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> deliveredMail;

    public Mailman(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
        this.deliveredMail = new ArrayList<>();
    }

    /**
     * Adds a registered mail to the mailman's delivered mail.
     * @param mail The mail to add.
     */
    public void addDeliveredMail(RegisteredMail mail) {
        deliveredMail.add(mail);
    }

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }
}

/**
 * Represents a mailman delivery.
 */
 class MailmanDelivery {
    private Mailman mailman;
    private Inhabitant inhabitant;
    private RegisteredMail mail;

    public MailmanDelivery(Mailman mailman, Inhabitant inhabitant, RegisteredMail mail) {
        this.mailman = mailman;
        this.inhabitant = inhabitant;
        this.mail = mail;
    }

    public Mailman getMailman() {
        return mailman;
    }

    public Inhabitant getInhabitant() {
        return inhabitant;
    }

    public RegisteredMail getMail() {
        return mail;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:43:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample4\src\FJC.java:42: 错误: 找不到符号
            reassignMail(mailmanToRemove, newMailman);
            ^
  符号:   方法 reassignMail(Mailman,Mailman)
  位置: 类 GeographicalArea
1 个错误
=== END COMPILE LOG ===*/
