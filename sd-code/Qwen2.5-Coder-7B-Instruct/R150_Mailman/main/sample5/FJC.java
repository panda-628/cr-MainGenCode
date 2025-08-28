import java.util.ArrayList;
import java.util.List;

/**
 * Represents a geographical area with mailmen and inhabitants.
 */
 class GeographicalArea {
    private String name;
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private List<MailItem> mailItems = new ArrayList<>();

    /**
     * Adds a mailman to the geographical area.
     * @param mailman The mailman to add.
     * @return true if the mailman is added successfully, false otherwise.
     */
public GeographicalArea() {
    }
    public boolean addMailman(Mailman mailman) {
        if (mailman == null || mailmen.contains(mailman)) {
            return false;
        }
        mailmen.add(mailman);
        return true;
    }

    /**
     * Removes a mailman from the geographical area.
     * @param mailman The mailman to remove.
     * @return true if the mailman is removed successfully, false otherwise.
     */
    public boolean removeMailman(Mailman mailman) {
        if (mailman == null || !mailmen.contains(mailman) || mailmen.size() == 1) {
            return false;
        }
        mailmen.remove(mailman);
        mailman.setGeographicalArea(null);
        return true;
    }

    /**
     * Adds an inhabitant to the geographical area.
     * @param inhabitant The inhabitant to add.
     */
    public void addInhabitant(Inhabitant inhabitant) {
        if (inhabitant != null && !inhabitants.contains(inhabitant)) {
            inhabitants.add(inhabitant);
            inhabitant.setAddress(this);
        }
    }

    /**
     * Removes an inhabitant from the geographical area.
     * @param inhabitant The inhabitant to remove.
     * @return true if the inhabitant is removed successfully, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitant == null || !inhabitants.contains(inhabitant)) {
            return false;
        }
        inhabitants.remove(inhabitant);
        inhabitant.setAddress(null);
        mailItems.removeIf(mailItem -> mailItem.getAddressee() == inhabitant);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries for the geographical area.
     * @return A list of mail items.
     */
    public List<MailItem> getMailItems() {
        return new ArrayList<>(mailItems);
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Mailman> getMailmen() {
        return new ArrayList<>(mailmen);
    }

    public List<Inhabitant> getInhabitants() {
        return new ArrayList<>(inhabitants);
    }
}

/**
 * Represents an inhabitant with a geographical address.
 */
 class Inhabitant {
    private GeographicalArea address;
    private List<MailItem> mailItems = new ArrayList<>();

    /**
     * Getter for the geographical address.
     * @return The geographical area.
     */
public Inhabitant() {
    }
    public GeographicalArea getAddress() {
        return address;
    }

    /**
     * Setter for the geographical address.
     * @param address The geographical area.
     */
    public void setAddress(GeographicalArea address) {
        this.address = address;
    }

    /**
     * Retrieves all mail items directed to the inhabitant.
     * @return A list of mail items.
     */
    public List<MailItem> getMailItems() {
        return new ArrayList<>(mailItems);
    }

    // Getters and setters
    public void setMailItems(List<MailItem> mailItems) {
        this.mailItems = mailItems;
    }
}

/**
 * Represents a mailman assigned to a geographical area.
 */
 class Mailman {
    private GeographicalArea geographicalArea;
    private List<MailItem> mailItems = new ArrayList<>();

    /**
     * Getter for the geographical area.
     * @return The geographical area.
     */
public Mailman() {
    }
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    /**
     * Setter for the geographical area.
     * @param geographicalArea The geographical area.
     */
    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    /**
     * Retrieves all mail items assigned to the mailman.
     * @return A list of mail items.
     */
    public List<MailItem> getMailItems() {
        return new ArrayList<>(mailItems);
    }

    /**
     * Assigns a mail item to the mailman.
     * @param mailItem The mail item to assign.
     */
    public void assignMailItem(MailItem mailItem) {
        if (mailItem != null && !mailItems.contains(mailItem)) {
            mailItems.add(mailItem);
            mailItem.setMailman(this);
        }
    }

    /**
     * Removes a mail item from the mailman's list.
     * @param mailItem The mail item to remove.
     */
    public void removeMailItem(MailItem mailItem) {
        if (mailItem != null && mailItems.contains(mailItem)) {
            mailItems.remove(mailItem);
            mailItem.setMailman(null);
        }
    }

    // Getters and setters
    public List<MailItem> getMailItems() {
        return new ArrayList<>(mailItems);
    }

    public void setMailItems(List<MailItem> mailItems) {
        this.mailItems = mailItems;
    }
}

/**
 * Represents a mail item with an addressee and a mailman.
 */
public abstract class MailItem {
    private Inhabitant addressee;
    private Mailman mailman;

    /**
     * Getter for the addressee.
     * @return The addressee.
     */
public MailItem() {
    }
    public Inhabitant getAddressee() {
        return addressee;
    }

    /**
     * Setter for the addressee.
     * @param addressee The addressee.
     */
    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }

    /**
     * Getter for the mailman.
     * @return The mailman.
     */
    public Mailman getMailman() {
        return mailman;
    }

    /**
     * Setter for the mailman.
     * @param mailman The mailman.
     */
    public void setMailman(Mailman mailman) {
        this.mailman = mailman;
    }

    /**
     * Checks if the mail item is already assigned to a mailman.
     * @return true if assigned, false otherwise.
     */
    public abstract boolean isAssigned();
}

/**
 * Represents a letter as a type of mail item.
 */
 class Letter extends MailItem {
    @Override
public Letter() {
    }
    public boolean isAssigned() {
        return getMailman() != null;
    }
}

/**
 * Represents a parcel as a type of mail item.
 */
 class Parcel extends MailItem {
    @Override
public Parcel() {
    }
    public boolean isAssigned() {
        return getMailman() != null;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:08:56
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample5\src\FJC.java:195: 错误: 类 MailItem 是公共的, 应在名为 MailItem.java 的文件中声明
public abstract class MailItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample5\src\FJC.java:183: 错误: 已在类 Mailman中定义了方法 getMailItems()
public MailItem() {
    }
    public List<MailItem> getMailItems() {
                          ^
2 个错误
=== END COMPILE LOG ===*/
