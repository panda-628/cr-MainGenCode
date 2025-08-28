import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Mailman {
    private GeographicalArea geographicalArea;

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }
}

class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();

    /**
     * Assign a mailman to deliver registered mail to an addressee if they belong to the same area.
     * @param carrier Mailman to be assigned
     * @param addressee Target inhabitant for delivery
     * @return true if both belong to this area and assignment is valid, false otherwise
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee) {
        if (carrier == null || addressee == null) return false;
        return mailmen.contains(carrier) && inhabitants.contains(addressee);
    }

    /**
     * Retrieve all mail deliveries in this area with responsible mailmen and addressees.
     * @return Map of inhabitants to their assigned mailmen for deliveries
     */
    public Map<Inhabitant, Mailman> retrieveAllDeliveries() {
        Map<Inhabitant, Mailman> deliveries = new HashMap<>();
        inhabitants.forEach(inhabitant -> 
            inhabitant.listRegisteredMail().stream()
                .filter(mail -> mail.getCarrier() != null)
                .forEach(mail -> deliveries.put(inhabitant, mail.getCarrier()))
        );
        return deliveries;
    }

    /**
     * Add an inhabitant to this area.
     * @param newInhabitant Inhabitant to add
     * @return true if added successfully, false if null or already exists
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (newInhabitant == null || inhabitants.contains(newInhabitant)) return false;
        inhabitants.add(newInhabitant);
        newInhabitant.setGeographicalArea(this);
        return true;
    }

    /**
     * Remove an inhabitant and delete their assigned mail items.
     * @param inhabitant Inhabitant to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.remove(inhabitant)) return false;
        inhabitant.setGeographicalArea(null);
        new ArrayList<>(inhabitant.listRegisteredMail()).stream()
            .filter(mail -> mail.getCarrier() != null)
            .forEach(mail -> mail.setAddressee(null));
        return true;
    }

    /**
     * Add a mailman to this area.
     * @param newMailman Mailman to add
     * @return true if added successfully, false if null or already exists
     */
    public boolean addMailman(Mailman newMailman) {
        if (newMailman == null || mailmen.contains(newMailman)) return false;
        mailmen.add(newMailman);
        newMailman.setGeographicalArea(this);
        return true;
    }

    /**
     * Remove a mailman and reassign their deliveries to another mailman in the area.
     * @param mailman Mailman to remove
     * @return true if removed and reassigned successfully, false otherwise
     */
    public boolean removeMailman(Mailman mailman) {
        if (!mailmen.remove(mailman)) return false;
        List<Mailman> availableMailmen = new ArrayList<>(mailmen);
        if (availableMailmen.isEmpty()) {
            mailmen.add(mailman);
            return false;
        }
        inhabitants.forEach(inhabitant -> 
            inhabitant.listRegisteredMail().stream()
                .filter(mail -> mail.getCarrier() == mailman)
                .forEach(mail -> mail.setCarrier(availableMailmen.get(0)))
        );
        mailman.setGeographicalArea(null);
        return true;
    }

    /**
     * Get all mail items addressed to a specific inhabitant.
     * @param inhabitant Target addressee
     * @return List of mail items or null if none exist
     */
    public List<RegisteredMail> listMailForInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) return null;
        List<RegisteredMail> mailList = inhabitant.listRegisteredMail();
        return mailList.isEmpty() ? null : new ArrayList<>(mailList);
    }

    // Standard accessors
    public List<Mailman> getMailmen() { return new ArrayList<>(mailmen); }
    public List<Inhabitant> getInhabitants() { return new ArrayList<>(inhabitants); }
}

class Inhabitant {
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> registeredMails = new ArrayList<>();

    public List<RegisteredMail> listRegisteredMail() {
        return new ArrayList<>(registeredMails);
    }

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    void addRegisteredMail(RegisteredMail mail) {
        registeredMails.add(mail);
    }

    void removeRegisteredMail(RegisteredMail mail) {
        registeredMails.remove(mail);
    }
}

abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    public Mailman getCarrier() { return carrier; }

    /**
     * Set carrier with validation for geographical consistency.
     * @param carrier Mailman to assign
     * @throws IllegalArgumentException if carrier and addressee are in different areas
     */
    public void setCarrier(Mailman carrier) {
        if (addressee != null && carrier != null && 
            !carrier.getGeographicalArea().equals(addressee.getGeographicalArea())) {
            throw new IllegalArgumentException("Carrier not in addressee's area");
        }
        this.carrier = carrier;
    }

    public Inhabitant getAddressee() { return addressee; }

    /**
     * Update addressee and maintain bidirectional relationship.
     * @param addressee New recipient inhabitant
     */
    public void setAddressee(Inhabitant addressee) {
        if (this.addressee != null) this.addressee.removeRegisteredMail(this);
        this.addressee = addressee;
        if (addressee != null) addressee.addRegisteredMail(this);
    }
}

class Letter extends RegisteredMail {}
class Parcel extends RegisteredMail {}
/*=== COMPILE LOG ===
2025-06-27 13:20:26
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
