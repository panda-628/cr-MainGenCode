import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a geographical area with associated inhabitants and mailmen.
 */
 class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();

    /**
     * Adds a new mailman to this area if they are not already assigned.
     * @param mailman The mailman to add.
     * @return true if the mailman is added successfully, false otherwise.
     */
public GeographicalArea() {
    }
    public boolean addMailman(Mailman mailman) {
        if (mailman.getArea() != null) {
            return false;
        }
        mailmen.add(mailman);
        mailman.setArea(this);
        return true;
    }

    /**
     * Removes a mailman from this area after reassigning their deliveries.
     * @param mailman The mailman to remove.
     * @param newMailman The mailman taking over deliveries.
     * @return true if removal is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailman, Mailman newMailman) {
        if (!mailmen.contains(mailman) || !mailmen.contains(newMailman) || mailman == newMailman) {
            return false;
        }
        if (mailmen.size() < 2) {
            return false;
        }
        mailman.reassignMails(newMailman);
        mailmen.remove(mailman);
        mailman.setArea(null);
        return true;
    }

    /**
     * Adds a new inhabitant to this area.
     * @param inhabitant The inhabitant to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (inhabitant.getArea() != null) {
            return false;
        }
        inhabitants.add(inhabitant);
        inhabitant.setArea(this);
        return true;
    }

    /**
     * Removes an inhabitant from this area and deletes their assigned mail.
     * @param inhabitant The inhabitant to remove.
     * @return true if removed successfully, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return false;
        }
        List<RegisteredMail> mailsCopy = new ArrayList<>(inhabitant.getMails());
        for (RegisteredMail mail : mailsCopy) {
            if (mail.getMailman() != null) {
                mail.delete();
            }
        }
        inhabitants.remove(inhabitant);
        inhabitant.setArea(null);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries for this area.
     * @return A list of mail deliveries; empty list if none exist.
     */
    public List<RegisteredMail> getAllDeliveries() {
        List<RegisteredMail> deliveries = new ArrayList<>();
        for (Mailman mailman : mailmen) {
            deliveries.addAll(mailman.getAssignedMails());
        }
        return deliveries;
    }

    // Getters and Setters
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
}

/**
 * Represents a mailman assigned to a geographical area.
 */
 class Mailman {
    private GeographicalArea area;
    private List<RegisteredMail> assignedMails = new ArrayList<>();

    /**
     * Reassigns all mail deliveries to another mailman.
     * @param newMailman The mailman taking over deliveries.
     */
public Mailman() {
    }
    public void reassignMails(Mailman newMailman) {
        for (RegisteredMail mail : new ArrayList<>(assignedMails)) {
            mail.setMailman(newMailman);
        }
    }

    // Helper methods to maintain bidirectional relationships
    void addAssignedMail(RegisteredMail mail) {
        assignedMails.add(mail);
    }

    void removeAssignedMail(RegisteredMail mail) {
        assignedMails.remove(mail);
    }

    // Getters and Setters
    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    public List<RegisteredMail> getAssignedMails() {
        return assignedMails;
    }

    public void setAssignedMails(List<RegisteredMail> assignedMails) {
        this.assignedMails = assignedMails;
    }
}

/**
 * Represents an inhabitant living in a geographical area.
 */
 class Inhabitant {
    private GeographicalArea area;
    private List<RegisteredMail> mails = new ArrayList<>();

    /**
     * Lists all registered mail directed to this inhabitant.
     * @return List of mail items; null if none exist.
     */
public Inhabitant() {
    }
    public List<RegisteredMail> listAllMail() {
        if (mails.isEmpty()) {
            return null;
        }
        return new ArrayList<>(mails);
    }

    // Helper methods to maintain bidirectional relationships
    void addMail(RegisteredMail mail) {
        mails.add(mail);
    }

    void removeMail(RegisteredMail mail) {
        mails.remove(mail);
    }

    // Getters and Setters
    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    public List<RegisteredMail> getMails() {
        return mails;
    }

    public void setMails(List<RegisteredMail> mails) {
        this.mails = mails;
    }
}

/**
 * Represents a registered mail item (letter or parcel).
 */
 class RegisteredMail {
    private MailType type;
    private Inhabitant addressee;
    private Mailman mailman;

public RegisteredMail() {
    }
    public RegisteredMail(MailType type, Inhabitant addressee) {
        this.type = type;
        this.addressee = addressee;
        if (addressee != null) {
            addressee.addMail(this);
        }
    }

    /**
     * Assigns a mailman to deliver this mail item.
     * @param mailman The mailman to assign.
     * @return true if assignment is successful, false otherwise.
     */
    public boolean assignMailman(Mailman mailman) {
        if (this.mailman != null) {
            return false;
        }
        if (!Objects.equals(mailman.getArea(), addressee.getArea())) {
            return false;
        }
        setMailman(mailman);
        return true;
    }

    /**
     * Deletes this mail item and removes it from associated objects.
     */
    public void delete() {
        setMailman(null);
        if (addressee != null) {
            addressee.removeMail(this);
            addressee = null;
        }
    }

    // Mailman setter with bidirectional relationship management
    public void setMailman(Mailman mailman) {
        if (this.mailman == mailman) {
            return;
        }
        Mailman oldMailman = this.mailman;
        this.mailman = mailman;
        if (oldMailman != null) {
            oldMailman.removeAssignedMail(this);
        }
        if (mailman != null) {
            mailman.addAssignedMail(this);
        }
    }

    // Getters and Setters
    public MailType getType() {
        return type;
    }

    public void setType(MailType type) {
        this.type = type;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public Mailman getMailman() {
        return mailman;
    }
}

/**
 * Enumerates mail types (LETTER or PARCEL).
 */
 enum MailType {
    LETTER, PARCEL
}
/*=== COMPILE LOG ===
2025-07-01 17:39:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
