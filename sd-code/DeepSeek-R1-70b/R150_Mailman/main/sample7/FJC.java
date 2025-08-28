import java.util.ArrayList;
import java.util.List;

class MailItem {
    private int id;
    private String type;
    private Inhabitant addressee;
    private Mailman assignedMailman;

public MailItem() {
        this.assignedMailman = null;
    }
    public MailItem(int id, String type, Inhabitant addressee) {
        this.id = id;
        this.type = type;
        this.addressee = addressee;
        this.assignedMailman = null;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Inhabitant getAddressee() { return addressee; }
    public void setAddressee(Inhabitant addressee) { this.addressee = addressee; }

    public Mailman getAssignedMailman() { return assignedMailman; }
    public void setAssignedMailman(Mailman assignedMailman) { this.assignedMailman = assignedMailman; }
}

class Mailman {
    private String name;
    private GeographicalArea area;

public Mailman() {
        this.area = null;
    }
    public Mailman(String name) {
        this.name = name;
        this.area = null;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public GeographicalArea getArea() { return area; }
    public void setArea(GeographicalArea area) { this.area = area; }
}

class Inhabitant {
    private String name;
    private GeographicalArea area;

public Inhabitant() {
        this.area = null;
    }
    public Inhabitant(String name) {
        this.name = name;
        this.area = null;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public GeographicalArea getArea() { return area; }
    public void setArea(GeographicalArea area) { this.area = area; }
}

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

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Mailman> getMailmen() { return mailmen; }
    public void setMailmen(List<Mailman> mailmen) { this.mailmen = mailmen; }

    public List<Inhabitant> getInhabitants() { return inhabitants; }
    public void setInhabitants(List<Inhabitant> inhabitants) { this.inhabitants = inhabitants; }

    public List<MailItem> getMailItems() { return mailItems; }
    public void setMailItems(List<MailItem> mailItems) { this.mailItems = mailItems; }

    /**
     * Assigns a specific mailman to deliver a registered inhabitant's mail item.
     * The mailman and the inhabitant must belong to the same geographical area.
     * The mail item must not already be assigned to another mailman.
     *
     * @param mail     The mail item to assign.
     * @param mailman  The mailman to assign it to.
     * @return true if assignment is successful, false otherwise.
     */
    public boolean assignMailman(MailItem mail, Mailman mailman) {
        if (!this.mailItems.contains(mail)) {
            return false;
        }
        if (!this.inhabitants.contains(mail.getAddressee())) {
            return false;
        }
        if (!this.mailmen.contains(mailman)) {
            return false;
        }
        if (mail.getAssignedMailman() != null) {
            return false;
        }
        mail.setAssignedMailman(mailman);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries for this geographical area,
     * along with the responsible mailman and the addressees.
     *
     * @return A list of MailItem objects representing the deliveries.
     */
    public List<MailItem> getDeliveries() {
        List<MailItem> deliveries = new ArrayList<>();
        for (MailItem mail : this.mailItems) {
            if (mail.getAssignedMailman() != null) {
                deliveries.add(mail);
            }
        }
        return deliveries;
    }

    /**
     * Adds a new inhabitant to this geographical area.
     *
     * @param inhabitant The inhabitant to add.
     * @return true if the addition is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (this.inhabitants.contains(inhabitant)) {
            return false;
        }
        this.inhabitants.add(inhabitant);
        inhabitant.setArea(this);
        return true;
    }

    /**
     * Removes an inhabitant from this geographical area and deletes any
     * registered mail assigned to them.
     *
     * @param inhabitant The inhabitant to remove.
     * @return true if the removal is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!this.inhabitants.remove(inhabitant)) {
            return false;
        }
        inhabitant.setArea(null);
        List<MailItem> toRemove = new ArrayList<>();
        for (MailItem mail : this.mailItems) {
            if (mail.getAddressee().equals(inhabitant) && mail.getAssignedMailman() != null) {
                toRemove.add(mail);
            }
        }
        this.mailItems.removeAll(toRemove);
        return true;
    }

    /**
     * Adds a mailman to this geographical area if not already present.
     *
     * @param mailman The mailman to add.
     * @return true if the addition is successful, false otherwise.
     */
    public boolean addMailman(Mailman mailman) {
        if (this.mailmen.contains(mailman)) {
            return false;
        }
        this.mailmen.add(mailman);
        mailman.setArea(this);
        return true;
    }

    /**
     * Removes a mailman from this geographical area, specifying another
     * mailman to take over the deliveries. The area must retain at least one
     * mailman.
     *
     * @param mailmanToRemove The mailman to remove.
     * @param replacement     The mailman taking over deliveries.
     * @return true if removal is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman replacement) {
        if (this.mailmen.size() == 1) {
            return false;
        }
        if (!this.mailmen.contains(replacement)) {
            return false;
        }
        if (!this.mailmen.contains(mailmanToRemove)) {
            return false;
        }
        if (mailmanToRemove.equals(replacement)) {
            return false;
        }
        this.mailmen.remove(mailmanToRemove);
        for (MailItem mail : this.mailItems) {
            if (mail.getAssignedMailman() == mailmanToRemove) {
                mail.setAssignedMailman(replacement);
            }
        }
        return true;
    }

    /**
     * Lists all registered mail items directed to a specified inhabitant.
     *
     * @param inhabitant The inhabitant to find mail for.
     * @return A list of MailItem objects, or null if none exist.
     */
    public List<MailItem> getMailForInhabitant(Inhabitant inhabitant) {
        List<MailItem> result = new ArrayList<>();
        for (MailItem mail : this.mailItems) {
            if (mail.getAddressee().equals(inhabitant)) {
                result.add(mail);
            }
        }
        return result.isEmpty() ? null : result;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:06:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
