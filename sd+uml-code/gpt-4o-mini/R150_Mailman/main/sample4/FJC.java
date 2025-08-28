import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Class representing a mailman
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

// Class representing a geographical area
class GeographicalArea {
    private List<Mailman> mailmen;
    private List<Inhabitant> inhabitants;

    public GeographicalArea() {
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    /**
     * Adds a new inhabitant to the geographical area.
     * @param newInhabitant The inhabitant to be added.
     * @return true if the inhabitant was added successfully; false otherwise.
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
     * @return true if the operation was successful; false otherwise.
     */
    public boolean removeInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.remove(newInhabitant)) {
            // Remove registered mail associated with inhabitant (not shown here)
            // Implement mail removal logic as needed
            return true;
        }
        return false;
    }

    /**
     * Adds a mailman to the geographical area.
     * @param newMailman The mailman to add.
     * @return true if the mailman was added successfully; false otherwise.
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
     * @return true if the operation was successful; false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmen.size() > 1 && mailmen.contains(mailmanToRemove)) {
            mailmen.remove(mailmanToRemove);
            // Reassign all mail from mailmanToRemove to newMailman (not shown here)
            // Implement mail reassignment logic as needed
            return true;
        }
        return false;
    }

    /**
     * Assigns a registered mail to a mailman for a specific inhabitant.
     * @param carrier The mailman assigned to deliver the mail.
     * @param addressee The inhabitant who is the addressee of the mail.
     * @param mail The registered mail item to be assigned.
     * @return true if the assignment was successful; false otherwise.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (mail.getCarrier() == null && mail.getAddressee().equals(addressee)) {
            mail.setCarrier(carrier);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries for a given geographical area.
     * @return A map of inhabitants and their associated mailmen for registered mail deliveries.
     */
    public Map<Inhabitant, Mailman> getAllDeliveries() {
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
}

// Class representing an inhabitant
class Inhabitant {
    private String name;
    private List<RegisteredMail> registeredMails;

    public Inhabitant(String name) {
        this.name = name;
        this.registeredMails = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Lists all registered mail items directed to this inhabitant.
     * @return A list of registered mail items for the inhabitant.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMails;
    }

    /**
     * Adds a registered mail item to the inhabitant's list.
     * @param mail The registered mail item to add.
     */
    public void addRegisteredMail(RegisteredMail mail) {
        this.registeredMails.add(mail);
        mail.setAddressee(this); // Ensure back-reference is maintained
    }
}

// Abstract class for registered mail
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

// Class representing a letter
class Letter extends RegisteredMail {
    // Additional properties specific to letters can be added here
}

// Class representing a parcel
class Parcel extends RegisteredMail {
    // Additional properties specific to parcels can be added here
}
/*=== COMPILE LOG ===
2025-06-30 15:12:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
