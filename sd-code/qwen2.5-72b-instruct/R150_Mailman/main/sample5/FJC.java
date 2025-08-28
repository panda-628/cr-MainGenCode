import java.util.*;

/**
 * Represents a geographical area where inhabitants and mailmen are associated.
 */
 class GeographicalArea {
    private String name;
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private List<Mailman> mailmen = new ArrayList<>();
    private List<RegisteredMail> registeredMail = new ArrayList<>();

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
     * @throws IllegalArgumentException if the mailman or addressee is not in this area.
     */
    public boolean assignMailmanToMail(RegisteredMail mail, Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            throw new IllegalArgumentException("Mailman is not assigned to this area.");
        }
        if (!inhabitants.contains(mail.getAddressee())) {
            throw new IllegalArgumentException("Addressee is not in this area.");
        }
        if (mail.isAssigned()) {
            return false;
        }
        mail.assignMailman(mailman);
        return true;
    }

    /**
     * Retrieves all deliveries in the area, including the mailman and addressee.
     * @return A list of deliveries, or an empty list if none exist.
     */
    public List<String> getDeliveries() {
        List<String> deliveries = new ArrayList<>();
        for (RegisteredMail mail : registeredMail) {
            if (mail.isAssigned()) {
                deliveries.add("Mail: " + mail + ", Delivered by: " + mail.getAssignedMailman() +
                        ", Addressee: " + mail.getAddressee());
            }
        }
        return deliveries;
    }

    /**
     * Adds a new inhabitant to the geographical area.
     * @param inhabitant The inhabitant to add.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            inhabitants.add(inhabitant);
            return true;
        }
        return false;
    }

    /**
     * Removes an inhabitant from the geographical area.
     * Deletes any registered mail whose addressee is that inhabitant and which has been assigned to a mailman.
     * @param inhabitant The inhabitant to remove.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.contains(inhabitant)) {
            inhabitants.remove(inhabitant);
            registeredMail.removeIf(mail -> mail.getAddressee().equals(inhabitant));
            return true;
        }
        return false;
    }

    /**
     * Adds a mailman to the geographical area.
     * @param mailman The mailman to add.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addMailman(Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            mailmen.add(mailman);
            return true;
        }
        return false;
    }

    /**
     * Removes a mailman from the geographical area.
     * Ensures at least one mailman remains and reassigns deliveries before removal.
     * @param mailman The mailman to remove.
     * @param replacementMailman The replacement mailman.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailman, Mailman replacementMailman) {
        if (mailmen.size() <= 1) {
            return false; // Must keep at least one mailman.
        }
        if (!mailmen.contains(mailman) || !mailmen.contains(replacementMailman)) {
            return false;
        }
        for (RegisteredMail mail : registeredMail) {
            if (mail.getAssignedMailman() != null && mail.getAssignedMailman().equals(mailman)) {
                mail.assignMailman(replacementMailman);
            }
        }
        mailmen.remove(mailman);
        return true;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public List<RegisteredMail> getRegisteredMail() {
        return registeredMail;
    }
}

/**
 * Represents a person living in a geographical area.
 */
 class Inhabitant {
    private String name;

public Inhabitant() {
    }
    public Inhabitant(String name) {
        this.name = name;
    }

    /**
     * Retrieves all mail items directed to this inhabitant.
     * @param registeredMail The list of all registered mail.
     * @return A list of mail items, or null if none exist.
     */
    public List<RegisteredMail> getMailItems(List<RegisteredMail> registeredMail) {
        List<RegisteredMail> mailItems = new ArrayList<>();
        for (RegisteredMail mail : registeredMail) {
            if (mail.getAddressee().equals(this)) {
                mailItems.add(mail);
            }
        }
        return mailItems.isEmpty() ? null : mailItems;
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
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Inhabitant that = (Inhabitant) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

/**
 * Represents a mailman responsible for delivering registered mail.
 */
 class Mailman {
    private String name;

public Mailman() {
    }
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
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Mailman mailman = (Mailman) o;
        return Objects.equals(name, mailman.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

/**
 * Base class for registered mail items.
 */
public abstract class RegisteredMail {
    private Inhabitant addressee;
    private Mailman assignedMailman;

public RegisteredMail() {
    }
    public RegisteredMail(Inhabitant addressee) {
        this.addressee = addressee;
    }

    /**
     * Checks if the mail is already assigned to a mailman.
     * @return True if assigned, false otherwise.
     */
    public boolean isAssigned() {
        return assignedMailman != null;
    }

    /**
     * Assigns a mailman to deliver this mail.
     * @param mailman The mailman to assign.
     */
    public void assignMailman(Mailman mailman) {
        this.assignedMailman = mailman;
    }

    // Getters
    public Inhabitant getAddressee() {
        return addressee;
    }

    public Mailman getAssignedMailman() {
        return assignedMailman;
    }
}

/**
 * Represents a letter, a type of registered mail.
 */
 class Letter extends RegisteredMail {
    private String content;

public Letter() {
    }
    public Letter(Inhabitant addressee, String content) {
        super(addressee);
        this.content = content;
    }

    @Override
    public String toString() {
        return "Letter{" + "content='" + content + '\'' + '}';
    }
}

/**
 * Represents a parcel, a type of registered mail.
 */
 class Parcel extends RegisteredMail {
    private double weight;

public Parcel() {
    }
    public Parcel(Inhabitant addressee, double weight) {
        super(addressee);
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Parcel{" + "weight=" + weight + '}';
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:48:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R150_Mailman_sample5\src\FJC.java:222: 错误: 类 RegisteredMail 是公共的, 应在名为 RegisteredMail.java 的文件中声明
public abstract class RegisteredMail {
                ^
1 个错误
=== END COMPILE LOG ===*/
public RegisteredMail() {
}
