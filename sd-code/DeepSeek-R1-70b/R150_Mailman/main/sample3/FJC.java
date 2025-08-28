import java.util.ArrayList;
import java.util.List;

/**
 * Represents a geographical area with mailmen and inhabitants.
 */
class GeographicalArea {
    private String name;
    private List<Mailman> mailmen;
    private List<Inhabitant> inhabitants;

public GeographicalArea() {
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
    }
    public GeographicalArea(String name) {
        this.name = name;
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    /**
     * Adds a mailman to this area if not already present.
     * @param mailman Mailman to add
     * @return True if added successfully
     */
    public boolean addMailman(Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            mailmen.add(mailman);
            mailman.addArea(this);
            return true;
        }
        return false;
    }

    /**
     * Removes a mailman from this area, transferring deliveries if necessary.
     * @param mailmanToRemove Mailman to remove
     * @param replacementMailman Mailman to take over deliveries
     * @return True if removal was successful
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman replacementMailman) {
        if (mailmen.size() == 1) {
            return false; // Cannot remove last mailman
        }
        if (!mailmen.contains(mailmanToRemove)) {
            return false;
        }
        if (replacementMailman == null || !mailmen.contains(replacementMailman)) {
            return false;
        }

        mailmanToRemove.removeArea(this);
        mailmen.remove(mailmanToRemove);

        // Transfer all deliveries to replacementMailman
        for (RegisteredMail mail : mailmanToRemove.getDeliveries()) {
            if (mail.getMailman() == mailmanToRemove) {
                mail.assignDelivery(replacementMailman);
            }
        }

        return true;
    }

    /**
     * Adds an inhabitant to this area.
     * @param inhabitant Inhabitant to add
     * @return True if added successfully
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            inhabitants.add(inhabitant);
            inhabitant.setArea(this);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries in this area.
     * @return List of RegisteredMail objects
     */
    public List<RegisteredMail> retrieveDeliveries() {
        List<RegisteredMail> deliveries = new ArrayList<>();
        for (Mailman mailman : mailmen) {
            for (RegisteredMail mail : mailman.getDeliveries()) {
                if (mail.getMailman() != null && mail.getMailman().getAreas().contains(this)) {
                    deliveries.add(mail);
                }
            }
        }
        return deliveries;
    }
}

/**
 * Represents a mailman delivering mail in one or more areas.
 */
class Mailman {
    private String name;
    private List<GeographicalArea> areas;
    private List<RegisteredMail> deliveries;

public Mailman() {
        this.areas = new ArrayList<>();
        this.deliveries = new ArrayList<>();
    }
    public Mailman(String name) {
        this.name = name;
        this.areas = new ArrayList<>();
        this.deliveries = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<GeographicalArea> getAreas() {
        return areas;
    }

    public List<RegisteredMail> getDeliveries() {
        return deliveries;
    }

    public void addArea(GeographicalArea area) {
        if (!areas.contains(area)) {
            areas.add(area);
        }
    }

    public void removeArea(GeographicalArea area) {
        areas.remove(area);
    }

    public void addDelivery(RegisteredMail mail) {
        if (!deliveries.contains(mail)) {
            deliveries.add(mail);
        }
    }

    public void removeDelivery(RegisteredMail mail) {
        deliveries.remove(mail);
    }
}

/**
 * Represents an inhabitant living in a specific area.
 */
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

    public String getName() {
        return name;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    /**
     * Removes this inhabitant from their current area and deletes their assigned mail.
     * @return True if removal was successful
     */
    public boolean removeFromArea() {
        if (area != null) {
            area.getInhabitants().remove(this);
            area = null;

            // Delete registered mail where this inhabitant is the addressee
            for (RegisteredMail mail : new ArrayList<>(MailItem.getAllMailItems())) {
                if (mail.getAddressee() == this && mail.getMailman() != null) {
                    mail.deleteDelivery();
                }
            }
            return true;
        }
        return false;
    }
}

/**
 * Base class for all mail items.
 */
abstract class MailItem {
    private static List<MailItem> allMailItems = new ArrayList<>();
    private Inhabitant addressee;

public MailItem() {
    }
    public MailItem(Inhabitant addressee) {
        this.addressee = addressee;
        allMailItems.add(this);
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public static List<MailItem> getAllMailItems() {
        return allMailItems;
    }
}

/**
 * Represents a registered mail item that needs to be delivered.
 */
class RegisteredMail extends MailItem {
    private Mailman mailman;
    private DeliveryStatus status;

public RegisteredMail() {
        this.mailman = null;
        this.status = DeliveryStatus.PENDING;
    }
    public RegisteredMail(Inhabitant addressee) {
        super(addressee);
        this.mailman = null;
        this.status = DeliveryStatus.PENDING;
    }

    public Mailman getMailman() {
        return mailman;
    }

    public DeliveryStatus getStatus() {
        return status;
    }

    /**
     * Assigns delivery to a mailman in the same area as the addressee.
     * @param mailman Mailman to assign
     * @return True if assignment was successful
     */
    public boolean assignDelivery(Mailman mailman) {
        if (this.mailman != null) {
            return false; // Already assigned
        }
        if (mailman == null) {
            return false;
        }
        Inhabitant addressee = getAddressee();
        if (addressee.getArea() == null || !mailman.getAreas().contains(addressee.getArea())) {
            return false;
        }

        this.mailman = mailman;
        this.status = DeliveryStatus.ASSIGNED;
        mailman.addDelivery(this);
        return true;
    }

    public void deleteDelivery() {
        if (mailman != null) {
            mailman.removeDelivery(this);
            mailman = null;
            status = DeliveryStatus.DELETED;
        }
    }
}

enum DeliveryStatus {
    PENDING,
    ASSIGNED,
    DELIVERED,
    DELETED
}

 class MailDeliverySystem {
public MailDeliverySystem() {
    }
    public static void main(String[] args) {
        // Example usage:
        GeographicalArea area = new GeographicalArea("City A");
        Mailman mailman1 = new Mailman("John");
        Mailman mailman2 = new Mailman("Alice");
        Inhabitant inhabitant1 = new Inhabitant("Bob");

        // Add mailman and inhabitant to area
        area.addMailman(mailman1);
        area.addMailman(mailman2);
        area.addInhabitant(inhabitant1);

        // Create mail items
        RegisteredMail mail1 = new RegisteredMail(inhabitant1);
        RegisteredMail mail2 = new RegisteredMail(inhabitant1);

        // Assign deliveries
        mail1.assignDelivery(mailman1);
        mail2.assignDelivery(mailman2);

        // Retrieve deliveries for the area
        List<RegisteredMail> deliveries = area.retrieveDeliveries();
        for (RegisteredMail delivery : deliveries) {
            System.out.println("Mailman: " + delivery.getMailman().getName() +
                             " Addressee: " + delivery.getAddressee().getName() +
                             " Status: " + delivery.getStatus());
        }

        // Remove inhabitant and associated mail
        inhabitant1.removeFromArea();
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:42:28
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample3\src\FJC.java:186: 错误: 不兼容的类型: MailItem无法转换为RegisteredMail
            for (RegisteredMail mail : new ArrayList<>(MailItem.getAllMailItems())) {
                                       ^
1 个错误
=== END COMPILE LOG ===*/
