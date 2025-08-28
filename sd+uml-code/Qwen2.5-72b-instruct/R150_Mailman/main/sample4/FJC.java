import java.util.*;

/**
 * Represents a geographical area with associated mailmen and inhabitants.
 */
class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private Map<RegisteredMail, Mailman> mailAssignments = new HashMap<>();

    /**
     * Assigns a mailman to deliver a registered mail item to an inhabitant.
     * 
     * @param carrier   The mailman responsible for delivery.
     * @param addressee The inhabitant who is the recipient of the mail.
     * @param mail      The registered mail item to be delivered.
     * @return True if the assignment is successful, false otherwise.
     * @throws IllegalArgumentException If the mailman or inhabitant does not belong
     *                                  to this area.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (!mailmen.contains(carrier) || !inhabitants.contains(addressee)) {
            throw new IllegalArgumentException("Mailman or inhabitant does not belong to this area.");
        }
        if (mail.getCarrier() != null) {
            return false; // Mail is already assigned
        }
        mail.setCarrier(carrier);
        mail.setAddressee(addressee);
        mailAssignments.put(mail, carrier);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries for this geographical area.
     * 
     * @return A map of registered mail items to their responsible mailmen.
     */
    public Map<RegisteredMail, Mailman> RetrieveAllDeliveries() {
        return new HashMap<>(mailAssignments);
    }

    /**
     * Adds a new inhabitant to the geographical area.
     * 
     * @param newInhabitant The inhabitant to be added.
     * @return True if the addition is successful, false otherwise.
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
     * Deletes any registered mail whose addressee is the inhabitant and which has
     * been assigned to a mailman.
     * 
     * @param inhabitantToRemove The inhabitant to be removed.
     * @return True if the removal is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitantToRemove) {
        if (!inhabitants.contains(inhabitantToRemove)) {
            return false;
        }
        inhabitants.remove(inhabitantToRemove);
        mailAssignments.entrySet().removeIf(entry -> entry.getKey().getAddressee().equals(inhabitantToRemove));
        return true;
    }

    /**
     * Adds a new mailman to the geographical area.
     * 
     * @param newMailman The mailman to be added.
     * @return True if the addition is successful, false otherwise.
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
     * Ensures at least one mailman remains and reassigns deliveries before removal.
     * 
     * @param mailmanToRemove The mailman to be removed.
     * @param newMailman      The mailman taking over deliveries.
     * @return True if the removal is successful, false otherwise.
     * @throws IllegalArgumentException If there is no mailman to take over
     *                                  deliveries.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (!mailmen.contains(mailmanToRemove) || !mailmen.contains(newMailman) || mailmen.size() <= 1) {
            return false;
        }
        for (Map.Entry<RegisteredMail, Mailman> entry : mailAssignments.entrySet()) {
            if (entry.getValue().equals(mailmanToRemove)) {
                entry.setValue(newMailman);
                entry.getKey().setCarrier(newMailman);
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

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = new ArrayList<>(mailmen);
    }
}

/**
 * Represents an inhabitant in a geographical area.
 */
class Inhabitant {
    private String name;

    public Inhabitant(String name) {
        this.name = name;
    }

    /**
     * Lists all registered mail items directed to this inhabitant.
     * 
     * @return A list of registered mail items addressed to this inhabitant.
     */
    public List<RegisteredMail> listRegisteredMail(GeographicalArea area) {
        List<RegisteredMail> result = new ArrayList<>();
        for (Map.Entry<RegisteredMail, Mailman> entry : area.RetrieveAllDeliveries().entrySet()) {
            if (entry.getKey().getAddressee().equals(this)) {
                result.add(entry.getKey());
            }
        }
        return result;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Inhabitant that = (Inhabitant) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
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
 * Represents a letter, a type of registered mail.
 */
class Letter extends RegisteredMail {
}

/**
 * Represents a parcel, a type of registered mail.
 */
class Parcel extends RegisteredMail {
}

/**
 * Represents a mailman in a geographical area.
 */
class Mailman {
    private String name;

    public Mailman(String name) {
        this.name = name;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Mailman mailman = (Mailman) o;
        return Objects.equals(name, mailman.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 02:51:06
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_011205_qwen2.5-72b-
 * instruct\R150_Mailman_sample9\src\FJC.java:167: 错误: 类 RegisteredMail 是公共的,
 * 应在名为 RegisteredMail.java 的文件中声明
 * public abstract class RegisteredMail {
 * ^
 * 1 个错误
 * === END COMPILE LOG ===
 */
/*=== COMPILE LOG ===
2025-07-02 15:37:28
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
