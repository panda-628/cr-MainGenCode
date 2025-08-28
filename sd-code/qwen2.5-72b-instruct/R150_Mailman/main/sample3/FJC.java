import java.util.*;

/**
 * Represents a geographical area where mailmen deliver mail to inhabitants.
 */
class GeographicalArea {
    private String areaId;
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private List<DeliveryRecord> deliveries = new ArrayList<>();

public GeographicalArea() {
    }
    public GeographicalArea(String areaId) {
        this.areaId = areaId;
    }

    /**
     * Assigns a specific mailman to deliver a registered mail item.
     * @param mail The registered mail item to be delivered.
     * @param mailman The mailman responsible for delivering the mail.
     * @return True if the assignment is successful, false otherwise.
     * @throws IllegalArgumentException If the mailman or addressee is not in the same area, or if the mail is already assigned.
     */
    public boolean assignMailToMailman(RegisteredMail mail, Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            throw new IllegalArgumentException("Mailman is not assigned to this area.");
        }
        if (!inhabitants.contains(mail.getAddressee())) {
            throw new IllegalArgumentException("Addressee is not in this area.");
        }
        if (deliveries.stream().anyMatch(record -> record.getMail().equals(mail))) {
            return false; // Mail already assigned
        }
        deliveries.add(new DeliveryRecord(mail, mailman, mail.getAddressee()));
        mailman.assignMail(mail);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries for the geographical area.
     * @return A list of delivery records, or an empty list if none exist.
     */
    public List<DeliveryRecord> getDeliveries() {
        return new ArrayList<>(deliveries);
    }

    /**
     * Adds a new inhabitant to the geographical area.
     * @param inhabitant The inhabitant to be added.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (inhabitants.contains(inhabitant)) {
            return false;
        }
        inhabitants.add(inhabitant);
        return true;
    }

    /**
     * Removes an inhabitant from the geographical area and deletes related mail.
     * @param inhabitant The inhabitant to be removed.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return false;
        }
        inhabitants.remove(inhabitant);
        deliveries.removeIf(record -> record.getAddressee().equals(inhabitant));
        return true;
    }

    /**
     * Adds a mailman to the geographical area.
     * @param mailman The mailman to be added.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addMailman(Mailman mailman) {
        if (mailmen.contains(mailman)) {
            return false;
        }
        mailmen.add(mailman);
        return true;
    }

    /**
     * Removes a mailman from the geographical area after reassigning their deliveries.
     * @param mailman The mailman to be removed.
     * @param replacementMailman The mailman taking over deliveries.
     * @return True if the operation is successful, false otherwise.
     * @throws IllegalArgumentException If there is no replacement mailman or the area would be left without mailmen.
     */
    public boolean removeMailman(Mailman mailman, Mailman replacementMailman) {
        if (!mailmen.contains(mailman) || !mailmen.contains(replacementMailman) || mailmen.size() <= 1) {
            throw new IllegalArgumentException("Invalid removal conditions.");
        }
        mailman.reassignMail(replacementMailman);
        mailmen.remove(mailman);
        return true;
    }

    // Getters and Setters
    public String getAreaId() {
        return areaId;
    }

    public void setAreaId(String areaId) {
        this.areaId = areaId;
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }
}

/**
 * Represents a mailman responsible for delivering registered mail.
 */
class Mailman {
    private String id;
    private List<RegisteredMail> assignedMail = new ArrayList<>();

public Mailman() {
    }
    public Mailman(String id) {
        this.id = id;
    }

    /**
     * Assigns a registered mail item to this mailman.
     * @param mail The mail item to be assigned.
     */
    public void assignMail(RegisteredMail mail) {
        assignedMail.add(mail);
    }

    /**
     * Reassigns all assigned mail to another mailman.
     * @param replacementMailman The mailman taking over deliveries.
     */
    public void reassignMail(Mailman replacementMailman) {
        replacementMailman.assignedMail.addAll(assignedMail);
        assignedMail.clear();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<RegisteredMail> getAssignedMail() {
        return assignedMail;
    }
}

/**
 * Represents an inhabitant who receives registered mail.
 */
class Inhabitant {
    private String id;

public Inhabitant() {
    }
    public Inhabitant(String id) {
        this.id = id;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}

/**
 * Represents a registered mail item (abstract base class).
 */
abstract class RegisteredMail {
    private String id;
    private Inhabitant addressee;

public RegisteredMail() {
    }
    public RegisteredMail(String id, Inhabitant addressee) {
        this.id = id;
        this.addressee = addressee;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }
}

/**
 * Represents a letter (subclass of RegisteredMail).
 */
class Letter extends RegisteredMail {
public Letter() {
    }
    public Letter(String id, Inhabitant addressee) {
        super(id, addressee);
    }
}

/**
 * Represents a parcel (subclass of RegisteredMail).
 */
class Parcel extends RegisteredMail {
public Parcel() {
    }
    public Parcel(String id, Inhabitant addressee) {
        super(id, addressee);
    }
}

/**
 * Represents a delivery record.
 */
class DeliveryRecord {
    private RegisteredMail mail;
    private Mailman mailman;
    private Inhabitant addressee;

public DeliveryRecord() {
    }
    public DeliveryRecord(RegisteredMail mail, Mailman mailman, Inhabitant addressee) {
        this.mail = mail;
        this.mailman = mailman;
        this.addressee = addressee;
    }

    // Getters and Setters
    public RegisteredMail getMail() {
        return mail;
    }

    public Mailman getMailman() {
        return mailman;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }
}
/*=== COMPILE LOG ===
2025-06-29 10:06:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
