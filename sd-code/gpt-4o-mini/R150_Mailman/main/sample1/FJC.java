import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Class representing a mailman who delivers registered mail.
 */
class Mailman {
    private String name;
    private GeographicalArea area;

public Mailman() {
    }
    public Mailman(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    public GeographicalArea getArea() {
        return area;
    }
}

/**
 * Class representing an inhabitant in a geographical area.
 */
class Inhabitant {
    private String name;
    private GeographicalArea area;

public Inhabitant() {
    }
    public Inhabitant(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    public GeographicalArea getArea() {
        return area;
    }
}

/**
 * Abstract class representing a registered mail item.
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
 * Class representing a letter, a type of registered mail.
 */
class Letter extends RegisteredMail {
public Letter() {
    }
    public Letter(Inhabitant addressee) {
        super(addressee);
    }
}

/**
 * Class representing a parcel, another type of registered mail.
 */
class Parcel extends RegisteredMail {
public Parcel() {
    }
    public Parcel(Inhabitant addressee) {
        super(addressee);
    }
}

/**
 * Class managing inhabitants and mailmen in a geographical area.
 */
class GeographicalArea {
    private String name;
    private List<Inhabitant> inhabitants;
    private List<Mailman> mailmen;
    private List<RegisteredMail> registeredMails;

public GeographicalArea() {
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
        this.registeredMails = new ArrayList<>();
    }
    public GeographicalArea(String name) {
        this.name = name;
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
        this.registeredMails = new ArrayList<>();
    }

    /**
     * Assign a mailman to deliver a registered mail item.
     * @param mailItem The mail item to be assigned.
     * @param mailman The mailman who will deliver the mail item.
     * @return true if the assignment is successful, false otherwise.
     */
    public boolean assignMailmanToMail(RegisteredMail mailItem, Mailman mailman) {
        if (mailItem.getMailman() == null && this.mailmen.contains(mailman) 
                && mailman.getArea() == this) {
            mailItem.setMailman(mailman);
            return true;
        }
        return false;
    }

    /**
     * Retrieve all registered mail deliveries for this geographical area.
     * @return A list of registered mail deliveries along with responsible mailman and addressees.
     */
    public List<RegisteredMail> retrieveAllDeliveries() {
        return new ArrayList<>(registeredMails);
    }

    /**
     * Add a new inhabitant to the geographical area.
     * @param inhabitant The inhabitant to be added.
     * @return true if the addition is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            inhabitants.add(inhabitant);
            inhabitant.setArea(this);
            return true;
        }
        return false;
    }

    /**
     * Remove an inhabitant from the geographical area.
     * @param inhabitant The inhabitant to be removed.
     * @return true if the removal is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.contains(inhabitant)) {
            inhabitants.remove(inhabitant);
            // Remove any registered mail assigned to the inhabitant
            registeredMails.removeIf(mail -> mail.getAddressee() == inhabitant && mail.getMailman() != null);
            return true;
        }
        return false;
    }

    /**
     * Add a mailman to the geographical area.
     * @param mailman The mailman to be added.
     * @return true if the addition is successful, false otherwise.
     */
    public boolean addMailman(Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            mailmen.add(mailman);
            mailman.setArea(this);
            return true;
        }
        return false;
    }

    /**
     * Remove a mailman from the geographical area.
     * @param mailman The mailman to be removed.
     * @param newMailman The new mailman to take over deliveries.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailman, Mailman newMailman) {
        if (mailmen.contains(mailman) && mailmen.size() > 1 && mailmen.contains(newMailman)) {
            // Reassign mail
            for (RegisteredMail mail : registeredMails) {
                if (mail.getMailman() == mailman) {
                    mail.setMailman(newMailman);
                }
            }
            mailmen.remove(mailman);
            return true;
        }
        return false;
    }

    /**
     * List all registered mail items directed to a specified inhabitant.
     * @param inhabitant The inhabitant whose mail items are to be listed.
     * @return A list of mail items for the specified inhabitant, or null if none exist.
     */
    public List<RegisteredMail> listMailForInhabitant(Inhabitant inhabitant) {
        List<RegisteredMail> inhabitantMails = new ArrayList<>();
        for (RegisteredMail mail : registeredMails) {
            if (mail.getAddressee() == inhabitant) {
                inhabitantMails.add(mail);
            }
        }
        return inhabitantMails.isEmpty() ? null : inhabitantMails;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:20:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
