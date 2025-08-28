import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a geographical area where mailmen deliver mail to inhabitants.
 */
class GeographyArea {
    private String name;
    private List<Mailman> mailmen;
    private List<Inhabitant> inhabitants;

public GeographyArea() {
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
    }
    public GeographyArea(String name) {
        this.name = name;
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
    }

    /**
     * Adds a mailman to this geographical area if not already present.
     * @param mailman the mailman to add
     * @return true if the mailman was added successfully, false otherwise
     */
    public boolean addMailman(Mailman mailman) {
        if (mailmen.contains(mailman)) {
            return false;
        }
        mailmen.add(mailman);
        mailman.setGeographyArea(this);
        return true;
    }

    /**
     * Removes a mailman from this geographical area, ensuring at least one mailman remains.
     * All deliveries are reassigned to the specified replacement mailman.
     * @param mailmanToRemove the mailman to remove
     * @param replacementMailman the mailman who will take over the deliveries
     * @return true if the mailman was removed successfully, false otherwise
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman replacementMailman) {
        if (mailmen.size() == 1) {
            return false; // Cannot remove the last mailman
        }
        if (!mailmen.contains(replacementMailman)) {
            return false; // Replacement mailman not in this area
        }
        // Reassign all deliveries
        for (MailItem mail : mailmanToRemove.getDeliveries()) {
            if (!assignMailItem(mail, replacementMailman)) {
                return false; // Failed to reassign a delivery
            }
        }
        mailmen.remove(mailmanToRemove);
        return true;
    }

    /**
     * Adds an inhabitant to this geographical area.
     * @param inhabitant the inhabitant to add
     * @return true if the inhabitant was added successfully, false otherwise
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (inhabitants.contains(inhabitant)) {
            return false;
        }
        inhabitants.add(inhabitant);
        inhabitant.setGeographyArea(this);
        return true;
    }

    /**
     * Removes an inhabitant from this geographical area and deletes any assigned mail.
     * @param inhabitant the inhabitant to remove
     * @return true if the inhabitant was removed successfully, false otherwise
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return false;
        }
        // Remove all assigned mail items for this inhabitant
        List<MailItem> mailItemsToDelete = new ArrayList<>();
        for (MailItem mail : inhabitant.getMailItems()) {
            if (mail.getAssignedMailman() != null) {
                mailItemsToDelete.add(mail);
            }
        }
        for (MailItem mail : mailItemsToDelete) {
            Mailman mailman = mail.getAssignedMailman();
            mailman.getDeliveries().remove(mail);
            mail.setAssignedMailman(null);
            inhabitant.getMailItems().remove(mail);
        }
        inhabitants.remove(inhabitant);
        return true;
    }

    /**
     * Assigns a specific mailman to deliver a registered mail item if the conditions are met.
     * @param mailItem the mail item to assign
     * @param mailman the mailman to assign
     * @return true if the assignment was successful, false otherwise
     */
    public boolean assignMailItem(MailItem mailItem, Mailman mailman) {
        Inhabitant addressee = mailItem.getAddressee();
        // Check if both mailman and addressee are in this area
        if (mailman.getGeographyArea() != this || addressee.getGeographyArea() != this) {
            return false;
        }
        // Check if the mail item is already assigned
        if (mailItem.getAssignedMailman() != null) {
            return false;
        }
        // Assign the mailman to the mail item
        mailItem.setAssignedMailman(mailman);
        mailman.getDeliveries().add(mailItem);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries for this geographical area.
     * @return a list of Delivery objects containing mail items, mailmen, and addressees
     */
    public List<Delivery> getRegisteredDeliveries() {
        List<Delivery> deliveries = new ArrayList<>();
        for (Inhabitant inhabitant : inhabitants) {
            for (MailItem mail : inhabitant.getMailItems()) {
                Mailman mailman = mail.getAssignedMailman();
                if (mailman != null) {
                    deliveries.add(new Delivery(mail, mailman, inhabitant));
                }
            }
        }
        return deliveries.isEmpty() ? Collections.emptyList() : deliveries;
    }

    /**
     * Lists all registered mail items directed to a specified inhabitant.
     * @param inhabitant the inhabitant to list mail items for
     * @return a list of mail items, or null if none exist
     */
    public List<MailItem> listMailItemsForInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return null;
        }
        List<MailItem> mailItems = new ArrayList<>(inhabitant.getMailItems());
        return mailItems.isEmpty() ? null : mailItems;
    }

    public String getName() {
        return name;
    }
}

/**
 * Represents a mailman who delivers mail in a specific geographical area.
 */
class Mailman {
    private String name;
    private GeographyArea geographyArea;
    private List<MailItem> deliveries;

public Mailman() {
        this.deliveries = new ArrayList<>();
    }
    public Mailman(String name) {
        this.name = name;
        this.deliveries = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public GeographyArea getGeographyArea() {
        return geographyArea;
    }

    public void setGeographyArea(GeographyArea geographyArea) {
        this.geographyArea = geographyArea;
    }

    public List<MailItem> getDeliveries() {
        return deliveries;
    }
}

/**
 * Represents an inhabitant who receives mail in a specific geographical area.
 */
class Inhabitant {
    private String name;
    private GeographyArea geographyArea;
    private List<MailItem> mailItems;

public Inhabitant() {
        this.mailItems = new ArrayList<>();
    }
    public Inhabitant(String name) {
        this.name = name;
        this.mailItems = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public GeographyArea getGeographyArea() {
        return geographyArea;
    }

    public void setGeographyArea(GeographyArea geographyArea) {
        this.geographyArea = geographyArea;
    }

    public List<MailItem> getMailItems() {
        return mailItems;
    }
}

/**
 * Represents a mail item that needs to be delivered to an inhabitant.
 */
class MailItem {
    private String id;
    private String type;
    private Inhabitant addressee;
    private Mailman assignedMailman;

public MailItem() {
    }
    public MailItem(String id, String type, Inhabitant addressee) {
        this.id = id;
        this.type = type;
        this.addressee = addressee;
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public Mailman getAssignedMailman() {
        return assignedMailman;
    }

    public void setAssignedMailman(Mailman assignedMailman) {
        this.assignedMailman = assignedMailman;
    }
}

/**
 * Helper class to encapsulate the details of a mail delivery.
 */
class Delivery {
    private MailItem mailItem;
    private Mailman mailman;
    private Inhabitant addressee;

public Delivery() {
    }
    public Delivery(MailItem mailItem, Mailman mailman, Inhabitant addressee) {
        this.mailItem = mailItem;
        this.mailman = mailman;
        this.addressee = addressee;
    }

    public MailItem getMailItem() {
        return mailItem;
    }

    public Mailman getMailman() {
        return mailman;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:59:21
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
