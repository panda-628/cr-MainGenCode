import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Enum representing the type of mail item.
 */
enum MailType {
    LETTER, PARCEL
}

/**
 * Represents a mail item that can be a letter or a parcel.
 */
class MailItem {
    private int id;
    private MailType type;
    private Inhabitant addressee;
    private Mailman assignedMailman;

    /**
     * Constructs a MailItem with the given parameters.
     * @param id Unique identifier for the mail item.
     * @param type Type of mail, either LETTER or PARCEL.
     * @param addressee The inhabitant who is the recipient.
     */
public MailItem() {
        this.assignedMailman = null;
    }
    public MailItem(int id, MailType type, Inhabitant addressee) {
        this.id = id;
        this.type = type;
        this.addressee = addressee;
        this.assignedMailman = null;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public MailType getType() { return type; }
    public void setType(MailType type) { this.type = type; }
    public Inhabitant getAddressee() { return addressee; }
    public void setAddressee(Inhabitant addressee) { this.addressee = addressee; }
    public Mailman getAssignedMailman() { return assignedMailman; }
    public void setAssignedMailman(Mailman assignedMailman) { this.assignedMailman = assignedMailman; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MailItem that = (MailItem) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return id;
    }
}

/**
 * Represents an inhabitant living in a geographical area.
 */
class Inhabitant {
    private String name;
    private GeographicalArea geographicalArea;

    /**
     * Constructs an Inhabitant with the given name.
     * @param name The name of the inhabitant.
     */
public Inhabitant() {
        this.geographicalArea = null;
    }
    public Inhabitant(String name) {
        this.name = name;
        this.geographicalArea = null;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public GeographicalArea getGeographicalArea() { return geographicalArea; }
    public void setGeographicalArea(GeographicalArea geographicalArea) { this.geographicalArea = geographicalArea; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Inhabitant that = (Inhabitant) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

/**
 * Represents a mailman delivering mail in a geographical area.
 */
class Mailman {
    private String name;
    private GeographicalArea geographicalArea;

    /**
     * Constructs a Mailman with the given name.
     * @param name The name of the mailman.
     */
public Mailman() {
        this.geographicalArea = null;
    }
    public Mailman(String name) {
        this.name = name;
        this.geographicalArea = null;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public GeographicalArea getGeographicalArea() { return geographicalArea; }
    public void setGeographicalArea(GeographicalArea geographicalArea) { this.geographicalArea = geographicalArea; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Mailman that = (Mailman) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

/**
 * Represents a geographical area with inhabitants and mailmen.
 */
class GeographicalArea {
    private String name;
    private List<Inhabitant> inhabitants;
    private List<Mailman> mailmen;
    private List<MailItem> deliveredMails;

    /**
     * Constructs a GeographicalArea with the given name.
     * @param name The name of the geographical area.
     */
public GeographicalArea() {
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
        this.deliveredMails = new ArrayList<>();
    }
    public GeographicalArea(String name) {
        this.name = name;
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
        this.deliveredMails = new ArrayList<>();
    }

    // Getters
    public String getName() { return name; }
    public List<Inhabitant> getInhabitants() { return new ArrayList<>(inhabitants); }
    public List<Mailman> getMailmen() { return new ArrayList<>(mailmen); }

    /**
     * Adds an inhabitant to this geographical area if not already present.
     * @param inhabitant The inhabitant to add.
     * @return true if successfully added, false otherwise.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            inhabitants.add(inhabitant);
            inhabitant.setGeographicalArea(this);
            return true;
        }
        return false;
    }

    /**
     * Removes an inhabitant from this geographical area and deletes any assigned mail.
     * @param inhabitant The inhabitant to remove.
     * @return true if successfully removed, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.remove(inhabitant)) {
            deliveredMails.removeIf(mail -> mail.getAddressee().equals(inhabitant));
            return true;
        }
        return false;
    }

    /**
     * Adds a mailman to this geographical area if not already present.
     * @param mailman The mailman to add.
     * @return true if successfully added, false otherwise.
     */
    public boolean addMailman(Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            mailmen.add(mailman);
            mailman.setGeographicalArea(this);
            return true;
        }
        return false;
    }

    /**
     * Removes a mailman from this geographical area, transferring deliveries to another mailman.
     * @param mailmanToRemove The mailman to remove.
     * @param replacement The mailman to take over deliveries.
     * @return true if successfully removed, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman replacement) {
        if (mailmen.size() <= 1) {
            return false;
        }
        if (!mailmen.contains(mailmanToRemove)) {
            return false;
        }
        if (!mailmen.contains(replacement)) {
            return false;
        }
        for (MailItem mail : deliveredMails) {
            if (mail.getAssignedMailman() == mailmanToRemove) {
                mail.setAssignedMailman(replacement);
            }
        }
        mailmen.remove(mailmanToRemove);
        return true;
    }

    /**
     * Assigns a mail item to a mailman for delivery.
     * @param mail The mail item to assign.
     * @param mailman The mailman to deliver the mail.
     * @return true if the assignment is successful, false otherwise.
     */
    public boolean assignMailItem(MailItem mail, Mailman mailman) {
        Inhabitant addressee = mail.getAddressee();
        if (addressee.getGeographicalArea() != this) {
            return false;
        }
        if (mailman.getGeographicalArea() != this) {
            return false;
        }
        if (mail.getAssignedMailman() != null) {
            return false;
        }
        mail.setAssignedMailman(mailman);
        deliveredMails.add(mail);
        return true;
    }

    /**
     * Retrieves all delivered mail items in this geographical area.
     * @return A list of delivered mail items.
     */
    public List<MailItem> getDeliveries() {
        return new ArrayList<>(deliveredMails);
    }

    /**
     * Retrieves all mail items addressed to a specific inhabitant.
     * @param inhabitant The inhabitant to find mail for.
     * @return A list of mail items, or null if none exist.
     */
    public List<MailItem> getMailForInhabitant(Inhabitant inhabitant) {
        List<MailItem> result = new ArrayList<>();
        for (MailItem mail : deliveredMails) {
            if (mail.getAddressee().equals(inhabitant)) {
                result.add(mail);
            }
        }
        return result.isEmpty() ? null : result;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:01:07
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
