import java.util.ArrayList;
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
        return new ArrayList<>(inhabitants);
    }

    public List<Mailman> getMailmen() {
        return new ArrayList<>(mailmen);
    }

    /**
     * Adds an inhabitant to this geographical area and updates the inhabitant's area reference.
     * @param inhabitant The inhabitant to add
     */
    public void addInhabitant(Inhabitant inhabitant) {
        if (inhabitant == null || inhabitants.contains(inhabitant)) {
            return;
        }
        inhabitants.add(inhabitant);
        inhabitant.setGeographicalArea(this);
    }

    /**
     * Removes an inhabitant from this geographical area and clears the inhabitant's area reference.
     * @param inhabitant The inhabitant to remove
     */
    public void removeInhabitant(Inhabitant inhabitant) {
        if (inhabitant != null && inhabitants.remove(inhabitant)) {
            inhabitant.setGeographicalArea(null);
        }
    }

    /**
     * Adds a mailman to this geographical area and updates the mailman's area reference.
     * @param mailman The mailman to add
     */
    public void addMailman(Mailman mailman) {
        if (mailman == null || mailmen.contains(mailman)) {
            return;
        }
        mailmen.add(mailman);
        mailman.setGeographicalArea(this);
    }

    /**
     * Removes a mailman from this geographical area and clears the mailman's area reference.
     * @param mailman The mailman to remove
     */
    public void removeMailman(Mailman mailman) {
        if (mailman != null && mailmen.remove(mailman)) {
            mailman.setGeographicalArea(null);
        }
    }
}

