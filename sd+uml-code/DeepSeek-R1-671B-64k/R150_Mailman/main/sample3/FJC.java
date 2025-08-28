import java.util.*;

class Mailman {
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> registeredMails = new ArrayList<>();

    public void setGeographicalArea(GeographicalArea area) {
        this.geographicalArea = area;
    }

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public List<RegisteredMail> getRegisteredMails() {
        return new ArrayList<>(registeredMails);
    }

    public void addRegisteredMail(RegisteredMail mail) {
        if (!registeredMails.contains(mail)) {
            registeredMails.add(mail);
        }
    }

    public void removeRegisteredMail(RegisteredMail mail) {
        registeredMails.remove(mail);
    }
}

class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();

    public List<Mailman> getMailmen() {
        return new ArrayList<>(mailmen);
    }

    public List<Inhabitant> getInhabitants() {
        return new ArrayList<>(inhabitants);
    }

    /**
     * Adds a new inhabitant to this geographical area.
     * @param newInhabitant The inhabitant to add
     * @return true if the inhabitant was added successfully, false otherwise
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.contains(newInhabitant)) return false;
        inhabitants.add(newInhabitant);
        newInhabitant.setGeographicalArea(this);
        return true;
    }

    /**
     * Removes an inhabitant from this area and deletes their assigned mail.
     * @param inhabitant The inhabitant to remove
     * @return true if removal was successful, false otherwise
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.remove(inhabitant)) return false;
        inhabitant.setGeographicalArea(null);

        List<RegisteredMail> mailsToDelete = new ArrayList<>(inhabitant.listRegisteredMail());
        for (RegisteredMail mail : mailsToDelete) {
            if (mail.getCarrier() != null) {
                mail.getCarrier().removeRegisteredMail(mail);
                mail.setCarrier(null);
            }
            mail.setAddressee(null);
        }
        return true;
    }

    /**
     * Adds a new mailman to this geographical area.
     * @param newMailman The mailman to add
     * @return true if added successfully, false otherwise
     */
    public boolean addMailman(Mailman newMailman) {
        if (mailmen.contains(newMailman)) return false;
        mailmen.add(newMailman);
        newMailman.setGeographicalArea(this);
        return true;
    }

    /**
     * Removes a mailman and reassigns their mail to other mailmen in the area.
     * @param mailman The mailman to remove
     * @return true if removal was successful, false otherwise
     */
    public boolean removeMailman(Mailman mailman) {
        if (!mailmen.remove(mailman)) return false;
        mailman.setGeographicalArea(null);

        List<RegisteredMail> mailsToReassign = new ArrayList<>(mailman.getRegisteredMails());
        for (RegisteredMail mail : mailsToReassign) {
            mailman.removeRegisteredMail(mail);
            for (Mailman other : mailmen) {
                if (other != mailman) {
                    other.addRegisteredMail(mail);
                    mail.setCarrier(other);
                    break;
                }
            }
        }
        return true;
    }

    /**
     * Retrieves all registered mail deliveries in this area.
     * @return A map of inhabitants to their assigned mailmen
     */
    public Map<Inhabitant, Mailman> retrieveAllDeliveries() {
        Map<Inhabitant, Mailman> deliveries = new HashMap<>();
        for (Inhabitant inhabitant : inhabitants) {
            for (RegisteredMail mail : inhabitant.listRegisteredMail()) {
                Mailman carrier = mail.getCarrier();
                if (carrier != null && mailmen.contains(carrier)) {
                    deliveries.put(inhabitant, carrier);
                }
            }
        }
        return deliveries;
    }

    /**
     * Assigns a mailman to deliver mail to an addressee in this area.
     * @param carrier The mailman to assign
     * @param addressee The target inhabitant
     * @return true if assignment is valid, false otherwise
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee) {
        return mailmen.contains(carrier) && inhabitants.contains(addressee);
    }
}

class Inhabitant {
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> registeredMails = new ArrayList<>();

    public void setGeographicalArea(GeographicalArea area) {
        this.geographicalArea = area;
    }

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public List<RegisteredMail> listRegisteredMail() {
        return new ArrayList<>(registeredMails);
    }

    public void addRegisteredMail(RegisteredMail mail) {
        if (!registeredMails.contains(mail)) {
            registeredMails.add(mail);
        }
    }

    public void removeRegisteredMail(RegisteredMail mail) {
        registeredMails.remove(mail);
    }

    /**
     * Lists all registered mail directed to this inhabitant.
     * @return List of mail items or null if none exist
     */
    public List<RegisteredMail> listMailDirectedToMe() {
        if (registeredMails.isEmpty()) return null;
        return new ArrayList<>(registeredMails);
    }
}

abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    public Mailman getCarrier() {
        return carrier;
    }

    /**
     * Assigns a mailman to deliver this mail.
     * @param carrier The mailman to assign
     */
    public void setCarrier(Mailman carrier) {
        if (this.carrier != null) {
            this.carrier.removeRegisteredMail(this);
        }
        this.carrier = carrier;
        if (carrier != null) {
            carrier.addRegisteredMail(this);
        }
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    /**
     * Sets the addressee of this mail and updates bidirectional references.
     * @param addressee The inhabitant receiving the mail
     */
    public void setAddressee(Inhabitant addressee) {
        if (this.addressee != null) {
            this.addressee.removeRegisteredMail(this);
        }
        this.addressee = addressee;
        if (addressee != null) {
            addressee.addRegisteredMail(this);
        }
    }
}

class Letter extends RegisteredMail {}

class Parcel extends RegisteredMail {}
/*=== COMPILE LOG ===
2025-06-27 13:20:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
