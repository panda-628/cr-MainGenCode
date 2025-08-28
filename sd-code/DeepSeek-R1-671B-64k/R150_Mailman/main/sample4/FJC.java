import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Represents a geographical area for mail delivery operations.
 */
 class GeographicalArea {
    private String id;
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private List<Mailman> mailmen = new ArrayList<>();
    private List<RegisteredMail> mailList = new ArrayList<>();

public GeographicalArea() {
    }
    public GeographicalArea(String id) {
        this.id = id;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public List<RegisteredMail> getMailList() {
        return mailList;
    }

    /**
     * Adds a new inhabitant to this geographical area.
     * 
     * @param inhabitant The inhabitant to add
     * @return true if added successfully, false if already exists
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (inhabitant == null || inhabitants.contains(inhabitant)) {
            return false;
        }
        inhabitants.add(inhabitant);
        inhabitant.setArea(this);
        return true;
    }

    /**
     * Removes an inhabitant from this geographical area.
     * Deletes any registered mail addressed to this inhabitant that has been assigned to a mailman.
     * 
     * @param inhabitant The inhabitant to remove
     * @return true if removed successfully, false if not found
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return false;
        }
        inhabitants.remove(inhabitant);
        inhabitant.setArea(null);
        
        // Remove assigned mail for this inhabitant
        Iterator<RegisteredMail> iterator = mailList.iterator();
        while (iterator.hasNext()) {
            RegisteredMail mail = iterator.next();
            if (mail.getAddressee().equals(inhabitant) && mail.getMailman() != null) {
                iterator.remove();
            }
        }
        return true;
    }

    /**
     * Adds a mailman to this geographical area.
     * 
     * @param mailman The mailman to add
     * @return true if added successfully, false if already exists
     */
    public boolean addMailman(Mailman mailman) {
        if (mailman == null || mailmen.contains(mailman)) {
            return false;
        }
        mailmen.add(mailman);
        mailman.setArea(this);
        return true;
    }

    /**
     * Removes a mailman from this geographical area after reassigning deliveries.
     * 
     * @param mailman The mailman to remove
     * @param newMailman The mailman taking over deliveries
     * @return true if successful, false if constraints fail
     */
    public boolean removeMailman(Mailman mailman, Mailman newMailman) {
        if (mailmen.size() < 2 || 
            !mailmen.contains(mailman) || 
            newMailman == null || 
            !mailmen.contains(newMailman) || 
            newMailman.equals(mailman)) {
            return false;
        }

        // Reassign mail deliveries
        for (RegisteredMail mail : mailList) {
            if (mail.getMailman() != null && mail.getMailman().equals(mailman)) {
                mail.setMailman(newMailman);
            }
        }

        mailmen.remove(mailman);
        mailman.setArea(null);
        return true;
    }

    /**
     * Adds mail to this area if addressed to a local inhabitant.
     * 
     * @param mail The mail to add
     */
    void addMail(RegisteredMail mail) {
        if (mail != null && 
            mail.getAddressee() != null && 
            mail.getAddressee().getArea() == this && 
            !mailList.contains(mail)) {
            mailList.add(mail);
        }
    }

    /**
     * Retrieves all registered mail deliveries in this area.
     * 
     * @return List of mail deliveries with assigned mailman (empty if none)
     */
    public List<RegisteredMail> getDeliveries() {
        List<RegisteredMail> deliveries = new ArrayList<>();
        for (RegisteredMail mail : mailList) {
            if (mail.getMailman() != null) {
                deliveries.add(mail);
            }
        }
        return deliveries;
    }
}

/**
 * Represents a resident in a geographical area.
 */
 class Inhabitant {
    private String id;
    private GeographicalArea area;

public Inhabitant() {
    }
    public Inhabitant(String id) {
        this.id = id;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    /**
     * Lists all mail items addressed to this inhabitant.
     * 
     * @return List of mail items or null if none exist
     */
    public List<RegisteredMail> getMail() {
        if (area == null) return null;
        
        List<RegisteredMail> result = new ArrayList<>();
        for (RegisteredMail mail : area.getMailList()) {
            if (mail.getAddressee().equals(this)) {
                result.add(mail);
            }
        }
        return result.isEmpty() ? null : result;
    }
}

/**
 * Represents a mail carrier assigned to a geographical area.
 */
 class Mailman {
    private String id;
    private GeographicalArea area;

public Mailman() {
    }
    public Mailman(String id) {
        this.id = id;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }
}

/**
 * Represents a registered mail item (letter or parcel).
 */
 class RegisteredMail {
    private final String id;
    private final Inhabitant addressee;
    private Mailman mailman;
    private final MailType type;

public RegisteredMail() {
    }
    public RegisteredMail(String id, Inhabitant addressee, MailType type) {
        this.id = id;
        this.addressee = addressee;
        this.type = type;
        if (addressee != null && addressee.getArea() != null) {
            addressee.getArea().addMail(this);
        }
    }

    // Getters
    public String getId() {
        return id;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public Mailman getMailman() {
        return mailman;
    }

    public MailType getType() {
        return type;
    }

    /**
     * Assigns a mailman to deliver this mail item.
     * 
     * @param mailman The mailman to assign
     * @return true if assignment valid, false otherwise
     */
    public boolean assignMailman(Mailman mailman) {
        if (this.mailman != null || mailman == null || addressee == null) {
            return false;
        }
        GeographicalArea area = addressee.getArea();
        if (area == null || mailman.getArea() == null || !mailman.getArea().equals(area)) {
            return false;
        }
        this.mailman = mailman;
        return true;
    }

    void setMailman(Mailman mailman) {
        this.mailman = mailman;
    }
}

/**
 * Enumerates mail types.
 */
 enum MailType {
    LETTER,
    PARCEL
}
/*=== COMPILE LOG ===
2025-07-01 17:36:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
