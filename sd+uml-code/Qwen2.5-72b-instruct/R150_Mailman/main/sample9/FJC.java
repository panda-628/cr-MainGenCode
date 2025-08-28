import java.util.*;

/**
 * Represents a geographical area with mailmen and inhabitants.
 */
 class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private List<RegisteredMail> registeredMails = new ArrayList<>();

    /**
     * Assigns a mailman to deliver a registered mail item.
     * @param carrier The mailman responsible for delivery.
     * @param addressee The inhabitant receiving the mail.
     * @param mail The registered mail item to be delivered.
     * @return True if the assignment is successful, false otherwise.
     * @throws IllegalArgumentException if the mailman or inhabitant is not in this area.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (!mailmen.contains(carrier) || !inhabitants.contains(addressee)) {
            throw new IllegalArgumentException("Mailman or inhabitant does not belong to this area.");
        }
        if (mail.getCarrier() != null) {
            return false; // Mail is already assigned to a mailman
        }
        mail.setCarrier(carrier);
        mail.setAddressee(addressee);
        registeredMails.add(mail);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries for this geographical area.
     * @return A map of inhabitants and their corresponding mailmen for all registered mail.
     */
    public Map<Inhabitant, Mailman> retrieveAllDeliveries() {
        Map<Inhabitant, Mailman> deliveries = new HashMap<>();
        for (RegisteredMail mail : registeredMails) {
            deliveries.put(mail.getAddressee(), mail.getCarrier());
        }
        return deliveries;
    }

    /**
     * Adds a new inhabitant to this geographical area.
     * @param newInhabitant The inhabitant to add.
     * @return True if the addition is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.contains(newInhabitant)) {
            return false;
        }
        inhabitants.add(newInhabitant);
        newInhabitant.setArea(this);
        return true;
    }

    /**
     * Removes an inhabitant from this geographical area.
     * Deletes any registered mail whose addressee is the inhabitant.
     * @param inhabitantToRemove The inhabitant to remove.
     * @return True if the removal is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitantToRemove) {
        if (!inhabitants.contains(inhabitantToRemove)) {
            return false;
        }
        inhabitants.remove(inhabitantToRemove);
        registeredMails.removeIf(mail -> mail.getAddressee().equals(inhabitantToRemove));
        inhabitantToRemove.setArea(null);
        return true;
    }

    /**
     * Adds a new mailman to this geographical area.
     * @param newMailman The mailman to add.
     * @return True if the addition is successful, false otherwise.
     */
    public boolean addMailman(Mailman newMailman) {
        if (mailmen.contains(newMailman)) {
            return false;
        }
        mailmen.add(newMailman);
        newMailman.setArea(this);
        return true;
    }

    /**
     * Removes a mailman from this geographical area.
     * Ensures at least one mailman remains in the area.
     * Reassigns deliveries to another mailman before removal.
     * @param mailmanToRemove The mailman to remove.
     * @param replacementMailman The mailman to take over deliveries.
     * @return True if the removal is successful, false otherwise.
     * @throws IllegalArgumentException if there is no replacement mailman or fewer than two mailmen.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman replacementMailman) {
        if (!mailmen.contains(mailmanToRemove) || mailmen.size() < 2 || !mailmen.contains(replacementMailman)) {
            throw new IllegalArgumentException("Invalid conditions for mailman removal.");
        }
        for (RegisteredMail mail : registeredMails) {
            if (mail.getCarrier().equals(mailmanToRemove)) {
                mail.setCarrier(replacementMailman);
            }
        }
        mailmen.remove(mailmanToRemove);
        mailmanToRemove.setArea(null);
        return true;
    }

    // Getters and Setters
    public List<Mailman> getMailmen() {
        return Collections.unmodifiableList(mailmen);
    }

    public List<Inhabitant> getInhabitants() {
        return Collections.unmodifiableList(inhabitants);
    }
}

/**
 * Represents a mailman who delivers registered mail.
 */
 class Mailman {
    private GeographicalArea area;

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    public GeographicalArea getArea() {
        return area;
    }
}

/**
 * Represents an inhabitant who receives registered mail.
 */
 class Inhabitant {
    private GeographicalArea area;
    private List<RegisteredMail> registeredMails = new ArrayList<>();

    /**
     * Lists all registered mail items directed to this inhabitant.
     * @return A list of registered mail items, or null if none exist.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMails.isEmpty() ? null : new ArrayList<>(registeredMails);
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    public GeographicalArea getArea() {
        return area;
    }

    // Helper method to add mail
    public void addRegisteredMail(RegisteredMail mail) {
        registeredMails.add(mail);
    }

    // Helper method to remove mail
    public void removeRegisteredMail(RegisteredMail mail) {
        registeredMails.remove(mail);
    }
}

/**
 * Abstract base class for registered mail items.
 */
public abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    public Mailman getCarrier() {
        return carrier;
    }

    public void setCarrier(Mailman carrier) {
        this.carrier = carrier;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }
}

/**
 * Represents a letter as a type of registered mail.
 */
 class Letter extends RegisteredMail {}

/**
 * Represents a parcel as a type of registered mail.
 */
 class Parcel extends RegisteredMail {}
/*=== COMPILE LOG ===
2025-07-02 15:37:22
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R150_Mailman_sample14\src\FJC.java:173: 错误: 类 RegisteredMail 是公共的, 应在名为 RegisteredMail.java 的文件中声明
public abstract class RegisteredMail {
                ^
1 个错误
=== END COMPILE LOG ===*/
