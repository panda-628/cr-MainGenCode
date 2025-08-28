import java.util.*;

/**
 * Represents a geographical area with inhabitants, mailmen, and registered mail.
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
     * @param mailman The mailman to assign.
     * @param mail The registered mail item to assign.
     * @return True if the assignment is successful, false otherwise.
     * @throws IllegalArgumentException If the mailman or addressee is not in the same area or the mail is already assigned.
     */
    public boolean assignMailman(Mailman mailman, RegisteredMail mail) {
        if (!mailmen.contains(mailman)) {
            throw new IllegalArgumentException("Mailman is not assigned to this area.");
        }
        if (!inhabitants.contains(mail.getAddressee())) {
            throw new IllegalArgumentException("Addressee is not in this area.");
        }
        if (mail.getAssignedMailman() != null) {
            return false; // Mail is already assigned
        }
        mail.setAssignedMailman(mailman);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries for this geographical area.
     * @return A list of deliveries, each containing the mail, mailman, and addressee.
     */
    public List<Map<String, Object>> retrieveDeliveries() {
        List<Map<String, Object>> deliveries = new ArrayList<>();
        for (RegisteredMail mail : registeredMail) {
            if (mail.getAssignedMailman() != null) {
                Map<String, Object> delivery = new HashMap<>();
                delivery.put("mail", mail);
                delivery.put("mailman", mail.getAssignedMailman());
                delivery.put("addressee", mail.getAddressee());
                deliveries.add(delivery);
            }
        }
        return deliveries;
    }

    /**
     * Adds a new inhabitant to this geographical area.
     * @param inhabitant The inhabitant to add.
     * @return True if the addition is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            inhabitants.add(inhabitant);
            inhabitant.setGeographicalArea(this);
            return true;
        }
        return false;
    }

    /**
     * Removes an inhabitant from this geographical area.
     * Deletes any registered mail whose addressee is the inhabitant and which has already been assigned to a mailman.
     * @param inhabitant The inhabitant to remove.
     * @return True if the removal is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.contains(inhabitant)) {
            inhabitants.remove(inhabitant);
            registeredMail.removeIf(mail -> mail.getAddressee().equals(inhabitant) && mail.getAssignedMailman() != null);
            inhabitant.setGeographicalArea(null);
            return true;
        }
        return false;
    }

    /**
     * Adds a mailman to this geographical area.
     * @param mailman The mailman to add.
     * @return True if the addition is successful, false otherwise.
     */
    public boolean addMailman(Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            mailmen.add(mailman);
            mailman.setGeographicalArea(this);
            return true;
        }
        return false;
    }

    /**
     * Removes a mailman from this geographical area.
     * Requires keeping at least one mailman in the area and reassigning deliveries.
     * @param mailmanToRemove The mailman to remove.
     * @param replacementMailman The mailman to take over deliveries.
     * @return True if the removal is successful, false otherwise.
     * @throws IllegalArgumentException If there are no other mailmen or reassignment fails.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman replacementMailman) {
        if (!mailmen.contains(mailmanToRemove) || !mailmen.contains(replacementMailman)) {
            throw new IllegalArgumentException("Mailman not found in this area.");
        }
        if (mailmen.size() <= 1) {
            throw new IllegalArgumentException("Cannot remove the last mailman.");
        }
        for (RegisteredMail mail : registeredMail) {
            if (mail.getAssignedMailman().equals(mailmanToRemove)) {
                mail.setAssignedMailman(replacementMailman);
            }
        }
        mailmen.remove(mailmanToRemove);
        mailmanToRemove.setGeographicalArea(null);
        return true;
    }

    /**
     * Lists all registered mail items directed to a specified inhabitant.
     * @param inhabitant The inhabitant to query.
     * @return A list of registered mail items, or null if none exist.
     */
    public List<RegisteredMail> listMailForInhabitant(Inhabitant inhabitant) {
        List<RegisteredMail> mailItems = new ArrayList<>();
        for (RegisteredMail mail : registeredMail) {
            if (mail.getAddressee().equals(inhabitant)) {
                mailItems.add(mail);
            }
        }
        return mailItems.isEmpty() ? null : mailItems;
    }

    // Getters and Setters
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

    public void setRegisteredMail(List<RegisteredMail> registeredMail) {
        this.registeredMail = registeredMail;
    }
}

/**
 * Represents a mailman who delivers registered mail.
 */
class Mailman {
    private String name;
    private GeographicalArea geographicalArea;

public Mailman() {
    }
    public Mailman(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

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
    private String name;
    private GeographicalArea geographicalArea;

public Inhabitant() {
    }
    public Inhabitant(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }
}

/**
 * Abstract base class for registered mail items.
 */
abstract class RegisteredMail {
    private Inhabitant addressee;
    private Mailman assignedMailman;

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
 * Represents a letter, a type of registered mail.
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
}

/**
 * Represents a parcel, a type of registered mail.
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
}
/*=== COMPILE LOG ===
2025-06-29 10:05:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
