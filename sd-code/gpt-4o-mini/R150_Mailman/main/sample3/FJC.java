import java.util.ArrayList;
import java.util.List;

/**
 * Represents a geographical area where inhabitants and mailmen reside.
 */
class GeographicalArea {
    private String name;
    private List<Inhabitant> inhabitants;
    private List<Mailman> mailmen;

public GeographicalArea() {
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
    }
    public GeographicalArea(String name) {
        this.name = name;
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public void addInhabitant(Inhabitant inhabitant) {
        inhabitants.add(inhabitant);
        inhabitant.setGeographicalArea(this);
    }

    public void removeInhabitant(Inhabitant inhabitant) {
        inhabitants.remove(inhabitant);
    }

    public void addMailman(Mailman mailman) {
        mailmen.add(mailman);
        mailman.setGeographicalArea(this);
    }

    public void removeMailman(Mailman mailman) {
        if (mailmen.size() > 1) {
            mailmen.remove(mailman);
        }
    }
}

/**
 * Represents an inhabitant who receives registered mail.
 */
class Inhabitant {
    private String name;
    private GeographicalArea geographicalArea;

public Inhabitant() {
    }
    public Inhabitant(String name) {
        this.name = name;
    }

    // Getters and Setters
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

/**
 * Represents a mailman responsible for delivering registered mail.
 */
class Mailman {
    private String name;
    private GeographicalArea geographicalArea;

public Mailman() {
    }
    public Mailman(String name) {
        this.name = name;
    }

    // Getters and Setters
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

/**
 * Represents a registered mail item (either a letter or a parcel).
 */
abstract class RegisteredMail {
    private Inhabitant addressee;
    private Mailman mailman;

public RegisteredMail() {
    }
    public RegisteredMail(Inhabitant addressee) {
        this.addressee = addressee;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public Mailman getMailman() {
        return mailman;
    }

    public void setMailman(Mailman mailman) {
        this.mailman = mailman;
    }
}

/**
 * Represents a letter, which is a type of registered mail.
 */
class Letter extends RegisteredMail {
public Letter() {
    }
    public Letter(Inhabitant addressee) {
        super(addressee);
    }
}

/**
 * Represents a parcel, which is also a type of registered mail.
 */
class Parcel extends RegisteredMail {
public Parcel() {
    }
    public Parcel(Inhabitant addressee) {
        super(addressee);
    }
}

/**
 * Represents a mail delivery system managing inhabitants, mailmen, and registered mail.
 */
class MailDeliverySystem {
    private List<RegisteredMail> registeredMails;

    public MailDeliverySystem() {
        this.registeredMails = new ArrayList<>();
    }

    /**
     * Assign a mailman to deliver a registered mail item.
     * @param mail The registered mail item to be assigned.
     * @param mailman The mailman who will deliver the mail.
     * @return True if the assignment is successful, otherwise false.
     */
    public boolean assignMailmanToMail(RegisteredMail mail, Mailman mailman) {
        if (mail.getMailman() == null && mail.getAddressee().getGeographicalArea() == mailman.getGeographicalArea()) {
            mail.setMailman(mailman);
            return true;
        }
        return false;
    }

    /**
     * Retrieve all registered mail deliveries for a given geographical area.
     * @param area The geographical area for which deliveries are to be retrieved.
     * @return A list of registered mail items delivered in the specified area.
     */
    public List<RegisteredMail> getDeliveriesForArea(GeographicalArea area) {
        List<RegisteredMail> deliveries = new ArrayList<>();
        for (RegisteredMail mail : registeredMails) {
            if (mail.getAddressee().getGeographicalArea() == area) {
                deliveries.add(mail);
            }
        }
        return deliveries;
    }

    /**
     * Manage inhabitants by adding a new inhabitant to a geographical area.
     * @param area The geographical area to which the inhabitant will be added.
     * @param inhabitant The inhabitant to be added.
     */
    public void addInhabitant(GeographicalArea area, Inhabitant inhabitant) {
        area.addInhabitant(inhabitant);
    }

    /**
     * Remove an inhabitant from a geographical area and delete their registered mail if assigned.
     * @param area The geographical area from which the inhabitant will be removed.
     * @param inhabitant The inhabitant to be removed.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeInhabitant(GeographicalArea area, Inhabitant inhabitant) {
        area.removeInhabitant(inhabitant);
        boolean removedMails = registeredMails.removeIf(mail -> {
            if (mail.getAddressee() == inhabitant && mail.getMailman() != null) {
                return true;
            }
            return false;
        });
        return removedMails;
    }

    /**
     * Add a mailman to a geographical area.
     * @param area The geographical area to which the mailman will be added.
     * @param mailman The mailman to be added.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addMailman(GeographicalArea area, Mailman mailman) {
        if (!area.getMailmen().contains(mailman)) {
            area.addMailman(mailman);
            return true;
        }
        return false;
    }

    /**
     * Remove a mailman from a geographical area and reassign their deliveries.
     * @param area The geographical area from which the mailman will be removed.
     * @param mailman The mailman to be removed.
     * @param newMailman The existing mailman who will take over deliveries.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeMailman(GeographicalArea area, Mailman mailman, Mailman newMailman) {
        if (area.getMailmen().size() > 1) {
            for (RegisteredMail mail : registeredMails) {
                if (mail.getMailman() == mailman) {
                    mail.setMailman(newMailman);
                }
            }
            area.removeMailman(mailman);
            return true;
        }
        return false;
    }

    /**
     * List all registered mail items directed to a specified inhabitant.
     * @param inhabitant The inhabitant for whom to list mail items.
     * @return A list of registered mail items directed to the specified inhabitant or null if none exist.
     */
    public List<RegisteredMail> listMailForInhabitant(Inhabitant inhabitant) {
        List<RegisteredMail> mails = new ArrayList<>();
        for (RegisteredMail mail : registeredMails) {
            if (mail.getAddressee() == inhabitant) {
                mails.add(mail);
            }
        }
        return mails.isEmpty() ? null : mails;
    }

    // Methods to manage registered mails
    public void registerMail(RegisteredMail mail) {
        registeredMails.add(mail);
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:22:02
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
