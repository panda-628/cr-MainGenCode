import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Represents a type of registered mail (LETTER or PARCEL).
 */
 enum MailType {
    LETTER,
    PARCEL
}

/**
 * Represents a geographical area with inhabitants and mailmen.
 */
 class GeographicalArea {
    private String areaId;
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private List<Mailman> mailmen = new ArrayList<>();

public GeographicalArea() {
    }
    public GeographicalArea(String areaId) {
        this.areaId = areaId;
    }

    // Getters and setters
    public String getAreaId() {
        return areaId;
    }

    public void setAreaId(String areaId) {
        this.areaId = areaId;
    }

    public List<Inhabitant> getInhabitants() {
        return Collections.unmodifiableList(inhabitants);
    }

    public List<Mailman> getMailmen() {
        return Collections.unmodifiableList(mailmen);
    }

    /**
     * Retrieves all registered mail deliveries for this area.
     * 
     * @return List of mail deliveries with mailman and addressee information.
     */
    public List<RegisteredMail> getDeliveriesForArea() {
        List<RegisteredMail> deliveries = new ArrayList<>();
        for (Inhabitant inhabitant : inhabitants) {
            for (RegisteredMail mail : inhabitant.getMailItems()) {
                if (mail.getMailman() != null) {
                    deliveries.add(mail);
                }
            }
        }
        return deliveries;
    }

    /**
     * Adds a new inhabitant to this geographical area.
     * 
     * @param inhabitant The inhabitant to add
     * @return true if successful, false otherwise
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (inhabitant == null || inhabitants.contains(inhabitant)) {
            return false;
        }
        inhabitants.add(inhabitant);
        inhabitant.setArea(this);
        return true;
    }

    /**
     * Removes an inhabitant from this area and deletes their assigned mail.
     * 
     * @param inhabitant The inhabitant to remove
     * @return true if successful, false otherwise
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitant == null || !inhabitants.contains(inhabitant)) {
            return false;
        }
        
        // Delete assigned mail for this inhabitant
        List<RegisteredMail> mailItems = new ArrayList<>(inhabitant.getMailItems());
        for (RegisteredMail mail : mailItems) {
            if (mail.getMailman() != null) {
                mail.setMailman(null);
                mail.setAddressee(null);
            }
        }
        
        inhabitants.remove(inhabitant);
        inhabitant.setArea(null);
        return true;
    }

    /**
     * Adds a mailman to this area if not already assigned.
     * 
     * @param mailman The mailman to add
     * @return true if successful, false otherwise
     */
    public boolean addMailman(Mailman mailman) {
        if (mailman == null || mailmen.contains(mailman)) {
            return false;
        }
        mailmen.add(mailman);
        mailman.setArea(this);
        return true;
    }

    /**
     * Removes a mailman after reassigning deliveries to another mailman.
     * 
     * @param mailmanToRemove Mailman to be removed
     * @param newMailman Mailman taking over deliveries
     * @return true if successful, false otherwise
     * @throws IllegalArgumentException if invalid parameters provided
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmanToRemove == null || newMailman == null) {
            throw new IllegalArgumentException("Mailmen cannot be null");
        }
        if (!mailmen.contains(mailmanToRemove) || !mailmen.contains(newMailman)) {
            return false;
        }
        if (mailmanToRemove.equals(newMailman)) {
            return false;
        }
        if (mailmen.size() <= 1) {
            return false; // Must keep at least one mailman
        }

        // Reassign deliveries
        for (RegisteredMail mail : new ArrayList<>(mailmanToRemove.getDeliveries())) {
            if (!mail.reassignMailman(newMailman)) {
                return false; // Reassignment failed
            }
        }

        mailmen.remove(mailmanToRemove);
        mailmanToRemove.setArea(null);
        return true;
    }
}

/**
 * Represents a person receiving mail in a geographical area.
 */
 class Inhabitant {
    private String inhabitantId;
    private String name;
    private GeographicalArea area;
    private List<RegisteredMail> mailItems = new ArrayList<>();

    public Inhabitant(String inhabitantId, String name) {
        this.inhabitantId = inhabitantId;
        this.name = name;
    }

    // Getters and setters
    public String getInhabitantId() {
        return inhabitantId;
    }

    public void setInhabitantId(String inhabitantId) {
        this.inhabitantId = inhabitantId;
    }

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

    public List<RegisteredMail> getMailItems() {
        return Collections.unmodifiableList(mailItems);
    }

    void addMailItem(RegisteredMail mail) {
        if (mail != null && !mailItems.contains(mail)) {
            mailItems.add(mail);
        }
    }

    void removeMailItem(RegisteredMail mail) {
        mailItems.remove(mail);
    }

    /**
     * Gets all mail items directed to this inhabitant.
     * 
     * @return List of mail items or null if none exist
     */
    public List<RegisteredMail> getAllMailForInhabitant() {
        if (mailItems.isEmpty()) {
            return null;
        }
        return new ArrayList<>(mailItems);
    }
}

/**
 * Represents a mail carrier assigned to a geographical area.
 */
 class Mailman {
    private String mailmanId;
    private String name;
    private GeographicalArea area;
    private List<RegisteredMail> deliveries = new ArrayList<>();

public Mailman() {
    }
    public Mailman(String mailmanId, String name) {
        this.mailmanId = mailmanId;
        this.name = name;
    }

    // Getters and setters
    public String getMailmanId() {
        return mailmanId;
    }

    public void setMailmanId(String mailmanId) {
        this.mailmanId = mailmanId;
    }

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

    public List<RegisteredMail> getDeliveries() {
        return Collections.unmodifiableList(deliveries);
    }

    void addDelivery(RegisteredMail mail) {
        if (mail != null && !deliveries.contains(mail)) {
            deliveries.add(mail);
        }
    }

    void removeDelivery(RegisteredMail mail) {
        deliveries.remove(mail);
    }
}

/**
 * Abstract base class representing registered mail.
 */
public abstract class RegisteredMail {
    private String mailId;
    private MailType type;
    private Inhabitant addressee;
    private Mailman mailman;

public RegisteredMail() {
    }
    public RegisteredMail(String mailId, MailType type) {
        this.mailId = mailId;
        this.type = type;
    }

    // Getters and setters
    public String getMailId() {
        return mailId;
    }

    public void setMailId(String mailId) {
        this.mailId = mailId;
    }

    public MailType getType() {
        return type;
    }

    public void setType(MailType type) {
        this.type = type;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public void setAddressee(Inhabitant addressee) {
        if (this.addressee == addressee) {
            return;
        }
        
        Inhabitant previousAddressee = this.addressee;
        this.addressee = addressee;
        
        if (previousAddressee != null) {
            previousAddressee.removeMailItem(this);
        }
        if (addressee != null) {
            addressee.addMailItem(this);
        }
    }

    public Mailman getMailman() {
        return mailman;
    }

    public void setMailman(Mailman mailman) {
        if (this.mailman == mailman) {
            return;
        }
        
        Mailman previousMailman = this.mailman;
        this.mailman = mailman;
        
        if (previousMailman != null) {
            previousMailman.removeDelivery(this);
        }
        if (mailman != null) {
            mailman.addDelivery(this);
        }
    }

    /**
     * Assigns a mailman to deliver this mail.
     * 
     * @param mailman The mailman to assign
     * @return true if assignment successful, false otherwise
     * @throws IllegalArgumentException if mailman or addressee area mismatch
     */
    public boolean assignMailman(Mailman mailman) {
        if (this.mailman != null) {
            return false; // Already assigned
        }
        if (addressee == null || mailman == null) {
            throw new IllegalArgumentException("Addressee and mailman must be specified");
        }
        if (!Objects.equals(addressee.getArea(), mailman.getArea())) {
            return false; // Area mismatch
        }
        
        setMailman(mailman);
        return true;
    }

    /**
     * Reassigns this mail to a new mailman.
     * 
     * @param newMailman The new mailman to assign
     * @return true if reassignment successful, false otherwise
     * @throws IllegalArgumentException if new mailman invalid
     */
    public boolean reassignMailman(Mailman newMailman) {
        if (mailman == null) {
            throw new IllegalStateException("Mail not currently assigned");
        }
        if (newMailman == null) {
            throw new IllegalArgumentException("New mailman cannot be null");
        }
        if (!Objects.equals(addressee.getArea(), newMailman.getArea())) {
            return false; // Area mismatch
        }
        
        setMailman(newMailman);
        return true;
    }
}

/**
 * Represents a letter (concrete RegisteredMail implementation).
 */
 class Letter extends RegisteredMail {
public Letter() {
    }
    public Letter(String mailId) {
        super(mailId, MailType.LETTER);
    }
}

/**
 * Represents a parcel (concrete RegisteredMail implementation).
 */
 class Parcel extends RegisteredMail {
public Parcel() {
    }
    public Parcel(String mailId) {
        super(mailId, MailType.PARCEL);
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:17:20
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R150_Mailman_sample6\src\FJC.java:273: 错误: 类 RegisteredMail 是公共的, 应在名为 RegisteredMail.java 的文件中声明
public abstract class RegisteredMail {
                ^
1 个错误
=== END COMPILE LOG ===*/
public RegisteredMail() {
}
