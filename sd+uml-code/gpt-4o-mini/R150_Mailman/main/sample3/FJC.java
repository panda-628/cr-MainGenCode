import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a mailman who delivers registered mail in a geographical area.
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

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    /**
     * Adds a new inhabitant to this geographical area.
     * @param newInhabitant the inhabitant to add
     * @return true if the operation is successful, false otherwise
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (!inhabitants.contains(newInhabitant)) {
            inhabitants.add(newInhabitant);
            return true;
        }
        return false;
    }

    /**
     * Removes an inhabitant from this geographical area.
     * Also deletes any registered mail assigned to this inhabitant.
     * @param newInhabitant the inhabitant to remove
     * @return true if the operation is successful, false otherwise
     */
    public boolean removeInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.remove(newInhabitant)) {
            // Remove associated registered mail
            newInhabitant.clearRegisteredMail();
            return true;
        }
        return false;
    }

    /**
     * Adds a mailman to this geographical area.
     * @param newMailman the mailman to add
     * @return true if the operation is successful, false otherwise
     */
    public boolean addMailman(Mailman newMailman) {
        if (!mailmen.contains(newMailman)) {
            mailmen.add(newMailman);
            return true;
        }
        return false;
    }

    /**
     * Removes a mailman from this geographical area.
     * @param mailmanToRemove the mailman to remove
     * @param newMailman the mailman that will take over deliveries
     * @return true if the operation is successful, false otherwise
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmen.size() > 1 && mailmen.contains(mailmanToRemove) && mailmen.contains(newMailman)) {
            // Reassign all mail under mailmanToRemove to newMailman
            for (Inhabitant inhabitant : inhabitants) {
                inhabitant.reassignMail(mailmanToRemove, newMailman);
            }
            mailmen.remove(mailmanToRemove);
            return true;
        }
        return false;
    }

    /**
     * Assigns a registered mail delivery to a mailman.
     * @param carrier the mailman to assign
     * @param addressee the inhabitant receiving the mail
     * @param mail the registered mail to assign
     * @return true if the assignment is successful, false otherwise
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (mail.getCarrier() == null && mail.getAddressee() == addressee && mailmen.contains(carrier)) {
            mail.setCarrier(carrier);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries in the geographical area.
     * @return a map of all inhabitants and their corresponding mailman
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

/**
 * Represents an inhabitant in a geographical area.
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
     * Lists all registered mail assigned to this inhabitant.
     * @return a list of registered mail items
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMail.isEmpty() ? null : registeredMail;
    }

    /**
     * Clears all registered mail assigned to this inhabitant.
     */
    public void clearRegisteredMail() {
        registeredMail.clear();
    }

    /**
     * Reassigns mail from one mailman to another.
     * @param oldCarrier the mailman currently delivering the mail
     * @param newCarrier the mailman taking over
     */
    public void reassignMail(Mailman oldCarrier, Mailman newCarrier) {
        for (RegisteredMail mail : registeredMail) {
            if (mail.getCarrier() == oldCarrier) {
                mail.setCarrier(newCarrier);
            }
        }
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
        if (!addressee.listRegisteredMail().contains(this)) {
            addressee.listRegisteredMail().add(this);
        }
    }
}

/**
 * Represents a letter as a type of registered mail.
 */
class Letter extends RegisteredMail {}

/**
 * Represents a parcel as a type of registered mail.
 */
class Parcel extends RegisteredMail {}
/*=== COMPILE LOG ===
2025-06-30 15:22:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
