import java.util.*;

/**
 * Represents a geographical area with mailmen and inhabitants.
 */
class GeographicalArea {
    private final List<Mailman> mailmen = new ArrayList<>();
    private final List<Inhabitant> inhabitants = new ArrayList<>();
    private final Map<RegisteredMail, Mailman> mailAssignments = new HashMap<>();

    /**
     * Assigns a mailman to deliver a registered mail item.
     * 
     * @param carrier   The mailman responsible for delivery.
     * @param addressee The inhabitant who is the addressee of the mail.
     * @param mail      The registered mail item to be delivered.
     * @return true if the assignment is successful, false otherwise.
     * @throws IllegalArgumentException if the mailman or addressee does not belong
     *                                  to this area.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (!mailmen.contains(carrier) || !inhabitants.contains(addressee)) {
            throw new IllegalArgumentException("Mailman or addressee does not belong to this geographical area.");
        }
        if (mail.getCarrier() != null) {
            return false; // Mail is already assigned to a mailman.
        }

        mail.setCarrier(carrier);
        mail.setAddressee(addressee);
        mailAssignments.put(mail, carrier);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries for this geographical area.
     * 
     * @return A map of registered mail items and their responsible mailmen.
     */
    public Map<RegisteredMail, Mailman> RetrieveAllDeliveries() {
        return new HashMap<>(mailAssignments);
    }

    /**
     * Adds a new inhabitant to the geographical area.
     * 
     * @param newInhabitant The inhabitant to be added.
     * @return true if the addition is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.contains(newInhabitant)) {
            return false;
        }
        inhabitants.add(newInhabitant);
        return true;
    }

    /**
     * Removes an inhabitant from the geographical area.
     * 
     * @param inhabitantToRemove The inhabitant to be removed.
     * @return true if the removal is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitantToRemove) {
        if (!inhabitants.contains(inhabitantToRemove)) {
            return false;
        }

        // Remove all registered mail associated with the inhabitant.
        mailAssignments.entrySet().removeIf(entry -> entry.getKey().getAddressee().equals(inhabitantToRemove));
        inhabitants.remove(inhabitantToRemove);
        return true;
    }

    /**
     * Adds a new mailman to the geographical area.
     * 
     * @param newMailman The mailman to be added.
     * @return true if the addition is successful, false otherwise.
     */
    public boolean addMailman(Mailman newMailman) {
        if (mailmen.contains(newMailman)) {
            return false;
        }
        mailmen.add(newMailman);
        return true;
    }

    /**
     * Removes a mailman from the geographical area.
     * 
     * @param mailmanToRemove The mailman to be removed.
     * @param newMailman      The mailman who will take over deliveries.
     * @return true if the removal is successful, false otherwise.
     * @throws IllegalArgumentException if there is no other mailman to take over
     *                                  deliveries.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (!mailmen.contains(mailmanToRemove) || !mailmen.contains(newMailman) || mailmen.size() <= 1) {
            return false;
        }

        // Reassign all deliveries from the removed mailman to the new mailman.
        for (Map.Entry<RegisteredMail, Mailman> entry : mailAssignments.entrySet()) {
            if (entry.getValue().equals(mailmanToRemove)) {
                entry.getKey().setCarrier(newMailman);
                mailAssignments.put(entry.getKey(), newMailman);
            }
        }

        mailmen.remove(mailmanToRemove);
        return true;
    }

    // Getters and setters
    public List<Mailman> getMailmen() {
        return Collections.unmodifiableList(mailmen);
    }

    public List<Inhabitant> getInhabitants() {
        return Collections.unmodifiableList(inhabitants);
    }
}

/**
 * Represents an inhabitant in a geographical area.
 */
class Inhabitant {
    private final List<RegisteredMail> registeredMail = new ArrayList<>();

    /**
     * Lists all registered mail items directed to this inhabitant.
     * 
     * @return A list of registered mail items.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return Collections.unmodifiableList(registeredMail);
    }

    // Helper method to add mail (used by GeographicalArea)
    void addRegisteredMail(RegisteredMail mail) {
        registeredMail.add(mail);
    }

    // Helper method to remove mail (used by GeographicalArea)
    void removeRegisteredMail(RegisteredMail mail) {
        registeredMail.remove(mail);
    }
}

/**
 * Abstract base class for registered mail (letters and parcels).
 */
abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    public Mailman getCarrier() {
        return carrier;
    }

    /**
     * Sets the carrier for this registered mail.
     * 
     * @param carrier The mailman responsible for delivery.
     */
    public void setCarrier(Mailman carrier) {
        if (this.carrier != null) {
            this.carrier.removeDelivery(this);
        }
        this.carrier = carrier;
        if (carrier != null) {
            carrier.addDelivery(this);
        }
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    /**
     * Sets the addressee for this registered mail.
     * 
     * @param addressee The inhabitant who is the recipient.
     */
    public void setAddressee(Inhabitant addressee) {
        if (this.addressee != null) {
            this.addressee.removeRegisteredMail(this);
        }
        this.addressee = addressee;
        if (addressee != null) {
            addressee.addRegisteredMail(this);
        }
    }
}

/**
 * Represents a letter as a type of registered mail.
 */
class Letter extends RegisteredMail {
}

/**
 * Represents a parcel as a type of registered mail.
 */
class Parcel extends RegisteredMail {
}

/**
 * Represents a mailman responsible for delivering registered mail.
 */
class Mailman {
    private final List<RegisteredMail> deliveries = new ArrayList<>();

    /**
     * Adds a registered mail item to the mailman's deliveries.
     * 
     * @param mail The registered mail item to be added.
     */
    public void addDelivery(RegisteredMail mail) {
        deliveries.add(mail);
    }

    /**
     * Removes a registered mail item from the mailman's deliveries.
     * 
     * @param mail The registered mail item to be removed.
     */
    public void removeDelivery(RegisteredMail mail) {
        deliveries.remove(mail);
    }

    public List<RegisteredMail> getDeliveries() {
        return Collections.unmodifiableList(deliveries);
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 02:51:08
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_011205_qwen2.5-72b-
 * instruct\R150_Mailman_sample6\src\FJC.java:145: 错误: 类 RegisteredMail 是公共的,
 * 应在名为 RegisteredMail.java 的文件中声明
 * public abstract class RegisteredMail {
 * ^
 * 1 个错误
 * === END COMPILE LOG ===
 */
/*=== COMPILE LOG ===
2025-07-02 15:37:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
