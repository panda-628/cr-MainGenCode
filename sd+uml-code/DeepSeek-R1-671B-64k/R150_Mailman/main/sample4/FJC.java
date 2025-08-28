import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Mailman {
    private GeographicalArea area;
    private List<RegisteredMail> assignedMails = new ArrayList<>();

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    public List<RegisteredMail> getAssignedMails() {
        return new ArrayList<>(assignedMails);
    }

    void addAssignedMail(RegisteredMail mail) {
        assignedMails.add(mail);
    }

    void removeAssignedMail(RegisteredMail mail) {
        assignedMails.remove(mail);
    }
}

class Inhabitant {
    private GeographicalArea area;
    private List<RegisteredMail> registeredMails = new ArrayList<>();

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    public List<RegisteredMail> listRegisteredMail() {
        return new ArrayList<>(registeredMails);
    }

    void addRegisteredMail(RegisteredMail mail) {
        registeredMails.add(mail);
    }

    void removeRegisteredMail(RegisteredMail mail) {
        registeredMails.remove(mail);
    }

    /**
     * Lists all registered mail items directed to this inhabitant.
     * @return A list of registered mail items, or null if none exist.
     */
    public List<RegisteredMail> listRegisteredMailDirectedTo() {
        List<RegisteredMail> mails = listRegisteredMail();
        return mails.isEmpty() ? null : new ArrayList<>(mails);
    }
}

abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    public Mailman getCarrier() {
        return carrier;
    }

    public void setCarrier(Mailman newCarrier) {
        if (this.carrier != null) {
            this.carrier.removeAssignedMail(this);
        }
        this.carrier = newCarrier;
        if (newCarrier != null) {
            newCarrier.addAssignedMail(this);
        }
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public void setAddressee(Inhabitant newAddressee) {
        if (this.addressee != null) {
            this.addressee.removeRegisteredMail(this);
        }
        this.addressee = newAddressee;
        if (newAddressee != null) {
            newAddressee.addRegisteredMail(this);
        }
    }
}

class Letter extends RegisteredMail {}

class Parcel extends RegisteredMail {}

class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();

    public List<Mailman> getMailmen() {
        return new ArrayList<>(mailmen);
    }

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = new ArrayList<>(mailmen);
    }

    public List<Inhabitant> getInhabitants() {
        return new ArrayList<>(inhabitants);
    }

    /**
     * Adds a new inhabitant to this geographical area.
     * @param newInhabitant The inhabitant to add.
     * @return true if the inhabitant is added successfully, false otherwise.
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (newInhabitant == null || inhabitants.contains(newInhabitant) || newInhabitant.getArea() != null) {
            return false;
        }
        inhabitants.add(newInhabitant);
        newInhabitant.setArea(this);
        return true;
    }

    /**
     * Removes an inhabitant from this area and deletes their assigned mail items.
     * @param inhabitant The inhabitant to remove.
     * @return true if removal is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitant == null || !inhabitants.remove(inhabitant)) {
            return false;
        }
        inhabitant.setArea(null);
        List<RegisteredMail> mails = new ArrayList<>(inhabitant.listRegisteredMail());
        for (RegisteredMail mail : mails) {
            if (mail.getCarrier() != null) {
                mail.setAddressee(null);
                mail.setCarrier(null);
            }
        }
        return true;
    }

    /**
     * Adds a new mailman to this geographical area.
     * @param newMailman The mailman to add.
     * @return true if addition is successful, false otherwise.
     */
    public boolean addMailman(Mailman newMailman) {
        if (newMailman == null || mailmen.contains(newMailman) || newMailman.getArea() != null) {
            return false;
        }
        mailmen.add(newMailman);
        newMailman.setArea(this);
        return true;
    }

    /**
     * Removes a mailman and reassigns their mails to another mailman in the area.
     * @param mailman The mailman to remove.
     * @return true if removal is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailman) {
        if (mailman == null || !mailmen.remove(mailman)) {
            return false;
        }
        mailman.setArea(null);
        List<Mailman> availableMailmen = new ArrayList<>(mailmen);
        if (availableMailmen.isEmpty()) {
            for (RegisteredMail mail : mailman.getAssignedMails()) {
                mail.setCarrier(null);
            }
        } else {
            Mailman replacement = availableMailmen.get(0);
            for (RegisteredMail mail : mailman.getAssignedMails()) {
                mail.setCarrier(replacement);
            }
        }
        return true;
    }

    /**
     * Retrieves all registered mail deliveries in this area.
     * @return A map of inhabitants to their assigned mailmen (may not include all mails due to map constraints).
     */
    public Map<Inhabitant, Mailman> retrieveAllDeliveries() {
        Map<Inhabitant, Mailman> deliveries = new HashMap<>();
        for (Inhabitant inhabitant : inhabitants) {
            for (RegisteredMail mail : inhabitant.listRegisteredMail()) {
                deliveries.put(mail.getAddressee(), mail.getCarrier());
            }
        }
        return deliveries;
    }

    /**
     * Validates if a mailman can be assigned to deliver to an inhabitant in this area.
     * @param carrier The mailman to assign.
     * @param addressee The inhabitant recipient.
     * @return true if both are in this area, false otherwise.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee) {
        return carrier != null && addressee != null && mailmen.contains(carrier) && inhabitants.contains(addressee);
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:22:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