/**
 * Represents an inhabitant living in a geographical area.
 */
 class Inhabitant {
    private String id;
    private String name;
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> mails = new ArrayList<>();

public Inhabitant() {
    }
    public Inhabitant(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    /**
     * Sets the geographical area for this inhabitant and updates bidirectional references.
     * @param geographicalArea The new geographical area
     */
    public void setGeographicalArea(GeographicalArea geographicalArea) {
        if (this.geographicalArea == geographicalArea) {
            return;
        }
        if (this.geographicalArea != null) {
            this.geographicalArea.removeInhabitant(this);
        }
        this.geographicalArea = geographicalArea;
        if (geographicalArea != null && !geographicalArea.getInhabitants().contains(this)) {
            geographicalArea.addInhabitant(this);
        }
    }

    public List<RegisteredMail> getMails() {
        return new ArrayList<>(mails);
    }

    /**
     * Adds a mail to this inhabitant's list and sets the mail's addressee.
     * @param mail The mail to add
     */
    public void addMail(RegisteredMail mail) {
        if (mail != null && !mails.contains(mail)) {
            mails.add(mail);
            if (mail.getAddressee() != this) {
                mail.setAddressee(this);
            }
        }
    }

    /**
     * Removes a mail from this inhabitant's list and clears the mail's addressee.
     * @param mail The mail to remove
     */
    public void removeMail(RegisteredMail mail) {
        if (mail != null && mails.remove(mail)) {
            if (mail.getAddressee() == this) {
                mail.setAddressee(null);
            }
        }
    }
}

/**
 * Represents a mailman delivering mail in a geographical area.
 */
 class Mailman {
    private String id;
    private String name;
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> assignedMails = new ArrayList<>();

public Mailman() {
    }
    public Mailman(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    /**
     * Sets the geographical area for this mailman and updates bidirectional references.
     * @param geographicalArea The new geographical area
     */
    public void setGeographicalArea(GeographicalArea geographicalArea) {
        if (this.geographicalArea == geographicalArea) {
            return;
        }
        if (this.geographicalArea != null) {
            this.geographicalArea.removeMailman(this);
        }
        this.geographicalArea = geographicalArea;
        if (geographicalArea != null && !geographicalArea.getMailmen().contains(this)) {
            geographicalArea.addMailman(this);
        }
    }

    public List<RegisteredMail> getAssignedMails() {
        return new ArrayList<>(assignedMails);
    }

    /**
     * Adds a mail to this mailman's assigned list without updating the mail's mailman reference.
     * @param mail The mail to add
     */
    public void addMail(RegisteredMail mail) {
        if (mail != null && !assignedMails.contains(mail)) {
            assignedMails.add(mail);
        }
    }

    /**
     * Removes a mail from this mailman's assigned list without updating the mail's mailman reference.
     * @param mail The mail to remove
     */
    public void removeMail(RegisteredMail mail) {
        assignedMails.remove(mail);
    }
}

/**
 * Enum representing the type of registered mail.
 */
 enum MailType {
    LETTER, PARCEL
}

/**
 * Represents a registered mail item (letter or parcel) addressed to an inhabitant.
 */
 class RegisteredMail {
    private String id;
    private MailType mailType;
    private Inhabitant addressee;
    private Mailman mailman;

public RegisteredMail() {
    }
    public RegisteredMail(String id, MailType mailType) {
        this.id = id;
        this.mailType = mailType;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public MailType getMailType() {
        return mailType;
    }

    public void setMailType(MailType mailType) {
        this.mailType = mailType;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    /**
     * Sets the addressee for this mail and updates bidirectional references.
     * @param addressee The new addressee
     */
    public void setAddressee(Inhabitant addressee) {
        if (this.addressee == addressee) {
            return;
        }
        Inhabitant previousAddressee = this.addressee;
        this.addressee = addressee;
        if (previousAddressee != null) {
            previousAddressee.removeMail(this);
        }
        if (addressee != null) {
            addressee.addMail(this);
        }
    }

    public Mailman getMailman() {
        return mailman;
    }

    /**
     * Sets the mailman for this mail and updates bidirectional references.
     * @param mailman The new mailman
     */
    public void setMailman(Mailman mailman) {
        if (this.mailman == mailman) {
            return;
        }
        Mailman previousMailman = this.mailman;
        this.mailman = mailman;
        if (previousMailman != null) {
            previousMailman.removeMail(this);
        }
        if (mailman != null) {
            mailman.addMail(this);
        }
    }
}

/**
 * Manages the mail delivery system operations.
 */
 class MailSystem {
    private List<GeographicalArea> areas = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private List<Mailman> mailmen = new ArrayList<>();
    private List<RegisteredMail> registeredMails = new ArrayList<>();

public MailSystem() {
    }
    public List<GeographicalArea> getAreas() {
        return new ArrayList<>(areas);
    }

    public List<Inhabitant> getInhabitants() {
        return new ArrayList<>(inhabitants);
    }

    public List<Mailman> getMailmen() {
        return new ArrayList<>(mailmen);
    }

    public List<RegisteredMail> getRegisteredMails() {
        return new ArrayList<>(registeredMails);
    }

    public void addArea(GeographicalArea area) {
        if (area != null && !areas.contains(area)) {
            areas.add(area);
        }
    }

    public void addInhabitant(Inhabitant inhabitant) {
        if (inhabitant != null && !inhabitants.contains(inhabitant)) {
            inhabitants.add(inhabitant);
        }
    }

    public void addMailman(Mailman mailman) {
        if (mailman != null && !mailmen.contains(mailman)) {
            mailmen.add(mailman);
        }
    }

    public void addRegisteredMail(RegisteredMail mail) {
        if (mail != null && !registeredMails.contains(mail)) {
            registeredMails.add(mail);
        }
    }

    /**
     * Assigns a specific mailman to deliver a registered mail item.
     * 
     * @param mail The registered mail item to assign
     * @param mailman The mailman to assign to the mail
     * @return true if assignment is successful, false otherwise
     * @throws IllegalArgumentException if mail or mailman is null
     * 
     * Conditions:
     * 1. Mail must not be already assigned to a mailman
     * 2. Mailman and addressee must belong to the same geographical area
     */
    public boolean assignMailmanToMail(RegisteredMail mail, Mailman mailman) {
        if (mail == null || mailman == null) {
            throw new IllegalArgumentException("Mail and mailman must not be null");
        }
        if (mail.getMailman() != null) {
            return false; // Mail already assigned
        }
        Inhabitant addressee = mail.getAddressee();
        if (addressee == null || addressee.getGeographicalArea() == null || 
            mailman.getGeographicalArea() == null || 
            !addressee.getGeographicalArea().equals(mailman.getGeographicalArea())) {
            return false; // Area mismatch
        }
        mail.setMailman(mailman);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries for a given geographical area.
     * 
     * @param area The geographical area to query
     * @return List of registered mails in the area (empty if none)
     * @throws IllegalArgumentException if area is null
     */
    public List<RegisteredMail> retrieveDeliveriesForArea(GeographicalArea area) {
        if (area == null) {
            throw new IllegalArgumentException("Area must not be null");
        }
        List<RegisteredMail> areaMails = new ArrayList<>();
        for (RegisteredMail mail : registeredMails) {
            if (mail.getAddressee() != null && 
                Objects.equals(mail.getAddressee().getGeographicalArea(), area)) {
                areaMails.add(mail);
            }
        }
        return areaMails;
    }

    /**
     * Adds a new inhabitant to a geographical area.
     * 
     * @param inhabitant The inhabitant to add
     * @param area The geographical area to add the inhabitant to
     * @return true if operation is successful, false otherwise
     * @throws IllegalArgumentException if inhabitant or area is null
     */
    public boolean addInhabitantToArea(Inhabitant inhabitant, GeographicalArea area) {
        if (inhabitant == null || area == null) {
            throw new IllegalArgumentException("Inhabitant and area must not be null");
        }
        addInhabitant(inhabitant);
        area.addInhabitant(inhabitant);
        return true;
    }

    /**
     * Removes an inhabitant from the system and their geographical area.
     * Deletes any assigned mail addressed to this inhabitant.
     * 
     * @param inhabitant The inhabitant to remove
     * @return true if operation is successful, false otherwise
     * @throws IllegalArgumentException if inhabitant is null
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitant == null) {
            throw new IllegalArgumentException("Inhabitant must not be null");
        }
        if (!inhabitants.contains(inhabitant)) {
            return false;
        }
        // Remove from area first
        GeographicalArea area = inhabitant.getGeographicalArea();
        if (area != null) {
            area.removeInhabitant(inhabitant);
        }
        
        // Delete assigned mails for this inhabitant
        List<RegisteredMail> mailsToRemove = new ArrayList<>();
        for (RegisteredMail mail : registeredMails) {
            if (mail.getAddressee() != null && mail.getAddressee().equals(inhabitant) && 
                mail.getMailman() != null) {
                mailsToRemove.add(mail);
            }
        }
        for (RegisteredMail mail : mailsToRemove) {
            mail.setMailman(null); // Remove from mailman's assigned list
            mail.setAddressee(null); // Remove from inhabitant's mail list
            registeredMails.remove(mail);
        }
        
        // Finally remove from system
        inhabitants.remove(inhabitant);
        return true;
    }

    /**
     * Adds a mailman to a geographical area if not already assigned.
     * 
     * @param mailman The mailman to add
     * @param area The geographical area to assign the mailman to
     * @return true if operation is successful, false if mailman already in area
     * @throws IllegalArgumentException if mailman or area is null
     */
    public boolean addMailmanToArea(Mailman mailman, GeographicalArea area) {
        if (mailman == null || area == null) {
            throw new IllegalArgumentException("Mailman and area must not be null");
        }
        if (area.getMailmen().contains(mailman)) {
            return false; // Already assigned to this area
        }
        addMailman(mailman);
        area.addMailman(mailman);
        return true;
    }

    /**
     * Removes a mailman from the system after reassigning deliveries.
     * 
     * @param mailmanToRemove The mailman to remove
     * @param newMailman The mailman to take over deliveries
     * @return true if operation is successful, false otherwise
     * @throws IllegalArgumentException if mailmanToRemove or newMailman is null
     * 
     * Conditions:
     * 1. At least one mailman must remain in the area
     * 2. newMailman must be different and in the same area
     * 3. All mail must be successfully reassigned
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmanToRemove == null || newMailman == null) {
            throw new IllegalArgumentException("Mailmen must not be null");
        }
        GeographicalArea area = mailmanToRemove.getGeographicalArea();
        if (area == null || !area.equals(newMailman.getGeographicalArea())) {
            return false; // Mailmen in different areas or mailmanToRemove not assigned
        }
        if (mailmanToRemove == newMailman) {
            return false; // Cannot reassign to the same mailman
        }
        if (area.getMailmen().size() <= 1) {
            return false; // Must keep at least one mailman
        }
        // Reassign all mails
        List<RegisteredMail> mailsToReassign = new ArrayList<>(mailmanToRemove.getAssignedMails());
        for (RegisteredMail mail : mailsToReassign) {
            mail.setMailman(newMailman);
        }
        // Remove from area and system
        area.removeMailman(mailmanToRemove);
        mailmen.remove(mailmanToRemove);
        return true;
    }

    /**
     * Lists all registered mail items directed to a specified inhabitant.
     * 
     * @param inhabitant The inhabitant to query
     * @return List of mails addressed to the inhabitant, or null if none
     * @throws IllegalArgumentException if inhabitant is null
     */
    public List<RegisteredMail> listMailsForInhabitant(Inhabitant inhabitant) {
        if (inhabitant == null) {
            throw new IllegalArgumentException("Inhabitant must not be null");
        }
        List<RegisteredMail> result = new ArrayList<>();
        for (RegisteredMail mail : registeredMails) {
            if (mail.getAddressee() != null && mail.getAddressee().equals(inhabitant)) {
                result.add(mail);
            }
        }
        return result.isEmpty() ? null : result;
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:40:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
