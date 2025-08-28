import java.util.*;

/**
 * Represents a geographical area with associated inhabitants and mailmen.
 */
 class GeographicalArea {
    private String name;
    private Set<Inhabitant> inhabitants = new HashSet<>();
    private Set<Mailman> mailmen = new HashSet<>();
    private List<RegisteredMail> registeredMailItems = new ArrayList<>();

public GeographicalArea() {
    }
    public GeographicalArea(String name) {
        this.name = name;
    }

    /**
     * Assigns a mailman to deliver a registered mail item.
     * @param mail The registered mail item to assign.
     * @param mailman The mailman to assign.
     * @return True if the assignment is successful, false otherwise.
     */
    public boolean assignMailmanToMail(RegisteredMail mail, Mailman mailman) {
        if (!mailmen.contains(mailman) || !inhabitants.contains(mail.getAddressee()) || mail.getAssignedMailman() != null) {
            return false;
        }
        mail.assignMailman(mailman);
        registeredMailItems.add(mail);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries for the area.
     * @return A list of registered mail deliveries with their mailmen and addressees.
     */
    public List<Map<String, Object>> getDeliveriesForArea() {
        List<Map<String, Object>> deliveries = new ArrayList<>();
        for (RegisteredMail mail : registeredMailItems) {
            Map<String, Object> delivery = new HashMap<>();
            delivery.put("mail", mail);
            delivery.put("mailman", mail.getAssignedMailman());
            delivery.put("addressee", mail.getAddressee());
            deliveries.add(delivery);
        }
        return deliveries.isEmpty() ? Collections.emptyList() : deliveries;
    }

    /**
     * Adds a new inhabitant to the area.
     * @param inhabitant The inhabitant to add.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        return inhabitants.add(inhabitant);
    }

    /**
     * Removes an inhabitant from the area and deletes related mail.
     * @param inhabitant The inhabitant to remove.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return false;
        }
        inhabitants.remove(inhabitant);
        registeredMailItems.removeIf(mail -> mail.getAddressee().equals(inhabitant));
        return true;
    }

    /**
     * Adds a mailman to the area.
     * @param mailman The mailman to add.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addMailman(Mailman mailman) {
        return mailmen.add(mailman);
    }

    /**
     * Removes a mailman after reassigning their deliveries.
     * @param mailmanToRemove The mailman to remove.
     * @param replacementMailman The replacement mailman.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman replacementMailman) {
        if (!mailmen.contains(mailmanToRemove) || !mailmen.contains(replacementMailman) || mailmen.size() <= 1) {
            return false;
        }
        for (RegisteredMail mail : registeredMailItems) {
            if (mail.getAssignedMailman() != null && mail.getAssignedMailman().equals(mailmanToRemove)) {
                mail.assignMailman(replacementMailman);
            }
        }
        mailmen.remove(mailmanToRemove);
        return true;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public Set<Mailman> getMailmen() {
        return mailmen;
    }

    public List<RegisteredMail> getRegisteredMailItems() {
        return registeredMailItems;
    }
}

/**
 * Represents an inhabitant in a geographical area.
 */
 class Inhabitant {
    private String name;

public Inhabitant() {
    }
    public Inhabitant(String name) {
        this.name = name;
    }

    /**
     * Lists all registered mail items directed to the inhabitant.
     * @param registeredMailItems All registered mail items in the area.
     * @return A list of registered mail items for the inhabitant.
     */
    public List<RegisteredMail> getRegisteredMail(List<RegisteredMail> registeredMailItems) {
        List<RegisteredMail> result = new ArrayList<>();
        for (RegisteredMail mail : registeredMailItems) {
            if (mail.getAddressee().equals(this)) {
                result.add(mail);
            }
        }
        return result.isEmpty() ? null : result;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a mailman assigned to a geographical area.
 */
 class Mailman {
    private String name;

public Mailman() {
    }
    public Mailman(String name) {
        this.name = name;
    }

    /**
     * Reassigns mail from one mailman to another.
     * @param mail The mail to reassign.
     * @param newMailman The new mailman.
     */
    public void reassignMail(RegisteredMail mail, Mailman newMailman) {
        mail.assignMailman(newMailman);
    }

    // Getters and setters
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
    private Inhabitant addressee;
    private Mailman assignedMailman;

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

    public Mailman getAssignedMailman() {
        return assignedMailman;
    }

    public void assignMailman(Mailman mailman) {
        this.assignedMailman = mailman;
    }
}

/**
 * Represents a letter as a type of registered mail.
 */
 class Letter extends RegisteredMail {
public Letter() {
    }
    public Letter(Inhabitant addressee) {
        super(addressee);
    }
}

/**
 * Represents a parcel as a type of registered mail.
 */
 class Parcel extends RegisteredMail {
public Parcel() {
    }
    public Parcel(Inhabitant addressee) {
        super(addressee);
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:48:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R150_Mailman_sample6\src\FJC.java:187: 错误: 类 RegisteredMail 是公共的, 应在名为 RegisteredMail.java 的文件中声明
public abstract class RegisteredMail {
                ^
1 个错误
=== END COMPILE LOG ===*/
public RegisteredMail() {
}
