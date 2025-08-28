import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Represents a geographical area where mail is delivered.
 */
 class GeographicalArea {
    private int id;
    private String name;
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private List<Mailman> mailmen = new ArrayList<>();
    private List<RegisteredMail> mails = new ArrayList<>();

public GeographicalArea() {
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public List<RegisteredMail> getMails() {
        return mails;
    }

    public void setMails(List<RegisteredMail> mails) {
        this.mails = mails;
    }

    /**
     * Adds a new inhabitant to this geographical area.
     * @param inhabitant The inhabitant to be added
     * @return true if the inhabitant was successfully added, false if the inhabitant is already associated with an area
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (inhabitant.getArea() != null) {
            return false;
        }
        inhabitant.setArea(this);
        inhabitants.add(inhabitant);
        return true;
    }

    /**
     * Removes an inhabitant from this geographical area and deletes any registered mail assigned to a mailman that has this inhabitant as addressee.
     * @param inhabitant The inhabitant to be removed
     * @return true if the operation was successful, false if the inhabitant is not in this area
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant) || inhabitant.getArea() != this) {
            return false;
        }

        // Remove assigned mail for this inhabitant
        Iterator<RegisteredMail> iterator = mails.iterator();
        while (iterator.hasNext()) {
            RegisteredMail mail = iterator.next();
            if (mail.getAddressee().equals(inhabitant) && mail.getMailman() != null) {
                mail.getMailman().getAssignedMails().remove(mail);
                iterator.remove();
            }
        }

        // Remove inhabitant from area
        inhabitant.setArea(null);
        inhabitants.remove(inhabitant);
        return true;
    }

    /**
     * Adds a mailman to this geographical area.
     * @param mailman The mailman to be added
     * @return true if the mailman was successfully added, false if the mailman is already assigned to an area
     */
    public boolean addMailman(Mailman mailman) {
        if (mailman.getArea() != null) {
            return false;
        }
        mailman.setArea(this);
        mailmen.add(mailman);
        return true;
    }

    /**
     * Removes a mailman from this geographical area after reassigning their deliveries to another mailman.
     * @param mailman The mailman to be removed
     * @param newMailman The mailman taking over the deliveries
     * @return true if the operation was successful, false if conditions are not met (e.g., last mailman, invalid new mailman, or reassignment failure)
     */
    public boolean removeMailman(Mailman mailman, Mailman newMailman) {
        if (!mailmen.contains(mailman) || mailman.getArea() != this) {
            return false;
        }
        if (mailmen.size() <= 1) {
            return false;
        }
        if (newMailman == null || newMailman == mailman || newMailman.getArea() != this) {
            return false;
        }

        // Reassign all mail
        List<RegisteredMail> mailsToReassign = new ArrayList<>(mailman.getAssignedMails());
        for (RegisteredMail mail : mailsToReassign) {
            if (!mail.reassignMailman(newMailman)) {
                return false;
            }
        }

        // Remove mailman
        mailman.setArea(null);
        mailmen.remove(mailman);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries in this geographical area.
     * @return A list of all registered mail items in the area (including both assigned and unassigned)
     */
    public List<RegisteredMail> getDeliveries() {
        return mails;
    }

    /**
     * Adds a registered mail item to this area.
     * @param mail The mail item to add
     */
    public void addMail(RegisteredMail mail) {
        mails.add(mail);
    }
}

/**
 * Represents an inhabitant living in a geographical area.
 */
 class Inhabitant {
    private int id;
    private String name;
    private GeographicalArea area;

public Inhabitant() {
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    /**
     * Lists all registered mail items (both letters and parcels) directed to this inhabitant.
     * @return A list of mail items addressed to this inhabitant, or null if none exist
     */
    public List<RegisteredMail> getMailDirectedToMe() {
        if (area == null) {
            return null;
        }
        List<RegisteredMail> result = new ArrayList<>();
        for (RegisteredMail mail : area.getMails()) {
            if (mail.getAddressee().equals(this)) {
                result.add(mail);
            }
        }
        return result.isEmpty() ? null : result;
    }
}

/**
 * Represents a mailman delivering mail in a geographical area.
 */
 class Mailman {
    private int id;
    private String name;
    private GeographicalArea area;
    private List<RegisteredMail> assignedMails = new ArrayList<>();

public Mailman() {
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    public List<RegisteredMail> getAssignedMails() {
        return assignedMails;
    }

    public void setAssignedMails(List<RegisteredMail> assignedMails) {
        this.assignedMails = assignedMails;
    }

    /**
     * Adds a mail item to this mailman's assigned deliveries.
     * @param mail The mail item to add
     */
    public void addAssignedMail(RegisteredMail mail) {
        assignedMails.add(mail);
    }

    /**
     * Removes a mail item from this mailman's assigned deliveries.
     * @param mail The mail item to remove
     */
    public void removeAssignedMail(RegisteredMail mail) {
        assignedMails.remove(mail);
    }
}

/**
 * Enumerates the types of registered mail.
 */
 enum MailType {
    LETTER, PARCEL
}

/**
 * Represents a registered mail item (letter or parcel).
 */
 class RegisteredMail {
    private int id;
    private MailType type;
    private Inhabitant addressee;
    private Mailman mailman;

public RegisteredMail() {
    }
    public RegisteredMail(int id, MailType type, Inhabitant addressee) {
        this.id = id;
        this.type = type;
        this.addressee = addressee;
        if (addressee.getArea() != null) {
            addressee.getArea().addMail(this);
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    public void setMailman(Mailman mailman) {
        this.mailman = mailman;
    }

    /**
     * Assigns a mailman to deliver this mail item.
     * @param mailman The mailman to assign
     * @return true if assignment was successful, false if already assigned or mailman is not in the same area as addressee
     */
    public boolean assignMailman(Mailman mailman) {
        if (this.mailman != null) {
            return false;
        }
        if (!mailman.getArea().equals(addressee.getArea())) {
            return false;
        }
        this.mailman = mailman;
        mailman.addAssignedMail(this);
        return true;
    }

    /**
     * Reassigns this mail item to a different mailman.
     * @param newMailman The new mailman to take over delivery
     * @return true if reassignment was successful, false if new mailman is not in the same area as addressee
     */
    public boolean reassignMailman(Mailman newMailman) {
        if (!newMailman.getArea().equals(addressee.getArea())) {
            return false;
        }
        if (mailman == newMailman) {
            return true;
        }
        if (mailman != null) {
            mailman.removeAssignedMail(this);
        }
        mailman = newMailman;
        newMailman.addAssignedMail(this);
        return true;
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:42:09
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
