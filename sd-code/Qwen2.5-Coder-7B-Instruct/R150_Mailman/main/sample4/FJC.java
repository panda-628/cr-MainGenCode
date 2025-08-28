import java.util.*;

/**
 * Represents a geographical area with inhabitants and mailmen.
 */
 class GeographicalArea {
    private String id;
    private List<Inhabitant> inhabitants;
    private List<Mailman> mailmen;
    private List<RegisteredMail> registeredMails;

    /**
     * Constructs a new GeographicalArea with the specified ID.
     * @param id The ID of the geographical area.
     */
public GeographicalArea() {
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
        this.registeredMails = new ArrayList<>();
    }
    public GeographicalArea(String id) {
        this.id = id;
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
        this.registeredMails = new ArrayList<>();
    }

    /**
     * Assigns a specific mailman to deliver a registered inhabitant's mail item.
     * @param mailman The mailman to assign.
     * @param inhabitant The inhabitant whose mail is to be delivered.
     * @return true if the assignment is successful; otherwise, false.
     */
    public boolean assignMailman(Mailman mailman, Inhabitant inhabitant) {
        if (!inhabitant.getGeographicalArea().equals(this) || mailman.isAssigned() || !this.mailmen.contains(mailman)) {
            return false;
        }
        RegisteredMail mail = getUnassignedMail(inhabitant);
        if (mail != null) {
            mail.setMailman(mailman);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries for a given geographical area.
     * @return A list of registered mail deliveries.
     */
    public List<RegisteredMail> getMailDeliveries() {
        return new ArrayList<>(registeredMails);
    }

    /**
     * Adds a new inhabitant to the geographical area.
     * @param inhabitant The inhabitant to add.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            inhabitants.add(inhabitant);
            return true;
        }
        return false;
    }

    /**
     * Removes an inhabitant from the geographical area and deletes any registered mail associated with it.
     * @param inhabitant The inhabitant to remove.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.contains(inhabitant)) {
            inhabitants.remove(inhabitant);
            registeredMails.removeIf(mail -> mail.getInhabitant().equals(inhabitant));
            return true;
        }
        return false;
    }

    /**
     * Adds a mailman to the geographical area.
     * @param mailman The mailman to add.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean addMailman(Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            mailmen.add(mailman);
            return true;
        }
        return false;
    }

    /**
     * Removes a mailman from the geographical area and reassigns all mail.
     * @param mailman The mailman to remove.
     * @param replacementMailman The replacement mailman to take over deliveries.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailman, Mailman replacementMailman) {
        if (mailmen.contains(mailman) && replacementMailman != mailman && replacementMailman.isAssigned()) {
            mailmen.remove(mailman);
            for (RegisteredMail mail : registeredMails) {
                if (mail.getMailman().equals(mailman)) {
                    mail.setMailman(replacementMailman);
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Lists all registered mail items directed to a specified inhabitant.
     * @param inhabitant The inhabitant to check.
     * @return A list of registered mail items directed to the specified inhabitant, or null if none exist.
     */
    public List<RegisteredMail> listMailForInhabitant(Inhabitant inhabitant) {
        List<RegisteredMail> mails = registeredMails.stream()
            .filter(mail -> mail.getInhabitant().equals(inhabitant))
            .toList();
        return mails.isEmpty() ? null : mails;
    }

    /**
     * Returns an unassigned mail for a given inhabitant.
     * @param inhabitant The inhabitant whose mail is to be assigned.
     * @return The unassigned mail, or null if none exist.
     */
    private RegisteredMail getUnassignedMail(Inhabitant inhabitant) {
        return registeredMails.stream()
            .filter(mail -> mail.getInhabitant().equals(inhabitant) && mail.getMailman() == null)
            .findFirst()
            .orElse(null);
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public List<RegisteredMail> getRegisteredMails() {
        return registeredMails;
    }

    public void setRegisteredMails(List<RegisteredMail> registeredMails) {
        this.registeredMails = registeredMails;
    }
}

/**
 * Represents an inhabitant associated with a geographical area.
 */
class Inhabitant {
    private String id;
    private GeographicalArea geographicalArea;

    /**
     * Constructs a new Inhabitant with the specified ID.
     * @param id The ID of the inhabitant.
     */
public Inhabitant() {
        this.geographicalArea = null;
    }
    public Inhabitant(String id) {
        this.id = id;
        this.geographicalArea = null;
    }

    /**
     * Sets the geographical area associated with the inhabitant.
     * @param geographicalArea The geographical area to set.
     */
    public void setGeographicalArea(GeographicalArea geographicalArea) {
        if (this.geographicalArea != null) {
            this.geographicalArea.getInhabitants().remove(this);
        }
        this.geographicalArea = geographicalArea;
        if (geographicalArea != null) {
            geographicalArea.getInhabitants().add(this);
        }
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }
}

/**
 * Represents a mailman associated with a geographical area.
 */
class Mailman {
    private String id;
    private boolean isAssigned;
    private GeographicalArea geographicalArea;

    /**
     * Constructs a new Mailman with the specified ID.
     * @param id The ID of the mailman.
     */
public Mailman() {
        this.isAssigned = false;
        this.geographicalArea = null;
    }
    public Mailman(String id) {
        this.id = id;
        this.isAssigned = false;
        this.geographicalArea = null;
    }

    /**
     * Sets the geographical area associated with the mailman.
     * @param geographicalArea The geographical area to set.
     */
    public void setGeographicalArea(GeographicalArea geographicalArea) {
        if (this.geographicalArea != null) {
            this.geographicalArea.getMailmen().remove(this);
        }
        this.geographicalArea = geographicalArea;
        if (geographicalArea != null) {
            geographicalArea.getMailmen().add(this);
        }
    }

    /**
     * Assigns the mailman to a geographical area.
     * @param geographicalArea The geographical area to assign to.
     * @return true if the assignment is successful, false otherwise.
     */
    public boolean assign(GeographicalArea geographicalArea) {
        if (!this.geographicalArea.equals(geographicalArea)) {
            setGeographicalArea(geographicalArea);
            isAssigned = true;
            return true;
        }
        return false;
    }

    /**
     * Unassigns the mailman from a geographical area.
     * @param geographicalArea The geographical area to unassign from.
     * @return true if the unassignment is successful, false otherwise.
     */
    public boolean unassign(GeographicalArea geographicalArea) {
        if (this.geographicalArea.equals(geographicalArea)) {
            setGeographicalArea(null);
            isAssigned = false;
            return true;
        }
        return false;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public boolean isAssigned() {
        return isAssigned;
    }

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }
}

/**
 * Represents a registered mail item (letter or parcel).
 */
class RegisteredMail {
    private String id;
    private Inhabitant inhabitant;
    private Mailman mailman;

    /**
     * Constructs a new RegisteredMail with the specified ID.
     * @param id The ID of the registered mail.
     */
public RegisteredMail() {
        this.inhabitant = null;
        this.mailman = null;
    }
    public RegisteredMail(String id) {
        this.id = id;
        this.inhabitant = null;
        this.mailman = null;
    }

    /**
     * Sets the inhabitant associated with the registered mail.
     * @param inhabitant The inhabitant to set.
     */
    public void setInhabitant(Inhabitant inhabitant) {
        if (this.inhabitant != null) {
            this.inhabitant.getRegisteredMails().remove(this);
        }
        this.inhabitant = inhabitant;
        if (inhabitant != null) {
            inhabitant.getRegisteredMails().add(this);
        }
    }

    /**
     * Sets the mailman associated with the registered mail.
     * @param mailman The mailman to set.
     */
    public void setMailman(Mailman mailman) {
        if (this.mailman != null) {
            this.mailman.getRegisteredMails().remove(this);
        }
        this.mailman = mailman;
        if (mailman != null) {
            mailman.getRegisteredMails().add(this);
        }
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public Inhabitant getInhabitant() {
        return inhabitant;
    }

    public Mailman getMailman() {
        return mailman;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:08:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample4\src\FJC.java:304: 错误: 找不到符号
            this.inhabitant.getRegisteredMails().remove(this);
                           ^
  符号:   方法 getRegisteredMails()
  位置: 类型为Inhabitant的变量 inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample4\src\FJC.java:308: 错误: 找不到符号
            inhabitant.getRegisteredMails().add(this);
                      ^
  符号:   方法 getRegisteredMails()
  位置: 类型为Inhabitant的变量 inhabitant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample4\src\FJC.java:318: 错误: 找不到符号
            this.mailman.getRegisteredMails().remove(this);
                        ^
  符号:   方法 getRegisteredMails()
  位置: 类型为Mailman的变量 mailman
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample4\src\FJC.java:322: 错误: 找不到符号
            mailman.getRegisteredMails().add(this);
                   ^
  符号:   方法 getRegisteredMails()
  位置: 类型为Mailman的变量 mailman
4 个错误
=== END COMPILE LOG ===*/
