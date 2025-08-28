import java.util.ArrayList;
import java.util.List;

 class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();

    public List<Mailman> getMailmen() {
        return new ArrayList<>(mailmen);
    }

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = new ArrayList<>(mailmen);
        for (Mailman m : mailmen) {
            m.setGeographicalArea(this);
        }
    }

    public List<Inhabitant> getInhabitants() {
        return new ArrayList<>(inhabitants);
    }

    /**
     * Adds a new inhabitant to this geographical area.
     * @param newInhabitant The inhabitant to add.
     * @return true if the inhabitant was added successfully, false otherwise.
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.contains(newInhabitant)) return false;
        inhabitants.add(newInhabitant);
        newInhabitant.setGeographicalArea(this);
        return true;
    }

    /**
     * Removes an inhabitant from this area and deletes their assigned mail.
     * @param inhabitant The inhabitant to remove.
     * @return true if the inhabitant was removed, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.remove(inhabitant)) {
            inhabitant.setGeographicalArea(null);
            List<RegisteredMail> mails = new ArrayList<>(inhabitant.listRegisteredMail());
            for (RegisteredMail mail : mails) {
                if (mail.getCarrier() != null) {
                    mail.getCarrier().removeDelivery(mail);
                    mail.setCarrier(null);
                }
                mail.setAddressee(null);
            }
            return true;
        }
        return false;
    }

    /**
     * Adds a new mailman to this area.
     * @param newMailman The mailman to add.
     * @return true if the mailman was added successfully, false otherwise.
     */
    public boolean addMailman(Mailman newMailman) {
        if (mailmen.contains(newMailman)) return false;
        mailmen.add(newMailman);
        newMailman.setGeographicalArea(this);
        return true;
    }

    /**
     * Removes a mailman and reassigns their deliveries.
     * @param mailman The mailman to remove.
     * @return true if the mailman was removed, false otherwise.
     */
    public boolean removeMailman(Mailman mailman) {
        if (mailmen.remove(mailman)) {
            mailman.setGeographicalArea(null);
            List<Mailman> availableMailmen = new ArrayList<>(mailmen);
            if (!availableMailmen.isEmpty()) {
                Mailman replacement = availableMailmen.get(0);
                List<RegisteredMail> deliveries = new ArrayList<>(mailman.getDeliveries());
                for (RegisteredMail mail : deliveries) {
                    mail.setCarrier(replacement);
                }
            } else {
                for (RegisteredMail mail : mailman.getDeliveries()) {
                    mail.setCarrier(null);
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries in this area.
     * @return A list of all registered mail items in the area.
     */
    public List<RegisteredMail> retrieveAllDeliveries() {
        List<RegisteredMail> deliveries = new ArrayList<>();
        for (Inhabitant inhabitant : inhabitants) {
            deliveries.addAll(inhabitant.listRegisteredMail());
        }
        return deliveries;
    }

    /**
     * Validates if a mailman can be assigned to deliver to an addressee in this area.
     * @param carrier The mailman to assign.
     * @param addressee The target inhabitant.
     * @return true if assignment is valid, false otherwise.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee) {
        return mailmen.contains(carrier) && inhabitants.contains(addressee);
    }
}

 class Mailman {
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> deliveries = new ArrayList<>();

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    public List<RegisteredMail> getDeliveries() {
        return new ArrayList<>(deliveries);
    }

    public void addDelivery(RegisteredMail mail) {
        if (!deliveries.contains(mail)) {
            deliveries.add(mail);
        }
    }

    public void removeDelivery(RegisteredMail mail) {
        deliveries.remove(mail);
    }
}

 class Inhabitant {
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> registeredMails = new ArrayList<>();

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    public List<RegisteredMail> listRegisteredMail() {
        return new ArrayList<>(registeredMails);
    }

    public void addRegisteredMail(RegisteredMail mail) {
        if (!registeredMails.contains(mail)) {
            registeredMails.add(mail);
        }
    }

    public void removeRegisteredMail(RegisteredMail mail) {
        registeredMails.remove(mail);
    }

    /**
     * Lists all mail directed to this inhabitant.
     * @return A list of mail items, or null if none exist.
     */
    public List<RegisteredMail> listMailDirectedTo() {
        List<RegisteredMail> mails = listRegisteredMail();
        return mails.isEmpty() ? null : new ArrayList<>(mails);
    }
}

public abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    public Mailman getCarrier() {
        return carrier;
    }

    public void setCarrier(Mailman carrier) {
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
     * Assigns a carrier and addressee after validating their area.
     * @param carrier The mailman to assign.
     * @param addressee The target inhabitant.
     * @return true if the assignment is valid, false otherwise.
     */
    public boolean assign(Mailman carrier, Inhabitant addressee) {
        if (carrier == null || addressee == null) return false;
        if (carrier.getGeographicalArea() != addressee.getGeographicalArea()) return false;
        setCarrier(carrier);
        setAddressee(addressee);
        return true;
    }
}

 class Letter extends RegisteredMail {}

 class Parcel extends RegisteredMail {}
/*=== COMPILE LOG ===
2025-06-27 13:19:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R150_Mailman_sample6\src\FJC.java:179: 错误: 类 RegisteredMail 是公共的, 应在名为 RegisteredMail.java 的文件中声明
public abstract class RegisteredMail {
                ^
1 个错误
=== END COMPILE LOG ===*/
