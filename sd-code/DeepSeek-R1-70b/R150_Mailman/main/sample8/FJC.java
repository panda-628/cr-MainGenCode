import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Enum for mail type
enum MailType {
    LETTER,
    PARCEL
}

// Class representing a mail item
class MailItem {
    private String sender;
    private Inhabitant addressee;
    private Mailman assignedTo;
    private MailType type;

public MailItem() {
        this.assignedTo = null;
    }
    public MailItem(String sender, Inhabitant addressee, MailType type) {
        this.sender = sender;
        this.addressee = addressee;
        this.type = type;
        this.assignedTo = null;
    }

    // Getters and setters
    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }

    public Inhabitant getAddressee() { return addressee; }
    public void setAddressee(Inhabitant addressee) { this.addressee = addressee; }

    public Mailman getAssignedTo() { return assignedTo; }
    public void setAssignedTo(Mailman assignedTo) { this.assignedTo = assignedTo; }

    public MailType getType() { return type; }
    public void setType(MailType type) { this.type = type; }
}

// Class representing an inhabitant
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
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public GeographicalArea getArea() { return area; }
    public void setArea(GeographicalArea area) { this.area = area; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Inhabitant that = (Inhabitant) obj;
        return this.area.equals(that.area) && this.name.equals(that.name);
    }
}

// Class representing a mailman
class Mailman {
    private String name;
    private GeographicalArea area;
    private List<MailItem> assignedMail;

public Mailman() {
        this.assignedMail = new ArrayList<>();
    }
    public Mailman(String name, GeographicalArea area) {
        this.name = name;
        this.area = area;
        this.assignedMail = new ArrayList<>();
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public GeographicalArea getArea() { return area; }
    public void setArea(GeographicalArea area) { this.area = area; }

    public List<MailItem> getAssignedMail() { return assignedMail; }
    public void setAssignedMail(List<MailItem> assignedMail) { this.assignedMail = assignedMail; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Mailman that = (Mailman) obj;
        return this.area.equals(that.area) && this.name.equals(that.name);
    }
}

// Main class representing a geographical area
class GeographicalArea {
    private String name;
    private List<Mailman> mailmen;
    private List<Inhabitant> inhabitants;
    private List<MailItem> mailItems;

public GeographicalArea() {
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
        this.mailItems = new ArrayList<>();
    }
    public GeographicalArea(String name) {
        this.name = name;
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
        this.mailItems = new ArrayList<>();
    }

    // Method to assign a mail item
    /**
     * Assigns a specific mail item to a mailman for delivery to an inhabitant.
     * The mailman and inhabitant must belong to this geographical area, and the mail item must not already be assigned.
     *
     * @param mail      the mail item to assign
     * @param mailman  the mailman to assign to
     * @param inhabitant the addressee of the mail
     * @return true if the assignment is successful, false otherwise
     */
    public boolean assignMailItem(MailItem mail, Mailman mailman, Inhabitant inhabitant) {
        if (mail == null || mailman == null || inhabitant == null) {
            return false;
        }
        if (!this.mailmen.contains(mailman)) {
            return false;
        }
        if (!this.inhabitants.contains(inhabitant)) {
            return false;
        }
        if (mail.getAssignedTo() != null) {
            return false;
        }
        mail.setAssignedTo(mailman);
        mailman.getAssignedMail().add(mail);
        return true;
    }

    // Method to retrieve all deliveries
    /**
     * Retrieves all registered mail deliveries for this geographical area.
     * Each delivery includes the responsible mailman and the addressee.
     *
     * @return a list of all registered mail deliveries; empty list if none exist
     */
    public List<MailItem> getDeliveries() {
        List<MailItem> deliveries = new ArrayList<>();
        for (MailItem mail : mailItems) {
            if (mail.getAssignedTo() != null) {
                deliveries.add(mail);
            }
        }
        return deliveries;
    }

    // Method to add an inhabitant
    /**
     * Adds a new inhabitant to this geographical area.
     *
     * @param inhabitant the inhabitant to add
     * @return true if the inhabitant was added successfully, false otherwise
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            inhabitants.add(inhabitant);
            return true;
        }
        return false;
    }

    // Method to remove an inhabitant
    /**
     * Removes an inhabitant from this geographical area and deletes any registered mail addressed to them.
     *
     * @param inhabitant the inhabitant to remove
     * @return true if the inhabitant was removed successfully, false otherwise
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.remove(inhabitant)) {
            List<MailItem> toRemove = new ArrayList<>();
            for (MailItem mail : mailItems) {
                if (mail.getAddressee().equals(inhabitant)) {
                    toRemove.add(mail);
                }
            }
            for (MailItem mail : toRemove) {
                mailItems.remove(mail);
                Mailman assigned = mail.getAssignedTo();
                if (assigned != null) {
                    assigned.getAssignedMail().remove(mail);
                }
            }
            return true;
        }
        return false;
    }

    // Method to add a mailman
    /**
     * Adds a new mailman to this geographical area if not already present.
     *
     * @param mailman the mailman to add
     * @return true if the mailman was added successfully, false otherwise
     */
    public boolean addMailman(Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            mailmen.add(mailman);
            return true;
        }
        return false;
    }

    // Method to remove a mailman
    /**
     * Removes a mailman from this geographical area, transferring all deliveries to another mailman.
     * The area must retain at least one mailman, and the replacement must be an existing mailman in this area.
     *
     * @param mailmanToRemove the mailman to remove
     * @param replacement     the mailman to take over deliveries
     * @return true if the removal is successful, false otherwise
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman replacement) {
        if (mailmen.size() <= 1) {
            return false;
        }
        if (!mailmen.contains(mailmanToRemove)) {
            return false;
        }
        if (!mailmen.contains(replacement)) {
            return false;
        }
        for (MailItem mail : mailmanToRemove.getAssignedMail()) {
            mail.setAssignedTo(replacement);
            replacement.getAssignedMail().add(mail);
        }
        mailmen.remove(mailmanToRemove);
        return true;
    }

    // Method to retrieve mail items for an inhabitant
    /**
     * Retrieves all registered mail items directed to a specified inhabitant.
     *
     * @param inhabitant the inhabitant to retrieve mail for
     * @return a list of mail items; null if none exist
     */
    public List<MailItem> getMailItemsForInhabitant(Inhabitant inhabitant) {
        List<MailItem> result = new ArrayList<>();
        for (MailItem mail : mailItems) {
            if (mail.getAddressee().equals(inhabitant)) {
                result.add(mail);
            }
        }
        return result.isEmpty() ? null : result;
    }

    // Getters for testing purposes
    public List<Mailman> getMailmen() { return Collections.unmodifiableList(mailmen); }
    public List<Inhabitant> getInhabitants() { return Collections.unmodifiableList(inhabitants); }
    public List<MailItem> getMailItems() { return Collections.unmodifiableList(mailItems); }
}
/*=== COMPILE LOG ===
2025-06-29 21:00:09
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
