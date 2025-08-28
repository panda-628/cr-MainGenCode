import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a mailman who delivers registered mail.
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
 * Represents a geographical area with inhabitants and mailmen.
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
     * @param newInhabitant The inhabitant to be added.
     * @return true if the inhabitant was successfully added, false otherwise.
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
     * Deletes any registered mail for the inhabitant that has been assigned to a mailman.
     * @param inhabitant The inhabitant to be removed.
     * @return true if the operation was successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.remove(inhabitant)) {
            List<RegisteredMail> mailToRemove = new ArrayList<>(inhabitant.listRegisteredMail());
            for (RegisteredMail mail : mailToRemove) {
                if (mail.getCarrier() != null) {
                    inhabitant.removeRegisteredMail(mail);
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Adds a mailman to the geographical area if not already present.
     * @param newMailman The mailman to be added.
     * @return true if the mailman was successfully added, false otherwise.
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
     * @param mailmanToRemove The mailman to be removed.
     * @param newMailman The mailman who will take over the deliveries.
     * @return true if the operation was successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmen.size() > 1 && mailmen.contains(mailmanToRemove) && mailmen.contains(newMailman)) {
            for (RegisteredMail mail : getAllDeliveries()) {
                if (mail.getCarrier() == mailmanToRemove) {
                    mail.setCarrier(newMailman);
                }
            }
            mailmen.remove(mailmanToRemove);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries in the geographical area, 
     * including the responsible mailman and the addressees.
     * @return a list of all registered mail deliveries for the area.
     */
    public List<RegisteredMail> getAllDeliveries() {
        List<RegisteredMail> deliveries = new ArrayList<>();
        for (Inhabitant inhabitant : inhabitants) {
            deliveries.addAll(inhabitant.listRegisteredMail());
        }
        return deliveries;
    }

    /**
     * Assigns a registered mail item to a mailman, ensuring both belong to the same area.
     * @param carrier The mailman assigned to deliver the mail.
     * @param addressee The inhabitant who is the recipient of the mail.
     * @param mail The registered mail item to be assigned.
     * @return true if the assignment was successful, false otherwise.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (mail.getCarrier() == null && mail.getAddressee() == addressee) {
            mail.setCarrier(carrier);
            return true;
        }
        return false;
    }
}

/**
 * Represents an inhabitant who receives registered mail.
 */
class Inhabitant {
    private String name;
    private List<RegisteredMail> registeredMail = new ArrayList<>();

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
     * Lists all registered mail items directed to this inhabitant.
     * @return a list of registered mail items addressed to this inhabitant.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMail;
    }

    /**
     * Removes a registered mail item from this inhabitant's list.
     * @param mail The mail to be removed.
     */
    public void removeRegisteredMail(RegisteredMail mail) {
        registeredMail.remove(mail);
    }
}

/**
 * Abstract class representing registered mail with common properties.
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
 * Represents a registered letter.
 */
class Letter extends RegisteredMail {
    // Additional properties and methods specific to letters can be added here
}

/**
 * Represents a registered parcel.
 */
class Parcel extends RegisteredMail {
    // Additional properties and methods specific to parcels can be added here
}
/*=== COMPILE LOG ===
2025-06-30 15:16:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
