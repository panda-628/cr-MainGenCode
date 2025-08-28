import java.util.*;

/**
 * Represents a geographical area where deliveries are made.
 */
 class GeographicalArea {
    private List<Mailman> mailmen;
    private List<Inhabitant> inhabitants;

    /**
     * Creates a new GeographicalArea with no mailmen or inhabitants.
     */
    public GeographicalArea() {
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
    }

    /**
     * Gets the list of mailmen in this geographical area.
     * @return List of Mailman.
     */
    public List<Mailman> getMailmen() {
        return mailmen;
    }

    /**
     * Sets the list of mailmen in this geographical area.
     * @param mailmen The new list of Mailman.
     */
    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    /**
     * Gets the list of inhabitants in this geographical area.
     * @return List of Inhabitant.
     */
    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    /**
     * Adds a new inhabitant to this geographical area.
     * @param newInhabitant The new Inhabitant to add.
     * @return true if the inhabitant was successfully added, false otherwise.
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        return inhabitants.add(newInhabitant);
    }

    /**
     * Removes an inhabitant from this geographical area.
     * @param newInhabitant The Inhabitant to remove.
     * @return true if the inhabitant was successfully removed, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant newInhabitant) {
        return inhabitants.remove(newInhabitant);
    }

    /**
     * Adds a new mailman to this geographical area.
     * @param newMailman The new Mailman to add.
     * @return true if the mailman was successfully added, false otherwise.
     */
    public boolean addMailman(Mailman newMailman) {
        return mailmen.add(newMailman);
    }

    /**
     * Removes a mailman from this geographical area and assigns all his deliveries to a new mailman.
     * @param mailmanToRemove The Mailman to remove.
     * @param newMailman The new Mailman to take over deliveries.
     * @return true if the mailman was successfully removed and deliveries reassigned, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (!mailmen.contains(mailmanToRemove) || !mailmen.contains(newMailman)) {
            return false;
        }
        mailmen.remove(mailmanToRemove);
        for (RegisteredMail mail : mailmanToRemove.getMailDeliveries()) {
            mail.setCarrier(newMailman);
            newMailman.addMailDelivery(mail);
        }
        return true;
    }

    /**
     * Assigns a registered mail to a mailman for delivery.
     * @param carrier The Mailman to assign the mail to.
     * @param addressee The Inhabitant who is the addressee of the mail.
     * @param mail The RegisteredMail to assign.
     * @return true if the mail was successfully assigned, false otherwise.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (!mailmen.contains(carrier) || !inhabitants.contains(addressee)) {
            return false;
        }
        if (mail.getCarrier() != null) {
            return false;
        }
        mail.setCarrier(carrier);
        carrier.addMailDelivery(mail);
        addressee.addMailItem(mail);
        return true;
    }

    /**
     * Retrieves all deliveries for this geographical area.
     * @return Map of Inhabitant to their associated Mailman and RegisteredMail.
     */
    public Map<Inhabitant, Map<Mailman, List<RegisteredMail>>> RetrieveAllDeliveries() {
        Map<Inhabitant, Map<Mailman, List<RegisteredMail>>> deliveries = new HashMap<>();
        for (Inhabitant inhabitant : inhabitants) {
            deliveries.put(inhabitant, new HashMap<>());
            for (Mailman mailman : mailmen) {
                List<RegisteredMail> mailList = new ArrayList<>();
                for (RegisteredMail mail : mailman.getMailDeliveries()) {
                    if (mail.getAddressee() == inhabitant) {
                        mailList.add(mail);
                    }
                }
                deliveries.get(inhabitant).put(mailman, mailList);
            }
        }
        return deliveries;
    }
}

/**
 * Represents an inhabitant who can receive mail.
 */
 class Inhabitant {
    private List<RegisteredMail> mailItems;

    /**
     * Creates a new Inhabitant with no mail items.
     */
    public Inhabitant() {
        this.mailItems = new ArrayList<>();
    }

    /**
     * Lists all registered mail items directed to this inhabitant.
     * @return List of RegisteredMail.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return mailItems;
    }

    /**
     * Adds a new mail item to the inhabitant.
     * @param mailItem The RegisteredMail to add.
     */
    public void addMailItem(RegisteredMail mailItem) {
        this.mailItems.add(mailItem);
    }
}

/**
 * Represents a registered mail item (either a letter or a parcel).
 */
abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    /**
     * Gets the carrier of this RegisteredMail.
     * @return Mailman.
     */
    public Mailman getCarrier() {
        return carrier;
    }

    /**
     * Sets the carrier of this RegisteredMail.
     * @param carrier The new Mailman.
     */
    public void setCarrier(Mailman carrier) {
        this.carrier = carrier;
    }

    /**
     * Gets the addressee of this RegisteredMail.
     * @return Inhabitant.
     */
    public Inhabitant getAddressee() {
        return addressee;
    }

    /**
     * Sets the addressee of this RegisteredMail.
     * @param addressee The new Inhabitant.
     */
    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }
}

/**
 * Represents a mailman who can deliver mail.
 */
 class Mailman {
    private List<RegisteredMail> mailDeliveries;

    /**
     * Creates a new Mailman with no mail deliveries.
     */
    public Mailman() {
        this.mailDeliveries = new ArrayList<>();
    }

    /**
     * Gets the list of mail deliveries for this Mailman.
     * @return List of RegisteredMail.
     */
    public List<RegisteredMail> getMailDeliveries() {
        return mailDeliveries;
    }

    /**
     * Adds a new mail delivery to this Mailman.
     * @param mail The RegisteredMail to add.
     */
    public void addMailDelivery(RegisteredMail mail) {
        this.mailDeliveries.add(mail);
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:04:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
