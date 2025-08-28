import java.util.ArrayList;
import java.util.List;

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

    public void setInhabitants(List<Inhabitant> inhabitants) {
        this.inhabitants = inhabitants;
    }

    /**
     * Adds a new inhabitant to this geographical area.
     * @param newInhabitant The inhabitant to add.
     * @return true if the inhabitant was added, false if already present.
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.contains(newInhabitant)) {
            return false;
        }
        inhabitants.add(newInhabitant);
        newInhabitant.setArea(this);
        return true;
    }

    /**
     * Removes an inhabitant from this area and deletes their assigned mails.
     * @param newInhabitant The inhabitant to remove.
     * @return true if the inhabitant was removed, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.remove(newInhabitant)) {
            newInhabitant.setArea(null);
            List<RegisteredMail> mails = newInhabitant.getRegisteredMails();
            for (RegisteredMail mail : new ArrayList<>(mails)) {
                if (mail.getCarrier() != null) {
                    mail.getCarrier().getDeliveries().remove(mail);
                    mails.remove(mail);
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Adds a new mailman to this geographical area.
     * @param newMailman The mailman to add.
     * @return true if the mailman was added, false if already present.
     */
    public boolean addMailman(Mailman newMailman) {
        if (mailmen.contains(newMailman)) {
            return false;
        }
        mailmen.add(newMailman);
        newMailman.setArea(this);
        return true;
    }

    /**
     * Removes a mailman from this area and reassigns their deliveries.
     * @param newMailman The mailman to remove.
     * @return true if the mailman was removed, false otherwise.
     */
    public boolean removeMailman(Mailman newMailman) {
        if (mailmen.remove(newMailman)) {
            newMailman.setArea(null);
            List<Mailman> otherMailmen = new ArrayList<>(mailmen);
            if (!otherMailmen.isEmpty()) {
                Mailman replacement = otherMailmen.get(0);
                for (RegisteredMail mail : new ArrayList<>(newMailman.getDeliveries())) {
                    mail.assignCarrier(replacement);
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries in this area.
     * @return List of registered mail items with assigned carriers.
     */
    public List<RegisteredMail> RetrieveAllDeliveries() {
        List<RegisteredMail> deliveries = new ArrayList<>();
        for (Inhabitant inhabitant : inhabitants) {
            for (RegisteredMail mail : inhabitant.getRegisteredMails()) {
                if (mail.getCarrier() != null) {
                    deliveries.add(mail);
                }
            }
        }
        return deliveries;
    }

    /**
     * Validates if a mailman can be assigned to deliver to an inhabitant.
     * @param carrier The mailman to assign.
     * @param addressee The target inhabitant.
     * @return true if valid assignment, false otherwise.
     */
    public Boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee) {
        return mailmen.contains(carrier) && carrier.getArea() != null && carrier.getArea().equals(addressee.getArea());
    }
}

 class Mailman {
    private GeographicalArea area;
    private List<RegisteredMail> deliveries = new ArrayList<>();

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    public List<RegisteredMail> getDeliveries() {
        return deliveries;
    }

    public void setDeliveries(List<RegisteredMail> deliveries) {
        this.deliveries = deliveries;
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
        return registeredMails;
    }

    public List<RegisteredMail> getRegisteredMails() {
        return registeredMails;
    }

    public void setRegisteredMails(List<RegisteredMail> registeredMails) {
        this.registeredMails = registeredMails;
    }

    /**
     * Lists all registered mail directed to this inhabitant.
     * @return List of mails or null if none exist.
     */
    public List<RegisteredMail> listRegisteredMailDirected() {
        return registeredMails.isEmpty() ? null : new ArrayList<>(registeredMails);
    }
}

abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    public Mailman getCarrier() {
        return carrier;
    }

    public void setCarrier(Mailman carrier) {
        if (this.carrier != null) {
            this.carrier.getDeliveries().remove(this);
        }
        this.carrier = carrier;
        if (carrier != null) {
            carrier.getDeliveries().add(this);
        }
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public void setAddressee(Inhabitant addressee) {
        if (this.addressee != null) {
            this.addressee.getRegisteredMails().remove(this);
        }
        this.addressee = addressee;
        if (addressee != null) {
            addressee.getRegisteredMails().add(this);
        }
    }

    /**
     * Assigns a mailman to deliver this mail after validation.
     * @param mailman The mailman to assign.
     * @return true if assignment is valid, false otherwise.
     */
    public boolean assignCarrier(Mailman mailman) {
        if (mailman != null && addressee != null && mailman.getArea() != null && mailman.getArea().equals(addressee.getArea())) {
            setCarrier(mailman);
            return true;
        }
        return false;
    }
}

class Letter extends RegisteredMail {}

class Parcel extends RegisteredMail {}
/*=== COMPILE LOG ===
2025-06-27 13:21:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
