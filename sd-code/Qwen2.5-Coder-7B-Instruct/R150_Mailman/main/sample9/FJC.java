import java.util.ArrayList;
import java.util.List;

/**
 * Represents a geographical area with inhabitants and mailmen.
 */
 class GeographicalArea {
    private List<Mailman> mailmen;
    private List<Inhabitant> inhabitants;
    private List<MailItem> mailItems;

    public GeographicalArea() {
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
        this.mailItems = new ArrayList<>();
    }

    /**
     * Adds a mailman to the area if they are not already assigned.
     * @param mailman The mailman to add.
     * @return true if the mailman is added successfully, false otherwise.
     */
    public boolean addMailman(Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            mailmen.add(mailman);
            return true;
        }
        return false;
    }

    /**
     * Removes a mailman and reassigns their deliveries to another mailman if possible.
     * @param mailman The mailman to remove.
     * @param replacement The mailman to take over deliveries.
     * @return true if the mailman is removed successfully, false otherwise.
     */
    public boolean removeMailman(Mailman mailman, Mailman replacement) {
        if (mailmen.remove(mailman) && replacement != null) {
            for (MailItem mailItem : mailItems) {
                if (mailItem.getMailman() == mailman) {
                    mailItem.setMailman(replacement);
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Adds an inhabitant to the area.
     * @param inhabitant The inhabitant to add.
     * @return true if the inhabitant is added successfully, false otherwise.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            inhabitants.add(inhabitant);
            return true;
        }
        return false;
    }

    /**
     * Removes an inhabitant and deletes their assigned mail items.
     * @param inhabitant The inhabitant to remove.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.remove(inhabitant)) {
            mailItems.removeIf(mailItem -> mailItem.getInhabitant() == inhabitant);
            return true;
        }
        return false;
    }

    /**
     * Returns all mail items directed to the given inhabitant.
     * @param inhabitant The inhabitant to filter by.
     * @return List of mail items directed to the given inhabitant.
     */
    public List<MailItem> getMailItemsForInhabitant(Inhabitant inhabitant) {
        List<MailItem> items = new ArrayList<>();
        for (MailItem mailItem : mailItems) {
            if (mailItem.getInhabitant() == inhabitant) {
                items.add(mailItem);
            }
        }
        return items;
    }

    // Getters and setters
    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public void setInhabitants(List<Inhabitant> inhabitants) {
        this.inhabitants = inhabitants;
    }

    public List<MailItem> getMailItems() {
        return mailItems;
    }

    public void setMailItems(List<MailItem> mailItems) {
        this.mailItems = mailItems;
    }
}

/**
 * Represents an inhabitant who lives in a geographical area and can receive mail.
 */
 class Inhabitant {
    private GeographicalArea geographicalArea;

public Inhabitant() {
    }
    public Inhabitant(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    /**
     * Returns the geographical area the inhabitant belongs to.
     * @return The geographical area.
     */
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    // Getters and setters
}

/**
 * Represents a mailman who delivers mail to inhabitants within a geographical area.
 */
 class Mailman {
    private GeographicalArea geographicalArea;
    private List<MailItem> mailItems;

public Mailman() {
        this.mailItems = new ArrayList<>();
    }
    public Mailman(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
        this.mailItems = new ArrayList<>();
    }

    /**
     * Returns the geographical area the mailman is assigned to.
     * @return The geographical area.
     */
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    /**
     * Returns a list of mail items the mailman is responsible for.
     * @return List of mail items.
     */
    public List<MailItem> getMailItems() {
        return mailItems;
    }

    /**
     * Assigns a mail item to the mailman if the inhabitant is in the mailman's area and the mail item is not already assigned.
     * @param inhabitant The addressee of the mail item.
     * @param mailItem The mail item to assign.
     * @return true if the assignment is successful, false otherwise.
     */
    public boolean assignMailItem(Inhabitant inhabitant, MailItem mailItem) {
        if (inhabitant.getGeographicalArea() == this.geographicalArea && mailItem.getMailman() == null) {
            mailItem.setMailman(this);
            mailItems.add(mailItem);
            return true;
        }
        return false;
    }

    // Getters and setters
}

/**
 * Represents a generic mail item, with subclasses Letter and Parcel.
 */
abstract public class MailItem {
    private Inhabitant inhabitant;
    private Mailman mailman;

public MailItem() {
    }
    public MailItem(Inhabitant inhabitant) {
        this.inhabitant = inhabitant;
    }

    /**
     * Returns the addressee of the mail item.
     * @return The addressee.
     */
    public Inhabitant getInhabitant() {
        return inhabitant;
    }

    /**
     * Returns the mailman responsible for the mail item.
     * @return The mailman.
     */
    public Mailman getMailman() {
        return mailman;
    }

    /**
     * Assigns the mail item to a new mailman.
     * @param mailman The new mailman.
     */
    public void setMailman(Mailman mailman) {
        this.mailman = mailman;
    }

    // Getters and setters
}

/**
 * Represents a letter, a subclass of MailItem.
 */
 class Letter extends MailItem {
    private String content;

public Letter() {
    }
    public Letter(Inhabitant inhabitant, String content) {
        super(inhabitant);
        this.content = content;
    }

    // Getters and setters
}

/**
 * Represents a parcel, a subclass of MailItem.
 */
 class Parcel extends MailItem {
    private double weight;

public Parcel() {
    }
    public Parcel(Inhabitant inhabitant, double weight) {
        super(inhabitant);
        this.weight = weight;
    }

    // Getters and setters
}
/*=== COMPILE LOG ===
2025-06-30 00:08:56
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample9\src\FJC.java:186: 错误: 类 MailItem 是公共的, 应在名为 MailItem.java 的文件中声明
abstract public class MailItem {
                ^
1 个错误
=== END COMPILE LOG ===*/
public MailItem() {
}
