import java.util.ArrayList;
import java.util.List;

/**
 * Represents a geographical area with inhabitants, mailmen, and mail items.
 */
 class GeographicalArea {
    private String id;
    private String name;
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private List<Mailman> mailmen = new ArrayList<>();
    private List<RegisteredMail> mails = new ArrayList<>();

public GeographicalArea() {
    }
    public GeographicalArea(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Inhabitant> getInhabitants() { return new ArrayList<>(inhabitants); }
    public List<Mailman> getMailmen() { return new ArrayList<>(mailmen); }
    public List<RegisteredMail> getMails() { return new ArrayList<>(mails); }

    /**
     * Retrieves all registered mail deliveries in this geographical area.
     * @return A list of mail items in this area.
     */
    public List<RegisteredMail> getDeliveries() {
        return new ArrayList<>(mails);
    }

    /**
     * Adds a new inhabitant to this geographical area.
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
     * Removes an inhabitant from this geographical area and deletes all associated mail items.
     * @param inhabitant The inhabitant to remove.
     * @return true if removed successfully, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return false;
        }
        // Remove all mail items addressed to this inhabitant
        List<RegisteredMail> mailsToRemove = new ArrayList<>();
        for (RegisteredMail mail : mails) {
            if (mail.getAddressee().equals(inhabitant)) {
                mailsToRemove.add(mail);
            }
        }
        for (RegisteredMail mail : mailsToRemove) {
            mails.remove(mail);
            if (mail.getMailman() != null) {
                mail.setMailman(null);
            }
            inhabitant.removeMail(mail);
        }
        // Remove inhabitant from area
        inhabitants.remove(inhabitant);
        inhabitant.setArea(null);
        return true;
    }

    /**
     * Adds a mailman to this geographical area.
     * @param mailman The mailman to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addMailman(Mailman mailman) {
        if (mailman.getArea() != null) {
            return false;
        }
        mailmen.add(mailman);
        mailman.setArea(this);
        return true;
    }

    /**
     * Removes a mailman after reassigning all mail items to a new mailman.
     * @param mailman The mailman to remove.
     * @param newMailman The mailman to take over deliveries.
     * @return true if removal is successful, false otherwise.
     * @throws IllegalArgumentException If removal conditions are not met.
     */
    public boolean removeMailman(Mailman mailman, Mailman newMailman) {
        if (!mailmen.contains(mailman) || !mailmen.contains(newMailman)) {
            return false;
        }
        if (mailman.equals(newMailman)) {
            return false;
        }
        if (mailmen.size() <= 1) {
            throw new IllegalArgumentException("Cannot remove the only mailman in the area.");
        }
        // Reassign all mail items
        List<RegisteredMail> deliveries = new ArrayList<>(mailman.getDeliveries());
        for (RegisteredMail mail : deliveries) {
            mail.setMailman(null);
            newMailman.assignToDeliver(mail);
        }
        // Remove mailman
        mailmen.remove(mailman);
        mailman.setArea(null);
        return true;
    }

    /**
     * Adds a mail item to this area.
     * @param mail The mail item to add.
     */
    protected void addMail(RegisteredMail mail) {
        if (!mails.contains(mail)) {
            mails.add(mail);
        }
    }

    /**
     * Removes a mail item from this area.
     * @param mail The mail item to remove.
     */
    protected void removeMail(RegisteredMail mail) {
        mails.remove(mail);
    }
}

/**
 * Represents an inhabitant in a geographical area.
 */
 class Inhabitant {
    private String id;
    private String name;
    private GeographicalArea area;
    private List<RegisteredMail> mails = new ArrayList<>();

public Inhabitant() {
    }
    public Inhabitant(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public GeographicalArea getArea() { return area; }

    /**
     * Sets the geographical area for this inhabitant and updates bidirectional relationship.
     * @param area The new geographical area.
     */
    protected void setArea(GeographicalArea area) {
        if (this.area != null) {
            this.area.removeInhabitant(this);
        }
        this.area = area;
    }

    /**
     * Lists all registered mail items addressed to this inhabitant.
     * @return A list of mail items or null if none exist.
     */
    public List<RegisteredMail> getMailItems() {
        if (mails.isEmpty()) {
            return null;
        }
        return new ArrayList<>(mails);
    }

    /**
     * Adds a mail item to this inhabitant.
     * @param mail The mail item to add.
     */
    protected void addMail(RegisteredMail mail) {
        if (!mails.contains(mail)) {
            mails.add(mail);
        }
    }

    /**
     * Removes a mail item from this inhabitant.
     * @param mail The mail item to remove.
     */
    protected void removeMail(RegisteredMail mail) {
        mails.remove(mail);
    }
}

/**
 * Represents a mailman in a geographical area.
 */
 class Mailman {
    private String id;
    private String name;
    private GeographicalArea area;
    private List<RegisteredMail> deliveries = new ArrayList<>();

public Mailman() {
    }
    public Mailman(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public GeographicalArea getArea() { return area; }
    public List<RegisteredMail> getDeliveries() { return new ArrayList<>(deliveries); }

    /**
     * Sets the geographical area for this mailman and updates bidirectional relationship.
     * @param area The new geographical area.
     */
    protected void setArea(GeographicalArea area) {
        this.area = area;
    }

    /**
     * Assigns this mailman to deliver a mail item if valid.
     * @param mail The mail item to assign.
     * @return true if assignment is successful, false otherwise.
     */
    public boolean assignToDeliver(RegisteredMail mail) {
        if (mail.getMailman() != null) {
            return false; // Mail already assigned
        }
        if (!area.equals(mail.getAddressee().getArea())) {
            return false; // Different areas
        }
        mail.setMailman(this);
        return true;
    }

    /**
     * Adds a mail item to this mailman's deliveries.
     * @param mail The mail item to add.
     */
    protected void addMail(RegisteredMail mail) {
        if (!deliveries.contains(mail)) {
            deliveries.add(mail);
        }
    }

    /**
     * Removes a mail item from this mailman's deliveries.
     * @param mail The mail item to remove.
     */
    protected void removeMail(RegisteredMail mail) {
        deliveries.remove(mail);
    }
}

/**
 * Represents a registered mail item (letter or parcel).
 */
 class RegisteredMail {
    private String id;
    private String type; // "LETTER" or "PARCEL"
    private Inhabitant addressee;
    private Mailman mailman;

public RegisteredMail() {
    }
    public RegisteredMail(String id, String type, Inhabitant addressee) {
        this.id = id;
        this.type = type;
        this.addressee = addressee;
        addressee.addMail(this);
        addressee.getArea().addMail(this);
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Inhabitant getAddressee() { return addressee; }
    public Mailman getMailman() { return mailman; }

    /**
     * Sets the mailman for this mail item and updates bidirectional relationships.
     * @param mailman The mailman to assign.
     */
    public void setMailman(Mailman mailman) {
        if (this.mailman != null) {
            this.mailman.removeMail(this);
        }
        this.mailman = mailman;
        if (mailman != null) {
            mailman.addMail(this);
        }
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:31:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
