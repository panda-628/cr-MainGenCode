import java.util.*;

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

    /**
     * Adds a new inhabitant to this geographical area.
     * @param newInhabitant The inhabitant to add.
     * @return true if the inhabitant was added successfully, false otherwise.
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (newInhabitant == null || inhabitants.contains(newInhabitant)) {
            return false;
        }
        inhabitants.add(newInhabitant);
        newInhabitant.setArea(this);
        return true;
    }

    /**
     * Removes an inhabitant from this geographical area and deletes their assigned registered mail.
     * @param inhabitant The inhabitant to remove.
     * @return true if the inhabitant was removed successfully, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.remove(inhabitant)) {
            inhabitant.setArea(null);
            List<RegisteredMail> mails = new ArrayList<>(inhabitant.listRegisteredMail());
            for (RegisteredMail mail : mails) {
                if (mail.getCarrier() != null) {
                    mail.setAddressee(null);
                    mail.setCarrier(null);
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Adds a new mailman to this geographical area.
     * @param newMailman The mailman to add.
     * @return true if the mailman was added successfully, false otherwise.
     */
    public boolean addMailman(Mailman newMailman) {
        if (newMailman == null || mailmen.contains(newMailman)) {
            return false;
        }
        mailmen.add(newMailman);
        newMailman.setArea(this);
        return true;
    }

    /**
     * Removes a mailman from this geographical area and reassigns their deliveries.
     * @param mailman The mailman to remove.
     * @return true if the mailman was removed successfully, false otherwise.
     */
    public boolean removeMailman(Mailman mailman) {
        if (mailmen.remove(mailman)) {
            mailman.setArea(null);
            List<Mailman> remainingMailmen = new ArrayList<>(mailmen);
            for (RegisteredMail mail : mailman.getDeliveries()) {
                if (!remainingMailmen.isEmpty()) {
                    Mailman newCarrier = remainingMailmen.get(0);
                    mail.setCarrier(newCarrier);
                } else {
                    mail.setCarrier(null);
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries in this area with their mailmen and addressees.
     * @return A list of registered mail items.
     */
    public List<RegisteredMail> retrieveAllDeliveries() {
        List<RegisteredMail> deliveries = new ArrayList<>();
        for (Inhabitant inhabitant : inhabitants) {
            for (RegisteredMail mail : inhabitant.listRegisteredMail()) {
                if (mail.getCarrier() != null) {
                    deliveries.add(mail);
                }
            }
        }
        return deliveries;
    }

    /**
     * Checks if a mailman can deliver to an inhabitant in this area.
     * @param carrier The mailman to check.
     * @param addressee The inhabitant to check.
     * @return true if both are in this area, false otherwise.
     */
    public Boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee) {
        return carrier != null && addressee != null &&
               carrier.getArea() == this && addressee.getArea() == this;
    }
}

 class Inhabitant {
    private GeographicalArea area;
    private List<RegisteredMail> registeredMails = new ArrayList<>();

    /**
     * Retrieves registered mail directed to this inhabitant.
     * @return A list of registered mail or null if none exist.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMails.isEmpty() ? null : new ArrayList<>(registeredMails);
    }

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    void addRegisteredMail(RegisteredMail mail) {
        registeredMails.add(mail);
    }

    void removeRegisteredMail(RegisteredMail mail) {
        registeredMails.remove(mail);
    }
}

 class Mailman {
    private GeographicalArea area;
    private List<RegisteredMail> deliveries = new ArrayList<>();

    public List<RegisteredMail> getDeliveries() {
        return deliveries;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    void addDelivery(RegisteredMail mail) {
        deliveries.add(mail);
    }

    void removeDelivery(RegisteredMail mail) {
        deliveries.remove(mail);
    }
}

public abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    public Mailman getCarrier() {
        return carrier;
    }

    /**
     * Sets the carrier mailman, ensuring they are in the same area as the addressee.
     * @param carrier The mailman to assign.
     */
    public void setCarrier(Mailman carrier) {
        if (carrier != null) {
            if (addressee == null || carrier.getArea() != addressee.getArea()) {
                throw new IllegalArgumentException("Mailman not in addressee's area.");
            }
        }
        if (this.carrier != null) {
            this.carrier.removeDelivery(this);
        }
        this.carrier = carrier;
        if (carrier != null) {
            carrier.addDelivery(this);
        }
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    /**
     * Sets the addressee and updates bidirectional relationships.
     * @param addressee The inhabitant to set.
     */
    public void setAddressee(Inhabitant addressee) {
        if (this.addressee != null) {
            this.addressee.removeRegisteredMail(this);
        }
        this.addressee = addressee;
        if (addressee != null) {
            addressee.addRegisteredMail(this);
        }
    }

    /**
     * Assigns a mailman if they are in the same area as the addressee.
     * @param mailman The mailman to assign.
     * @return true if successful, false otherwise.
     */
    public boolean assignCarrier(Mailman mailman) {
        if (mailman == null || addressee == null) return false;
        if (mailman.getArea() != addressee.getArea()) return false;
        setCarrier(mailman);
        return true;
    }
}

 class Letter extends RegisteredMail {}

 class Parcel extends RegisteredMail {}
/*=== COMPILE LOG ===
2025-06-27 13:20:20
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R150_Mailman_sample8\src\FJC.java:171: 错误: 类 RegisteredMail 是公共的, 应在名为 RegisteredMail.java 的文件中声明
public abstract class RegisteredMail {
                ^
1 个错误
=== END COMPILE LOG ===*/
