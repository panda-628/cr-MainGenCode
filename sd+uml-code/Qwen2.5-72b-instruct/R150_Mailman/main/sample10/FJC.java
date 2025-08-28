import java.util.*;

/**
 * Represents a geographical area with mailmen and inhabitants.
 */
 class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private Map<RegisteredMail, Mailman> deliveries = new HashMap<>();

    /**
     * Assigns a mailman to deliver a registered mail item to an inhabitant.
     * @param carrier The mailman responsible for delivery.
     * @param addressee The inhabitant receiving the mail.
     * @param mail The registered mail item to be delivered.
     * @return true if the assignment is successful, false otherwise.
     * @throws IllegalArgumentException if the mailman or inhabitant does not belong to this area.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (!mailmen.contains(carrier) || !inhabitants.contains(addressee)) {
            throw new IllegalArgumentException("Mailman or inhabitant does not belong to this geographical area.");
        }
        if (mail.getCarrier() != null) {
            return false; // Mail is already assigned to another mailman
        }
        mail.setCarrier(carrier);
        mail.setAddressee(addressee);
        deliveries.put(mail, carrier);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries in the geographical area.
     * @return A map of registered mail items to their respective mailmen.
     */
    public Map<RegisteredMail, Mailman> getAllDeliveries() {
        return new HashMap<>(deliveries);
    }

    /**
     * Adds a new inhabitant to the geographical area.
     * @param newInhabitant The inhabitant to add.
     * @return true if the addition is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.contains(newInhabitant)) {
            return false;
        }
        inhabitants.add(newInhabitant);
        newInhabitant.setGeographicalArea(this);
        return true;
    }

    /**
     * Removes an inhabitant from the geographical area.
     * Deletes any registered mail whose addressee is that inhabitant.
     * @param inhabitant The inhabitant to remove.
     * @return true if the removal is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return false;
        }
        inhabitants.remove(inhabitant);
        Iterator<Map.Entry<RegisteredMail, Mailman>> iterator = deliveries.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<RegisteredMail, Mailman> entry = iterator.next();
            if (entry.getKey().getAddressee().equals(inhabitant)) {
                iterator.remove();
            }
        }
        inhabitant.setGeographicalArea(null);
        return true;
    }

    /**
     * Adds a new mailman to the geographical area.
     * @param newMailman The mailman to add.
     * @return true if the addition is successful, false otherwise.
     */
    public boolean addMailman(Mailman newMailman) {
        if (mailmen.contains(newMailman)) {
            return false;
        }
        mailmen.add(newMailman);
        newMailman.setGeographicalArea(this);
        return true;
    }

    /**
     * Removes a mailman from the geographical area.
     * Reassigns all deliveries to another mailman.
     * @param mailmanToRemove The mailman to remove.
     * @param newMailman The mailman to take over deliveries.
     * @return true if the removal is successful, false otherwise.
     * @throws IllegalArgumentException if there is no mailman left in the area after removal.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (!mailmen.contains(mailmanToRemove) || !mailmen.contains(newMailman)) {
            return false;
        }
        if (mailmen.size() <= 1) {
            throw new IllegalArgumentException("Cannot remove the last mailman from the area.");
        }
        for (Map.Entry<RegisteredMail, Mailman> entry : deliveries.entrySet()) {
            if (entry.getValue().equals(mailmanToRemove)) {
                entry.getKey().setCarrier(newMailman);
                deliveries.put(entry.getKey(), newMailman);
            }
        }
        mailmen.remove(mailmanToRemove);
        mailmanToRemove.setGeographicalArea(null);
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
    private GeographicalArea geographicalArea;

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }
}

/**
 * Represents an inhabitant who can receive registered mail.
 */
 class Inhabitant {
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> registeredMails = new ArrayList<>();

    /**
     * Lists all registered mail items directed to this inhabitant.
     * @return A list of registered mail items, or null if none exist.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMails.isEmpty() ? null : new ArrayList<>(registeredMails);
    }

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }
}

/**
 * Abstract class representing a registered mail item.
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
2025-07-02 15:37:23
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R150_Mailman_sample15\src\FJC.java:168: 错误: 类 RegisteredMail 是公共的, 应在名为 RegisteredMail.java 的文件中声明
public abstract class RegisteredMail {
                ^
1 个错误
=== END COMPILE LOG ===*/
