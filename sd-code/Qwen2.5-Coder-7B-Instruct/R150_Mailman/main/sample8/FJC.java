import java.util.*;

/**
 * Represents an inhabitant with a geographical area and a list of registered mail items.
 */
 class Inhabitant {
    private String name;
    private GeographicalArea area;
    private List<RegisteredMail> registeredMailItems;

public Inhabitant() {
        this.registeredMailItems = new ArrayList<>();
    }
    public Inhabitant(String name, GeographicalArea area) {
        this.name = name;
        this.area = area;
        this.registeredMailItems = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    public List<RegisteredMail> getRegisteredMailItems() {
        return registeredMailItems;
    }

    public void setRegisteredMailItems(List<RegisteredMail> registeredMailItems) {
        this.registeredMailItems = registeredMailItems;
    }

    public void addMailItem(RegisteredMail mailItem) {
        registeredMailItems.add(mailItem);
    }

    public boolean removeMailItem(RegisteredMail mailItem) {
        return registeredMailItems.remove(mailItem);
    }
}

/**
 * Represents a geographical area with inhabitants and mailmen.
 */
 class GeographicalArea {
    private String name;
    private List<Inhabitant> inhabitants;
    private List<Mailman> mailmen;
    private Map<RegisteredMail, Mailman> mailAssignments;

public GeographicalArea() {
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
        this.mailAssignments = new HashMap<>();
    }
    public GeographicalArea(String name) {
        this.name = name;
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
        this.mailAssignments = new HashMap<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public void setInhabitants(List<Inhabitant> inhabitants) {
        this.inhabitants = inhabitants;
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    public Map<RegisteredMail, Mailman> getMailAssignments() {
        return mailAssignments;
    }

    public void setMailAssignments(Map<RegisteredMail, Mailman> mailAssignments) {
        this.mailAssignments = mailAssignments;
    }

    public boolean assignMailman(RegisteredMail mailItem, Mailman mailman) {
        if (mailItem.getAssignee() != null || mailman.getArea() != this || !this.inhabitants.contains(mailItem.getAddressee())) {
            return false;
        }
        mailItem.setAssignee(mailman);
        mailAssignments.put(mailItem, mailman);
        return true;
    }

    public List<RegisteredMail> getDeliveriesForArea() {
        return new ArrayList<>(mailAssignments.keySet());
    }

    public boolean addInhabitant(Inhabitant inhabitant) {
        if (!this.inhabitants.contains(inhabitant)) {
            this.inhabitants.add(inhabitant);
            inhabitant.setArea(this);
            return true;
        }
        return false;
    }

    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (this.inhabitants.contains(inhabitant)) {
            this.inhabitants.remove(inhabitant);
            inhabitant.setArea(null);
            for (RegisteredMail mailItem : inhabitant.getRegisteredMailItems()) {
                this.mailAssignments.remove(mailItem);
                mailItem.setAssignee(null);
            }
            return true;
        }
        return false;
    }

    public boolean addMailman(Mailman mailman) {
        if (!this.mailmen.contains(mailman)) {
            this.mailmen.add(mailman);
            mailman.setArea(this);
            return true;
        }
        return false;
    }

    public boolean removeMailman(Mailman mailman) {
        if (this.mailmen.contains(mailman)) {
            if (this.mailmen.size() <= 1) {
                return false;
            }
            this.mailmen.remove(mailman);
            mailman.setArea(null);
            Mailman newMailman = this.mailmen.get(0);
            for (RegisteredMail mailItem : mailAssignments.keySet()) {
                if (mailAssignments.get(mailItem) == mailman) {
                    this.mailAssignments.put(mailItem, newMailman);
                    mailItem.setAssignee(newMailman);
                }
            }
            return true;
        }
        return false;
    }
}

/**
 * Represents a mailman with a geographical area and a list of assigned mail items.
 */
 class Mailman {
    private String name;
    private GeographicalArea area;
    private List<RegisteredMail> assignedMailItems;

public Mailman() {
        this.assignedMailItems = new ArrayList<>();
    }
    public Mailman(String name, GeographicalArea area) {
        this.name = name;
        this.area = area;
        this.assignedMailItems = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    public List<RegisteredMail> getAssignedMailItems() {
        return assignedMailItems;
    }

    public void setAssignedMailItems(List<RegisteredMail> assignedMailItems) {
        this.assignedMailItems = assignedMailItems;
    }

    public boolean addMailItem(RegisteredMail mailItem) {
        if (!this.assignedMailItems.contains(mailItem)) {
            this.assignedMailItems.add(mailItem);
            return true;
        }
        return false;
    }

    public boolean removeMailItem(RegisteredMail mailItem) {
        if (this.assignedMailItems.contains(mailItem)) {
            this.assignedMailItems.remove(mailItem);
            return true;
        }
        return false;
    }
}

/**
 * Represents a registered mail item with a sender, addressee, and assignee.
 */
public abstract class RegisteredMail {
    private Inhabitant sender;
    private Inhabitant addressee;
    private Mailman assignee;

public RegisteredMail() {
        this.assignee = null;
    }
    public RegisteredMail(Inhabitant sender, Inhabitant addressee) {
        this.sender = sender;
        this.addressee = addressee;
        this.assignee = null;
    }

    // Getters and Setters
    public Inhabitant getSender() {
        return sender;
    }

    public void setSender(Inhabitant sender) {
        this.sender = sender;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }

    public Mailman getAssignee() {
        return assignee;
    }

    public void setAssignee(Mailman assignee) {
        this.assignee = assignee;
    }

    public abstract String getType();
}

/**
 * Represents a letter, a type of registered mail item.
 */
 class Letter extends RegisteredMail {
public Letter() {
    }
    public Letter(Inhabitant sender, Inhabitant addressee) {
        super(sender, addressee);
    }

    @Override
    public String getType() {
        return "Letter";
    }
}

/**
 * Represents a parcel, a type of registered mail item.
 */
 class Parcel extends RegisteredMail {
public Parcel() {
    }
    public Parcel(Inhabitant sender, Inhabitant addressee) {
        super(sender, addressee);
    }

    @Override
    public String getType() {
        return "Parcel";
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:08:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample8\src\FJC.java:223: 错误: 类 RegisteredMail 是公共的, 应在名为 RegisteredMail.java 的文件中声明
public abstract class RegisteredMail {
                ^
1 个错误
=== END COMPILE LOG ===*/
public RegisteredMail() {
}
