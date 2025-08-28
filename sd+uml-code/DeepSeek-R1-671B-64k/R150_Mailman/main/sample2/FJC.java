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
            m.setArea(this);
        }
    }

    public List<Inhabitant> getInhabitants() {
        return new ArrayList<>(inhabitants);
    }

    /**
     * Adds a new inhabitant to the geographical area.
     * @param newInhabitant The inhabitant to add
     * @return true if the inhabitant was successfully added, false otherwise
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.contains(newInhabitant)) {
            return false;
        }
        inhabitants.add(newInhabitant);
        newInhabitant.setArea(this);
        return true;
    }

    /**
     * Removes an inhabitant from the geographical area and deletes their assigned registered mail.
     * @param inhabitant The inhabitant to remove
     * @return true if the inhabitant was successfully removed, false otherwise
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.remove(inhabitant)) {
            inhabitant.setArea(null);
            List<RegisteredMail> mails = (inhabitant.listRegisteredMail() != null) ? 
                new ArrayList<>(inhabitant.listRegisteredMail()) : new ArrayList<>();
            for (RegisteredMail mail : mails) {
                if (mail.getCarrier() != null) {
                    mail.setCarrier(null);
                    mail.setAddressee(null);
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Adds a new mailman to the geographical area.
     * @param newMailman The mailman to add
     * @return true if the mailman was successfully added, false otherwise
     */
    public boolean addMailman(Mailman newMailman) {
        if (mailmen.contains(newMailman)) {
            return false;
        }
        mailmen.add(newMailman);
        newMailman.setArea(this);
        return true;
    }

    /**
     * Removes a mailman from the area and reassigns their deliveries to another mailman.
     * @param mailman The mailman to remove
     * @return true if the mailman was successfully removed, false otherwise
     */
    public boolean removeMailman(Mailman mailman) {
        if (!mailmen.remove(mailman)) {
            return false;
        }

        List<RegisteredMail> mailsToReassign = new ArrayList<>(mailman.getDeliveredMails());
        if (mailmen.isEmpty() && !mailsToReassign.isEmpty()) {
            mailmen.add(mailman);
            return false;
        }

        for (RegisteredMail mail : mailsToReassign) {
            Mailman newCarrier = mailmen.isEmpty() ? null : mailmen.get(0);
            if (newCarrier == null) {
                mailmen.add(mailman);
                return false;
            }
            mail.setCarrier(newCarrier);
        }

        mailman.setArea(null);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries in this geographical area.
     * @return A list of all registered mail items in the area
     */
    public List<RegisteredMail> retrieveAllDeliveries() {
        List<RegisteredMail> allDeliveries = new ArrayList<>();
        for (Inhabitant inhabitant : inhabitants) {
            List<RegisteredMail> mails = inhabitant.listRegisteredMail();
            if (mails != null) {
                allDeliveries.addAll(mails);
            }
        }
        return allDeliveries;
    }

    /**
     * Validates if a mailman can be assigned to deliver to an addressee in this area.
     * @param carrier The mailman to assign
     * @param addressee The addressee inhabitant
     * @return true if both are in this area, false otherwise
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee) {
        return mailmen.contains(carrier) && inhabitants.contains(addressee);
    }
}

 class Mailman {
    private GeographicalArea area;
    private List<RegisteredMail> deliveredMails = new ArrayList<>();

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    public List<RegisteredMail> getDeliveredMails() {
        return new ArrayList<>(deliveredMails);
    }

    void addDeliveredMail(RegisteredMail mail) {
        deliveredMails.add(mail);
    }

    void removeDeliveredMail(RegisteredMail mail) {
        deliveredMails.remove(mail);
    }
}

 class Inhabitant {
    private GeographicalArea area;
    private List<RegisteredMail> receivedMails = new ArrayList<>();

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    /**
     * Lists all registered mail items addressed to this inhabitant.
     * @return A list of registered mail items, or null if none exist
     */
    public List<RegisteredMail> listRegisteredMail() {
        if (receivedMails.isEmpty()) {
            return null;
        }
        return new ArrayList<>(receivedMails);
    }

    void addReceivedMail(RegisteredMail mail) {
        receivedMails.add(mail);
    }

    void removeReceivedMail(RegisteredMail mail) {
        receivedMails.remove(mail);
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
            this.carrier.removeDeliveredMail(this);
        }
        this.carrier = carrier;
        if (carrier != null) {
            carrier.addDeliveredMail(this);
        }
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public void setAddressee(Inhabitant addressee) {
        if (this.addressee != null) {
            this.addressee.removeReceivedMail(this);
        }
        this.addressee = addressee;
        if (addressee != null) {
            addressee.addReceivedMail(this);
        }
    }
}

 class Letter extends RegisteredMail {
    // Additional properties specific to Letter can be added here
}

 class Parcel extends RegisteredMail {
    // Additional properties specific to Parcel can be added here
}
/*=== COMPILE LOG ===
2025-06-27 13:18:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R150_Mailman_sample2\src\FJC.java:184: 错误: 类 RegisteredMail 是公共的, 应在名为 RegisteredMail.java 的文件中声明
public abstract class RegisteredMail {
                ^
1 个错误
=== END COMPILE LOG ===*/
