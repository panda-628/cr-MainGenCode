import java.util.*;

/**
 * Represents a geographical area with inhabitants, mailmen, and registered mail.
 */
class GeographicalArea {
    private String name;
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private List<Mailman> mailmen = new ArrayList<>();
    private List<RegisteredMail> registeredMails = new ArrayList<>();

public GeographicalArea() {
    }
    public GeographicalArea(String name) {
        this.name = name;
    }

    /**
     * Assigns a mailman to deliver a registered mail item.
     * @param mailman The mailman to assign.
     * @param mail The registered mail item to deliver.
     * @return True if the assignment is successful, false otherwise.
     * @throws IllegalArgumentException If the mailman or addressee is not in the same area, or if the mail is already assigned.
     */
    public boolean assignMailman(Mailman mailman, RegisteredMail mail) {
        if (!mailmen.contains(mailman)) {
            throw new IllegalArgumentException("Mailman is not assigned to this area.");
        }
        if (!mail.getAddressee().getArea().equals(this)) {
            throw new IllegalArgumentException("Addressee is not in this area.");
        }
        if (mail.getAssignedMailman() != null) {
            return false; // Mail is already assigned
        }
        mail.setAssignedMailman(mailman);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries for this area.
     * @return A list of deliveries with details about the mailman and addressee.
     */
    public List<String> retrieveDeliveries() {
        List<String> deliveries = new ArrayList<>();
        for (RegisteredMail mail : registeredMails) {
            Mailman mailman = mail.getAssignedMailman();
            Inhabitant addressee = mail.getAddressee();
            if (mailman != null && addressee != null) {
                deliveries.add("Mail ID: " + mail.getId() + ", Mailman: " + mailman.getName() +
                        ", Addressee: " + addressee.getName());
            }
        }
        return deliveries.isEmpty() ? Collections.emptyList() : deliveries;
    }

    /**
     * Adds a new inhabitant to this geographical area.
     * @param inhabitant The inhabitant to add.
     * @return True if the addition is successful, false otherwise.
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
     * Removes an inhabitant from this geographical area.
     * Deletes any registered mail addressed to the inhabitant.
     * @param inhabitant The inhabitant to remove.
     * @return True if the removal is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return false;
        }
        inhabitants.remove(inhabitant);
        registeredMails.removeIf(mail -> mail.getAddressee().equals(inhabitant));
        inhabitant.setArea(null);
        return true;
    }

    /**
     * Adds a mailman to this geographical area.
     * @param mailman The mailman to add.
     * @return True if the addition is successful, false otherwise.
     */
    public boolean addMailman(Mailman mailman) {
        if (mailmen.contains(mailman)) {
            return false;
        }
        mailmen.add(mailman);
        mailman.setArea(this);
        return true;
    }

    /**
     * Removes a mailman from this geographical area.
     * Reassigns their deliveries to another mailman.
     * @param mailman The mailman to remove.
     * @param replacementMailman The mailman to take over deliveries.
     * @return True if the removal is successful, false otherwise.
     * @throws IllegalArgumentException If there are no other mailmen in the area.
     */
    public boolean removeMailman(Mailman mailman, Mailman replacementMailman) {
        if (!mailmen.contains(mailman) || !mailmen.contains(replacementMailman) || mailmen.size() <= 1) {
            throw new IllegalArgumentException("Cannot remove the last mailman.");
        }
        for (RegisteredMail mail : registeredMails) {
            if (mail.getAssignedMailman().equals(mailman)) {
                mail.setAssignedMailman(replacementMailman);
            }
        }
        mailmen.remove(mailman);
        mailman.setArea(null);
        return true;
    }

    /**
     * Lists all registered mail items directed to a specific inhabitant.
     * @param inhabitant The inhabitant to filter by.
     * @return A list of mail items, or null if none exist.
     */
    public List<RegisteredMail> listMailForInhabitant(Inhabitant inhabitant) {
        List<RegisteredMail> result = new ArrayList<>();
        for (RegisteredMail mail : registeredMails) {
            if (mail.getAddressee().equals(inhabitant)) {
                result.add(mail);
            }
        }
        return result.isEmpty() ? null : result;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public List<RegisteredMail> getRegisteredMails() {
        return registeredMails;
    }

    public void setRegisteredMails(List<RegisteredMail> registeredMails) {
        this.registeredMails = registeredMails;
    }
}

/**
 * Represents an inhabitant of a geographical area.
 */
class Inhabitant {
    private String name;
    private GeographicalArea area;

public Inhabitant() {
    }
    public Inhabitant(String name) {
        this.name = name;
    }

    // Getters and Setters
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
}

/**
 * Represents a mailman assigned to a geographical area.
 */
class Mailman {
    private String name;
    private GeographicalArea area;

public Mailman() {
    }
    public Mailman(String name) {
        this.name = name;
    }

    // Getters and Setters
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
}

/**
 * Abstract base class for registered mail items.
 */
abstract class RegisteredMail {
    private String id;
    private Inhabitant addressee;
    private Mailman assignedMailman;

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

    public Mailman getAssignedMailman() {
        return assignedMailman;
    }

    public void setAssignedMailman(Mailman assignedMailman) {
        this.assignedMailman = assignedMailman;
    }
}

/**
 * Represents a letter as a type of registered mail.
 */
class Letter extends RegisteredMail {
public Letter() {
    }
    public Letter(String id, Inhabitant addressee) {
        super(id, addressee);
    }
}

/**
 * Represents a parcel as a type of registered mail.
 */
class Parcel extends RegisteredMail {
public Parcel() {
    }
    public Parcel(String id, Inhabitant addressee) {
        super(id, addressee);
    }
}
/*=== COMPILE LOG ===
2025-06-29 10:10:17
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
