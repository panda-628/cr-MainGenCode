import java.util.*;

/**
 * Represents a geographical area with mailmen and inhabitants.
 */
class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private Map<RegisteredMail, Mailman> deliveries = new HashMap<>();

    /**
     * Assigns a mailman to deliver a registered mail item.
     * 
     * @param carrier   The mailman responsible for delivery.
     * @param addressee The inhabitant receiving the mail.
     * @param mail      The registered mail item to be delivered.
     * @return true if the assignment is successful, false otherwise.
     * @throws IllegalArgumentException if the mailman or inhabitant is not in this
     *                                  area.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (!mailmen.contains(carrier) || !inhabitants.contains(addressee)) {
            throw new IllegalArgumentException("Mailman or inhabitant does not belong to this geographical area.");
        }
        if (deliveries.containsKey(mail)) {
            return false; // Mail is already assigned
        }
        mail.setCarrier(carrier);
        mail.setAddressee(addressee);
        deliveries.put(mail, carrier);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries in this area.
     * 
     * @return A map of addressees and their respective mailmen.
     */
    public Map<Inhabitant, Mailman> RetrieveAllDeliveries() {
        Map<Inhabitant, Mailman> result = new HashMap<>();
        for (Map.Entry<RegisteredMail, Mailman> entry : deliveries.entrySet()) {
            result.put(entry.getKey().getAddressee(), entry.getValue());
        }
        return result;
    }

    /**
     * Adds a new inhabitant to the geographical area.
     * 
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
     * Deletes any registered mail addressed to the inhabitant.
     * 
     * @param inhabitantToRemove The inhabitant to remove.
     * @return true if the removal is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitantToRemove) {
        if (!inhabitants.contains(inhabitantToRemove)) {
            return false;
        }
        inhabitants.remove(inhabitantToRemove);
        deliveries.entrySet().removeIf(entry -> entry.getKey().getAddressee().equals(inhabitantToRemove));
        inhabitantToRemove.setGeographicalArea(null);
        return true;
    }

    /**
     * Adds a new mailman to the geographical area.
     * 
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
     * Ensures at least one mailman remains in the area.
     * Reassigns deliveries to another mailman.
     * 
     * @param mailmanToRemove The mailman to remove.
     * @param newMailman      The mailman to take over deliveries.
     * @return true if the removal is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (!mailmen.contains(mailmanToRemove) || !mailmen.contains(newMailman) || mailmen.size() <= 1) {
            return false;
        }
        for (Map.Entry<RegisteredMail, Mailman> entry : deliveries.entrySet()) {
            if (entry.getValue().equals(mailmanToRemove)) {
                entry.setValue(newMailman);
                entry.getKey().setCarrier(newMailman);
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

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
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
 * Represents an inhabitant who receives registered mail.
 */
class Inhabitant {
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> registeredMailItems = new ArrayList<>();

    /**
     * Lists all registered mail items directed to this inhabitant.
     * 
     * @return A list of registered mail items, or null if none exist.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMailItems.isEmpty() ? null : new ArrayList<>(registeredMailItems);
    }

    // Getters and Setters
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    public List<RegisteredMail> getRegisteredMailItems() {
        return Collections.unmodifiableList(registeredMailItems);
    }

    public void addRegisteredMail(RegisteredMail mail) {
        registeredMailItems.add(mail);
    }

    public void removeRegisteredMail(RegisteredMail mail) {
        registeredMailItems.remove(mail);
    }
}

/**
 * Abstract base class for registered mail.
 */
abstract class RegisteredMail {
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
 * Represents a letter type of registered mail.
 */
class Letter extends RegisteredMail {
}

/**
 * Represents a parcel type of registered mail.
 */
class Parcel extends RegisteredMail {
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 02:51:09
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_011205_qwen2.5-72b-
 * instruct\R150_Mailman_sample11\src\FJC.java:180: 错误: 类 RegisteredMail 是公共的,
 * 应在名为 RegisteredMail.java 的文件中声明
 * public abstract class RegisteredMail {
 * ^
 * 1 个错误
 * === END COMPILE LOG ===
 */
/*=== COMPILE LOG ===
2025-07-02 15:37:16
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
