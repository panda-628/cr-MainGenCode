import java.util.*;

/**
 * Represents a geographical area with mailmen and inhabitants.
 */
class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();

    /**
     * Retrieves all mailmen in the geographical area.
     * 
     * @return A list of mailmen.
     */
    public List<Mailman> getMailmen() {
        return mailmen;
    }

    /**
     * Sets the list of mailmen in the geographical area.
     * 
     * @param mailmen The list of mailmen to set.
     */
    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    /**
     * Retrieves all inhabitants in the geographical area.
     * 
     * @return A list of inhabitants.
     */
    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    /**
     * Adds a new inhabitant to the geographical area.
     * 
     * @param newInhabitant The inhabitant to add.
     * @return True if the addition is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (!inhabitants.contains(newInhabitant)) {
            inhabitants.add(newInhabitant);
            newInhabitant.setGeographicalArea(this);
            return true;
        }
        return false;
    }

    /**
     * Removes an inhabitant from the geographical area.
     * Deletes any registered mail addressed to the inhabitant that has been
     * assigned to a mailman.
     * 
     * @param inhabitantToRemove The inhabitant to remove.
     * @return True if the removal is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitantToRemove) {
        if (inhabitants.contains(inhabitantToRemove)) {
            for (Mailman mailman : mailmen) {
                mailman.removeMailsForInhabitant(inhabitantToRemove);
            }
            inhabitants.remove(inhabitantToRemove);
            inhabitantToRemove.setGeographicalArea(null);
            return true;
        }
        return false;
    }

    /**
     * Adds a mailman to the geographical area if they are not already assigned.
     * 
     * @param newMailman The mailman to add.
     * @return True if the addition is successful, false otherwise.
     */
    public boolean addMailman(Mailman newMailman) {
        if (!mailmen.contains(newMailman)) {
            mailmen.add(newMailman);
            newMailman.setGeographicalArea(this);
            return true;
        }
        return false;
    }

    /**
     * Removes a mailman from the geographical area.
     * Ensures at least one mailman remains in the area.
     * Reassigns all deliveries of the removed mailman to the specified replacement.
     * 
     * @param mailmanToRemove The mailman to remove.
     * @param newMailman      The mailman to take over deliveries.
     * @return True if the removal is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmen.size() <= 1 || !mailmen.contains(mailmanToRemove) || !mailmen.contains(newMailman)) {
            return false;
        }
        mailmanToRemove.reassignMailsTo(newMailman);
        mailmen.remove(mailmanToRemove);
        mailmanToRemove.setGeographicalArea(null);
        return true;
    }

    /**
     * Assigns a mailman to deliver a registered mail item.
     * Ensures the mailman and inhabitant belong to the same geographical area.
     * Ensures the mail is not already assigned to another mailman.
     * 
     * @param carrier   The mailman to assign.
     * @param addressee The inhabitant who is the addressee.
     * @param mail      The registered mail item.
     * @return True if the assignment is successful, false otherwise.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (mailmen.contains(carrier) && inhabitants.contains(addressee) && mail.getCarrier() == null) {
            carrier.addMail(mail);
            mail.setCarrier(carrier);
            mail.setAddressee(addressee);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries for the geographical area.
     * 
     * @return A map of inhabitants to their respective mailmen for deliveries.
     */
    public Map<Inhabitant, Mailman> getAllDeliveries() {
        Map<Inhabitant, Mailman> deliveries = new HashMap<>();
        for (Mailman mailman : mailmen) {
            for (RegisteredMail mail : mailman.getMails()) {
                deliveries.put(mail.getAddressee(), mailman);
            }
        }
        return deliveries;
    }
}

/**
 * Represents a mailman who delivers registered mail.
 */
class Mailman {
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> mails = new ArrayList<>();

    /**
     * Retrieves the geographical area of the mailman.
     * 
     * @return The geographical area.
     */
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    /**
     * Sets the geographical area of the mailman.
     * 
     * @param geographicalArea The geographical area to set.
     */
    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    /**
     * Retrieves all registered mail assigned to the mailman.
     * 
     * @return A list of registered mail.
     */
    public List<RegisteredMail> getMails() {
        return mails;
    }

    /**
     * Adds a registered mail item to the mailman's list.
     * 
     * @param mail The registered mail to add.
     */
    public void addMail(RegisteredMail mail) {
        mails.add(mail);
    }

    /**
     * Removes all registered mail addressed to a specific inhabitant.
     * 
     * @param inhabitant The inhabitant whose mail is to be removed.
     */
    public void removeMailsForInhabitant(Inhabitant inhabitant) {
        mails.removeIf(mail -> mail.getAddressee().equals(inhabitant));
    }

    /**
     * Reassigns all registered mail from this mailman to another mailman.
     * 
     * @param newMailman The mailman to take over deliveries.
     */
    public void reassignMailsTo(Mailman newMailman) {
        for (RegisteredMail mail : mails) {
            mail.setCarrier(newMailman);
            newMailman.addMail(mail);
        }
        mails.clear();
    }
}

/**
 * Represents an inhabitant who receives registered mail.
 */
class Inhabitant {
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> receivedMails = new ArrayList<>();

    /**
     * Retrieves the geographical area of the inhabitant.
     * 
     * @return The geographical area.
     */
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    /**
     * Sets the geographical area of the inhabitant.
     * 
     * @param geographicalArea The geographical area to set.
     */
    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    /**
     * Lists all registered mail items directed to the inhabitant.
     * 
     * @return A list of registered mail items.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return receivedMails;
    }

    /**
     * Adds a registered mail item to the inhabitant's list.
     * 
     * @param mail The registered mail to add.
     */
    public void addReceivedMail(RegisteredMail mail) {
        receivedMails.add(mail);
    }

    /**
     * Removes a registered mail item from the inhabitant's list.
     * 
     * @param mail The registered mail to remove.
     */
    public void removeReceivedMail(RegisteredMail mail) {
        receivedMails.remove(mail);
    }
}

/**
 * Abstract class representing registered mail.
 */
abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    /**
     * Retrieves the mailman assigned to deliver the mail.
     * 
     * @return The mailman.
     */
    public Mailman getCarrier() {
        return carrier;
    }

    /**
     * Sets the mailman assigned to deliver the mail.
     * 
     * @param carrier The mailman to set.
     */
    public void setCarrier(Mailman carrier) {
        this.carrier = carrier;
    }

    /**
     * Retrieves the inhabitant who is the addressee of the mail.
     * 
     * @return The inhabitant.
     */
    public Inhabitant getAddressee() {
        return addressee;
    }

    /**
     * Sets the inhabitant who is the addressee of the mail.
     * 
     * @param addressee The inhabitant to set.
     */
    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }
}

/**
 * Represents a letter as a type of registered mail.
 */
class Letter extends RegisteredMail {
}

/**
 * Represents a parcel as a type of registered mail.
 */
class Parcel extends RegisteredMail {
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 02:51:24
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_011205_qwen2.5-72b-
 * instruct\R150_Mailman_sample8\src\FJC.java:243: 错误: 类 RegisteredMail 是公共的,
 * 应在名为 RegisteredMail.java 的文件中声明
 * public abstract class RegisteredMail {
 * ^
 * 1 个错误
 * === END COMPILE LOG ===
 */
/*=== COMPILE LOG ===
2025-07-02 15:37:27
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
