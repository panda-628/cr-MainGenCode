import java.util.ArrayList;
import java.util.List;

/**
 * Represents a mailman responsible for delivering registered mail.
 */
class Mailman {
    private String name;
    private GeographicalArea area;
    private List<RegisteredMail> deliveries;

public Mailman() {
        this.deliveries = new ArrayList<>();
    }
    public Mailman(String name, GeographicalArea area) {
        this.name = name;
        this.area = area;
        this.deliveries = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public List<RegisteredMail> getDeliveries() {
        return deliveries;
    }

    public void addDelivery(RegisteredMail mail) {
        deliveries.add(mail);
    }
}

/**
 * Represents an inhabitant in a geographical area.
 */
class Inhabitant {
    private String name;
    private GeographicalArea area;

public Inhabitant() {
    }
    public Inhabitant(String name, GeographicalArea area) {
        this.name = name;
        this.area = area;
    }

    public String getName() {
        return name;
    }

    public GeographicalArea getArea() {
        return area;
    }
}

/**
 * Represents registered mail (either letters or parcels).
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
        if (mailman != null) {
            mailman.addDelivery(this);
        }
    }
}

/**
 * Represents a letter.
 */
class Letter extends RegisteredMail {
public Letter() {
    }
    public Letter(Inhabitant addressee) {
        super(addressee);
    }
}

/**
 * Represents a parcel.
 */
class Parcel extends RegisteredMail {
public Parcel() {
    }
    public Parcel(Inhabitant addressee) {
        super(addressee);
    }
}

/**
 * Represents a geographical area that contains inhabitants and mailmen.
 */
class GeographicalArea {
    private String name;
    private List<Mailman> mailmen;
    private List<Inhabitant> inhabitants;

public GeographicalArea() {
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
    }
    public GeographicalArea(String name) {
        this.name = name;
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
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

    /**
     * Assigns a mailman to a registered mail item if both belong to the same area and the mail is not already assigned.
     * 
     * @param mail The registered mail item.
     * @param mailman The mailman to assign.
     * @return True if assignment was successful, otherwise false.
     */
    public boolean assignMailmanToMail(RegisteredMail mail, Mailman mailman) {
        if (inhabitants.contains(mail.getAddressee()) && mailman.getArea() == this && mail.getMailman() == null) {
            mail.setMailman(mailman);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries for this geographical area.
     * 
     * @return A list of registered mail deliveries or an empty list if none exist.
     */
    public List<RegisteredMail> retrieveDeliveries() {
        List<RegisteredMail> deliveries = new ArrayList<>();
        for (Mailman mailman : mailmen) {
            deliveries.addAll(mailman.getDeliveries());
        }
        return deliveries;
    }

    /**
     * Adds a new inhabitant to the geographical area.
     * 
     * @param inhabitant The inhabitant to add.
     * @return True if the addition was successful, false if the inhabitant already exists.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            inhabitants.add(inhabitant);
            return true;
        }
        return false;
    }

    /**
     * Removes an inhabitant from the geographical area and deletes their registered mail if assigned.
     * 
     * @param inhabitant The inhabitant to remove.
     * @return True if the operation was successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.remove(inhabitant)) {
            // Remove any registered mail assigned to this inhabitant.
            for (Mailman mailman : mailmen) {
                mailman.getDeliveries().removeIf(mail -> mail.getAddressee() == inhabitant);
            }
            return true;
        }
        return false;
    }

    /**
     * Adds a mailman to the geographical area if they're not already assigned.
     * 
     * @param mailman The mailman to add.
     * @return True if the addition was successful, false if already exists.
     */
    public boolean addMailman(Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            mailmen.add(mailman);
            return true;
        }
        return false;
    }

    /**
     * Removes a mailman from the geographical area, ensuring at least one remains.
     * 
     * @param mailman The mailman to remove.
     * @param replacingMailman The mailman who will take over deliveries.
     * @return True if the operation was successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailman, Mailman replacingMailman) {
        if (mailmen.size() > 1 && mailmen.contains(mailman) && mailmen.contains(replacingMailman)) {
            for (RegisteredMail mail : mailman.getDeliveries()) {
                mail.setMailman(replacingMailman);
            }
            mailmen.remove(mailman);
            return true;
        }
        return false;
    }

    /**
     * Lists all registered mail items directed to a specified inhabitant.
     * 
     * @param inhabitant The inhabitant whose mail items to retrieve.
     * @return A list of registered mail items or null if none exist.
     */
    public List<RegisteredMail> listMailForInhabitant(Inhabitant inhabitant) {
        List<RegisteredMail> result = new ArrayList<>();
        for (Mailman mailman : mailmen) {
            for (RegisteredMail mail : mailman.getDeliveries()) {
                if (mail.getAddressee() == inhabitant) {
                    result.add(mail);
                }
            }
        }
        return result.isEmpty() ? null : result;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:21:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
