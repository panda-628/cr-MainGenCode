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
     * @param mail The registered mail item to assign.
     * @param mailman The mailman to assign.
     * @return True if the assignment is successful, false otherwise.
     * @throws IllegalArgumentException if the mailman or addressee is not in the area or the mail is already assigned.
     */
    public boolean assignMailmanToMail(RegisteredMail mail, Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            throw new IllegalArgumentException("Mailman is not assigned to this area.");
        }
        if (!inhabitants.contains(mail.getAddressee())) {
            throw new IllegalArgumentException("Addressee is not in this area.");
        }
        if (mail.getAssignedMailman() != null) {
            return false; // Mail is already assigned
        }
        mail.setAssignedMailman(mailman);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries for the area.
     * @return A list of deliveries with the responsible mailman and addressees.
     */
    public List<String> getDeliveriesForArea() {
        List<String> deliveries = new ArrayList<>();
        for (RegisteredMail mail : registeredMails) {
            Mailman mailman = mail.getAssignedMailman();
            Inhabitant addressee = mail.getAddressee();
            if (mailman != null && addressee != null) {
                deliveries.add("Mail ID: " + mail.getId() + ", Delivered by: " + mailman.getName() +
                        ", Addressee: " + addressee.getName());
            }
        }
        return deliveries.isEmpty() ? Collections.emptyList() : deliveries;
    }

    /**
     * Adds a new inhabitant to the geographical area.
     * @param inhabitant The inhabitant to add.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (inhabitants.contains(inhabitant)) {
            return false; // Inhabitant already exists
        }
        inhabitant.setGeographicalArea(this);
        return inhabitants.add(inhabitant);
    }

    /**
     * Removes an inhabitant from the geographical area.
     * Deletes any registered mail whose addressee is the inhabitant.
     * @param inhabitant The inhabitant to remove.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return false; // Inhabitant does not exist
        }
        // Remove mail addressed to the inhabitant
        registeredMails.removeIf(mail -> mail.getAddressee().equals(inhabitant));
        inhabitant.setGeographicalArea(null);
        return inhabitants.remove(inhabitant);
    }

    /**
     * Adds a mailman to the geographical area.
     * @param mailman The mailman to add.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addMailman(Mailman mailman) {
        if (mailmen.contains(mailman)) {
            return false; // Mailman already exists
        }
        mailman.setGeographicalArea(this);
        return mailmen.add(mailman);
    }

    /**
     * Removes a mailman from the geographical area.
     * Ensures at least one mailman remains in the area.
     * Reassigns deliveries to another mailman before removal.
     * @param mailman The mailman to remove.
     * @param replacement The replacement mailman.
     * @return True if the operation is successful, false otherwise.
     * @throws IllegalArgumentException if there is no replacement mailman or the area would have no mailmen.
     */
    public boolean removeMailman(Mailman mailman, Mailman replacement) {
        if (!mailmen.contains(mailman)) {
            return false; // Mailman does not exist
        }
        if (replacement == null || !mailmen.contains(replacement) || mailmen.size() <= 1) {
            throw new IllegalArgumentException("Cannot remove the last mailman or invalid replacement.");
        }
        // Reassign deliveries
        for (RegisteredMail mail : registeredMails) {
            if (mail.getAssignedMailman() != null && mail.getAssignedMailman().equals(mailman)) {
                mail.setAssignedMailman(replacement);
            }
        }
        mailman.setGeographicalArea(null);
        return mailmen.remove(mailman);
    }

    // Getters and setters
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
}

/**
 * Represents an inhabitant in a geographical area.
 */
 class Inhabitant {
    private String name;
    private GeographicalArea geographicalArea;

public Inhabitant() {
    }
    public Inhabitant(String name) {
        this.name = name;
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

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }
}

/**
 * Represents a mailman assigned to a geographical area.
 */
 class Mailman {
    private String name;
    private GeographicalArea geographicalArea;

public Mailman() {
    }
    public Mailman(String name) {
        this.name = name;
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

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }
}

/**
 * Represents a registered mail item (base class for letters and parcels).
 */
public abstract class RegisteredMail {
    private String id;
    private Inhabitant addressee;
    private Mailman assignedMailman;

public RegisteredMail() {
    }
    public RegisteredMail(String id, Inhabitant addressee) {
        this.id = id;
        this.addressee = addressee;
    }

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
/*=== COMPILE LOG ===
2025-06-29 09:47:52
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R150_Mailman_sample4\src\FJC.java:203: 错误: 类 RegisteredMail 是公共的, 应在名为 RegisteredMail.java 的文件中声明
public abstract class RegisteredMail {
                ^
1 个错误
=== END COMPILE LOG ===*/
public RegisteredMail() {
}
