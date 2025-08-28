import java.util.*;

class Mailman {
    private GeographicalArea assignedArea;
    private List<RegisteredMail> assignedMails = new ArrayList<>();

    public List<RegisteredMail> getAssignedMails() {
        return new ArrayList<>(assignedMails);
    }

    public GeographicalArea getAssignedArea() {
        return assignedArea;
    }

    public void setAssignedArea(GeographicalArea area) {
        this.assignedArea = area;
    }

    void addAssignedMail(RegisteredMail mail) {
        if (mail != null && !assignedMails.contains(mail)) {
            assignedMails.add(mail);
        }
    }

    void removeAssignedMail(RegisteredMail mail) {
        assignedMails.remove(mail);
    }
}

class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();

    /**
     * Assigns a mailman to deliver a registered mail item to an addressee in this area.
     * @param carrier The mailman to be assigned
     * @param addressee The inhabitant receiving the mail
     * @return true if both mailman and addressee belong to this area, false otherwise
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee) {
        if (carrier == null || addressee == null) return false;
        if (!mailmen.contains(carrier) || !inhabitants.contains(addressee)) return false;
        return carrier.getAssignedArea() == this && addressee.getArea() == this;
    }

    /**
     * Retrieves all registered mail deliveries in this geographical area.
     * @return List of all registered mail items in the area. Returns empty list if none exist.
     */
    public List<RegisteredMail> retrieveAllDeliveries() {
        List<RegisteredMail> allMails = new ArrayList<>();
        for (Inhabitant inhabitant : inhabitants) {
            List<RegisteredMail> mails = inhabitant.listRegisteredMail();
            if (mails != null) allMails.addAll(mails);
        }
        return allMails;
    }

    /**
     * Adds a new inhabitant to this area.
     * @param newInhabitant Inhabitant to be added
     * @return true if addition is successful, false otherwise
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (newInhabitant == null || inhabitants.contains(newInhabitant)) return false;
        inhabitants.add(newInhabitant);
        newInhabitant.setArea(this);
        return true;
    }

    /**
     * Removes an inhabitant and deletes their assigned mail.
     * @param inhabitant Inhabitant to be removed
     * @return true if removal is successful, false otherwise
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitant == null || !inhabitants.contains(inhabitant)) return false;
        inhabitants.remove(inhabitant);
        inhabitant.setArea(null);

        List<RegisteredMail> mails = inhabitant.listRegisteredMail();
        if (mails != null) {
            new ArrayList<>(mails).forEach(mail -> {
                if (mail.getCarrier() != null) {
                    mail.getCarrier().removeAssignedMail(mail);
                    mail.setAddressee(null);
                }
            });
        }
        return true;
    }

    /**
     * Adds a mailman to this area.
     * @param newMailman Mailman to be added
     * @return true if addition is successful, false otherwise
     */
    public boolean addMailman(Mailman newMailman) {
        if (newMailman == null || mailmen.contains(newMailman)) return false;
        mailmen.add(newMailman);
        newMailman.setAssignedArea(this);
        return true;
    }

    /**
     * Removes a mailman and reassigns their deliveries.
     * @param mailman Mailman to be removed
     * @return true if removal is successful, false otherwise
     */
    public boolean removeMailman(Mailman mailman) {
        if (mailman == null || !mailmen.contains(mailman)) return false;
        mailmen.remove(mailman);
        mailman.setAssignedArea(null);

        List<RegisteredMail> mails = new ArrayList<>(mailman.getAssignedMails());
        mails.forEach(mail -> {
            Optional<Mailman> newCarrier = mailmen.stream().findFirst();
            newCarrier.ifPresent(m -> mail.setCarrier(m));
        });
        return true;
    }

    public List<Mailman> getMailmen() {
        return new ArrayList<>(mailmen);
    }

    public List<Inhabitant> getInhabitants() {
        return new ArrayList<>(inhabitants);
    }
}

class Inhabitant {
    private GeographicalArea area;
    private List<RegisteredMail> registeredMails = new ArrayList<>();

    /**
     * Retrieves all registered mail addressed to this inhabitant.
     * @return List of registered mail items, or null if none exist
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMails.isEmpty() ? null : new ArrayList<>(registeredMails);
    }

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    void addRegisteredMail(RegisteredMail mail) {
        if (mail != null && !registeredMails.contains(mail)) {
            registeredMails.add(mail);
        }
    }

    void removeRegisteredMail(RegisteredMail mail) {
        registeredMails.remove(mail);
    }
}

abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    public Mailman getCarrier() {
        return carrier;
    }

    public void setCarrier(Mailman newCarrier) {
        if (carrier == newCarrier) return;
        Mailman oldCarrier = this.carrier;
        this.carrier = newCarrier;
        if (oldCarrier != null) oldCarrier.removeAssignedMail(this);
        if (newCarrier != null) newCarrier.addAssignedMail(this);
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public void setAddressee(Inhabitant newAddressee) {
        if (addressee == newAddressee) return;
        Inhabitant oldAddressee = this.addressee;
        this.addressee = newAddressee;
        if (oldAddressee != null) oldAddressee.removeRegisteredMail(this);
        if (newAddressee != null) newAddressee.addRegisteredMail(this);
    }
}

class Letter extends RegisteredMail {}

class Parcel extends RegisteredMail {}
/*=== COMPILE LOG ===
2025-06-27 13:20:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
