import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Mailman {
    // Properties, getter, and setter methods
}

class GeographicalArea {
    private List<Mailman> mailmen;
    private List<Inhabitant> inhabitants;

    // Constructor
    public GeographicalArea() {
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
    }

    // Getter and setter methods

    /**
     * Retrieve all registered mail deliveries for a given geographical area, along with the responsible mailman and the addressees.
     * @return A map of Inhabitant to Mailman for all deliveries in the geographical area.
     */
    public Map<Inhabitant, Mailman> retrieveAllDeliveries() {
        Map<Inhabitant, Mailman> deliveries = new HashMap<>();
        // Implementation logic to retrieve all deliveries
        return deliveries;
    }

    /**
     * Add a new inhabitant to the geographical area.
     * @param newInhabitant The new inhabitant to add.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        // Implementation logic to add inhabitant
        return true;
    }

    /**
     * Remove an inhabitant from the geographical area. Delete any registered mail whose addressee is that inhabitant and which has already been assigned to a mailman.
     * @param newInhabitant The inhabitant to remove.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant newInhabitant) {
        // Implementation logic to remove inhabitant
        return true;
    }

    /**
     * Add a mailman if they're not already assigned the geographical area.
     * @param newMailman The new mailman to add.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addMailman(Mailman newMailman) {
        // Implementation logic to add mailman
        return true;
    }

    /**
     * Remove a mailman from the geographical area.
     * @param mailmanToRemove The mailman to remove.
     * @param newMailman The mailman to take over deliveries.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        // Implementation logic to remove mailman
        return true;
    }

    /**
     * Assign a specific mailman to deliver a registered inhabitant's mail item.
     * @param carrier The mailman to assign.
     * @param addressee The addressee of the mail item.
     * @param mail The mail item to deliver.
     * @return True if the assignment is successful; otherwise, false.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        // Implementation logic to assign mail delivery
        return true;
    }
}

class Inhabitant {
    private List<RegisteredMail> registeredMail;

    // Constructor
    public Inhabitant() {
        this.registeredMail = new ArrayList<>();
    }

    // Getter and setter methods

    /**
     * List all registered mail items (letters and parcels) directed to a specified inhabitant.
     * @return List of registered mail items for the inhabitant.
     */
    public List<RegisteredMail> listRegisteredMail() {
        List<RegisteredMail> mailItems = new ArrayList<>();
        // Implementation logic to list registered mail
        return mailItems;
    }
}

abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    // Getter and setter methods

    /**
     * Get the mailman responsible for delivering the mail item.
     * @return The mailman responsible for delivery.
     */
    public Mailman getCarrier() {
        return carrier;
    }

    /**
     * Set the mailman responsible for delivering the mail item.
     * @param carrier The mailman to set as responsible.
     */
    public void setCarrier(Mailman carrier) {
        this.carrier = carrier;
    }

    /**
     * Get the addressee of the mail item.
     * @return The addressee of the mail item.
     */
    public Inhabitant getAddressee() {
        return addressee;
    }

    /**
     * Set the addressee of the mail item.
     * @param addressee The inhabitant to set as addressee.
     */
    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }
}

class Letter extends RegisteredMail {
    // Additional properties, getter, and setter methods
}

class Parcel extends RegisteredMail {
    // Additional properties, getter, and setter methods
}
/*=== COMPILE LOG ===
2025-06-29 05:01:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
