import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Represents a geographical area where mail is delivered
 */
 class GeographicalArea {
    private String id;
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private List<Mailman> mailmen = new ArrayList<>();

public GeographicalArea() {
    }
    public GeographicalArea(String id) {
        this.id = id;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public List<Inhabitant> getInhabitants() {
        return Collections.unmodifiableList(inhabitants);
    }
    
    public List<Mailman> getMailmen() {
        return Collections.unmodifiableList(mailmen);
    }
    
    // Helper methods for bidirectional relationships
    void addInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            inhabitants.add(inhabitant);
        }
    }
    
    void removeInhabitant(Inhabitant inhabitant) {
        inhabitants.remove(inhabitant);
    }
    
    void addMailman(Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            mailmen.add(mailman);
        }
    }
    
    void removeMailman(Mailman mailman) {
        mailmen.remove(mailman);
    }
}

/**
 * Represents an inhabitant who receives mail
 */
 class Inhabitant {
    private String id;
    private GeographicalArea area;
    private List<RegisteredMail> mailItems = new ArrayList<>();

public Inhabitant() {
    }
    public Inhabitant(String id, GeographicalArea area) {
        this.id = id;
        setArea(area);
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public GeographicalArea getArea() { return area; }
    
    public void setArea(GeographicalArea newArea) {
        if (this.area != null) {
            this.area.removeInhabitant(this);
        }
        this.area = newArea;
        if (newArea != null) {
            newArea.addInhabitant(this);
        }
    }
    
    public List<RegisteredMail> getMailItems() {
        return Collections.unmodifiableList(mailItems);
    }
    
    // Helper methods for bidirectional relationships
    void addMailItem(RegisteredMail mail) {
        if (!mailItems.contains(mail)) {
            mailItems.add(mail);
        }
    }
    
    void removeMailItem(RegisteredMail mail) {
        mailItems.remove(mail);
    }
}

/**
 * Represents a mailman who delivers mail
 */
 class Mailman {
    private String id;
    private GeographicalArea area;
    private List<RegisteredMail> deliveries = new ArrayList<>();

public Mailman() {
    }
    public Mailman(String id, GeographicalArea area) {
        this.id = id;
        setArea(area);
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public GeographicalArea getArea() { return area; }
    
    public void setArea(GeographicalArea newArea) {
        if (this.area != null) {
            this.area.removeMailman(this);
        }
        this.area = newArea;
        if (newArea != null) {
            newArea.addMailman(this);
        }
    }
    
    public List<RegisteredMail> getDeliveries() {
        return Collections.unmodifiableList(deliveries);
    }
    
    // Helper methods for bidirectional relationships
    void addDelivery(RegisteredMail mail) {
        if (!deliveries.contains(mail)) {
            deliveries.add(mail);
        }
    }
    
    void removeDelivery(RegisteredMail mail) {
        deliveries.remove(mail);
    }
}

/**
 * Base class representing registered mail
 */
public abstract class RegisteredMail {
    private String id;
    private Inhabitant addressee;
    private Mailman mailman;

public RegisteredMail() {
    }
    public RegisteredMail(String id, Inhabitant addressee) {
        this.id = id;
        this.addressee = addressee;
        addressee.addMailItem(this);
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public Inhabitant getAddressee() { return addressee; }
    
    public Mailman getMailman() { return mailman; }
    
    public void setMailman(Mailman mailman) {
        if (this.mailman != null) {
            this.mailman.removeDelivery(this);
        }
        this.mailman = mailman;
        if (mailman != null) {
            mailman.addDelivery(this);
        }
    }
}

/**
 * Represents a letter (type of registered mail)
 */
 class Letter extends RegisteredMail {
public Letter() {
    }
    public Letter(String id, Inhabitant addressee) {
        super(id, addressee);
    }
}

/**
 * Represents a parcel (type of registered mail)
 */
 class Parcel extends RegisteredMail {
public Parcel() {
    }
    public Parcel(String id, Inhabitant addressee) {
        super(id, addressee);
    }
}

/**
 * Service class for managing mail delivery operations
 */
 class MailDeliveryService {
    private List<GeographicalArea> areas = new ArrayList<>();
    private List<RegisteredMail> allMail = new ArrayList<>();
    
public MailDeliveryService() {
    }
    public void addArea(GeographicalArea area) {
        if (!areas.contains(area)) {
            areas.add(area);
        }
    }
    
    /**
     * Assign a mailman to deliver a registered mail item
     * 
     * @param mail The registered mail to assign
     * @param mailman The mailman to assign to the mail
     * @return true if assignment was successful, false otherwise
     * 
     * @logic
     * - Checks if mail is already assigned to a mailman
     * - Verifies mailman and addressee belong to same geographical area
     * - Ensures both are valid (non-null) references
     */
    public boolean assignMailmanToMail(RegisteredMail mail, Mailman mailman) {
        if (mail == null || mailman == null) return false;
        
        // Check if mail is already assigned
        if (mail.getMailman() != null) {
            return false;
        }
        
        // Verify mailman and addressee are in same area
        if (!Objects.equals(mailman.getArea(), mail.getAddressee().getArea())) {
            return false;
        }
        
        mail.setMailman(mailman);
        return true;
    }
    
    /**
     * Retrieve all registered mail deliveries for a geographical area
     * 
     * @param area The geographical area to query
     * @return List of mail deliveries in the area (empty list if none)
     * 
     * @logic
     * - Collects all mail addressed to inhabitants in the specified area
     * - Includes both assigned and unassigned mail
     */
    public List<RegisteredMail> getMailDeliveriesForArea(GeographicalArea area) {
        List<RegisteredMail> result = new ArrayList<>();
        if (area == null) return result;
        
        for (Inhabitant inhabitant : area.getInhabitants()) {
            result.addAll(inhabitant.getMailItems());
        }
        return result;
    }
    
    /**
     * Add a new inhabitant to a geographical area
     * 
     * @param inhabitant The inhabitant to add
     * @param area The target geographical area
     * @return true if operation succeeded, false otherwise
     */
    public boolean addInhabitant(Inhabitant inhabitant, GeographicalArea area) {
        if (inhabitant == null || area == null) return false;
        inhabitant.setArea(area);
        return true;
    }
    
    /**
     * Remove an inhabitant from their geographical area
     * 
     * @param inhabitant The inhabitant to remove
     * @return true if removal succeeded, false otherwise
     * 
     * @logic
     * - Removes inhabitant from their current area
     * - Deletes any mail assigned to mailmen that is addressed to this inhabitant
     * - Maintains unassigned mail addressed to the inhabitant
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitant == null) return false;
        
        GeographicalArea area = inhabitant.getArea();
        if (area == null) return false;
        
        // Delete assigned mail
        List<RegisteredMail> toRemove = new ArrayList<>();
        for (RegisteredMail mail : inhabitant.getMailItems()) {
            if (mail.getMailman() != null) {
                toRemove.add(mail);
            }
        }
        for (RegisteredMail mail : toRemove) {
            mail.setMailman(null);  // Remove from mailman's deliveries
            allMail.remove(mail);
            inhabitant.removeMailItem(mail);
        }
        
        // Remove from area
        area.removeInhabitant(inhabitant);
        inhabitant.setArea(null);
        return true;
    }
    
    /**
     * Add a mailman to a geographical area
     * 
     * @param mailman The mailman to add
     * @param area The target geographical area
     * @return true if addition succeeded, false if mailman already exists in area
     */
    public boolean addMailman(Mailman mailman, GeographicalArea area) {
        if (mailman == null || area == null) return false;
        if (area.getMailmen().contains(mailman)) return false;
        
        mailman.setArea(area);
        return true;
    }
    
    /**
     * Remove a mailman from a geographical area
     * 
     * @param mailman The mailman to remove
     * @param successor Mailman to take over deliveries
     * @return true if removal succeeded, false otherwise
     * 
     * @logic
     * - Verifies area has at least one other mailman besides the one being removed
     * - Confirms successor is different and exists in the same area
     * - Reassigns all deliveries to the successor mailman
     * - Maintains at least one mailman in the area
     * 
     * @throws IllegalArgumentException if successor is invalid
     */
    public boolean removeMailman(Mailman mailman, Mailman successor) {
        if (mailman == null || successor == null) return false;
        
        GeographicalArea area = mailman.getArea();
        if (area == null) return false;
        
        // Validate successor
        if (successor.equals(mailman) || 
            successor.getArea() == null || 
            !successor.getArea().equals(area)) {
            return false;
        }
        
        // Ensure at least one mailman remains
        if (area.getMailmen().size() <= 1) {
            return false;
        }
        
        // Reassign deliveries
        for (RegisteredMail mail : new ArrayList<>(mailman.getDeliveries())) {
            mail.setMailman(successor);
        }
        
        // Remove mailman
        area.removeMailman(mailman);
        mailman.setArea(null);
        return true;
    }
    
    /**
     * List all registered mail items for a specified inhabitant
     * 
     * @param inhabitant The target inhabitant
     * @return List of mail items addressed to inhabitant, or null if none exist
     */
    public List<RegisteredMail> listMailForInhabitant(Inhabitant inhabitant) {
        if (inhabitant == null) return null;
        List<RegisteredMail> mail = new ArrayList<>(inhabitant.getMailItems());
        return mail.isEmpty() ? null : mail;
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:14:50
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R150_Mailman_sample3\src\FJC.java:145: 错误: 类 RegisteredMail 是公共的, 应在名为 RegisteredMail.java 的文件中声明
public abstract class RegisteredMail {
                ^
1 个错误
=== END COMPILE LOG ===*/
public RegisteredMail() {
}
