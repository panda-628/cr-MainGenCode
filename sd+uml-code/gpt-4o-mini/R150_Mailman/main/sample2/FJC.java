import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a mailman responsible for delivering registered mail.
 */
class Mailman {
    private String name;
    private GeographicalArea area;

    public Mailman(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    public GeographicalArea getArea() {
        return area;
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
     * Assign a specific mailman to deliver a registered inhabitant's mail item.
     * @param carrier The mailman assigned to deliver the mail.
     * @param addressee The inhabitant receiving the mail.
     * @param mail The registered mail item to be delivered.
     * @return true if the assignment is successful; false otherwise.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (mail.getCarrier() != null) {
            return false; // Mail is already assigned
        }
        if (!this.mailmen.contains(carrier) || !this.inhabitants.contains(addressee)) {
            return false; // Either the mailman or inhabitant is not in this area
        }
        mail.setCarrier(carrier);
        mail.setAddressee(addressee);
        return true;
    }

    /**
     * Retrieve all registered mail deliveries for the geographical area.
     * @return a map of inhabitants to their responsible mailmen.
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
     * @return true if the operation is successful; false otherwise.
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.contains(newInhabitant)) {
            return false; // Inhabitant already exists
        }
        inhabitants.add(newInhabitant);
        return true;
    }

    /**
     * Removes an inhabitant from the geographical area.
     * @param newInhabitant The inhabitant to be removed.
     * @return true if the operation is successful; false otherwise.
     */
    public boolean removeInhabitant(Inhabitant newInhabitant) {
        if (!inhabitants.contains(newInhabitant)) {
            return false; // Inhabitant does not exist
        }
        // Remove associated mail
        List<RegisteredMail> mailToRemove = new ArrayList<>(newInhabitant.listRegisteredMail());
        for (RegisteredMail mail : mailToRemove) {
            if (mail.getCarrier() != null) {
                // Remove mail associated with the inhabitant
                mail.setCarrier(null);
            }
        }
        inhabitants.remove(newInhabitant);
        return true;
    }

    /**
     * Adds a mailman to the geographical area.
     * @param newMailman The mailman to be added.
     * @return true if the operation is successful; false otherwise.
     */
    public boolean addMailman(Mailman newMailman) {
        if (mailmen.contains(newMailman)) {
            return false; // Mailman already exists
        }
        mailmen.add(newMailman);
        newMailman.setArea(this);
        return true;
    }

    /**
     * Removes a mailman from the geographical area.
     * @param mailmanToRemove The mailman to be removed.
     * @param newMailman The mailman taking over deliveries.
     * @return true if the operation is successful; false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (!mailmen.contains(mailmanToRemove) || mailmen.size() <= 1) {
            return false; // Mailman does not exist or is the only one
        }
        // Reassign all mail from mailmanToRemove to newMailman
        for (Inhabitant inhabitant : inhabitants) {
            for (RegisteredMail mail : inhabitant.listRegisteredMail()) {
                if (mail.getCarrier() == mailmanToRemove) {
                    mail.setCarrier(newMailman);
                }
            }
        }
        mailmen.remove(mailmanToRemove);
        return true;
    }
}

/**
 * Represents an inhabitant of a geographical area.
 */
class Inhabitant {
    private List<RegisteredMail> registeredMail = new ArrayList<>();

    /**
     * Lists all registered mail items directed to this inhabitant.
     * @return a list of registered mail items.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMail;
    }

    public void addRegisteredMail(RegisteredMail mail) {
        registeredMail.add(mail);
        mail.setAddressee(this);
    }

    public void removeRegisteredMail(RegisteredMail mail) {
        registeredMail.remove(mail);
        mail.setAddressee(null);
        mail.setCarrier(null);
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
}

/**
 * Represents a parcel as a type of registered mail.
 */
class Parcel extends RegisteredMail {
}
/*=== COMPILE LOG ===
2025-06-30 15:12:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
