import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Represents a geographical area where mail is delivered.
 */
class GeographicalArea {
    private String areaId;
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private List<Mailman> mailmen = new ArrayList<>();

public GeographicalArea() {
    }
    public GeographicalArea(String areaId) {
        this.areaId = areaId;
    }

    public String getAreaId() {
        return areaId;
    }

    public void setAreaId(String areaId) {
        this.areaId = areaId;
    }

    public List<Inhabitant> getInhabitants() {
        return Collections.unmodifiableList(inhabitants);
    }

    public List<Mailman> getMailmen() {
        return Collections.unmodifiableList(mailmen);
    }

    /**
     * Add a new inhabitant to this geographical area.
     * @param inhabitant The inhabitant to add
     * @return true if added successfully, false if already in the area
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (inhabitants.contains(inhabitant)) {
            return false;
        }
        inhabitants.add(inhabitant);
        inhabitant.setArea(this);
        return true;
    }

    /**
     * Remove an inhabitant from this area and delete their assigned mail.
     * @param inhabitant The inhabitant to remove
     * @return true if removed successfully, false if not in area
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return false;
        }
        // Create copy to avoid concurrent modification
        List<RegisteredMail> mailItems = new ArrayList<>(inhabitant.getMailItems());
        for (RegisteredMail mail : mailItems) {
            if (mail.getMailman() != null) {
                mail.getMailman().internalRemoveMailItem(mail);
                inhabitant.internalRemoveMailItem(mail);
            }
        }
        inhabitants.remove(inhabitant);
        inhabitant.setArea(null);
        return true;
    }

    /**
     * Add a mailman to this area if not already assigned.
     * @param mailman The mailman to add
     * @return true if added successfully, false if already in area
     */
    public boolean addMailman(Mailman mailman) {
        if (mailmen.contains(mailman)) {
            return false;
        }
        if (mailman.getArea() != null) {
            mailman.getArea().removeMailman(mailman, null); // Remove from old area
        }
        mailmen.add(mailman);
        mailman.setArea(this);
        return true;
    }

    /**
     * Remove a mailman after reassigning deliveries to another mailman.
     * @param mailman The mailman to remove
     * @param newMailman The mailman taking over deliveries
     * @return true if removal successful, false if conditions fail
     */
    public boolean removeMailman(Mailman mailman, Mailman newMailman) {
        if (mailmen.size() <= 1 || !mailmen.contains(mailman) || 
            !mailmen.contains(newMailman) || mailman.equals(newMailman)) {
            return false;
        }
        // Reassign all mail from old mailman to new mailman
        List<RegisteredMail> mailItems = new ArrayList<>(mailman.getAssignedMailItems());
        for (RegisteredMail mail : mailItems) {
            mail.setMailman(newMailman);
        }
        mailmen.remove(mailman);
        mailman.setArea(null);
        return true;
    }

    /**
     * Retrieve all mail deliveries in this area.
     * @return List of all registered mail in the area
     */
    public List<RegisteredMail> getDeliveries() {
        List<RegisteredMail> allMail = new ArrayList<>();
        for (Inhabitant inhabitant : inhabitants) {
            allMail.addAll(inhabitant.getMailItems());
        }
        return allMail;
    }

    /**
     * Assign a mailman to deliver a mail item in this area.
     * @param mail The mail item to assign
     * @param mailman The mailman to assign
     * @return true if assignment successful, false if conditions fail
     */
    public boolean assignMailmanToMail(RegisteredMail mail, Mailman mailman) {
        if (mail.getMailman() != null) return false;
        if (mail.getAddressee() == null) return false;
        if (!mail.getAddressee().getArea().equals(this)) return false;
        if (!mailman.getArea().equals(this)) return false;
        
        mail.setMailman(mailman);
        return true;
    }
}

/**
 * Represents a mail delivery person assigned to a geographical area.
 */
