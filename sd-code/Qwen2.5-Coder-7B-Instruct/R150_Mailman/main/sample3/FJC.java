import java.util.*;

/**
 * Represents a geographical area with inhabitants and mailmen.
 */
 class GeographicalArea {
    private List<Inhabitant> inhabitants;
    private List<Mailman> mailmen;

    public GeographicalArea() {
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
    }

    /**
     * Adds an inhabitant to the geographical area.
     * @param inhabitant The inhabitant to add.
     * @return true if the inhabitant was added successfully, false otherwise.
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
     * @param inhabitant The inhabitant to remove.
     * @return true if the inhabitant was removed successfully, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.contains(inhabitant)) {
            inhabitants.remove(inhabitant);
            return true;
        }
        return false;
    }

    /**
     * Adds a mailman to the geographical area.
     * @param mailman The mailman to add.
     * @return true if the mailman was added successfully, false otherwise.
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
     * @param mailman The mailman to remove.
     * @return true if the mailman was removed successfully, false otherwise.
     */
    public boolean removeMailman(Mailman mailman) {
        if (mailmen.contains(mailman)) {
            mailmen.remove(mailman);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all inhabitants in the geographical area.
     * @return A list of inhabitants.
     */
    public List<Inhabitant> getInhabitants() {
        return new ArrayList<>(inhabitants);
    }

    /**
     * Retrieves all mailmen in the geographical area.
     * @return A list of mailmen.
     */
    public List<Mailman> getMailmen() {
        return new ArrayList<>(mailmen);
    }
}

/**
 * Represents an inhabitant with a geographical area and a list of registered mail items.
 */
 class Inhabitant {
    private GeographicalArea geographicalArea;
    private List<RegisteredMailItem> mailItems;

public Inhabitant() {
        this.mailItems = new ArrayList<>();
    }
    public Inhabitant(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
        this.mailItems = new ArrayList<>();
    }

    /**
     * Retrieves the geographical area associated with this inhabitant.
     * @return The geographical area.
     */
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    /**
     * Retrieves all registered mail items for this inhabitant.
     * @return A list of registered mail items.
     */
    public List<RegisteredMailItem> getMailItems() {
        return new ArrayList<>(mailItems);
    }

    /**
     * Adds a mail item to this inhabitant.
     * @param mailItem The mail item to add.
     * @return true if the mail item was added successfully, false otherwise.
     */
    public boolean addMailItem(RegisteredMailItem mailItem) {
        if (!mailItems.contains(mailItem)) {
            mailItems.add(mailItem);
            return true;
        }
        return false;
    }

    /**
     * Removes a mail item from this inhabitant.
     * @param mailItem The mail item to remove.
     * @return true if the mail item was removed successfully, false otherwise.
     */
    public boolean removeMailItem(RegisteredMailItem mailItem) {
        if (mailItems.contains(mailItem)) {
            mailItems.remove(mailItem);
            return true;
        }
        return false;
    }
}

/**
 * Represents a mailman with a geographical area and a list of mail deliveries.
 */
 class Mailman {
    private GeographicalArea geographicalArea;
    private List<RegisteredMailItem> deliveries;

    public Mailman(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
        this.deliveries = new ArrayList<>();
    }

    /**
     * Retrieves the geographical area associated with this mailman.
     * @return The geographical area.
     */
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    /**
     * Retrieves all mail deliveries for this mailman.
     * @return A list of mail deliveries.
     */
    public List<RegisteredMailItem> getDeliveries() {
        return new ArrayList<>(deliveries);
    }

    /**
     * Assigns a mail item to this mailman.
     * @param mailItem The mail item to assign.
     * @return true if the mail item was assigned successfully, false otherwise.
     */
    public boolean assignMail(RegisteredMailItem mailItem) {
        if (!deliveries.contains(mailItem)) {
            deliveries.add(mailItem);
            return true;
        }
        return false;
    }

    /**
     * Reassigns a mail item to another mailman.
     * @param mailItem The mail item to reassign.
     * @param newMailman The new mailman to assign the mail item to.
     * @return true if the mail item was reassigned successfully, false otherwise.
     */
    public boolean reassignMail(RegisteredMailItem mailItem, Mailman newMailman) {
        if (deliveries.contains(mailItem)) {
            deliveries.remove(mailItem);
            return newMailman.assignMail(mailItem);
        }
        return false;
    }

    /**
     * Removes this mailman from the geographical area.
     * @return true if the mailman was removed successfully, false otherwise.
     */
    public boolean removeMailman() {
        if (geographicalArea.getMailmen().contains(this)) {
            geographicalArea.removeMailman(this);
            return true;
        }
        return false;
    }
}

/**
 * Represents a registered mail item (either letter or parcel) with an addressee and a mailman.
 */
 class RegisteredMailItem {
    private Inhabitant addressee;
    private Mailman mailman;

public RegisteredMailItem() {
        this.mailman = null;
    }
    public RegisteredMailItem(Inhabitant addressee) {
        this.addressee = addressee;
        this.mailman = null;
    }

    /**
     * Retrieves the addressee of this mail item.
     * @return The addressee.
     */
    public Inhabitant getAddressee() {
        return addressee;
    }

    /**
     * Retrieves the mailman assigned to this mail item.
     * @return The mailman.
     */
    public Mailman getMailman() {
        return mailman;
    }

    /**
     * Assigns a mailman to this mail item.
     * @param mailman The mailman to assign.
     * @return true if the mailman was assigned successfully, false otherwise.
     */
    public boolean setMailman(Mailman mailman) {
        if (this.mailman == null) {
            this.mailman = mailman;
            return true;
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:28:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
