import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a geographical area with inhabitants and mailmen.
 */
 class GeographicalArea {
    private GeographicalArea geographicalArea;
    private List<Inhabitant> inhabitants;
    private List<Mailman> mailmen;
    private Map<Long, MailItem> mailItems;

    public GeographicalArea() {
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
        this.mailItems = new HashMap<>();
    }

    /**
     * Adds an inhabitant to the area.
     * @param inhabitant The inhabitant to add.
     * @return true if the inhabitant was added successfully, false otherwise.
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
     * Removes an inhabitant from the area and deletes all assigned mail items.
     * @param inhabitant The inhabitant to remove.
     * @return true if the inhabitant was removed successfully, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.contains(inhabitant)) {
            inhabitants.remove(inhabitant);
            inhabitant.setGeographicalArea(null);
            mailItems.values().removeIf(item -> item.getAddressee() == inhabitant);
            return true;
        }
        return false;
    }

    /**
     * Adds a mailman to the area.
     * @param mailman The mailman to add.
     * @return true if the mailman was added successfully, false otherwise.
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
     * Removes a mailman and reassigns all mail items to another mailman.
     * @param mailman The mailman to remove.
     * @param newMailman The new mailman to take over deliveries.
     * @return true if the mailman was removed successfully, false otherwise.
     */
    public boolean removeMailman(Mailman mailman, Mailman newMailman) {
        if (mailmen.contains(mailman)) {
            if (newMailman == null || !mailmen.contains(newMailman)) {
                return false;
            }
            mailmen.remove(mailman);
            for (MailItem item : mailItems.values()) {
                if (item.getMailman() == mailman) {
                    item.setMailman(newMailman);
                }
            }
            mailman.setGeographicalArea(null);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all mail deliveries for the area.
     * @return A list of mail items for the area.
     */
    public List<MailItem> getMailItemsForArea() {
        return new ArrayList<>(mailItems.values());
    }

    // Getters and setters for private properties
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public Map<Long, MailItem> getMailItems() {
        return mailItems;
    }
}

/**
 * Represents an inhabitant in a geographical area.
 */
 class Inhabitant {
    private GeographicalArea geographicalArea;
    private String name;
    private String address;

public Inhabitant() {
    }
    public Inhabitant(String name, String address) {
        this.name = name;
        this.address = address;
    }

    /**
     * Returns the geographical area the inhabitant belongs to.
     * @return The geographical area.
     */
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    /**
     * Sets the geographical area the inhabitant belongs to.
     * @param geographicalArea The geographical area.
     */
    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    // Getters and setters for private properties
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}

/**
 * Represents a mailman, who is assigned to a geographical area.
 */
 class Mailman {
    private GeographicalArea geographicalArea;
    private String name;

public Mailman() {
    }
    public Mailman(String name) {
        this.name = name;
    }

    /**
     * Returns the geographical area the mailman is assigned to.
     * @return The geographical area.
     */
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    /**
     * Sets the geographical area the mailman is assigned to.
     * @param geographicalArea The geographical area.
     */
    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    /**
     * Returns all mail items assigned to the mailman.
     * @return A list of mail items.
     */
    public List<MailItem> getAssignedMailItems() {
        List<MailItem> assignedItems = new ArrayList<>();
        for (MailItem item : geographicalArea.getMailItems().values()) {
            if (item.getMailman() == this) {
                assignedItems.add(item);
            }
        }
        return assignedItems;
    }

    // Getters and setters for private properties
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a mail item with an addressee and a mailman.
 */
 class MailItem {
    private Inhabitant addressee;
    private Mailman mailman;

public MailItem() {
    }
    public MailItem(Inhabitant addressee, Mailman mailman) {
        this.addressee = addressee;
        this.mailman = mailman;
    }

    /**
     * Sets the addressee of the mail item.
     * @param addressee The addressee.
     */
    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }

    /**
     * Returns the addressee of the mail item.
     * @return The addressee.
     */
    public Inhabitant getAddressee() {
        return addressee;
    }

    /**
     * Sets the mailman who delivered the mail item.
     * @param mailman The mailman.
     */
    public void setMailman(Mailman mailman) {
        this.mailman = mailman;
    }

    /**
     * Returns the mailman who delivered the mail item.
     * @return The mailman.
     */
    public Mailman getMailman() {
        return mailman;
    }
}

/**
 * Represents a letter, which is a type of mail item.
 */
 class Letter extends MailItem {
public Letter() {
    }
    public Letter(Inhabitant addressee, Mailman mailman) {
        super(addressee, mailman);
    }
}

/**
 * Represents a parcel, which is a type of mail item.
 */
 class Parcel extends MailItem {
public Parcel() {
    }
    public Parcel(Inhabitant addressee, Mailman mailman) {
        super(addressee, mailman);
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:24:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
