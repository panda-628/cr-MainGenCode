import java.util.*;

/**
 * Represents a geographical area with associated mailmen and inhabitants.
 */
class GeographicalArea {
    private String name;
    private Set<Mailman> mailmen = new HashSet<>();
    private Set<Inhabitant> inhabitants = new HashSet<>();
    private List<RegisteredMail> registeredMails = new ArrayList<>();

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
     * @throws IllegalArgumentException If the mailman or addressee is not in the same area or the mail is already assigned.
     */
    public boolean assignMailmanToMail(RegisteredMail mail, Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            throw new IllegalArgumentException("Mailman does not belong to this area.");
        }
        if (!inhabitants.contains(mail.getAddressee())) {
            throw new IllegalArgumentException("Addressee does not belong to this area.");
        }
        if (mail.getAssignedMailman() != null) {
            return false; // Mail is already assigned
        }
        mail.setAssignedMailman(mailman);
        mailman.addDelivery(mail);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries for this geographical area.
     * @return A list of registered mail items with their responsible mailman and addressee.
     */
    public List<Map<String, Object>> getDeliveriesForArea() {
        List<Map<String, Object>> deliveries = new ArrayList<>();
        for (RegisteredMail mail : registeredMails) {
            Map<String, Object> delivery = new HashMap<>();
            delivery.put("mail", mail);
            delivery.put("mailman", mail.getAssignedMailman());
            delivery.put("addressee", mail.getAddressee());
            deliveries.add(delivery);
        }
        return deliveries;
    }

    /**
     * Adds a new inhabitant to this geographical area.
     * @param inhabitant The inhabitant to add.
     * @return True if the addition is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        return inhabitants.add(inhabitant);
    }

    /**
     * Removes an inhabitant from this geographical area.
     * Deletes all registered mail items addressed to the inhabitant.
     * @param inhabitant The inhabitant to remove.
     * @return True if the removal is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return false;
        }
        registeredMails.removeIf(mail -> mail.getAddressee().equals(inhabitant));
        return inhabitants.remove(inhabitant);
    }

    /**
     * Adds a new mailman to this geographical area.
     * @param mailman The mailman to add.
     * @return True if the addition is successful, false otherwise.
     */
    public boolean addMailman(Mailman mailman) {
        return mailmen.add(mailman);
    }

    /**
     * Removes a mailman from this geographical area.
     * Ensures at least one mailman remains and reassigns deliveries.
     * @param mailman The mailman to remove.
     * @param replacement The replacement mailman.
     * @return True if the removal is successful, false otherwise.
     * @throws IllegalArgumentException If there is no replacement mailman or the area would have no mailmen left.
     */
    public boolean removeMailman(Mailman mailman, Mailman replacement) {
        if (!mailmen.contains(mailman) || !mailmen.contains(replacement)) {
            throw new IllegalArgumentException("Mailman or replacement not in this area.");
        }
        if (mailmen.size() <= 1) {
            throw new IllegalArgumentException("Cannot remove the last mailman.");
        }
        for (RegisteredMail mail : registeredMails) {
            if (mail.getAssignedMailman().equals(mailman)) {
                mail.setAssignedMailman(replacement);
                replacement.addDelivery(mail);
            }
        }
        return mailmen.remove(mailman);
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Mailman> getMailmen() {
        return Collections.unmodifiableSet(mailmen);
    }

    public Set<Inhabitant> getInhabitants() {
        return Collections.unmodifiableSet(inhabitants);
    }

    public List<RegisteredMail> getRegisteredMails() {
        return Collections.unmodifiableList(registeredMails);
    }

    public void addRegisteredMail(RegisteredMail mail) {
        registeredMails.add(mail);
    }
}

/**
 * Abstract class representing registered mail.
 */
abstract class RegisteredMail {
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

    public void setAssignedMailman(Mailman assignedMailman) {
        this.assignedMailman = assignedMailman;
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

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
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

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }
}

/**
 * Represents a mailman.
 */
class Mailman {
    private String name;
    private GeographicalArea area;
    private List<RegisteredMail> deliveries = new ArrayList<>();

public Mailman() {
    }
    public Mailman(String name, GeographicalArea area) {
        this.name = name;
        this.area = area;
    }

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

    public List<RegisteredMail> getDeliveries() {
        return Collections.unmodifiableList(deliveries);
    }

    public void addDelivery(RegisteredMail mail) {
        deliveries.add(mail);
    }
}

/**
 * Represents an inhabitant.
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
/*=== COMPILE LOG ===
2025-06-29 10:09:34
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
