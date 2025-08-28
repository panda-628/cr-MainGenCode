import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a geographical area with mailmen and inhabitants.
 */
 class GeographicalArea {
    private List<Mailman> mailmen;
    private List<Inhabitant> inhabitants;

    /**
     * Initializes a new GeographicalArea.
     */
    public GeographicalArea() {
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
    }

    /**
     * Gets the list of mailmen in the geographical area.
     * @return List of mailmen.
     */
    public List<Mailman> getMailmen() {
        return mailmen;
    }

    /**
     * Sets the list of mailmen in the geographical area.
     * @param mailmen List of mailmen to set.
     */
    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    /**
     * Gets the list of inhabitants in the geographical area.
     * @return List of inhabitants.
     */
    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    /**
     * Adds a new inhabitant to the geographical area.
     * @param newInhabitant The new inhabitant to add.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (!inhabitants.contains(newInhabitant)) {
            inhabitants.add(newInhabitant);
            return true;
        }
        return false;
    }

    /**
     * Removes an inhabitant from the geographical area.
     * @param newInhabitant The inhabitant to remove.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.contains(newInhabitant)) {
            inhabitants.remove(newInhabitant);
            // Delete any registered mail whose addressee is that inhabitant and which has already been assigned to a mailman.
            for (Mailman mailman : mailmen) {
                mailman.removeMailForInhabitant(newInhabitant);
            }
            return true;
        }
        return false;
    }

    /**
     * Adds a mailman to the geographical area.
     * @param newMailman The new mailman to add.
     * @return true if the operation is successful, false otherwise.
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
     * @return true if the operation is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmen.contains(mailmanToRemove) && mailmen.contains(newMailman)) {
            // Reassign all mail before removal.
            mailmanToRemove.getMail().forEach(mail -> {
                if (mail.getCarrier() == mailmanToRemove) {
                    mail.setCarrier(newMailman);
                }
            });
            mailmen.remove(mailmanToRemove);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries for a given geographical area.
     * @return Map of Inhabitant to Mailman.
     */
    public Map<Inhabitant, Mailman> retrieveAllDeliveries() {
        Map<Inhabitant, Mailman> deliveries = new HashMap<>();
        for (Inhabitant inhabitant : inhabitants) {
            for (Mailman mailman : mailmen) {
                if (mailman.getMail().contains(inhabitant)) {
                    deliveries.put(inhabitant, mailman);
                    break;
                }
            }
        }
        return deliveries;
    }

    /**
     * Assigns a specific mailman to deliver a registered inhabitant's mail item.
     * @param carrier The mailman to assign.
     * @param addressee The inhabitant to assign the mail to.
     * @param mail The mail item to assign.
     * @return true if the assignment is successful, false otherwise.
     */
    public boolean assignRegisteredMailDelivery(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (mail.getCarrier() == null && addressee.getGeographicalArea() == this && carrier.getGeographicalArea() == this) {
            mail.setCarrier(carrier);
            return true;
        }
        return false;
    }
}

/**
 * Represents a mailman who delivers mail in a geographical area.
 */
 class Mailman {
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> mail;

    /**
     * Initializes a new Mailman.
     */
    public Mailman(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
        this.mail = new ArrayList<>();
    }

    /**
     * Gets the geographical area associated with the mailman.
     * @return Geographical area.
     */
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    /**
     * Sets the geographical area associated with the mailman.
     * @param geographicalArea Geographical area to set.
     */
    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    /**
     * Gets the list of mail items assigned to the mailman.
     * @return List of mail items.
     */
    public List<RegisteredMail> getMail() {
        return mail;
    }

    /**
     * Sets the list of mail items assigned to the mailman.
     * @param mail List of mail items to set.
     */
    public void setMail(List<RegisteredMail> mail) {
        this.mail = mail;
    }

    /**
     * Removes all mail items for a specific inhabitant.
     * @param inhabitant The inhabitant whose mail should be removed.
     */
    public void removeMailForInhabitant(Inhabitant inhabitant) {
        mail.removeIf(mailItem -> mailItem.getAddressee() == inhabitant);
    }
}

/**
 * Represents an inhabitant in a geographical area.
 */
 class Inhabitant {
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> registeredMail;

    /**
     * Initializes a new Inhabitant.
     */
    public Inhabitant(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
        this.registeredMail = new ArrayList<>();
    }

    /**
     * Gets the geographical area associated with the inhabitant.
     * @return Geographical area.
     */
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    /**
     * Sets the geographical area associated with the inhabitant.
     * @param geographicalArea Geographical area to set.
     */
    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    /**
     * Gets the list of registered mail items for the inhabitant.
     * @return List of registered mail items.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMail;
    }

    /**
     * Adds a registered mail item for the inhabitant.
     * @param mail The registered mail item to add.
     */
    public void addRegisteredMail(RegisteredMail mail) {
        registeredMail.add(mail);
    }

    /**
     * Removes a registered mail item for the inhabitant.
     * @param mail The registered mail item to remove.
     */
    public void removeRegisteredMail(RegisteredMail mail) {
        registeredMail.remove(mail);
    }
}

/**
 * Represents a registered mail item.
 */
abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    /**
     * Initializes a new RegisteredMail.
     */
    public RegisteredMail() {
        this.carrier = null;
        this.addressee = null;
    }

    /**
     * Gets the mailman who is assigned to deliver the mail.
     * @return Mailman.
     */
    public Mailman getCarrier() {
        return carrier;
    }

    /**
     * Sets the mailman who is assigned to deliver the mail.
     * @param carrier Mailman to set.
     */
    public void setCarrier(Mailman carrier) {
        this.carrier = carrier;
    }

    /**
     * Gets the addressee of the mail.
     * @return Inhabitant.
     */
    public Inhabitant getAddressee() {
        return addressee;
    }

    /**
     * Sets the addressee of the mail.
     * @param addressee Inhabitant to set.
     */
    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }
}

/**
 * Represents a letter, a type of registered mail item.
 */
 class Letter extends RegisteredMail {
    // Additional fields or methods specific to letters
}

/**
 * Represents a parcel, a type of registered mail item.
 */
 class Parcel extends RegisteredMail {
    // Additional fields or methods specific to parcels
}
/*=== COMPILE LOG ===
2025-06-28 22:05:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
