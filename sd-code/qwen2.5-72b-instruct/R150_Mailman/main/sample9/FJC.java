import java.util.*;

/**
 * Represents a geographical area where mailmen and inhabitants are associated.
 */
class GeographicalArea {
    private String name;
    private final List<Mailman> mailmen = new ArrayList<>();
    private final List<Inhabitant> inhabitants = new ArrayList<>();
    private final List<RegisteredMail> registeredMailItems = new ArrayList<>();

public GeographicalArea() {
    }
    public GeographicalArea(String name) {
        this.name = name;
    }

    /**
     * Assigns a mailman to deliver a registered mail item.
     * @param mailman The mailman to assign.
     * @param mailItem The registered mail item to be delivered.
     * @return True if the assignment is successful, false otherwise.
     */
    public boolean assignMailmanToMail(Mailman mailman, RegisteredMail mailItem) {
        if (!mailmen.contains(mailman) || !inhabitants.contains(mailItem.getAddressee()) || mailItem.getAssignedMailman() != null) {
            return false;
        }
        mailItem.setAssignedMailman(mailman);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries for the geographical area.
     * @return A list of deliveries with details about the mailman and addressee.
     */
    public List<String> getDeliveriesForArea() {
        List<String> deliveries = new ArrayList<>();
        for (RegisteredMail mail : registeredMailItems) {
            Mailman mailman = mail.getAssignedMailman();
            Inhabitant addressee = mail.getAddressee();
            if (mailman != null && addressee != null) {
                deliveries.add("Mail: " + mail + ", Delivered by: " + mailman.getName() + ", To: " + addressee.getName());
            }
        }
        return deliveries.isEmpty() ? Collections.emptyList() : deliveries;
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
     * Removes an inhabitant from the geographical area and cleans up associated mail.
     * @param inhabitant The inhabitant to remove.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.contains(inhabitant)) {
            inhabitants.remove(inhabitant);
            registeredMailItems.removeIf(mail -> mail.getAddressee().equals(inhabitant));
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
     * Removes a mailman from the geographical area after reassigning their deliveries.
     * @param mailman The mailman to remove.
     * @param replacementMailman The mailman to take over deliveries.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailman, Mailman replacementMailman) {
        if (!mailmen.contains(mailman) || !mailmen.contains(replacementMailman) || mailmen.size() <= 1) {
            return false;
        }
        for (RegisteredMail mail : registeredMailItems) {
            if (mail.getAssignedMailman() != null && mail.getAssignedMailman().equals(mailman)) {
                mail.setAssignedMailman(replacementMailman);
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

    public List<Mailman> getMailmen() {
        return Collections.unmodifiableList(mailmen);
    }

    public List<Inhabitant> getInhabitants() {
        return Collections.unmodifiableList(inhabitants);
    }

    public List<RegisteredMail> getRegisteredMailItems() {
        return Collections.unmodifiableList(registeredMailItems);
    }
}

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

    // Getters and setters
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
 * Represents an inhabitant who resides in a geographical area.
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

    // Getters and setters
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
 * Base class for registered mail items.
 */
abstract class RegisteredMail {
    private Inhabitant addressee;
    private Mailman assignedMailman;

    // Getters and setters
public RegisteredMail() {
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

    public void setAssignedMailman(Mailman assignedMailman) {
        this.assignedMailman = assignedMailman;
    }
}

/**
 * Represents a letter as a type of registered mail.
 */
class Letter extends RegisteredMail {
    private String content;

public Letter() {
    }
    public Letter(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "Letter{" + "content='" + content + '\'' + '}';
    }
}

/**
 * Represents a parcel as a type of registered mail.
 */
class Parcel extends RegisteredMail {
    private double weight;

public Parcel() {
    }
    public Parcel(double weight) {
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Parcel{" + "weight=" + weight + '}';
    }
}
/*=== COMPILE LOG ===
2025-06-29 10:12:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
