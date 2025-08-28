import java.util.ArrayList;
import java.util.List;

 class Mailman {
    private GeographicalArea area;

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }
}

 class Inhabitant {
    private GeographicalArea area;
    private final List<RegisteredMail> registeredMails = new ArrayList<>();

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    /**
     * Lists all registered mail items addressed to this inhabitant.
     * @return A list of registered mail items. Returns an empty list if none exist.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return new ArrayList<>(registeredMails);
    }

    void addRegisteredMail(RegisteredMail mail) {
        registeredMails.add(mail);
    }

    void removeRegisteredMail(RegisteredMail mail) {
        registeredMails.remove(mail);
    }

    /**
     * Retrieves all registered mail items directed to this inhabitant.
     * @return A list of registered mail items, or null if none exist.
     */
    public List<RegisteredMail> listAllMailDirectedTo() {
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
        this.carrier = carrier;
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
     * Assigns a mailman to deliver this registered mail item.
     * The mailman must belong to the same geographical area as the addressee.
     * @param mailman The mailman to assign as the carrier.
     * @return true if the assignment is successful, false otherwise.
     */
    public boolean assignCarrier(Mailman mailman) {
        if (mailman == null || addressee == null) {
            return false;
        }
        GeographicalArea mailmanArea = mailman.getArea();
        GeographicalArea addresseeArea = addressee.getArea();
        if (mailmanArea != null && addresseeArea != null && mailmanArea.equals(addresseeArea)) {
            setCarrier(mailman);
            return true;
        }
        return false;
    }
}

 class Letter extends RegisteredMail { }

 class Parcel extends RegisteredMail { }

 class GeographicalArea {
    private final List<Mailman> mailmen = new ArrayList<>();
    private final List<Inhabitant> inhabitants = new ArrayList<>();

    public List<Mailman> getMailmen() {
        return new ArrayList<>(mailmen);
    }

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen.clear();
        this.mailmen.addAll(mailmen);
        for (Mailman m : mailmen) {
            m.setArea(this);
        }
    }

    public List<Inhabitant> getInhabitants() {
        return new ArrayList<>(inhabitants);
    }

    public void setInhabitants(List<Inhabitant> inhabitants) {
        this.inhabitants.clear();
        this.inhabitants.addAll(inhabitants);
        for (Inhabitant i : inhabitants) {
            i.setArea(this);
        }
    }

    /**
     * Adds a new inhabitant to this geographical area.
     * @param newInhabitant The inhabitant to add.
     * @return true if the inhabitant was added, false otherwise.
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
     * Removes an inhabitant from this geographical area and deletes any registered mail assigned to them.
     * @param inhabitant The inhabitant to remove.
     * @return true if the inhabitant was removed, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        boolean removed = inhabitants.remove(inhabitant);
        if (removed) {
            inhabitant.setArea(null);
            List<RegisteredMail> mails = inhabitant.listRegisteredMail();
            for (RegisteredMail mail : mails) {
                if (mail.getCarrier() != null) {
                    mail.getAddressee().removeRegisteredMail(mail);
                    mail.setAddressee(null);
                    mail.setCarrier(null);
                }
            }
        }
        return removed;
    }

    /**
     * Adds a new mailman to this geographical area.
     * @param newMailman The mailman to add.
     * @return true if the mailman was added, false otherwise.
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
     * Removes a mailman from this geographical area and reassigns their registered mail to another available mailman.
     * @param mailman The mailman to remove.
     * @return true if the mailman was removed and mail reassigned, false otherwise.
     */
    public boolean removeMailman(Mailman mailman) {
        boolean removed = mailmen.remove(mailman);
        if (removed) {
            mailman.setArea(null);
            List<RegisteredMail> mailsToReassign = new ArrayList<>();
            for (Inhabitant inhabitant : inhabitants) {
                for (RegisteredMail mail : inhabitant.listRegisteredMail()) {
                    if (mail.getCarrier() == mailman) {
                        mailsToReassign.add(mail);
                    }
                }
            }
            Mailman replacement = mailmen.isEmpty() ? null : mailmen.get(0);
            if (replacement != null) {
                for (RegisteredMail mail : mailsToReassign) {
                    mail.setCarrier(replacement);
                }
            } else {
                for (RegisteredMail mail : mailsToReassign) {
                    mail.setCarrier(null);
                }
            }
        }
        return removed;
    }

    /**
     * Retrieves all registered mail deliveries for this geographical area.
     * @return A list of all registered mail items in the area. Returns an empty list if none exist.
     */
    public List<RegisteredMail> retrieveAllDeliveries() {
        List<RegisteredMail> deliveries = new ArrayList<>();
        for (Inhabitant inhabitant : inhabitants) {
            deliveries.addAll(inhabitant.listRegisteredMail());
        }
        return deliveries;
    }

    /**
     * Validates if a mailman can be assigned to deliver mail to an inhabitant in this area.
     * @param carrier The mailman to validate.
     * @param addressee The target inhabitant.
     * @return true if both belong to this area, false otherwise.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee) {
        return mailmen.contains(carrier) && inhabitants.contains(addressee);
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:20:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R150_Mailman_sample10\src\FJC.java:54: 错误: 类 RegisteredMail 是公共的, 应在名为 RegisteredMail.java 的文件中声明
public abstract class RegisteredMail {
                ^
1 个错误
=== END COMPILE LOG ===*/
