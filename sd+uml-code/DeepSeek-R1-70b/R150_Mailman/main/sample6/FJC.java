import java.util.ArrayList;
import java.util.List;

/**
 * Represents a mail carrier responsible for delivering mail in a specific geographical area.
 */
class Mailman {
    private String name;
    private GeographicalArea geographicalArea;

    public Mailman(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }
}

/**
 * Represents an inhabitant living in a specific geographical area who can receive registered mail.
 */
class Inhabitant {
    private String name;
    private GeographicalArea geographicalArea;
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

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    public List<RegisteredMail> listRegisteredMail() {
        return new ArrayList<>(registeredMails); // Return a copy to prevent external modification
    }

    public void addRegisteredMail(RegisteredMail mail) {
        if (!registeredMails.contains(mail)) {
            registeredMails.add(mail);
            mail.setAddressee(this);
        }
    }

    public void removeRegisteredMail(RegisteredMail mail) {
        if (registeredMails.remove(mail)) {
            mail.setAddressee(null);
        }
    }
}

/**
 * Abstract class representing registered mail, which can be a letter or a parcel.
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

class Letter extends RegisteredMail {}

class Parcel extends RegisteredMail {}

/**
 * Represents a geographical area with mailmen and inhabitants, managing mail delivery.
 */
class GeographicalArea {
    private List<Mailman> mailmen;
    private List<Inhabitant> inhabitants;

    public GeographicalArea() {
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
    }

    public List<Mailman> getMailmen() {
        return new ArrayList<>(mailmen); // Return a copy to prevent external modification
    }

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return new ArrayList<>(inhabitants); // Return a copy to prevent external modification
    }

    /**
     * Adds a new inhabitant to this geographical area if not already present.
     * @param newInhabitant The inhabitant to add.
     * @return true if successfully added, false otherwise.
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
     * Removes an inhabitant from this geographical area and cleans up associated mail.
     * @param inhabitant The inhabitant to remove.
     * @return true if successfully removed, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.remove(inhabitant)) {
            inhabitant.setGeographicalArea(null);
            // Clean up registered mail for this inhabitant
            for (RegisteredMail mail : inhabitant.listRegisteredMail()) {
                mail.setAddressee(null);
                mail.setCarrier(null);
            }
            inhabitant.listRegisteredMail().clear();
            return true;
        }
        return false;
    }

    /**
     * Adds a new mailman to this geographical area if not already present.
     * @param newMailman The mailman to add.
     * @return true if successfully added, false otherwise.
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
     * Removes a mailman from this geographical area, ensuring all deliveries are reassigned.
     * @param mailmanToRemove The mailman to remove.
     * @param newMailman The mailman to take over the deliveries.
     * @return true if successfully removed, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmen.size() <= 1) {
            return false; // Cannot remove the last mailman
        }
        if (!mailmen.contains(newMailman)) {
            return false; // New mailman must be in the same area
        }
        if (mailmen.remove(mailmanToRemove)) {
            // Reassign all deliveries from the removed mailman to the new mailman
            for (Inhabitant inhabitant : inhabitants) {
                for (RegisteredMail mail : inhabitant.listRegisteredMail()) {
                    if (mail.getCarrier() == mailmanToRemove) {
                        mail.setCarrier(newMailman);
                    }
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Assigns a mailman to deliver a registered mail item to an inhabitant.
     * @param carrier The mailman assigned to deliver.
     * @param addressee The inhabitant receiving the mail.
     * @param mail The registered mail item to assign.
     * @return true if assignment is successful, false otherwise.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (carrier == null || addressee == null || mail == null) {
            return false;
        }
        if (!getMailmen().contains(carrier)) {
            return false;
        }
        if (!getInhabitants().contains(addressee)) {
            return false;
        }
        if (mail.getAddressee() != null && mail.getAddressee() != addressee) {
            return false;
        }
        if (mail.getCarrier() != null) {
            return false;
        }
        mail.setCarrier(carrier);
        mail.setAddressee(addressee);
        addressee.addRegisteredMail(mail);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries in this geographical area.
     * @return A list of registered mail items with their carriers and addressees.
     */
    public List<RegisteredMail> retrieveAllDeliveries() {
        List<RegisteredMail> deliveries = new ArrayList<>();
        for (Inhabitant inhabitant : inhabitants) {
            for (RegisteredMail mail : inhabitant.listRegisteredMail()) {
                if (mail.getCarrier() != null && getMailmen().contains(mail.getCarrier())) {
                    deliveries.add(mail);
                }
            }
        }
        return deliveries;
    }

    /**
     * Retrieves a map of all deliveries with inhabitants as keys and their assigned mailmen as values.
     * @return A map where each key is an inhabitant and the value is their assigned mailman.
     */
    public java.util.Map<Inhabitant, Mailman> retrieveAllDeliveriesMap() {
        java.util.Map<Inhabitant, Mailman> deliveriesMap = new java.util.HashMap<>();
        for (RegisteredMail mail : retrieveAllDeliveries()) {
            deliveriesMap.put(mail.getAddressee(), mail.getCarrier());
        }
        return deliveriesMap;
    }
}
/*=== COMPILE LOG ===
2025-06-28 20:27:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
