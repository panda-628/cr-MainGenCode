import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

// Class representing a geographical area
class GeographicalArea {
    private String name;
    private List<Inhabitant> inhabitants;
    private List<Mailman> mailmen;

public GeographicalArea() {
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
    }
    public GeographicalArea(String name) {
        this.name = name;
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    /**
     * Adds a new inhabitant to the geographical area.
     * @param inhabitant The inhabitant to be added.
     * @return true if the addition is successful; false if the inhabitant already exists.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            inhabitants.add(inhabitant);
            inhabitant.setGeographicalArea(this);
            return true;
        }
        return false;
    }

    /**
     * Removes an inhabitant from the geographical area and deletes any associated registered mail.
     * @param inhabitant The inhabitant to be removed.
     * @return true if the operation is successful; false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.remove(inhabitant)) {
            // Remove any registered mail associated with this inhabitant
            for (RegisteredMail mail : inhabitant.getRegisteredMails()) {
                if (mail.getMailman() != null) {
                    mail.getMailman().removeMail(mail);
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Adds a mailman to the geographical area.
     * @param mailman The mailman to be added.
     * @return true if the addition is successful; false if the mailman already exists.
     */
    public boolean addMailman(Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            mailmen.add(mailman);
            mailman.setGeographicalArea(this);
            return true;
        }
        return false;
    }

    /**
     * Removes a mailman from the geographical area.
     * @param mailman The mailman to be removed.
     * @param newMailman The mailman who will take over deliveries.
     * @return true if the operation is successful; false otherwise.
     */
    public boolean removeMailman(Mailman mailman, Mailman newMailman) {
        if (mailmen.size() > 1 && mailmen.contains(mailman)) {
            // Reassign all mail to the new mailman
            for (Inhabitant inhabitant : inhabitants) {
                for (RegisteredMail mail : inhabitant.getRegisteredMails()) {
                    if (mail.getMailman() == mailman) {
                        mail.setMailman(newMailman);
                        newMailman.addMail(mail);
                    }
                }
            }
            mailmen.remove(mailman);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries for a given geographical area.
     * @return A list of all registered mail deliveries; empty if none exist.
     */
    public List<RegisteredMail> getAllRegisteredMail() {
        List<RegisteredMail> allMail = new ArrayList<>();
        for (Inhabitant inhabitant : inhabitants) {
            allMail.addAll(inhabitant.getRegisteredMails());
        }
        return allMail;
    }
}

// Class representing a registered mail item
class RegisteredMail {
    private String content;
    private Mailman mailman;
    private Inhabitant addressee;

public RegisteredMail() {
    }
    public RegisteredMail(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Mailman getMailman() {
        return mailman;
    }

    public void setMailman(Mailman mailman) {
        this.mailman = mailman;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }
}

// Class representing an inhabitant
class Inhabitant {
    private String name;
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> registeredMails;

public Inhabitant() {
        this.registeredMails = new ArrayList<>();
    }
    public Inhabitant(String name) {
        this.name = name;
        this.registeredMails = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    public List<RegisteredMail> getRegisteredMails() {
        return registeredMails;
    }

    /**
     * Adds a registered mail item to the inhabitant's list.
     * @param mail The registered mail to be added.
     * @return true if the addition is successful; false if the mail is already assigned.
     */
    public boolean addRegisteredMail(RegisteredMail mail) {
        if (mail.getMailman() == null) {
            registeredMails.add(mail);
            mail.setAddressee(this);
            return true;
        }
        return false;
    }
}

// Class representing a mailman
class Mailman {
    private String name;
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> assignedMails;

public Mailman() {
        this.assignedMails = new ArrayList<>();
    }
    public Mailman(String name) {
        this.name = name;
        this.assignedMails = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    public List<RegisteredMail> getAssignedMails() {
        return assignedMails;
    }

    /**
     * Assigns a registered mail item to the mailman.
     * @param mail The mail item to be assigned.
     * @return true if the assignment is successful; false if it is already assigned.
     */
    public boolean addMail(RegisteredMail mail) {
        if (mail.getMailman() == null) {
            assignedMails.add(mail);
            mail.setMailman(this);
            return true;
        }
        return false;
    }

    /**
     * Removes a registered mail item from the mailman's assignments.
     * @param mail The mail item to be removed.
     * @return true if the removal is successful; false otherwise.
     */
    public boolean removeMail(RegisteredMail mail) {
        return assignedMails.remove(mail);
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:22:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
