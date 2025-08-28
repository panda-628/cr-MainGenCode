simport java.util.*;

/**
 * Represents a geographical area with mailmen and inhabitants.
 */
 class GeographicalArea {
    private final List<Mailman> mailmen = new ArrayList<>();
    private final List<Inhabitant> inhabitants = new ArrayList<>();
    private final Map<RegisteredMail, Mailman> mailAssignments = new HashMap<>();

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
            throw new IllegalArgumentException("Mailman or inhabitant does not belong to this geographical area.");
        }
        if (mailAssignments.containsKey(mail)) {
            return false; // Mail is already assigned
        }
        mail.setCarrier(carrier);
        mail.setAddressee(addressee);
        mailAssignments.put(mail, carrier);
        carrier.addDelivery(mail);
        addressee.addMail(mail);
        return true;
    }

    /**
     * Retrieves all deliveries in the geographical area.
     * @return A map of mail items to their respective carriers.
     */
    public Map<RegisteredMail, Mailman> RetrieveAllDeliveries() {
        return new HashMap<>(mailAssignments);
    }

    /**
     * Adds a new inhabitant to the geographical area.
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
     * Removes an inhabitant from the geographical area.
     * @param inhabitantToRemove The inhabitant to remove.
     * @return True if the removal is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitantToRemove) {
        if (!inhabitants.contains(inhabitantToRemove)) {
            return false;
        }
        inhabitants.remove(inhabitantToRemove);
        inhabitantToRemove.setArea(null);
        // Remove all mail items associated with the inhabitant
        Iterator<Map.Entry<RegisteredMail, Mailman>> iterator = mailAssignments.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<RegisteredMail, Mailman> entry = iterator.next();
            if (entry.getKey().getAddressee().equals(inhabitantToRemove)) {
                entry.getValue().removeDelivery(entry.getKey());
                iterator.remove();
            }
        }
        return true;
    }

    /**
     * Adds a new mailman to the geographical area.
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
     * Removes a mailman from the geographical area.
     * @param mailmanToRemove The mailman to remove.
     * @param newMailman The mailman to take over deliveries.
     * @return True if the removal is successful, false otherwise.
     * @throws IllegalArgumentException if there are no other mailmen in the area.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (!mailmen.contains(mailmanToRemove) || !mailmen.contains(newMailman) || mailmen.size() <= 1) {
            return false;
        }
        // Reassign deliveries
        for (Map.Entry<RegisteredMail, Mailman> entry : mailAssignments.entrySet()) {
            if (entry.getValue().equals(mailmanToRemove)) {
                entry.setValue(newMailman);
                entry.getKey().setCarrier(newMailman);
                newMailman.addDelivery(entry.getKey());
                mailmanToRemove.removeDelivery(entry.getKey());
            }
        }
        mailmen.remove(mailmanToRemove);
        mailmanToRemove.setArea(null);
        return true;
    }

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
    private final List<RegisteredMail> deliveries = new ArrayList<>();

    void setArea(GeographicalArea area) {
        this.area = area;
    }

    void addDelivery(RegisteredMail mail) {
        deliveries.add(mail);
    }

    void removeDelivery(RegisteredMail mail) {
        deliveries.remove(mail);
    }

    public List<RegisteredMail> getDeliveries() {
        return Collections.unmodifiableList(deliveries);
    }
}

/**
 * Represents an inhabitant who receives registered mail.
 */
 class Inhabitant {
    private GeographicalArea area;
    private final List<RegisteredMail> receivedMail = new ArrayList<>();

    void setArea(GeographicalArea area) {
        this.area = area;
    }

    void addMail(RegisteredMail mail) {
        receivedMail.add(mail);
    }

    /**
     * Lists all registered mail items directed to this inhabitant.
     * @return A list of registered mail items.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return Collections.unmodifiableList(receivedMail);
    }
}

/**
 * Abstract class representing registered mail.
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
 * Represents a letter as a type of registered mail.
 */
 class Letter extends RegisteredMail {}

/**
 * Represents a parcel as a type of registered mail.
 */
 class Parcel extends RegisteredMail {}
/*=== COMPILE LOG ===
2025-07-02 15:37:14
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R150_Mailman_sample10\src\FJC.java:1: 错误: 需要 class、interface、enum 或 record
simport java.util.*;
^
1 个错误
=== END COMPILE LOG ===*/