class Mailman {
    private String mailmanId;
    private GeographicalArea area;
    private List<RegisteredMail> assignedMailItems = new ArrayList<>();

public Mailman() {
    }
    public Mailman(String mailmanId) {
        this.mailmanId = mailmanId;
    }

    public String getMailmanId() {
        return mailmanId;
    }

    public void setMailmanId(String mailmanId) {
        this.mailmanId = mailmanId;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    public List<RegisteredMail> getAssignedMailItems() {
        return Collections.unmodifiableList(assignedMailItems);
    }

    // Package-private for bidirectional management
    void internalAddMailItem(RegisteredMail mail) {
        assignedMailItems.add(mail);
    }

    // Package-private for bidirectional management
    void internalRemoveMailItem(RegisteredMail mail) {
        assignedMailItems.remove(mail);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Mailman mailman = (Mailman) o;
        return Objects.equals(mailmanId, mailman.mailmanId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(mailmanId);
    }
}

/**
 * Represents an inhabitant living in a geographical area.
 */
class Inhabitant {
    private String inhabitantId;
    private GeographicalArea area;
    private List<RegisteredMail> mailItems = new ArrayList<>();

public Inhabitant() {
    }
    public Inhabitant(String inhabitantId) {
        this.inhabitantId = inhabitantId;
    }

    public String getInhabitantId() {
        return inhabitantId;
    }

    public void setInhabitantId(String inhabitantId) {
        this.inhabitantId = inhabitantId;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    public List<RegisteredMail> getMailItems() {
        return Collections.unmodifiableList(mailItems);
    }

    /**
     * List all mail items addressed to this inhabitant.
     * @return List of mail items or null if none exist
     */
    public List<RegisteredMail> listMailItems() {
        if (mailItems.isEmpty()) {
            return null;
        }
        return new ArrayList<>(mailItems);
    }

    // Package-private for bidirectional management
    void internalAddMailItem(RegisteredMail mail) {
        mailItems.add(mail);
    }

    // Package-private for bidirectional management
    void internalRemoveMailItem(RegisteredMail mail) {
        mailItems.remove(mail);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Inhabitant that = (Inhabitant) o;
        return Objects.equals(inhabitantId, that.inhabitantId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(inhabitantId);
    }
}

/**
 * Enum representing types of registered mail.
 */
enum MailType {
    LETTER, PARCEL
}

/**
 * Represents a registered mail item (letter or parcel).
 */
class RegisteredMail {
    private String mailId;
    private MailType type;
    private Inhabitant addressee;
    private Mailman mailman;

public RegisteredMail() {
    }
    public RegisteredMail(String mailId, MailType type) {
        this.mailId = mailId;
        this.type = type;
    }

    public String getMailId() {
        return mailId;
    }

    public void setMailId(String mailId) {
        this.mailId = mailId;
    }

    public MailType getType() {
        return type;
    }

    public void setType(MailType type) {
        this.type = type;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    /**
     * Set the addressee and maintain bidirectional relationship.
     * @param addressee The inhabitant receiving this mail
     */
    public void setAddressee(Inhabitant addressee) {
        if (this.addressee == addressee) return;
        
        Inhabitant oldAddressee = this.addressee;
        this.addressee = addressee;
        
        if (oldAddressee != null) {
            oldAddressee.internalRemoveMailItem(this);
        }
        if (addressee != null) {
            addressee.internalAddMailItem(this);
        }
    }

    public Mailman getMailman() {
        return mailman;
    }

    /**
     * Set the mailman and maintain bidirectional relationship.
     * @param mailman The mailman delivering this mail
     */
    public void setMailman(Mailman mailman) {
        if (this.mailman == mailman) return;
        
        Mailman oldMailman = this.mailman;
        this.mailman = mailman;
        
        if (oldMailman != null) {
            oldMailman.internalRemoveMailItem(this);
        }
        if (mailman != null) {
            mailman.internalAddMailItem(this);
        }
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:39:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
