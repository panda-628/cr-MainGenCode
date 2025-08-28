import java.util.ArrayList;
import java.util.List;

// Represents a geographical area
class GeographicalArea {
    private String name;
    private List<Inhabitant> inhabitants;
    private List<Mailman> mailmen;
    private List<RegisteredMail> registeredMails;

public GeographicalArea() {
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
        this.registeredMails = new ArrayList<>();
    }
    public GeographicalArea(String name) {
        this.name = name;
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
        this.registeredMails = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public List<RegisteredMail> getRegisteredMails() {
        return registeredMails;
    }

    /**
     * Adds an inhabitant to the geographical area.
     * @param inhabitant The inhabitant to add.
     * @return True if the operation is successful, false otherwise.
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
     * Removes an inhabitant from the geographical area.
     * Deletes any registered mail assigned to this inhabitant.
     * @param inhabitant The inhabitant to remove.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.remove(inhabitant)) {
            registeredMails.removeIf(mail -> mail.getAddressee().equals(inhabitant) && mail.isAssigned());
            return true;
        }
        return false;
    }

    /**
     * Adds a mailman to the geographical area.
     * @param mailman The mailman to add.
     * @return True if the operation is successful, false otherwise.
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
     * @param mailman The mailman to remove.
     * @param newMailman The mailman to take over deliveries.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailman, Mailman newMailman) {
        if (mailmen.size() > 1 && mailmen.contains(mailman)) {
            mailmen.remove(mailman);
            for (RegisteredMail mail : registeredMails) {
                if (mail.getMailman().equals(mailman)) {
                    mail.assignMailman(newMailman);
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries for the geographical area.
     * @return A list of registered mail deliveries for the area.
     */
    public List<RegisteredMail> listDeliveries() {
        return new ArrayList<>(registeredMails);
    }
}

// Represents a mailman
class Mailman {
    private String name;
    private GeographicalArea geographicalArea;

public Mailman() {
    }
    public Mailman(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    /**
     * Assigns a registered mail to the mailman.
     * @param mail The mail to be assigned.
     * @return True if the assignment is successful, false otherwise.
     */
    public boolean assignMail(RegisteredMail mail) {
        if (!mail.isAssigned() && geographicalArea.getInhabitants().contains(mail.getAddressee())) {
            mail.assignMailman(this);
            return true;
        }
        return false;
    }
}

// Represents an inhabitant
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

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    /**
     * Adds a registered mail to the inhabitant.
     * @param mail The mail to be added.
     */
    public void addMail(RegisteredMail mail) {
        registeredMails.add(mail);
        mail.setAddressee(this);
    }

    /**
     * Removes a registered mail from the inhabitant.
     * @param mail The mail to be removed.
     */
    public void removeMail(RegisteredMail mail) {
        registeredMails.remove(mail);
    }

    /**
     * Lists all registered mail items directed to the inhabitant.
     * @return A list of registered mail items.
     */
    public List<RegisteredMail> listMails() {
        return new ArrayList<>(registeredMails);
    }
}

// Base class for registered mail
abstract class RegisteredMail {
    private static int idCounter = 0;
    private final int id;
    private Inhabitant addressee;
    private Mailman mailman;

    public RegisteredMail() {
        this.id = ++idCounter;
    }

    public int getId() {
        return id;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }

    public Mailman getMailman() {
        return mailman;
    }

    public boolean isAssigned() {
        return mailman != null;
    }

    /**
     * Assigns a mailman to the registered mail.
     * @param mailman The mailman to assign.
     */
    public void assignMailman(Mailman mailman) {
        this.mailman = mailman;
    }
}

// Represents a letter
class Letter extends RegisteredMail {
    // Additional properties specific to Letter can be added here
public Letter() {
    }
}

// Represents a parcel
class Parcel extends RegisteredMail {
    // Additional properties specific to Parcel can be added here
public Parcel() {
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:17:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
