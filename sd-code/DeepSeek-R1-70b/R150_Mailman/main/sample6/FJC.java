// Define the MailItem class with its type enumeration
class MailItem {
    private Inhabitant addressee;
    private Mailman deliveredBy;
    private MailItemType type;

    // Enumeration for mail item types
 enum MailItemType {
        LETTER,
        PARCEL
    }

    // Constructor
public MailItem() {
        this.deliveredBy = null;
    }
    public MailItem(Inhabitant addressee, MailItemType type) {
        this.addressee = addressee;
        this.type = type;
        this.deliveredBy = null;
        // Add this mail item to the inhabitant's list
        addressee.addMailItem(this);
        // Add to the geographical area's mail items if the inhabitant is assigned to one
        if (addressee.getArea() != null) {
            addressee.getArea().getMailItems().add(this);
        }
    }

    // Getters and setters
    public Inhabitant getAddressee() { return addressee; }
    public Mailman getDeliveredBy() { return deliveredBy; }
    public void setDeliveredBy(Mailman deliveredBy) { this.deliveredBy = deliveredBy; }
    public MailItemType getType() { return type; }
}

// Define the Inhabitant class
class Inhabitant {
    private String name;
    private GeographicalArea area;
    private List<MailItem> mailItems;

public Inhabitant() {
        this.mailItems = new ArrayList<>();
    }
    public Inhabitant(String name) {
        this.name = name;
        this.mailItems = new ArrayList<>();
    }

    // Getters and setters
    public String getName() { return name; }
    public GeographicalArea getArea() { return area; }
    public void setArea(GeographicalArea area) { this.area = area; }
    public List<MailItem> getMailItems() { return mailItems; }

    // Method to add a mail item
    public void addMailItem(MailItem item) {
        mailItems.add(item);
    }

    // Method to retrieve mail items
    public List<MailItem> listMailItems() {
        return mailItems.isEmpty() ? null : new ArrayList<>(mailItems);
    }
}

// Define the Mailman class
class Mailman {
    private String name;
    private List<GeographicalArea> assignedAreas;

public Mailman() {
        this.assignedAreas = new ArrayList<>();
    }
    public Mailman(String name) {
        this.name = name;
        this.assignedAreas = new ArrayList<>();
    }

    // Getters and setters
    public String getName() { return name; }
    public List<GeographicalArea> getAssignedAreas() { return assignedAreas; }
    public void setAssignedAreas(List<GeographicalArea> assignedAreas) {
        this.assignedAreas = assignedAreas;
    }
}

