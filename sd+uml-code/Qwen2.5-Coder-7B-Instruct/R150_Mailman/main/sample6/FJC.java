import java.util.*;

/**
 * Represents a geographical area where mailmen deliver mail.
 */
 class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();

    /**
     * Retrieves all mailmen in this geographical area.
     * @return List of mailmen.
     */
    public List<Mailman> getMailmen() {
        return mailmen;
    }

    /**
     * Sets the list of mailmen for this geographical area.
     * @param mailmen The list of mailmen to set.
     */
    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    /**
     * Retrieves all inhabitants in this geographical area.
     * @return List of inhabitants.
     */
    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    /**
     * Adds an inhabitant to this geographical area.
     * @param newInhabitant The inhabitant to add.
     * @return true if the inhabitant is added successfully, false otherwise.
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        return inhabitants.add(newInhabitant);
    }

    /**
     * Removes an inhabitant from this geographical area.
     * @param newInhabitant The inhabitant to remove.
     * @return true if the inhabitant is removed successfully, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant newInhabitant) {
        boolean removed = inhabitants.remove(newInhabitant);
        if (removed) {
            // Delete any registered mail whose addressee is this inhabitant and which has already been assigned to a mailman.
            Iterator<RegisteredMail> it = new ArrayList<>(newInhabitant.listRegisteredMail()).iterator();
            while (it.hasNext()) {
                RegisteredMail mail = it.next();
                if (mail.getCarrier() != null) {
                    it.remove();
                }
            }
        }
        return removed;
    }

    /**
     * Adds a mailman to this geographical area.
     * @param newMailman The mailman to add.
     * @return true if the mailman is added successfully, false otherwise.
     */
    public boolean addMailman(Mailman newMailman) {
        return mailmen.add(newMailman);
    }

    /**
     * Removes a mailman from this geographical area and reassigns all mail to a new mailman.
     * @param mailmanToRemove The mailman to remove.
     * @param newMailman The new mailman to take over deliveries.
     * @return true if the mailman is removed and mail is reassigned successfully, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (!mailmen.contains(mailmanToRemove) || mailmen.size() < 2) {
            return false;
        }
        boolean removed = mailmen.remove(mailmanToRemove);
        if (removed) {
            for (RegisteredMail mail : new ArrayList<>(mailmanToRemove.getDeliveries())) {
                mail.setCarrier(newMailman);
            }
        }
        return removed;
    }

    /**
     * Retrieves all registered mail deliveries for this geographical area.
     * @return Map of inhabitants to their respective mailmen.
     */
    public Map<Inhabitant, Mailman> retrieveAllDeliveries() {
        Map<Inhabitant, Mailman> deliveries = new HashMap<>();
        for (RegisteredMail mail : new ArrayList<>(getAllDeliveries())) {
            deliveries.put(mail.getAddressee(), mail.getCarrier());
        }
        return deliveries;
    }

    /**
     * Assigns a registered mail delivery to a mailman for a specific inhabitant.
     * @param carrier The mailman to assign the delivery to.
     * @param addressee The inhabitant who is the addressee of the mail.
     * @param mail The registered mail to assign.
     * @return true if the assignment is successful, false otherwise.
     */
    public boolean assignRegisteredMailDelivery(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (!inhabitants.contains(addressee) || !mailmen.contains(carrier)) {
            return false;
        }
        if (mail.getCarrier() != null) {
            return false;
        }
        mail.setCarrier(carrier);
        mail.setAddressee(addressee);
        return true;
    }

    /**
     * Retrieves all registered mail items for this geographical area.
     * @return List of all registered mail items.
     */
    public List<RegisteredMail> getAllDeliveries() {
        List<RegisteredMail> deliveries = new ArrayList<>();
        for (Inhabitant inhabitant : inhabitants) {
            deliveries.addAll(inhabitant.listRegisteredMail());
        }
        return deliveries;
    }
}

/**
 * Represents an inhabitant who receives mail.
 */
 class Inhabitant {
    private List<RegisteredMail> registeredMail = new ArrayList<>();

    /**
     * Lists all registered mail items for this inhabitant.
     * @return List of registered mail items.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMail;
    }
}

/**
 * Represents a registered mail item.
 */
abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    /**
     * Retrieves the mailman assigned to this registered mail item.
     * @return The mailman assigned to this registered mail item.
     */
    public Mailman getCarrier() {
        return carrier;
    }

    /**
     * Sets the mailman assigned to this registered mail item.
     * @param carrier The mailman to assign.
     */
    public void setCarrier(Mailman carrier) {
        this.carrier = carrier;
    }

    /**
     * Retrieves the addressee of this registered mail item.
     * @return The addressee of this registered mail item.
     */
    public Inhabitant getAddressee() {
        return addressee;
    }

    /**
     * Sets the addressee of this registered mail item.
     * @param addressee The addressee to set.
     */
    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }
}

/**
 * Represents a letter as a type of registered mail item.
 */
 class Letter extends RegisteredMail {
    // Additional fields and methods specific to letters can be added here.
}

/**
 * Represents a parcel as a type of registered mail item.
 */
 class Parcel extends RegisteredMail {
    // Additional fields and methods specific to parcels can be added here.
}

/**
 * Represents a mailman who delivers mail.
 */
 class Mailman {
    private List<RegisteredMail> deliveries = new ArrayList<>();

    /**
     * Retrieves all registered mail items assigned to this mailman.
     * @return List of registered mail items assigned to this mailman.
     */
    public List<RegisteredMail> getDeliveries() {
        return deliveries;
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:03:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
