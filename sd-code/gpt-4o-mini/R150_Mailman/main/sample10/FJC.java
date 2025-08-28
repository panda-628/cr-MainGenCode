import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Represents a geographical area where inhabitants and mailmen operate.
 */
class GeographicalArea {
    private String name;
    private List<Mailman> mailmen;
    private List<Inhabitant> inhabitants;
    private List<RegisteredMail> registeredMails;

public GeographicalArea() {
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
        this.registeredMails = new ArrayList<>();
    }
    public GeographicalArea(String name) {
        this.name = name;
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
        this.registeredMails = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public List<RegisteredMail> getRegisteredMails() {
        return registeredMails;
    }

    /**
     * Assign a mailman to deliver a registered mail for an inhabitant in this area.
     * @param mailman The mailman to assign.
     * @param inhabitant The inhabitant to whom the mail belongs.
     * @param mail The registered mail to be assigned.
     * @return true if assignment is successful, false otherwise.
     */
    public boolean assignMailmanToMail(Mailman mailman, Inhabitant inhabitant, RegisteredMail mail) {
        if (mailman.getGeographicalArea() != this || inhabitant.getGeographicalArea() != this || mail.isDelivered()) {
            return false;
        }
        mail.setMailman(mailman);
        mailman.addRegisteredMail(mail);
        return true;
    }

    /**
     * Retrieve all registered mail deliveries for this geographical area.
     * @return a list of all registered mails with their mailman and addressees.
     */
    public List<RegisteredMail> retrieveDeliveries() {
        return registeredMails.isEmpty() ? new ArrayList<>() : new ArrayList<>(registeredMails);
    }

    /**
     * Add a new inhabitant to this geographical area.
     * @param inhabitant The inhabitant to add.
     * @return true if the operation is successful.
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
     * Remove an inhabitant and delete their registered mail if already assigned to a mailman.
     * @param inhabitant The inhabitant to remove.
     * @return true if the operation is successful.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.remove(inhabitant)) {
            registeredMails.removeIf(mail -> mail.getAddressee() == inhabitant && mail.isDelivered());
            return true;
        }
        return false;
    }

    /**
     * Add a mailman if not already assigned to this area.
     * @param mailman The mailman to add.
     * @return true if the operation is successful.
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
     * Remove a mailman and reassign their mails to another mailman.
     * @param mailman The mailman to remove.
     * @param newMailman The mailman to take over deliveries.
     * @return true if the operation is successful.
     */
    public boolean removeMailman(Mailman mailman, Mailman newMailman) {
        if (mailmen.size() <= 1 || !mailmen.contains(mailman)) {
            return false;
        }
        for (RegisteredMail mail : mailman.getRegisteredMails()) {
            mail.setMailman(newMailman);
            newMailman.addRegisteredMail(mail);
        }
        mailmen.remove(mailman);
        return true;
    }
}

/**
 * Represents a registered mail item.
 */
abstract class RegisteredMail {
    private String id;
    private Inhabitant addressee;
    private Mailman mailman;
    private boolean delivered;

public RegisteredMail() {
        this.delivered = false;
    }
    public RegisteredMail(String id, Inhabitant addressee) {
        this.id = id;
        this.addressee = addressee;
        this.delivered = false;
    }

    public String getId() {
        return id;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public Mailman getMailman() {
        return mailman;
    }

    public void setMailman(Mailman mailman) {
        this.mailman = mailman;
        this.delivered = true; // Mark as delivered when a mailman is assigned
    }

    public boolean isDelivered() {
        return delivered;
    }
}

/**
 * Represents a letter which is a type of registered mail.
 */
class Letter extends RegisteredMail {
public Letter() {
    }
    public Letter(String id, Inhabitant addressee) {
        super(id, addressee);
    }
}

/**
 * Represents a parcel which is a type of registered mail.
 */
class Parcel extends RegisteredMail {
public Parcel() {
    }
    public Parcel(String id, Inhabitant addressee) {
        super(id, addressee);
    }
}

/**
 * Represents a mailman responsible for delivering registered mails.
 */
class Mailman {
    private String name;
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> registeredMails;

public Mailman() {
        this.registeredMails = new ArrayList<>();
    }
    public Mailman(String name) {
        this.name = name;
        this.registeredMails = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    public List<RegisteredMail> getRegisteredMails() {
        return registeredMails;
    }

    public void addRegisteredMail(RegisteredMail mail) {
        if (!registeredMails.contains(mail)) {
            registeredMails.add(mail);
        }
    }
}

/**
 * Represents an inhabitant residing in a geographical area.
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

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:23:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
