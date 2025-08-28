import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a geographical area where mail is delivered and inhabitants reside.
 */
 class GeographicalArea {
    private String areaId;
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private List<Mailman> mailmen = new ArrayList<>();
    private List<RegisteredMail> mailItems = new ArrayList<>();

public GeographicalArea() {
    }
    public GeographicalArea(String areaId) {
        this.areaId = areaId;
    }

    // Getters and setters
    public String getAreaId() {
        return areaId;
    }

    public void setAreaId(String areaId) {
        this.areaId = areaId;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public void setInhabitants(List<Inhabitant> inhabitants) {
        this.inhabitants = inhabitants;
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    public List<RegisteredMail> getMailItems() {
        return mailItems;
    }

    public void setMailItems(List<RegisteredMail> mailItems) {
        this.mailItems = mailItems;
    }

    /**
     * Adds a new inhabitant to this geographical area.
     * @param inhabitant The inhabitant to add
     * @return true if successful, false if inhabitant is already in this area
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (inhabitant.getArea() == this || inhabitants.contains(inhabitant)) {
            return false;
        }
        
        if (inhabitant.getArea() != null) {
            inhabitant.getArea().removeInhabitant(inhabitant);
        }
        
        inhabitants.add(inhabitant);
        inhabitant.setArea(this);
        return true;
    }

    /**
     * Removes an inhabitant from this geographical area and deletes all their mail items.
     * @param inhabitant The inhabitant to remove
     * @return true if successful, false if inhabitant not found
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return false;
        }
        
        List<RegisteredMail> toRemove = new ArrayList<>(inhabitant.getMailItems());
        for (RegisteredMail mail : toRemove) {
            mailItems.remove(mail);
            inhabitant.removeMailItem(mail);
        }
        
        inhabitants.remove(inhabitant);
        inhabitant.setArea(null);
        return true;
    }

    /**
     * Adds a mailman to this geographical area if not already assigned.
     * @param mailman The mailman to add
     * @return true if successful, false if mailman already in this area
     */
    public boolean addMailman(Mailman mailman) {
        if (mailmen.contains(mailman) || mailman.getArea() == this) {
            return false;
        }
        
        if (mailman.getArea() != null) {
            mailman.getArea().removeMailman(mailman, null);
        }
        
        mailmen.add(mailman);
        mailman.setArea(this);
        return true;
    }

    /**
     * Removes a mailman from this geographical area after reassigning their mail.
     * @param mailman The mailman to remove
     * @param newMailman The mailman taking over deliveries (must be different and in same area)
     * @return true if successful, false if conditions not met
     */
    public boolean removeMailman(Mailman mailman, Mailman newMailman) {
        if (mailmen.size() <= 1 || !mailmen.contains(mailman)) {
            return false;
        }
        
        if (newMailman == null || newMailman == mailman || !mailmen.contains(newMailman)) {
            return false;
        }
        
        for (RegisteredMail mail : mailItems) {
            if (mail.getMailman() == mailman) {
                if (!mail.reassignMailman(newMailman)) {
                    return false;
                }
            }
        }
        
        mailmen.remove(mailman);
        mailman.setArea(null);
        return true;
    }

    /**
     * Adds a registered mail item to this area.
     * @param mail The mail item to add
     * @throws IllegalArgumentException if addressee not in this area
     */
    public void addMailItem(RegisteredMail mail) {
        if (!mail.getAddressee().getArea().equals(this)) {
            throw new IllegalArgumentException("Addressee must be in this area");
        }
        mailItems.add(mail);
    }

    /**
     * Retrieves all registered mail deliveries for this area.
     * @return List of mail items in this area (empty if none)
     */
    public List<RegisteredMail> getMailDeliveries() {
        return new ArrayList<>(mailItems);
    }
}

/**
 * Represents an inhabitant living in a geographical area.
 */
 class Inhabitant {
    private String id;
    private String name;
    private GeographicalArea area;
    private List<RegisteredMail> mailItems = new ArrayList<>();

public Inhabitant() {
    }
    public Inhabitant(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and setters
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

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    public List<RegisteredMail> getMailItems() {
        return mailItems;
    }

    public void setMailItems(List<RegisteredMail> mailItems) {
        this.mailItems = mailItems;
    }

    /**
     * Adds a mail item to this inhabitant's list.
     * @param mail The mail item to add
     */
    public void addMailItem(RegisteredMail mail) {
        mailItems.add(mail);
    }

    /**
     * Removes a mail item from this inhabitant's list.
     * @param mail The mail item to remove
     */
    public void removeMailItem(RegisteredMail mail) {
        mailItems.remove(mail);
    }

    /**
     * Lists all mail items addressed to this inhabitant.
     * @return List of mail items or null if none
     */
    public List<RegisteredMail> listMailItems() {
        if (mailItems.isEmpty()) {
            return null;
        }
        return new ArrayList<>(mailItems);
    }
}

/**
 * Represents a mailman assigned to a geographical area.
 */
 class Mailman {
    private String id;
    private String name;
    private GeographicalArea area;

public Mailman() {
    }
    public Mailman(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and setters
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

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Mailman mailman = (Mailman) o;
        return Objects.equals(id, mailman.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

/**
 * Represents a registered mail item (letter or parcel).
 */
 class RegisteredMail {
    private String id;
    private MailType type;
    private Inhabitant addressee;
    private Mailman mailman;

public RegisteredMail() {
    }
    public RegisteredMail(String id, MailType type, Inhabitant addressee) {
        if (addressee.getArea() == null) {
            throw new IllegalArgumentException("Addressee must be in an area");
        }
        this.id = id;
        this.type = type;
        this.addressee = addressee;
        addressee.addMailItem(this);
        addressee.getArea().addMailItem(this);
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }

    public Mailman getMailman() {
        return mailman;
    }

    /**
     * Assigns a mailman to deliver this mail item.
     * @param mailman The mailman to assign
     * @return true if successful, false if already assigned or areas mismatch
     */
    public boolean assignMailman(Mailman mailman) {
        if (this.mailman != null) {
            return false;
        }
        if (mailman == null || !addressee.getArea().equals(mailman.getArea())) {
            return false;
        }
        this.mailman = mailman;
        return true;
    }

    /**
     * Reassigns this mail to a new mailman.
     * @param newMailman The new mailman
     * @return true if successful, false if conditions not met
     */
    public boolean reassignMailman(Mailman newMailman) {
        if (mailman == null || newMailman == null) {
            return false;
        }
        if (!addressee.getArea().equals(newMailman.getArea())) {
            return false;
        }
        mailman = newMailman;
        return true;
    }
}

/**
 * Enumerates mail types (LETTER or PARCEL).
 */
 enum MailType {
    LETTER,
    PARCEL
}
/*=== COMPILE LOG ===
2025-07-01 17:51:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
