import java.util.*;

/**
 * Represents a geographical area with inhabitants and mailmen.
 */
 class GeographicalArea {
    private String name;
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private List<Mailman> mailmen = new ArrayList<>();
    private Map<Mailman, List<MailItem>> mailDeliveries = new HashMap<>();

    /**
     * Assigns a mailman to deliver mail for an inhabitant.
     * @param mailman The mailman to assign.
     * @param inhabitant The inhabitant to receive the mail.
     * @return true if the assignment is successful; otherwise, false.
     */
public GeographicalArea() {
    }
    public boolean assignMailman(Mailman mailman, Inhabitant inhabitant) {
        if (!inhabitant.getGeographicalArea().equals(this) || mailDeliveries.get(mailman) != null) {
            return false;
        }
        mailDeliveries.putIfAbsent(mailman, new ArrayList<>());
        if (mailDeliveries.get(mailman).stream().anyMatch(item -> item.getAddressee().equals(inhabitant))) {
            return false;
        }
        mailDeliveries.get(mailman).add(inhabitant.receiveMail());
        return true;
    }

    /**
     * Retrieves all mail deliveries for a given area.
     * @param area The geographical area.
     * @return A list of mail deliveries.
     */
    public List<MailItem> getMailDeliveries(String area) {
        if (area.equals(this.name)) {
            List<MailItem> allDeliveries = new ArrayList<>();
            for (List<MailItem> deliveries : mailDeliveries.values()) {
                allDeliveries.addAll(deliveries);
            }
            return allDeliveries;
        }
        return Collections.emptyList();
    }

    /**
     * Adds an inhabitant to the geographical area.
     * @param inhabitant The inhabitant to add.
     * @return true if the operation is successful; false otherwise.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.stream().anyMatch(i -> i.equals(inhabitant))) {
            inhabitants.add(inhabitant);
            inhabitant.setGeographicalArea(this);
            return true;
        }
        return false;
    }

    /**
     * Removes an inhabitant and deletes their mail.
     * @param inhabitant The inhabitant to remove.
     * @return true if the operation is successful; false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.remove(inhabitant)) {
            inhabitant.setGeographicalArea(null);
            mailDeliveries.values().forEach(deliveries -> deliveries.removeIf(item -> item.getAddressee().equals(inhabitant)));
            return true;
        }
        return false;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Inhabitant> getInhabitants() {
        return Collections.unmodifiableList(inhabitants);
    }

    public List<Mailman> getMailmen() {
        return Collections.unmodifiableList(mailmen);
    }

    public Map<Mailman, List<MailItem>> getMailDeliveries() {
        return Collections.unmodifiableMap(mailDeliveries);
    }
}

/**
 * Represents an inhabitant associated with a geographical area.
 */
 class Inhabitant {
    private GeographicalArea geographicalArea;
    private List<MailItem> receivedMail = new ArrayList<>();

    /**
     * Receives a mail item.
     * @param mailItem The mail item to receive.
     * @return The received mail item.
     */
public Inhabitant() {
    }
    public MailItem receiveMail(MailItem mailItem) {
        receivedMail.add(mailItem);
        return mailItem;
    }

    // Getters and Setters
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    public List<MailItem> getReceivedMail() {
        return Collections.unmodifiableList(receivedMail);
    }
}

/**
 * Represents a mailman associated with a geographical area.
 */
 class Mailman {
    private GeographicalArea geographicalArea;
    private List<MailItem> assignedMail = new ArrayList<>();

    /**
     * Adds mail to the mailman's responsibility.
     * @param mailItem The mail item to add.
     * @return true if the operation is successful; false otherwise.
     */
public Mailman() {
    }
    public boolean addMail(MailItem mailItem) {
        if (!assignedMail.contains(mailItem)) {
            assignedMail.add(mailItem);
            return true;
        }
        return false;
    }

    /**
     * Removes mail from the mailman's responsibility.
     * @param mailItem The mail item to remove.
     * @return true if the operation is successful; false otherwise.
     */
    public boolean removeMail(MailItem mailItem) {
        if (assignedMail.remove(mailItem)) {
            return true;
        }
        return false;
    }

    /**
     * Reassigns all mail before removing the mailman.
     * @param newMailman The new mailman to take over.
     * @return true if the operation is successful; false otherwise.
     */
    public boolean reassignMail(Mailman newMailman) {
        if (newMailman.getGeographicalArea().equals(this.geographicalArea)) {
            newMailman.assignedMail.addAll(assignedMail);
            assignedMail.clear();
            return true;
        }
        return false;
    }

    // Getters and Setters
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    public List<MailItem> getAssignedMail() {
        return Collections.unmodifiableList(assignedMail);
    }
}

/**
 * Represents a mail item with an addressee.
 */
public abstract class MailItem {
    private Inhabitant addressee;

    /**
     * Constructor to initialize mail items with an addressee.
     * @param addressee The addressee of the mail item.
     */
public MailItem() {
    }
    public MailItem(Inhabitant addressee) {
        this.addressee = addressee;
    }

    /**
     * Returns the addressee of the mail item.
     * @return The addressee.
     */
    public Inhabitant getAddressee() {
        return addressee;
    }

    // Getters and Setters
    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }
}

/**
 * Represents a letter, a type of mail item.
 */
 class Letter extends MailItem {
    /**
     * Constructor to initialize a letter with an addressee.
     * @param addressee The addressee of the letter.
     */
public Letter() {
    }
    public Letter(Inhabitant addressee) {
        super(addressee);
    }
}

/**
 * Represents a parcel, a type of mail item.
 */
 class Parcel extends MailItem {
    /**
     * Constructor to initialize a parcel with an addressee.
     * @param addressee The addressee of the parcel.
     */
public Parcel() {
    }
    public Parcel(Inhabitant addressee) {
        super(addressee);
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:08:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample6\src\FJC.java:190: 错误: 类 MailItem 是公共的, 应在名为 MailItem.java 的文件中声明
public abstract class MailItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample6\src\FJC.java:26: 错误: 无法将类 Inhabitant中的方法 receiveMail应用到给定类型;
        mailDeliveries.get(mailman).add(inhabitant.receiveMail());
                                                  ^
  需要: MailItem
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
2 个错误
=== END COMPILE LOG ===*/
public MailItem() {
}
