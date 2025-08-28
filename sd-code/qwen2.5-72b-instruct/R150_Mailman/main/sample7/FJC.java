import java.util.*;

/**
 * Represents a geographical area with mailmen and inhabitants.
 */
class GeographicalArea {
    private String name;
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private List<RegisteredMail> registeredMails = new ArrayList<>();

public GeographicalArea() {
    }
    public GeographicalArea(String name) {
        this.name = name;
    }

    /**
     * Assigns a mailman to deliver a registered mail item.
     * @param mail The registered mail item to be delivered.
     * @param mailman The mailman responsible for delivery.
     * @return True if the assignment is successful, false otherwise.
     */
    public boolean assignMailman(RegisteredMail mail, Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            return false; // Mailman not in this area
        }
        if (!inhabitants.contains(mail.getAddressee())) {
            return false; // Addressee not in this area
        }
        if (mail.getAssignedMailman() != null) {
            return false; // Mail already assigned
        }
        mail.setAssignedMailman(mailman);
        mailman.addMail(mail);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries for this geographical area.
     * @return A list of deliveries with their mailman and addressee.
     */
    public List<Map<String, Object>> retrieveDeliveries() {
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
     * Adds a new inhabitant to the geographical area.
     * @param inhabitant The inhabitant to add.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (inhabitants.contains(inhabitant)) {
            return false; // Inhabitant already exists
        }
        inhabitants.add(inhabitant);
        return true;
    }

    /**
     * Removes an inhabitant from the geographical area.
     * Deletes any registered mail addressed to the inhabitant.
     * @param inhabitant The inhabitant to remove.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return false; // Inhabitant not found
        }
        inhabitants.remove(inhabitant);
        registeredMails.removeIf(mail -> mail.getAddressee().equals(inhabitant));
        return true;
    }

    /**
     * Adds a mailman to the geographical area.
     * @param mailman The mailman to add.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addMailman(Mailman mailman) {
        if (mailmen.contains(mailman)) {
            return false; // Mailman already exists
        }
        mailmen.add(mailman);
        return true;
    }

    /**
     * Removes a mailman from the geographical area.
     * Ensures at least one mailman remains and reassigns their mail.
     * @param mailman The mailman to remove.
     * @param replacement The replacement mailman.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailman, Mailman replacement) {
        if (!mailmen.contains(mailman) || !mailmen.contains(replacement)) {
            return false; // Mailman or replacement not found
        }
        if (mailmen.size() <= 1) {
            return false; // Cannot remove the last mailman
        }
        for (RegisteredMail mail : mailman.getMails()) {
            mail.setAssignedMailman(replacement);
            replacement.addMail(mail);
        }
        mailmen.remove(mailman);
        return true;
    }

    /**
     * Lists all registered mail items for a specific inhabitant.
     * @param inhabitant The inhabitant to query.
     * @return A list of registered mail items, or null if none exist.
     */
    public List<RegisteredMail> listMailForInhabitant(Inhabitant inhabitant) {
        List<RegisteredMail> mails = new ArrayList<>();
        for (RegisteredMail mail : registeredMails) {
            if (mail.getAddressee().equals(inhabitant)) {
                mails.add(mail);
            }
        }
        return mails.isEmpty() ? null : mails;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public List<RegisteredMail> getRegisteredMails() {
        return registeredMails;
    }

    public void setRegisteredMails(List<RegisteredMail> registeredMails) {
        this.registeredMails = registeredMails;
    }
}

/**
 * Represents a mailman assigned to a geographical area.
 */
class Mailman {
    private String name;
    private GeographicalArea area;
    private List<RegisteredMail> mails = new ArrayList<>();

public Mailman() {
    }
    public Mailman(String name, GeographicalArea area) {
        this.name = name;
        this.area = area;
    }

    public void addMail(RegisteredMail mail) {
        mails.add(mail);
    }

    public List<RegisteredMail> getMails() {
        return mails;
    }

    // Getters and Setters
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
 * Represents an inhabitant associated with a geographical area.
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

    // Getters and Setters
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
 * Represents a registered mail item (letter or parcel).
 */
class RegisteredMail {
    private String id;
    private Inhabitant addressee;
    private Mailman assignedMailman;

public RegisteredMail() {
    }
    public RegisteredMail(String id, Inhabitant addressee) {
        this.id = id;
        this.addressee = addressee;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
/*=== COMPILE LOG ===
2025-06-29 10:10:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
