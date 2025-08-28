import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a mailman responsible for delivering mail.
 */
class Mailman {
    private String name;

    public Mailman(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a geographical area where mailmen and inhabitants reside.
 */
class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    /**
     * Adds a new inhabitant to the geographical area.
     * @param newInhabitant The inhabitant to add.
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
     * Removes an inhabitant from the geographical area and deletes their registered mail.
     * @param newInhabitant The inhabitant to remove.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.remove(newInhabitant)) {
            // Remove registered mail assigned to this inhabitant
            newInhabitant.removeRegisteredMail();
            return true;
        }
        return false;
    }

    /**
     * Adds a mailman to the geographical area if not already present.
     * @param newMailman The mailman to add.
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
     * Removes a mailman from the geographical area, reassigning their mail if necessary.
     * @param mailmanToRemove The mailman to remove.
     * @param newMailman The mailman to take over deliveries.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmen.size() > 1 && mailmen.contains(mailmanToRemove)) {
            // Reassign all mail to newMailman
            for (Inhabitant inhabitant : inhabitants) {
                inhabitant.reassignMail(mailmanToRemove, newMailman);
            }
            mailmen.remove(mailmanToRemove);
            return true;
        }
        return false;
    }

    /**
     * Assigns a registered mail item to a mailman for a specific inhabitant.
     * @param carrier The mailman to assign.
     * @param addressee The inhabitant receiving mail.
     * @param mail The registered mail item to assign.
     * @return true if the assignment is successful, false otherwise.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (mail.getCarrier() == null && mail.getAddressee() == addressee && mailmen.contains(carrier) && inhabitants.contains(addressee)) {
            mail.setCarrier(carrier);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries in the geographical area.
     * @return A map of inhabitants and their corresponding mailmen.
     */
    public Map<Inhabitant, Mailman> retrieveAllDeliveries() {
        Map<Inhabitant, Mailman> deliveries = new HashMap<>();
        for (Inhabitant inhabitant : inhabitants) {
            for (RegisteredMail mail : inhabitant.listRegisteredMail()) {
                deliveries.put(inhabitant, mail.getCarrier());
            }
        }
        return deliveries;
    }
}

/**
 * Represents an inhabitant who can receive registered mail.
 */
class Inhabitant {
    private String name;
    private List<RegisteredMail> registeredMails = new ArrayList<>();

    public Inhabitant(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Lists all registered mail directed to this inhabitant.
     * @return A list of registered mail items.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMails.isEmpty() ? null : registeredMails;
    }

    /**
     * Removes registered mail assigned to this inhabitant.
     */
    public void removeRegisteredMail() {
        registeredMails.clear();
    }

    /**
     * Reassigns mail from one mailman to another.
     * @param oldCarrier The mailman to reassign from.
     * @param newCarrier The mailman to reassign to.
     */
    public void reassignMail(Mailman oldCarrier, Mailman newCarrier) {
        for (RegisteredMail mail : registeredMails) {
            if (mail.getCarrier() == oldCarrier) {
                mail.setCarrier(newCarrier);
            }
        }
    }

    /**
     * Adds a registered mail item to the inhabitant.
     * @param mail The mail to add.
     */
    public void receiveMail(RegisteredMail mail) {
        registeredMails.add(mail);
        mail.setAddressee(this);
    }
}

/**
 * Abstract class representing registered mail.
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
    // Additional properties specific to letters can be added here
}

/**
 * Represents a parcel as a type of registered mail.
 */
class Parcel extends RegisteredMail {
    // Additional properties specific to parcels can be added here
}
/*=== COMPILE LOG ===
2025-06-30 15:14:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