// Define the GeographicalArea class with all required methods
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

    // Getters for accessing internal lists
    public String getName() { return name; }
    public List<Mailman> getMailmen() { return mailmen; }
    public List<Inhabitant> getInhabitants() { return inhabitants; }
    public List<MailItem> getMailItems() { return mailItems; }

    /**
     * Assigns a specific mailman to deliver a registered mail item if conditions are met.
     * 
     * @param item The mail item to be assigned.
     * @param mailman The mailman to assign the item to.
     * @return true if assignment is successful; false otherwise.
     * @throws IllegalArgumentException if parameters are invalid.
     */
    public boolean assignMailItem(MailItem item, Mailman mailman) {
        if (item == null || mailman == null) {
            throw new IllegalArgumentException("Invalid parameters");
        }
        if (!mailmen.contains(mailman)) {
            return false;
        }
        Inhabitant addressee = item.getAddressee();
        if (!inhabitants.contains(addressee)) {
            return false;
        }
        if (item.getDeliveredBy() != null) {
            return false;
        }
        item.setDeliveredBy(mailman);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries in this geographical area.
     * 
     * @return A list of mail items with their assigned mailmen and addressees.
     */
    public List<MailItem> getDeliveries() {
        List<MailItem> deliveries = new ArrayList<>();
        for (MailItem item : mailItems) {
            if (item.getDeliveredBy() != null) {
                deliveries.add(item);
            }
        }
        return deliveries;
    }

    /**
     * Adds a new inhabitant to this geographical area.
     * 
     * @param inhabitant The inhabitant to add.
     * @return true if successful; false if already present.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (inhabitants.contains(inhabitant)) {
            return false;
        }
        inhabitants.add(inhabitant);
        inhabitant.setArea(this);
        return true;
    }

    /**
     * Removes an inhabitant from this geographical area and deletes their assigned mail.
     * 
     * @param inhabitant The inhabitant to remove.
     * @return true if successful; false if not found.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return false;
        }
        inhabitants.remove(inhabitant);
        List<MailItem> toRemove = new ArrayList<>();
        for (MailItem item : mailItems) {
            if (item.getAddressee().equals(inhabitant) && item.getDeliveredBy() != null) {
                toRemove.add(item);
            }
        }
        mailItems.removeAll(toRemove);
        inhabitant.getMailItems().removeAll(toRemove);
        return true;
    }

    /**
     * Adds a mailman to this geographical area if not already assigned.
     * 
     * @param mailman The mailman to add.
     * @return true if successful; false if already present.
     */
    public boolean addMailman(Mailman mailman) {
        if (mailmen.contains(mailman)) {
            return false;
        }
        mailmen.add(mailman);
        mailman.getAssignedAreas().add(this);
        return true;
    }

    /**
     * Removes a mailman from this geographical area, transferring deliveries to another.
     * 
     * @param oldMailman The mailman to remove.
     * @param newMailman The mailman to take over deliveries.
     * @return true if successful; false if conditions are not met.
     */
    public boolean removeMailman(Mailman oldMailman, Mailman newMailman) {
        if (mailmen.size() <= 1) {
            return false;
        }
        if (!mailmen.contains(oldMailman)) {
            return false;
        }
        if (!mailmen.contains(newMailman) || oldMailman.equals(newMailman)) {
            return false;
        }
        for (MailItem item : mailItems) {
            if (item.getDeliveredBy().equals(oldMailman)) {
                item.setDeliveredBy(newMailman);
            }
        }
        mailmen.remove(oldMailman);
        oldMailman.getAssignedAreas().remove(this);
        return true;
    }

    /**
     * Lists all registered mail items directed to a specified inhabitant.
     * 
     * @param inhabitant The inhabitant to list mail for.
     * @return List of mail items or null if none exist.
     */
    public List<MailItem> listMailItemsForInhabitant(Inhabitant inhabitant) {
        List<MailItem> result = new ArrayList<>();
        for (MailItem item : mailItems) {
            if (item.getAddressee().equals(inhabitant)) {
                result.add(item);
            }
        }
        return result.isEmpty() ? null : result;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:49:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:64: 错误: 找不到符号
    private List<GeographicalArea> assignedAreas;
            ^
  符号:   类 List
  位置: 类 Mailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:73: 错误: 找不到符号
    public List<GeographicalArea> getAssignedAreas() { return assignedAreas; }
           ^
  符号:   类 List
  位置: 类 Mailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:74: 错误: 找不到符号
    public void setAssignedAreas(List<GeographicalArea> assignedAreas) {
                                 ^
  符号:   类 List
  位置: 类 Mailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:82: 错误: 找不到符号
    private List<Mailman> mailmen;
            ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:83: 错误: 找不到符号
    private List<Inhabitant> inhabitants;
            ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:84: 错误: 找不到符号
    private List<MailItem> mailItems;
            ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:95: 错误: 找不到符号
    public List<Mailman> getMailmen() { return mailmen; }
           ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:96: 错误: 找不到符号
    public List<Inhabitant> getInhabitants() { return inhabitants; }
           ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:97: 错误: 找不到符号
    public List<MailItem> getMailItems() { return mailItems; }
           ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:130: 错误: 找不到符号
    public List<MailItem> getDeliveries() {
           ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:225: 错误: 找不到符号
    public List<MailItem> listMailItemsForInhabitant(Inhabitant inhabitant) {
           ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:37: 错误: 找不到符号
    private List<MailItem> mailItems;
            ^
  符号:   类 List
  位置: 类 Inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:48: 错误: 找不到符号
    public List<MailItem> getMailItems() { return mailItems; }
           ^
  符号:   类 List
  位置: 类 Inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:56: 错误: 找不到符号
    public List<MailItem> listMailItems() {
           ^
  符号:   类 List
  位置: 类 Inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:41: 错误: 找不到符号
        this.mailItems = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:57: 错误: 找不到符号
        return mailItems.isEmpty() ? null : new ArrayList<>(mailItems);
                                                ^
  符号:   类 ArrayList
  位置: 类 Inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:68: 错误: 找不到符号
        this.assignedAreas = new ArrayList<>();
                                 ^
  符号:   类 ArrayList
  位置: 类 Mailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:88: 错误: 找不到符号
        this.mailmen = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:89: 错误: 找不到符号
        this.inhabitants = new ArrayList<>();
                               ^
  符号:   类 ArrayList
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:90: 错误: 找不到符号
        this.mailItems = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:131: 错误: 找不到符号
        List<MailItem> deliveries = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:131: 错误: 找不到符号
        List<MailItem> deliveries = new ArrayList<>();
                                        ^
  符号:   类 ArrayList
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:166: 错误: 找不到符号
        List<MailItem> toRemove = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:166: 错误: 找不到符号
        List<MailItem> toRemove = new ArrayList<>();
                                      ^
  符号:   类 ArrayList
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:226: 错误: 找不到符号
        List<MailItem> result = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 GeographicalArea
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R150_Mailman_sample6\src\FJC.java:226: 错误: 找不到符号
        List<MailItem> result = new ArrayList<>();
                                    ^
  符号:   类 ArrayList
  位置: 类 GeographicalArea
26 个错误
=== END COMPILE LOG ===*/
