import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a mailman responsible for delivering registered mail.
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
 * Represents a geographical area that contains inhabitants and mailmen.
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
     * Assigns a mailman to deliver a registered mail item to an inhabitant.
     * @param carrier The mailman assigned to deliver the mail.
     * @param addressee The inhabitant who is the recipient of the mail.
     * @param mail The registered mail item to be delivered.
     * @return True if the assignment is successful, false otherwise.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (!inhabitants.contains(addressee) || !mailmen.contains(carrier) || mail.getCarrier() != null) {
            return false; // Assignment failed
        }
        mail.setCarrier(carrier);
        mail.setAddressee(addressee);
        return true; // Assignment successful
    }

    /**
     * Retrieves all registered mail deliveries for this geographical area.
     * @return A map of inhabitants and their respective mailmen responsible for deliveries.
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
     * Adds a new inhabitant to the geographical area.
     * @param newInhabitant The inhabitant to be added.
     * @return True if the inhabitant was added successfully, false otherwise.
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.contains(newInhabitant)) {
            return false; // Already exists
        }
        inhabitants.add(newInhabitant);
        return true; // Added successfully
    }

    /**
     * Removes an inhabitant from the geographical area.
     * @param newInhabitant The inhabitant to be removed.
     * @return True if the inhabitant was removed successfully, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant newInhabitant) {
        if (!inhabitants.contains(newInhabitant)) {
            return false; // Not found
        }
        // Remove registered mail items assigned to this inhabitant
        for (RegisteredMail mail : newInhabitant.listRegisteredMail()) {
            if (mail.getCarrier() != null) {
                mail.setCarrier(null); // Unassign mail
            }
        }
        inhabitants.remove(newInhabitant);
        return true; // Removed successfully
    }

    /**
     * Adds a mailman to the geographical area.
     * @param newMailman The mailman to be added.
     * @return True if the mailman was added successfully, false otherwise.
     */
    public boolean addMailman(Mailman newMailman) {
        if (mailmen.contains(newMailman)) {
            return false; // Already exists
        }
        mailmen.add(newMailman);
        return true; // Added successfully
    }

    /**
     * Removes a mailman from the geographical area.
     * @param mailmanToRemove The mailman to be removed.
     * @param newMailman The mailman taking over deliveries.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (!mailmen.contains(mailmanToRemove) || !mailmen.contains(newMailman) || mailmen.size() <= 1) {
            return false; // Cannot remove
        }
        // Reassign mail
        for (Inhabitant inhabitant : inhabitants) {
            for (RegisteredMail mail : inhabitant.listRegisteredMail()) {
                if (mail.getCarrier() == mailmanToRemove) {
                    mail.setCarrier(newMailman); // Reassign to new mailman
                }
            }
        }
        mailmen.remove(mailmanToRemove);
        return true; // Removed successfully
    }

    /**
     * Retrieves all registered mail items directed to a specified inhabitant.
     * @param inhabitant The inhabitant for whom to retrieve mail items.
     * @return A list of registered mail items for the inhabitant, or null if none exist.
     */
    public List<RegisteredMail> getAllDeliveries(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return null; // Inhabitant not found
        }
        return inhabitant.listRegisteredMail();
    }
}

/**
 * Represents an inhabitant that can receive registered mail.
 */
class Inhabitant {
    private List<RegisteredMail> registeredMailList = new ArrayList<>();

    /**
     * Lists all registered mail items for this inhabitant.
     * @return A list of registered mail items.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMailList;
    }

    public void addRegisteredMail(RegisteredMail mail) {
        registeredMailList.add(mail);
        mail.setAddressee(this); // Set back-reference
    }

    public void removeRegisteredMail(RegisteredMail mail) {
        registeredMailList.remove(mail);
        mail.setAddressee(null); // Clear back-reference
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
}

/**
 * Represents a parcel as a type of registered mail.
 */
class Parcel extends RegisteredMail {
}
/*=== COMPILE LOG ===
2025-06-30 15:09:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
