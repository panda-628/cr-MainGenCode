import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a mailman who delivers registered mail.
 */
class Mailman {
    private String name;
    private GeographicalArea area;

public Mailman() {
    }
    public Mailman(String name, GeographicalArea area) {
        this.name = name;
        this.area = area;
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
}

/**
 * Represents an inhabitant who receives registered mail.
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
 * Represents a registered mail item, which can be a letter or parcel.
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

    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }

    public Mailman getMailman() {
        return mailman;
    }

    public void setMailman(Mailman mailman) {
        this.mailman = mailman;
    }

    public abstract String getType();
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

    @Override
    public String getType() {
        return "Letter";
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

    @Override
    public String getType() {
        return "Parcel";
    }
}

/**
 * Represents a geographical area containing inhabitants and mailmen.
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean addMailman(Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            mailmen.add(mailman);
            mailman.setArea(this);
            return true;
        }
        return false;
    }

    public boolean removeMailman(Mailman mailman, Mailman newMailman) {
        if (mailmen.size() > 1 && mailmen.contains(mailman)) {
            // Reassign all mail items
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

    public boolean addInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            inhabitants.add(inhabitant);
            inhabitant.setArea(this);
            return true;
        }
        return false;
    }

    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.remove(inhabitant)) {
            // Remove any registered mail assigned to this inhabitant
            registeredMails.removeIf(mail -> mail.getAddressee() == inhabitant);
            return true;
        }
        return false;
    }

    public boolean assignMail(RegisteredMail mail, Mailman mailman) {
        if (inhabitants.contains(mail.getAddressee()) && mailman.getArea() == this && !registeredMails.contains(mail)) {
            mail.setMailman(mailman);
            registeredMails.add(mail);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries for this geographical area.
     * @return A list of registered mail items along with their responsible mailman and addressees, or an empty list if none exist.
     */
    public List<RegisteredMail> getDeliveries() {
        return new ArrayList<>(registeredMails);
    }

    /**
     * Lists all registered mail items directed to a specified inhabitant.
     * @param inhabitant The inhabitant to search for.
     * @return A list of registered mail items directed to the specified inhabitant, or null if none exist.
     */
    public List<RegisteredMail> listMailsForInhabitant(Inhabitant inhabitant) {
        List<RegisteredMail> result = new ArrayList<>();
        for (RegisteredMail mail : registeredMails) {
            if (mail.getAddressee() == inhabitant) {
                result.add(mail);
            }
        }
        return result.isEmpty() ? null : result;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:20:21
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
