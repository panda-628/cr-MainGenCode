import java.util.*;

/**
 * Represents a geographical area with mailmen and inhabitants.
 */
 class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private Map<RegisteredMail, Mailman> mailAssignments = new HashMap<>();

    /**
     * Assigns a mailman to deliver a registered mail item.
     * @param carrier The mailman assigned to deliver the mail.
     * @param addressee The inhabitant who is the addressee of the mail.
     * @param mail The registered mail item to be delivered.
     * @return True if the assignment is successful, false otherwise.
     * @throws IllegalArgumentException if the mailman or inhabitant is not in this area,
     *                                  or if the mail is already assigned.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (!mailmen.contains(carrier)) {
            throw new IllegalArgumentException("Mailman is not assigned to this geographical area.");
        }
        if (!inhabitants.contains(addressee)) {
            throw new IllegalArgumentException("Inhabitant is not in this geographical area.");
        }
        if (mailAssignments.containsKey(mail)) {
            return false; // Mail is already assigned
        }

        mail.setCarrier(carrier);
        mail.setAddressee(addressee);
        mailAssignments.put(mail, carrier);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries for this geographical area.
     * @return A map of addressees to their respective mailmen for all deliveries.
     */
    public Map<Inhabitant, Mailman> RetrieveAllDeliveries() {
        Map<Inhabitant, Mailman> deliveries = new HashMap<>();
        for (Map.Entry<RegisteredMail, Mailman> entry : mailAssignments.entrySet()) {
            deliveries.put(entry.getKey().getAddressee(), entry.getValue());
        }
        return deliveries;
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
        return true;
    }

    /**
     * Removes an inhabitant from the geographical area and cleans up associated mail.
     * @param inhabitantToRemove The inhabitant to remove.
     * @return True if the removal is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitantToRemove) {
        if (!inhabitants.contains(inhabitantToRemove)) {
            return false;
        }

        // Remove all mail addressed to this inhabitant
        mailAssignments.entrySet().removeIf(entry -> entry.getKey().getAddressee().equals(inhabitantToRemove));
        inhabitants.remove(inhabitantToRemove);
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
        return true;
    }

    /**
     * Removes a mailman from the geographical area after reassigning their deliveries.
     * @param mailmanToRemove The mailman to remove.
     * @param newMailman The mailman to take over deliveries.
     * @return True if the removal is successful, false otherwise.
     * @throws IllegalArgumentException if there is no mailman left in the area after removal.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (!mailmen.contains(mailmanToRemove) || !mailmen.contains(newMailman)) {
            return false;
        }
        if (mailmen.size() <= 1) {
            throw new IllegalArgumentException("At least one mailman must remain in the area.");
        }

        // Reassign deliveries
        for (Map.Entry<RegisteredMail, Mailman> entry : mailAssignments.entrySet()) {
            if (entry.getValue().equals(mailmanToRemove)) {
                entry.setValue(newMailman);
                entry.getKey().setCarrier(newMailman);
            }
        }

        mailmen.remove(mailmanToRemove);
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
 * Represents an inhabitant in a geographical area.
 */
 class Inhabitant {
    private String name;

    public Inhabitant(String name) {
        this.name = name;
    }

    /**
     * Lists all registered mail items directed to this inhabitant.
     * @return A list of registered mail items addressed to this inhabitant.
     */
    public List<RegisteredMail> listRegisteredMail(GeographicalArea area) {
        List<RegisteredMail> mails = new ArrayList<>();
        for (Map.Entry<RegisteredMail, Mailman> entry : area.RetrieveAllDeliveries().entrySet()) {
            if (entry.getKey().getAddressee().equals(this)) {
                mails.add(entry.getKey());
            }
        }
        return mails.isEmpty() ? null : mails;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Abstract class representing registered mail.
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

/**
 * Represents a mailman in a geographical area.
 */
 class Mailman {
    private String name;

    public Mailman(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:37:19
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R150_Mailman_sample12\src\FJC.java:163: 错误: 类 RegisteredMail 是公共的, 应在名为 RegisteredMail.java 的文件中声明
public abstract class RegisteredMail {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R150_Mailman_sample12\src\FJC.java:143: 错误: 不兼容的类型: Entry<Inhabitant,Mailman>无法转换为Entry<RegisteredMail,Mailman>
        for (Map.Entry<RegisteredMail, Mailman> entry : area.RetrieveAllDeliveries().entrySet()) {
                                                                                             ^
2 个错误
=== END COMPILE LOG ===*/
